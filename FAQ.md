# FAQ — Homework 10

## Can this use java.util.Iterator?

No. The project uses the custom `QuestIterator` interface.

## Does QuestLog expose its list?

No. There is no public `getQuests()` method.

## How does PriorityQuestIterator work?

It includes quests whose priority ordinal is greater than or equal to the selected threshold.

## How does Mediator work?

Guild members call `getMediator().dispatch(...)`. They do not store references to each other.

## What proves open and closed design?

`RewardSortedQuestIterator` adds new traversal behavior. `Loremaster` adds new guild behavior.
