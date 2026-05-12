package com.narxoz.rpg.guild;

public class Quartermaster extends GuildMember {
    public Quartermaster(String name, GuildMediator mediator) {
        super(name, mediator);
    }

    public void requestSupplies(String topic, String payload) {
        getMediator().dispatch(topic, this, payload);
    }

    @Override
    public void receive(String topic, GuildMember from, String payload) {
        if ("rewards".equals(topic)) {
            System.out.println("[Quartermaster " + getName() + "] prepares reward ledger after " + from.getName() + ": " + payload);
        } else if ("supplies".equals(topic)) {
            System.out.println("[Quartermaster " + getName() + "] counts supplies requested by " + from.getName() + ": " + payload);
        } else {
            System.out.println("[Quartermaster " + getName() + "] packs equipment for topic " + topic + ": " + payload);
        }
    }
}
