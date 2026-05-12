package com.narxoz.rpg.guild;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class GuildHall implements GuildMediator {
    private final Map<String, List<GuildMember>> membersByTopic = new HashMap<>();
    private int lastNotificationCount;
    private int totalDispatches;
    private int totalNotifications;

    @Override
    public void register(GuildMember member) {
        if (member instanceof Captain) {
            subscribe(member, "orders", "urgent", "supplies", "scouting", "healing", "rewards", "lore", "curse", "history");
        } else if (member instanceof Quartermaster) {
            subscribe(member, "orders", "supplies", "rewards", "urgent");
        } else if (member instanceof Scout) {
            subscribe(member, "orders", "scouting", "urgent", "history");
        } else if (member instanceof Healer) {
            subscribe(member, "orders", "healing", "urgent", "curse");
        } else if (member instanceof Loremaster) {
            subscribe(member, "lore", "curse", "history", "urgent");
        }
    }

    @Override
    public void dispatch(String topic, GuildMember from, String payload) {
        List<GuildMember> subscribers = subscribersFor(topic);
        lastNotificationCount = 0;
        totalDispatches++;
        System.out.println("[GuildHall] " + from.getName() + " sends topic='" + topic + "': " + payload);
        for (GuildMember member : subscribers) {
            if (member != from) {
                member.receive(topic, from, payload);
                lastNotificationCount++;
                totalNotifications++;
            }
        }
        if (lastNotificationCount == 0) {
            System.out.println("[GuildHall] No other member subscribed to topic='" + topic + "'");
        }
    }

    public int getLastNotificationCount() {
        return lastNotificationCount;
    }

    public int getTotalDispatches() {
        return totalDispatches;
    }

    public int getTotalNotifications() {
        return totalNotifications;
    }

    protected void addSubscriber(String topic, GuildMember member) {
        membersByTopic.computeIfAbsent(topic, key -> new ArrayList<>()).add(member);
    }

    protected List<GuildMember> subscribersFor(String topic) {
        return membersByTopic.getOrDefault(topic, List.of());
    }

    private void subscribe(GuildMember member, String... topics) {
        Set<String> uniqueTopics = new HashSet<>(List.of(topics));
        for (String topic : uniqueTopics) {
            addSubscriber(topic, member);
        }
    }
}
