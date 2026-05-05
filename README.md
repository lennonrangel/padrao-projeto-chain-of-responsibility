# Padrão de Projeto Chain of Responsibility

Projeto desenvolvido para a disciplina de **Arquitetura e Projeto de Software**.

Este projeto demonstra a implementação do padrão comportamental **Chain of Responsibility**, que tem como objetivo evitar o acoplamento entre o remetente de uma solicitação e seus receptores, encadeando os objetos receptores e passando a solicitação ao longo da cadeia até que um objeto a trate.

O padrão foi aplicado para modelar um sistema de **suporte técnico por tickets**. Cada nível de suporte é responsável por atender um tipo específico de ticket, e caso não consiga, repassa para o próximo nível da cadeia.

## Diagrama de Classes:

<img width="2000" height="1099" alt="Image" src="https://github.com/user-attachments/assets/73bd5da9-5819-4177-b457-a7a07beb5ecf"/>

## Estrutura

| Classe | Papel |
|---|---|
| `Suporte` | Handler abstrato — define a interface da cadeia |
| `SuporteAtendente` | Handler concreto — atende tickets de nível 1 |
| `SuporteTecnico` | Handler concreto — atende tickets de nível 2 |
| `SuporteEspecialista` | Handler concreto — atende tickets de nível 3 |
| `SuporteGerente` | Handler concreto — atende tickets de nível 4 |
| `TipoDeTicket` | Interface do tipo de ticket |
| `TicketNivelUm` | Ticket concreto — nível 1 |
| `TicketNivelDois` | Ticket concreto — nível 2 |
| `TicketNivelTres` | Ticket concreto — nível 3 |
| `TicketNivelQuatro` | Ticket concreto — nível 4 |
| `TicketImprocedente` | Ticket concreto — improcedente |
| `Ticket` | Requisição que percorre a cadeia |

## Funcionamento

A classe `Suporte` mantém uma referência para o próximo handler da cadeia (`proximo: Suporte`). Quando um ticket chega, cada nível verifica se é responsável por atendê-lo com base no seu tipo:

- **SuporteAtendente** → atende `TicketNivelUm`
- **SuporteTecnico** → atende `TicketNivelDois`
- **SuporteEspecialista** → atende `TicketNivelTres`
- **SuporteGerente** → atende `TicketNivelQuatro`

Caso o nível atual não seja responsável pelo ticket, ele repassa automaticamente para o próximo da cadeia via `setProximo()`. Tickets do tipo `TicketImprocedente` são rejeitados por toda a cadeia.

Isso evita a necessidade de estruturas como:

- `if (ticket instanceof TicketNivelUm) atendente.atender()`
- `else if (ticket instanceof TicketNivelDois) tecnico.atender()`

## Vantagens

- Desacopla o remetente da solicitação de seus receptores
- Permite adicionar ou reordenar níveis de suporte sem alterar o código existente
- Cada handler tem responsabilidade única e bem definida
- Flexibiliza a composição da cadeia em tempo de execução
- Segue o princípio Aberto/Fechado (Open/Closed Principle)

## Como executar

Abrir o projeto no IntelliJ como um projeto Maven e executar os testes localizados em:

- `TicketTest`
