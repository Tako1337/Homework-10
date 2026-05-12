# Iterator UML

```plantuml
@startuml
interface QuestIterator {
  hasNext()
  next()
}
class QuestLog {
  ordered()
  reverse()
  priorityAtLeast(threshold)
  rewardSorted()
}
class OrderedQuestIterator
class ReverseQuestIterator
class PriorityQuestIterator
class RewardSortedQuestIterator
class Quest
enum QuestPriority
QuestIterator <|.. OrderedQuestIterator
QuestIterator <|.. ReverseQuestIterator
QuestIterator <|.. PriorityQuestIterator
QuestIterator <|.. RewardSortedQuestIterator
QuestLog --> QuestIterator
QuestLog --> Quest
Quest --> QuestPriority
@enduml
```
