package com.narxoz.rpg.council;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.guild.GuildHall;
import com.narxoz.rpg.guild.GuildMediator;
import com.narxoz.rpg.quest.Quest;
import com.narxoz.rpg.quest.QuestIterator;
import com.narxoz.rpg.quest.QuestLog;
import com.narxoz.rpg.quest.QuestPriority;
import java.util.List;

public class CouncilEngine {
    public CouncilRunResult runCouncil(List<Hero> party, QuestLog questLog, GuildMediator hall) {
        int questsTraversed = 0;
        int messagesRouted = 0;
        int membersNotified = 0;

        System.out.println();
        System.out.println("=== Party ===");
        for (Hero hero : party) {
            System.out.println(hero);
        }

        System.out.println();
        System.out.println("=== Iterator: arrival order ===");
        QuestIterator ordered = questLog.ordered();
        while (ordered.hasNext()) {
            Quest quest = ordered.next();
            questsTraversed++;
            System.out.println("Arrival quest: " + quest);
        }

        System.out.println();
        System.out.println("=== Iterator: priority HIGH or higher ===");
        QuestIterator highPriority = questLog.priorityAtLeast(QuestPriority.HIGH);
        while (highPriority.hasNext()) {
            Quest quest = highPriority.next();
            questsTraversed++;
            System.out.println("High priority quest: " + quest);
            String topic = quest.isUrgent() ? "urgent" : "orders";
            hall.dispatch(topic, new EngineMessenger("CouncilEngine", hall), "Plan quest: " + quest.getTitle());
            messagesRouted++;
            membersNotified += notifiedBy(hall);
        }

        System.out.println();
        System.out.println("=== Mediator: planning messages ===");
        hall.dispatch("supplies", new EngineMessenger("CouncilEngine", hall), "Prepare rations and gear for " + questLog.size() + " quests");
        messagesRouted++;
        membersNotified += notifiedBy(hall);

        hall.dispatch("scouting", new EngineMessenger("CouncilEngine", hall), "Check dangerous roads before departure");
        messagesRouted++;
        membersNotified += notifiedBy(hall);

        hall.dispatch("healing", new EngineMessenger("CouncilEngine", hall), "Prepare potions for wounded heroes");
        messagesRouted++;
        membersNotified += notifiedBy(hall);

        hall.dispatch("history", new EngineMessenger("CouncilEngine", hall), "Search archives for old ruins and cursed contracts");
        messagesRouted++;
        membersNotified += notifiedBy(hall);

        return new CouncilRunResult(questsTraversed, messagesRouted, membersNotified);
    }

    private int notifiedBy(GuildMediator hall) {
        if (hall instanceof GuildHall) {
            return ((GuildHall) hall).getLastNotificationCount();
        }
        return 0;
    }

    private static class EngineMessenger extends com.narxoz.rpg.guild.GuildMember {
        EngineMessenger(String name, GuildMediator mediator) {
            super(name, mediator);
        }

        @Override
        public void receive(String topic, com.narxoz.rpg.guild.GuildMember from, String payload) {
            System.out.println("[EngineMessenger] received " + topic + " from " + from.getName() + ": " + payload);
        }
    }
}
