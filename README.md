# 🗳️ LivePoll - Sistema de Votação Real-time

O **LivePoll** é uma aplicação Fullstack que permite a criação e participação em enquetes com atualização dos resultados em tempo real. O foco principal do projeto é demonstrar o domínio de tecnologias backend com **Java** e **Spring Boot**, utilizando **WebSockets** para comunicação bidirecional eficiente.

---

## 🚀 Tecnologias Utilizadas

### Backend
- **Java 21**: Versão LTS mais recente com recursos modernos.
- **Spring Boot 3.5**: Framework principal para agilidade no desenvolvimento.
- **Spring Data JPA**: Abstração de persistência e comunicação com banco de dados.
- **Spring WebSocket (STOMP)**: Implementação de mensageria em tempo real.
- **H2 Database**: Banco de dados em memória para facilidade de testes e execução.
- **Lombok**: Redução de código boilerplate.
- **Validation**: Garantia da integridade dos dados recebidos via API.

### Frontend
- **HTML5 & JavaScript**: Lógica de cliente e integração com WebSocket.
- **Tailwind CSS**: Estilização moderna e responsiva via CDN.
- **SockJS & STOMP.js**: Clientes para comunicação estável com o servidor.

---

## 🔥 Diferenciais Técnicos

- **Tempo Real Nativo**: Diferente de aplicações que fazem *polling* (requisições repetitivas), este projeto utiliza o protocolo WebSocket. Quando um voto ocorre, o servidor notifica todos os clientes conectados instantaneamente.
- **Arquitetura Limpa**: Separação clara entre Entidades, Repositórios, Serviços e Controladores.
- **Tratamento de Transações**: Uso de `@Transactional` para garantir que a incrementação de votos no banco de dados seja atômica.
- **Mapeamento Bidirecional**: Implementação de relações `One-to-Many` com controle de recursão infinita via anotações Jackson.

---

## 🛠️ Como Executar

1. **Pré-requisitos**: JDK 21 e Maven instalados.
2. **Clonar o repositório**:
   ```bash
   git clone https://github.com/odevfred/sis-realtime-vote.git
   ```
3. **Rodar a aplicação**:
   Abra na sua IDE favorita e execute a classe `SisRealtimeVoteApplication` ou use o terminal:
   ```bash
   mvn spring-boot:run
   ```
4. **Acessar**:
   Abra o navegador em `http://localhost:8080/index.html`

---

## 📸 Demonstração de Uso

1. Abra o sistema em duas janelas lado a lado.
2. Crie uma enquete em uma das janelas.
3. Vote em qualquer opção e observe o contador de votos atualizar na outra janela sem a necessidade de atualizar a página (F5).

---
Desenvolvido por **oDevFred** 🚀