# Pós-Graduação em Engenharia de Software com Java + IA

<p align="center">
  <strong>Repositório central de estudos, laboratórios e anotações da especialização da UNIPDS.</strong><br>
  Larissa Souza · Pós-graduação em Engenharia de Software com Java + IA
</p>

<p align="center">
  <a href="https://www.oracle.com/java/technologies/javase/jdk21-archive-downloads.html"><img alt="Java 25" src="https://img.shields.io/badge/Java-21-6A2BDB?style=flat&amp;logo=openjdk&amp;logoColor=FFF6E9"></a>
  <a href="https://spring.io/projects/spring-boot"><img alt="Spring Boot" src="https://img.shields.io/badge/Spring%20Boot-Backend-E8338C?style=flat&amp;logo=springboot&amp;logoColor=FFF6E9"></a>
  <a href="https://quarkus.io/"><img alt="Quarkus" src="https://img.shields.io/badge/Quarkus-Cloud%20Native-F5873B?style=flat&amp;logo=quarkus&amp;logoColor=FFF6E9"></a>
  <a href="https://react.dev/"><img alt="React" src="https://img.shields.io/badge/React-Front--End-3B5BFF?style=flat&amp;logo=react&amp;logoColor=FFF6E9"></a>
  <a href="https://www.docker.com/"><img alt="Docker" src="https://img.shields.io/badge/Docker-Containers-6A2BDB?style=flat&amp;logo=docker&amp;logoColor=FFF6E9"></a>
  <a href="https://kubernetes.io/"><img alt="Kubernetes" src="https://img.shields.io/badge/Kubernetes-Orquestra%C3%A7%C3%A3o-E8338C?style=flat&amp;logo=kubernetes&amp;logoColor=FFF6E9"></a>
</p>

<p align="center">
  <a href="checklist-estudos.html"><strong>Abrir o checklist de estudos</strong></a> ·
  <a href="docs/"><strong>Ver as anotações</strong></a> ·
  <a href="labs/"><strong>Explorar os laboratórios</strong></a>
</p>

## Sobre o programa

Este repositório reúne anotações, exercícios, projetos práticos e experimentos da especialização em **Engenharia de Software com Java + IA** da UNIPDS.

O material acompanha toda a trilha do curso, com foco em Java moderno, desenvolvimento back-end, IA corporativa com LangChain4j, front-end com React, arquitetura, concorrência, infraestrutura, dados, testes e preparação para o mercado.

## Acesso rápido

- **Checklist de estudos:** [abrir o acompanhamento completo](checklist-estudos.html)
- **Anotações por módulo:** [pasta `docs/`](docs/)
- **Laboratórios práticos:** [pasta `labs/`](labs/)
- **Projeto atual:** disciplina 2 — Desenvolvimento de Aplicações Back-End com Spring Boot e Quarkus + IA Corporativa com Java e LangChain4j

## Checklist de estudos

O arquivo [`checklist-estudos.html`](checklist-estudos.html) organiza o conteúdo das disciplinas, marcações de progresso, cronograma sugerido e próximos módulos.

Ele inclui:

- As aulas e atividades de cada disciplina;
- Grupos por tema e dia do cronograma;
- Conteúdo extra e projetos práticos;
- Filtros, temas claro e escuro e persistência do progresso no navegador;
- A lista das disciplinas que ainda serão liberadas.

Para usar, abra o arquivo diretamente no navegador ou sirva a pasta com um servidor estático.

```bash
python -m http.server 8000
```

Depois, acesse `http://localhost:8000/checklist-estudos.html`.

## Módulos do curso

| Disciplina                                                                                                       | Conteúdo                                                                                                                                           | Status            |
| ---------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------- | ----------------- |
| **0 — Introdução ao Java**                                                                                       | Java, JVM, JSR/JEP, sintaxe, orientação a objetos, exceções e organização de código                                                                | Concluída         |
| **1 — Fundamentos do Java**                                                                                      | POO, estruturas de dados, APIs essenciais, I/O, streams, exceções, Maven, Gradle, coleções, networking, concorrência, JDBC, logging e serialização | Concluída         |
| **2 — Desenvolvimento de Aplicações Back-End com Spring Boot e Quarkus + IA Corporativa com Java e LangChain4j** | Quarkus, GraalVM, REST, Panache, segurança, observabilidade, Spring Boot, WebFlux, Kafka, RAG, agentes, ferramentas e MCP                          | Em andamento      |
| **3 — Fundamentos de Front-End com React**                                                                       | Front-end moderno, React, comunicação com APIs, autenticação e projeto guiado                                                                      | Planejada         |
| **4 — Arquitetura de Sistemas**                                                                                  | Introdução à arquitetura de sistemas e organização de soluções                                                                                     | Libera em janeiro |
| **5 — Software Design e System Design**                                                                          | Design de software, padrões e decisões de arquitetura em escala                                                                                    | Planejada         |
| **6 — Concorrência e Multithreading em Java**                                                                    | Threads, sincronização, concorrência e execução paralela                                                                                           | Planejada         |
| **7 — Infraestrutura e Cloud Computing com Docker, Kubernetes e AWS**                                            | Contêineres, orquestração, cloud computing e entrega contínua                                                                                      | Planejada         |
| **8 — Bancos de Dados Relacionais e NoSQL**                                                                      | Modelagem, SQL, persistência, bancos relacionais e não relacionais                                                                                 | Planejada         |
| **9 — Testes Automatizados e Qualidade de Código**                                                               | TDD, testes unitários e de integração, qualidade e automação                                                                                       | Planejada         |
| **10 — Como Atrair as Melhores Vagas do Mercado**                                                                | Posicionamento profissional, currículo, LinkedIn e mercado                                                                                         | Planejada         |
| **11 — Como Passar em Qualquer Entrevista Técnica**                                                              | Preparação técnica, resolução de desafios e entrevistas                                                                                            | Planejada         |

Os nomes e conteúdos detalhados das aulas estão registrados no [`checklist-estudos.html`](checklist-estudos.html).

## Estrutura do repositório

```
pos-java-ia-unipds/
├── docs/                      # Anotações inteligentes, mapas mentais e conceitos-chave por módulo
│   ├── 00-introducao-java/
│   ├── 01-fundamentos-java/
│   ├── 02-desenvolvimento-backend/
│   └── ...
├── labs/                      # Códigos práticos, POCs e exercícios desenvolvidos nas aulas
│   ├── 01-fundamentos-java/
│   ├── 02-desenvolvimento-backend/
│   └── ...
├── checklist-estudos.html     # Acompanhamento detalhado das disciplinas
└── README.md
```

As anotações técnicas são mantidas em [`docs/`](docs/), e as implementações práticas ficam em [`labs/`](labs/).

## Como estudar neste repositório

1. Abra o [`checklist-estudos.html`](checklist-estudos.html) e acompanhe o progresso;
2. Consulte a anotação correspondente em [`docs/`](docs/);
3. Execute ou adapte o laboratório relacionado em [`labs/`](labs/);
4. Registre dúvidas, gotchas e decisões que podem ajudar nas próximas disciplinas.

## Projetos finais

Os projetos de maior porte da pós-graduação devem ser mantidos em repositórios dedicados, como parte do portfólio profissional.

---

<p align="center">Aprecie cada momento da sua jornada. 💜</p>
