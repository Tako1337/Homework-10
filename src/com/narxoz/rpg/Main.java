package com.narxoz.rpg;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.council.CouncilEngine;
import com.narxoz.rpg.council.CouncilRunResult;
import com.narxoz.rpg.guild.Captain;
import com.narxoz.rpg.guild.GuildHall;
import com.narxoz.rpg.guild.Healer;
import com.narxoz.rpg.guild.Loremaster;
import com.narxoz.rpg.guild.Quartermaster;
import com.narxoz.rpg.guild.Scout;
import com.narxoz.rpg.quest.Quest;
import com.narxoz.rpg.quest.QuestIterator;
import com.narxoz.rpg.quest.QuestLog;
import com.narxoz.rpg.quest.QuestPriority;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Homework 10 Demo: Iterator + Mediator ===");

        List<Hero> party = List.of(
                new Hero("Arman", 120, 40, 22, 10, 80),
                new Hero("Dana", 90, 70, 16, 8, 140)
        );

        QuestLog questLog = new QuestLog();
        questLog.add(new Quest("Clear the Goblin Mine", QuestPriority.NORMAL, 120, false));
        questLog.add(new Quest("Escort the Moon Caravan", QuestPriority.LOW, 80, false));
        questLog.add(new Quest("Seal the Cursed Crypt", QuestPriority.HIGH, 260, false));
        questLog.add(new Quest("Rescue the Border Village", QuestPriority.URGENT, 400, true));
        questLog.add(new Quest("Hunt the Frost Drake", QuestPriority.HIGH, 350, false));
        questLog.add(new Quest("Recover the Lost Chronicle", QuestPriority.NORMAL, 180, false));

        GuildHall hall = new GuildHall();
        Quartermaster quartermaster = new Quartermaster("Miras", hall);
        Scout scout = new Scout("Aruzhan", hall);
        Healer healer = new Healer("Saniya", hall);
        Captain captain = new Captain("Bekzat", hall);
        Loremaster loremaster = new Loremaster("Yeldos", hall);

        System.out.println();
        System.out.println("=== Iterator: reverse order ===");
        QuestIterator reverse = questLog.reverse();
        while (reverse.hasNext()) {
            System.out.println("Reverse quest: " + reverse.next());
        }

        System.out.println();
        System.out.println("=== Iterator: reward sorted open/closed extension ===");
        QuestIterator rewardSorted = questLog.rewardSorted();
        while (rewardSorted.hasNext()) {
            System.out.println("Reward sorted quest: " + rewardSorted.next());
        }

        System.out.println();
        System.out.println("=== Direct colleague outbound methods through mediator ===");
        captain.issueOrder("orders", "Council begins now");
        quartermaster.requestSupplies("supplies", "Prepare tents, ropes, torches, and food");
        scout.reportRoute("scouting", "Northern road is risky but faster");
        healer.prepareAid("healing", "Bring antidotes and bandages");
        loremaster.shareLore("curse", "The crypt curse reacts to greed");

        CouncilEngine engine = new CouncilEngine();
        CouncilRunResult result = engine.runCouncil(party, questLog, hall);

        System.out.println();
        System.out.println("=== Final Result ===");
        System.out.println(result);
    }
}
