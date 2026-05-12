# Homework 10 — The Adventurers' Guild: Iterator + Mediator

This project implements two independent behavioral design patterns in a Java 17 RPG demo.

## Patterns

Iterator is used to traverse `QuestLog` without exposing its internal list.

Mediator is used to route communication between guild members through `GuildHall` without direct colleague references.

## Implemented features

- `OrderedQuestIterator`
- `ReverseQuestIterator`
- `PriorityQuestIterator`
- `RewardSortedQuestIterator`
- `GuildHall` topic-based mediator
- `Quartermaster`
- `Scout`
- `Healer`
- `Captain`
- `Loremaster`
- `CouncilEngine`
- `CouncilRunResult`
- Full demo in `Main.java`

## Run

```powershell
New-Item -ItemType Directory -Force out
$files = Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName }
javac -d out $files
java -cp out com.narxoz.rpg.Main
```
