# EventHub

Aplicativo Android para cadastro e gerenciamento de eventos e meetups de tecnologia, com persistência em nuvem utilizando o Firebase Realtime Database.

Projeto desenvolvido para a disciplina de Programação em Dispositivos Móveis do curso de Tecnologia em Análise e Desenvolvimento de Sistemas do IFMT – Campus Rondonópolis.

## Funcionalidades

- Cadastro de eventos com nome, local/plataforma e data/horário
- Validação dos campos obrigatórios antes do envio
- Listagem dos eventos em tempo real com RecyclerView
- Exclusão de eventos com atualização imediata da lista
- Navegação entre as telas de cadastro e listagem

## Tecnologias

- Java
- Android SDK (mínimo API 29 – Android 10)
- Firebase Realtime Database
- RecyclerView com layout customizado
- Gradle (Groovy DSL)

## Estrutura dos dados no Firebase

```
eventos
 └── <id gerado pelo push()>
      ├── id
      ├── nome
      ├── local
      └── dataHorario
```

## Como executar

1. Clone o repositório e abra o projeto no Android Studio.
2. Crie um projeto no Firebase com o Realtime Database habilitado.
3. Registre um app Android com o pacote `com.rodrigo.eventhub` e coloque o arquivo `google-services.json` na pasta `app/`.
4. Sincronize o Gradle e execute em um emulador ou dispositivo com Android 10 ou superior.

## Autor

Rodrigo Augusto Oliveira Kunz
