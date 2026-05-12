# Mediator UML

```plantuml
@startuml
interface GuildMediator {
  register(member)
  dispatch(topic, from, payload)
}
class GuildHall
abstract class GuildMember {
  receive(topic, from, payload)
}
class Captain
class Quartermaster
class Scout
class Healer
class Loremaster
class CouncilEngine
GuildMediator <|.. GuildHall
GuildMember <|-- Captain
GuildMember <|-- Quartermaster
GuildMember <|-- Scout
GuildMember <|-- Healer
GuildMember <|-- Loremaster
GuildMember --> GuildMediator
GuildHall --> GuildMember
CouncilEngine --> GuildMediator
@enduml
```
