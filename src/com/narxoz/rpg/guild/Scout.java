package com.narxoz.rpg.guild;

public class Scout extends GuildMember {
    public Scout(String name, GuildMediator mediator) {
        super(name, mediator);
    }

    public void reportRoute(String topic, String payload) {
        getMediator().dispatch(topic, this, payload);
    }

    @Override
    public void receive(String topic, GuildMember from, String payload) {
        if ("scouting".equals(topic)) {
            System.out.println("[Scout " + getName() + "] marks route details from " + from.getName() + ": " + payload);
        } else if ("history".equals(topic)) {
            System.out.println("[Scout " + getName() + "] updates old map paths from " + from.getName() + ": " + payload);
        } else {
            System.out.println("[Scout " + getName() + "] prepares reconnaissance for topic " + topic + ": " + payload);
        }
    }
}
