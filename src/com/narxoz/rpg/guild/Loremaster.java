package com.narxoz.rpg.guild;

public class Loremaster extends GuildMember {
    public Loremaster(String name, GuildMediator mediator) {
        super(name, mediator);
    }

    public void shareLore(String topic, String payload) {
        getMediator().dispatch(topic, this, payload);
    }

    @Override
    public void receive(String topic, GuildMember from, String payload) {
        if ("curse".equals(topic)) {
            System.out.println("[Loremaster " + getName() + "] identifies curse history from " + from.getName() + ": " + payload);
        } else if ("history".equals(topic)) {
            System.out.println("[Loremaster " + getName() + "] opens the archive for " + from.getName() + ": " + payload);
        } else {
            System.out.println("[Loremaster " + getName() + "] explains lore topic " + topic + ": " + payload);
        }
    }
}
