# Homework 10 — The Adventurers' Guild: Iterator + Mediator

The project demonstrates Iterator and Mediator in an RPG war council.

## Iterator

`QuestLog` keeps its internal quest list private. Clients request traversal objects through:

- `ordered()`
- `reverse()`
- `priorityAtLeast(...)`
- `rewardSorted()`

Each iterator uses the custom `QuestIterator` interface.

## Mediator

Guild members communicate only through `GuildMediator`. `GuildHall` routes messages by topic.

Implemented members:

- `Captain`
- `Quartermaster`
- `Scout`
- `Healer`
- `Loremaster`

## Demo

`Main.java` creates heroes, quests, guild members, runs multiple iterators, sends mediated messages, runs `CouncilEngine`, and prints `CouncilRunResult`.
