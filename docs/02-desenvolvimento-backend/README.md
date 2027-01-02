# Módulo: Desenvolvimento de Aplicações Back-End com Spring Boot e Quarkus + IA Corporativa com Java e Langchain4j

## 1. Quarkus: Introdução, Cloud Native e Kubernetes Native

- **O que resolve:** Construir aplicações Java modernas, leves e prontas para ambientes em nuvem e Kubernetes, unindo alto desempenho em runtime tradicional (HotSpot) e possibilidade de compilação nativa.

### A. O que é o Quarkus (Java Stack vs. Framework)

- **Mais que um framework:** É uma _Java stack_ completa voltada para _Kubernetes Native_ (indo além do simples _containers first_), projetada tanto para **OpenJDK HotSpot** quanto para **GraalVM**.
- **Versatilidade de arquiteturas:** Permite criar microsserviços, monólitos, _serverless_, CLIs, sistemas _event-driven_ e aplicações web.
- **Ecossistema integrado:** Reúne padrões e bibliotecas consagradas do mercado — como Hibernate, Kafka, Camel e **LangChain4j** — além de integrações com Kubernetes, OpenShift e grandes provedores cloud (AWS, Google Cloud e Azure).

### B. Gotchas e Trade-offs na Prática

- **Quarkus não exige GraalVM:** Ele funciona perfeitamente com qualquer JDK padrão. Você só precisa do _Native Image Builder_ (presente no GraalVM) caso opte pela compilação nativa.
- **Escolha consciente de runtime:** Avaliar se o cenário pede a flexibilidade e o comportamento clássico da JVM/HotSpot ou os ganhos específicos de inicialização e pegada de memória da compilação nativa (com seus respectivos tempos de build e trade-offs operacionais).

## 2. Quarkus: Configuração de Projetos e Extensões

- **O que resolve:** Padronizar o scaffolding de aplicações via [code.quarkus.io](https://code.quarkus.io/) (escolhendo versão, build tool — Maven ou Gradle — e extensões) e acelerar o ciclo de desenvolvimento local com recursos _developer-first_.

### A. Extensões vs. Dependências Tradicionais

- **Além do `pom.xml` / `build.gradle`:** No build final, extensões viram dependências, mas na prática fazem mais que baixar JARs — podem gerar código/classes, aplicar convenções e injetar configurações automáticas.
- **Compatibilidade de JDK:** A versão de Java selecionada na criação indica o que foi testado/homologado naquela release; versões mais novas tendem a funcionar, salvo quebras reais de API por incompatibilidade.
- **Migração / Camada Spring:** O Quarkus oferece extensões que reimplementam APIs conhecidas do ecossistema Spring sob as otimizações da stack, reduzindo fricção em transições ou times híbridos.

### B. Estrutura de Projeto e DX (Developer Experience)

- **Pasta Docker:** Gera templates de `Dockerfile` (como o foco em JVM para o fluxo padrão de container, além de abordagens voltadas a imagem nativa).
- **Live Coding & Terminal Interativo:** O _hot reload_ reinicia a aplicação de forma tão rápida que parece transparente; o terminal interativo ajuda a inspecionar ações e estados durante o desenvolvimento.
- **Dev UI e Endpoints Padrão:** Painel e rotas utilitárias em modo dev para acompanhar configurações, extensões e o comportamento da aplicação.
- **Dev Services:** Provisiona dependências de desenvolvimento automaticamente (por exemplo, um banco PostgreSQL sem exigir configuração manual prévia de credenciais/ambiente).
- **Engine Vert.x:** Base reativa/não bloqueante que sustenta tanto fluxos imperativos quanto assíncronos com alta eficiência.

### C. Gotchas e Trade-offs: JVM vs. Compilação Nativa

- **Bytecode e portabilidade:** O bytecode gerado segue compatível com JVM/JDK, mantendo otimizações próprias da stack.
- **Compilação nativa (GraalVM):** Quando o projeto permanece dentro do ecossistema compatível com o Quarkus, o binário embarca o necessário para rodar sem JVM — porém exige atenção ao alvo (mesmo SO/arquitetura) e aos custos de build/diagnóstico.

## 3. GraalVM: Overview, Compilação e Ecossistema Poliglota

- **O que resolve:** Elevar a performance de execução (incluindo cenários de compilação nativa), viabilizar interoperabilidade sem serialização pesada e reaproveitar ferramentas entre diferentes linguagens sobre uma mesma VM.

### A. Por que o GraalVM existe (Os 3 Pilares)

- **Performance:** Busca entregar alto desempenho não apenas para linguagens com investimento massivo de runtime, atuando como uma JVM com vocação poliglota.
- **Interoperabilidade:** Reduz ou elimina o _overhead_ e o custo de serialização de fronteira entre linguagens ao permitir compartilhamento direto no runtime.
- **Tooling:** Compartilhamento de ferramentas de diagnóstico, debug e análise entre linguagens suportadas.

### B. Graal Compiler: JIT vs. AOT

- **JIT (_Just-In-Time_):** Analisa trechos quentes em execução e recompila dinamicamente para otimizar throughput no runtime tradicional.
- **AOT (_Ahead-Of-Time_):** Antecipa a compilação para gerar binários nativos (base do fluxo de _Native Image_ no Quarkus), reduzindo tempo de partida e memória inicial.
- **Detalhe de arquitetura:** O compilador Graal é escrito em Java — escolha que facilita evolução, manutenção e estratégias de otimização em comparação a implementações legadas em C++.

### C. Truffle e Gotchas de Uso Poliglota

- **Papel do Truffle:** Framework/camada de implementação de linguagens sobre o GraalVM que viabiliza interpretadores multi-linguagem, interoperabilidade e o reaproveitamento de _tooling_.
- **Trade-off / Gotcha:** Ter APIs poliglotas **não** significa misturar linguagens sem critério no mesmo código; o ganho real está em isolar bibliotecas específicas ou escolher a ferramenta certa para uma tarefa pontual sem inflar a complexidade arquitetural.

## 4. Quarkus: Compilação Nativa (Native Images)

- **O que resolve:** Gerar executáveis nativos independentes de JVM via compilação AOT (_Ahead-Of-Time_), reduzindo drasticamente tempo de partida e consumo inicial de memória em cenários específicos.
- **O que é uma imagem nativa (iniciando):** Tecnologia baseada em compilação antecipada (AOT) para gerar um executável _standalone_ — ou seja, autocontido e pronto para rodar sem depender de uma JVM instalada no destino, desde que atendidos alguns requisitos (como compatibilidade de SO e arquitetura).
- **Sem JVM no runtime:** Você não precisa de uma JVM instalada para executar o binário gerado.
- **Sobre "Write Once, Run Anywhere" vs. Containers First:** Exigir o mesmo SO e arquitetura de destino relativiza o clássico _write once, run anywhere_ do Java. Na prática, como o ecossistema atual é _containers first_ (e o Quarkus é desenhado para isso), compilar dentro de containers alinhados ao ambiente alvo mitiga o atrito, já que build e execução compartilham a mesma base de SO/arquitetura.

### A. Como Funciona uma Native Image

- **Geração:** O _Native Image Builder_ faz análise estática das classes do projeto e dependências, mapeia o que é alcançável em tempo de execução e compila via AOT para um SO e arquitetura específicos.
- **O que vai embutido:** Classes da aplicação e dependências, classes de bibliotecas de runtime e código nativo estático do JDK.
- **Substrate VM:** Runtime enxuto embutido no binário que assume gestão de memória, _thread scheduling_ e GC — dispensando JVM instalada na máquina de destino.

### B. Native Image vs. JVM (Trade-offs Reais)

| Critério                  | Native Image (AOT)                                                                                                            | JVM Tradicional (JIT)                                                                  |
| :------------------------ | :---------------------------------------------------------------------------------------------------------------------------- | :------------------------------------------------------------------------------------- |
| **Startup**               | Muito rápido (sem _classloading_ dinâmico, interpretação inicial ou _warmup_ de JIT; parte do _heap_ já vem pronta do build). | Mais lento no arranque, mas compensa após o aquecimento.                               |
| **Memória (_footprint_)** | Menor no início (sem metadados de classes dinâmicas, dados de _profiling_ ou estruturas de JIT).                              | Maior consumo base em troca de telemetria e otimizações em execução.                   |
| **Throughput sustentado** | Teto menor em cargas longas e pesadas; otimizações de build são finais.                                                       | Maior em picos contínuos graças à recompilação adaptativa do JIT e GCs mais completos. |

- **Limites e "não existe bala de prata":**
  - **APIs e instrumentação:** Sem suporte nativo pleno a JVM TI, Java Agents e JMX no pacote padrão.
  - **Garbage Collector e _heap_:** O `SerialGC` do Substrate VM é limitado; _heaps_ grandes tendem a degradar a performance.
  - **Diagnóstico:** _Heap dump_ e _thread dump_ têm restrições (historicamente associadas a recursos/edições específicas).

### C. Quando Vale a Pena e Integração com Quarkus

- **Cenários ideais:** Aplicações pequenas, de ciclo de vida curto e invocadas com frequência — ex.: CLIs e funções _serverless_.
- **No Quarkus:** As otimizações base do Quarkus independem de imagem nativa, mas a stack é compatível com o fluxo (incluindo extensões) desde que o _Native Image Builder_ esteja disponível.

### D. Extras de Engenharia (O que costuma pegar em produção)

- **Closed-world assumption:** Como a análise é estática, reflexão dinâmica, proxies, carregamento de recursos ou serialização fora do mapeado exigem configuração/metadados de alcançabilidade (_reachability metadata_) — às vezes gerados/ajustados via testes de integração ou agentes de coleta.
- **Custo de build e CI/CD:** Compilação nativa consome bastante CPU/RAM e demora bem mais que um build JVM; em pipelines, costuma fazer sentido gerar o binário no container/runner da arquitetura alvo (ex.: Linux x86_64/ARM64) e rodar testes nativos antes de promover.
- **Throughput sustentado vs. _cold start_:** Para serviços longos com pico contínuo de CPU e _heap_ grande, a JVM com JIT/GCs modernos costuma entregar teto de throughput melhor e observabilidade mais madura.

## 5. Quarkus: Desenvolvimento e Consumo de APIs REST

- **O que resolve:** Expor endpoints REST (porta de entrada da aplicação) e consumir APIs externas de forma padronizada, aproveitando a base reativa do ecossistema Quarkus.

### A. Fundamentos REST e Mapeamento CRUD

- **REST & Endpoints:** Estilo arquitetural que define modelo de design, restrições e distribuição de dados na web; cada _endpoint_ é uma URL específica que identifica um recurso ou serviço.
- **Métodos HTTP x CRUD:**
  - `POST` → Create
  - `GET` → Read
  - `PUT` → Update
  - `DELETE` → Delete

### B. Quarkus REST, Jakarta REST e Ecossistema

- **Implementação padrão:** O **Quarkus REST** implementa a especificação **Jakarta REST** (antigo JAX-RS).
- **Conexão entre stacks:** Apesar da rivalidade aparente entre stacks/frameworks, o ecossistema Java é fortemente interligado por padrões abertos e contribuições da comunidade (por exemplo, o próprio Spring também dialoga com bases do Jakarta EE), então evoluções em um lado acabam influenciando o outro.
- **Modelo de execução:** Apoiado no **Vert.x**, funciona em modo reativo com suporte a _endpoints_ _blocking_ e _non-blocking_.
- **Consumo de APIs:** Para chamar serviços externos, usa-se um REST Client via extensão **Quarkus REST Client**.

### C. Convenções e Padrões de Projeto

- **Nomenclatura:**
  - Recursos expostos (endpoints): `...Resource`
  - Clientes de integração externa: `...Service`
- **Media Types (`@Produces` e `@Consumes`):**
  - `@Produces`: define o formato de saída trafegado pelo _endpoint_.
  - `@Consumes`: define o formato esperado na entrada enviada pelo usuário.
  - **Boa prática:** Declarar `@Produces` e `@Consumes` no nível da classe para valer por padrão em todos os _endpoints_, sobrescrevendo apenas nas exceções.
- **Prefixo global da aplicação:** Criar uma classe estendendo `Application` para definir o _path_ base comum a todos os _endpoints_ da API.


## 6. Quarkus: Uso da API Fault Tolerance

* **O que resolve:** Proteger sistemas distribuídos contra falhas em cascata, indisponibilidade e lentidão em comunicações de rede (como chamadas REST a serviços externos), garantindo degradação controlada e uma melhor experiência do usuário (UX).

---

### A. SmallRye, MicroProfile e Setup

* **MicroProfile Fault Tolerance:** Especificação voltada para resiliência em arquiteturas distribuídas e *cloud native*.
* **SmallRye:** Projeto ligado ao Quarkus que reúne APIs e implementações voltadas para desenvolvimento *cloud native* (incluindo, mas não limitado ao MicroProfile).
* **Adicionando extensões via Maven Wrapper:**

  ```bash
  ./mvnw quarkus:add-extension -Dextensions="quarkus-smallrye-fault-tolerance"
  ```
* **Onde aplicar:** Principalmente nos pontos mais críticos de falha — no caso do projeto, a comunicação com o serviço remoto (API do Harry Potter), mas pode ser aplicado em qualquer método/componente necessário.

---

### B. Estratégias Básicas: `@Timeout` e `@Fallback`

* **`@Timeout`:** Define um tempo máximo de espera para a execução (por padrão é `1000L` ms / 1s; na aula, configurado para `3000L` ms / 3s).
  * **Por quê?** Mesmo em APIs sem SLA ou públicas (que podem cair a qualquer momento), a sua aplicação precisa assumir a responsabilidade de não travar aguardando uma resposta indefinidamente.
* **`@Fallback`:** Define um método alternativo caso a chamada principal falhe ou estoure o timeout.
  * **Regra de ouro (assinatura):** O método de *fallback* **deve ter a mesma assinatura** do método protegido (mesmo número/tipo de parâmetros e mesmo tipo de retorno).
  * **Impacto:** Melhora tanto a estabilidade da aplicação quanto a UX, oferecendo uma resposta degradada e estruturada em vez de um erro bruto.

---

### C. O Pattern `Circuit Breaker` (e a Realidade sobre Microsserviços)

* **Nota de arquitetura (Microsserviços):** Microsserviços são feitos muito mais para **escalar pessoas/times** do que para escalar software. Serviços "micro" podem ter mais linhas de código e complexidade do que monólitos inteiros, desde que estejam sob responsabilidade de um time especializado.
* **Analogia do disjuntor:** Quando há uma sobrecarga elétrica na sala, o disjuntor **abre o circuito**, interrompendo a energia para evitar que os eletrodomésticos queimem.
* **Na programação distribuída:** Evita falhas em cascata e filas infinitas quando um serviço na ponta fica lento ou indisponível. O Circuit Breaker assume que há um problema, bloqueia novas chamadas por um período e depois testa a recuperação, permitindo degradação controlada.

#### Parâmetros Principais (`@CircuitBreaker`)

| Parâmetro | Valor na Aula | O que faz |
| :--- | :--- | :--- |
| `requestVolumeThreshold` | `2` | Quantidade mínima de requisições em uma janela para que o disjuntor avalie se deve abrir ou não. |
| `failureRatio` | `0.5` | Taxa mínima de falhas (50%) dentro da janela analisada necessária para disparar a abertura do circuito. |
| `delay` | `3000L` | Tempo (em milissegundos) que o circuito permanece aberto bloqueando requisições antes de tentar novamente. |
| `successThreshold` | `2` | Número de chamadas bem-sucedidas consecutivas necessárias para fechar o circuito novamente e normalizar o fluxo. |

---

### D. Health Check (Liveness e Readiness)

* **O que resolve:** Permitir que orquestradores (como o **Kubernetes**) saibam a saúde real dos *pods* para decidir quando reiniciar um container ou quando direcionar tráfego para ele.
* **Liveness Probe:** Verifica se a aplicação está **viva** (se não estiver, o orquestrador reinicia o *pod*).
* **Readiness Probe:** Verifica se a aplicação está **pronta** para receber requisições (se não estiver, o tráfego é temporariamente desviado/evitado).


## 7. Quarkus: Persistência de Dados com Panache

* **O que resolve:** Simplificar o uso do Hibernate (principal implementação do JPA / Jakarta Persistence), eliminando boilerplate e complexidade desnecessária para operações simples de persistência.
* **Ambiente inicial (H2):** Uso do **H2** (banco de dados em memória) para acelerar o início do projeto, permitindo migrar posteriormente para um banco relacional tradicional sem travar o desenvolvimento.

### A. `PanacheEntity` e o Debate do Encapsulamento
* **Atributos `public` vs. `private`:** Ao estender `PanacheEntity` e declarar os campos como `public`, o próprio Panache gerencia o acesso e as transformações em bytecode automaticamente. Caso declare como `private`, você assume o controle manual.
* **A filosofia ("encapsulamento fake"):** A maioria dos getters e setters gerados em entidades de domínio não tem regra de proteção real — apenas expõem o atributo. O Panache assume essa realidade de forma pragmática para reduzir verbosidade.

### B. Ciclo de Vida, Transações e Métodos Prontos
* **Geração de ID:** Ao criar um novo registro, sempre garanta que o `id` está `null` — o Panache gera e preenche o identificador automaticamente.
* **Persistência (`persist`):** Na inserção (ex.: `Pessoa`), o Panache faz o *attach* da entidade, define o `id` e atualiza o objeto dentro do contexto transacional, permitindo retornar o próprio objeto recebido no `POST` já atualizado.
* **Transações (`@Transactional`):** Sempre anote métodos que alteram estado no banco com `@Transactional`.
* **Operações herdadas mais comuns:**
  * `listAll()` — lista todos os registros
  * `persist()` — persiste uma nova entidade
  * `findById()` — busca por identificador
  * `deleteById()` — remove pelo identificador

### C. Custom Finders
* **Consultas específicas:** Para regras que não vêm prontas nos métodos base (ex.: buscar pessoas nascidas no ano 2000), criam-se métodos estáticos personalizados diretamente na própria entidade (`Pessoa`), mantendo a regra de consulta próxima do modelo no padrão *Active Record*.
