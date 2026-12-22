# Módulo: Desenvolvimento de Aplicações Backend

## 1. Quarkus: Introdução, Cloud Native e Kubernetes Native

* **O que resolve:** Construir aplicações Java modernas, leves e prontas para ambientes em nuvem e Kubernetes, unindo alto desempenho em runtime tradicional (HotSpot) e possibilidade de compilação nativa.

### A. O que é o Quarkus (Java Stack vs. Framework)
* **Mais que um framework:** É uma *Java stack* completa voltada para *Kubernetes Native* (indo além do simples *containers first*), projetada tanto para **OpenJDK HotSpot** quanto para **GraalVM**.
* **Versatilidade de arquiteturas:** Permite criar microsserviços, monólitos, *serverless*, CLIs, sistemas *event-driven* e aplicações web.
* **Ecossistema integrado:** Reúne padrões e bibliotecas consagradas do mercado — como Hibernate, Kafka, Camel e **LangChain4j** — além de integrações com Kubernetes, OpenShift e grandes provedores cloud (AWS, Google Cloud e Azure).

### B. Gotchas e Trade-offs na Prática
* **Quarkus não exige GraalVM:** Ele funciona perfeitamente com qualquer JDK padrão. Você só precisa do *Native Image Builder* (presente no GraalVM) caso opte pela compilação nativa.
* **Escolha consciente de runtime:** Avaliar se o cenário pede a flexibilidade e o comportamento clássico da JVM/HotSpot ou os ganhos específicos de inicialização e pegada de memória da compilação nativa (com seus respectivos tempos de build e trade-offs operacionais).
