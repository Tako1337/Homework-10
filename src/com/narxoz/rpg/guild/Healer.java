package com.narxoz.rpg.guild;

public class Healer extends GuildMember {
    public Healer(String name, GuildMediator mediator) {
        super(name, mediator);
    }

    public void prepareAid(String topic, String payload) {
        getMediator().dispatch(topic, this, payload);
    }

    @Override
    public void receive(String topic, GuildMember from, String payload) {
        if ("healing".equals(topic)) {
            System.out.println("[Healer " + getName() + "] prepares recovery plan from " + from.getName() + ": " + payload);
        } else if ("curse".equals(topic)) {
            System.out.println("[Healer " + getName() + "] brews anti-curse medicine after " + from.getName() + ": " + payload);
        } else {
            System.out.println("[Healer " + getName() + "] checks medical risk for topic " + topic + ": " + payload);
        }
    }
}
