# Diagrama de Classes UML

```mermaid
classDiagram
    class Contato
    class ContatoDAO
    class AgendaController
    class ContatoView
    class Conexao
    class InicializadorBanco
    class Principal
    class JPanel

    JPanel <|-- ContatoView
    ContatoView --> AgendaController
    AgendaController --> ContatoDAO
    ContatoDAO --> Conexao
    ContatoDAO ..> Contato
    InicializadorBanco --> Conexao
    Principal ..> InicializadorBanco
    Principal ..> AgendaController
    Principal ..> ContatoView
    Principal ..> Conexao
```

O diagrama representa as principais classes da
versão gráfica e suas dependências.
