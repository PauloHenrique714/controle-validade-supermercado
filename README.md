# Sistema de Controle de Validade

MVP de um sistema web para controlar a validade de produtos em supermercados. O sistema ajuda os funcionários a identificar produtos vencidos ou próximos do vencimento, para que a loja possa agir antes que eles sejam perdidos.

> Projeto acadêmico. Esta é uma versão simplificada: sem login e sem controle de perfis.

## Objetivo

Permitir cadastrar produtos com data de validade e consultar quais estão próximos do vencimento ou já venceram.

## Funcionalidades

- **Painel inicial**: nome e descrição do sistema, total de produtos cadastrados, quantidade de produtos próximos do vencimento e de vencidos, e atalhos para cadastrar e consultar.
- **Cadastro de produtos**: nome, categoria, código (único), data de validade e quantidade (maior ou igual a zero), com validação e mensagens de erro e de sucesso.
- **Consulta**: tabela com nome, código, categoria, validade, quantidade e situação, ordenada pela validade mais próxima, com filtro por situação.
- **Classificação automática** (calculada na hora, sem cadastro manual):

| Situação | Regra |
|---|---|
| Vencido | validade anterior à data de hoje |
| Próximo do vencimento | validade de hoje até 30 dias à frente, inclusive |
| Dentro da validade | validade a mais de 30 dias |

- **Exclusão** de produtos, com confirmação antes de excluir.
- A situação é indicada por **cor e texto** (ex.: "✕ Vencido"), nunca só por cor.

Cada registro representa um produto com sua data de validade. Se houver lotes diferentes do mesmo produto, eles podem ser cadastrados separadamente, com códigos diferentes.

## Tecnologias

Java 21 · Spring Boot 3.5.16 · Spring MVC · Thymeleaf · Bootstrap 5.3 · Spring Data JPA · H2 · Maven · JUnit 5

## Como executar no Windows

### 1. Instalar os pré-requisitos

1. **JDK 21** (por exemplo, Eclipse Temurin 21). Confira no Prompt de Comando: `java -version`
2. **Apache Maven 3.9 ou superior**. Baixe o arquivo "Binary zip", extraia e adicione a pasta `bin` à variável de ambiente `PATH`. Confira com: `mvn -v`
   - Se o Maven reclamar de `JAVA_HOME`, crie essa variável de ambiente apontando para a pasta do JDK 21.

### 2. Executar

No Prompt de Comando ou PowerShell, dentro da pasta do projeto (a que contém o `pom.xml`):

```
mvn spring-boot:run
```

Na primeira vez, o Maven baixa as dependências (é preciso internet). Para encerrar o sistema, pressione `Ctrl + C`.

*Alternativa:* abra a pasta em uma IDE (IntelliJ IDEA, Eclipse ou VS Code com extensões Java) e execute a classe `ControleValidadeApplication`.

### 3. Acessar

Abra o navegador em **http://localhost:8080**

O visual usa o Bootstrap carregado por CDN, então o navegador precisa de internet para exibir a página com o estilo completo.

## Como executar os testes

```
mvn test
```

Os testes cobrem produto dentro da validade, produto próximo do vencimento, produto vencido e validação de quantidade negativa. Os testes de classificação usam datas fixas, sem depender do dia em que são executados.

## Onde ficam os dados

O H2 grava em arquivo na pasta `data/` (criada ao executar). Os dados permanecem ao reiniciar o sistema. Para começar do zero, encerre o sistema e apague a pasta `data/`.

## Estrutura

```
src/main/java/br/com/controlevalidade
├── entity/       Produto e Situacao (regra de classificação)
├── repository/   acesso ao banco (Spring Data JPA)
├── service/      regras de negócio
└── controller/   telas (painel e produtos)
src/main/resources
├── templates/    páginas Thymeleaf
└── static/css/   estilos
src/test/java     testes JUnit 5
```

## Relação com o ODS 12

O projeto se relaciona ao **ODS 12 – Consumo e Produção Responsáveis**, em especial à meta de reduzir o desperdício de alimentos. O sistema não elimina o desperdício: ele ajuda o supermercado a enxergar quais produtos precisam de atenção e a decidir (retirar da venda, colocar na frente, fazer promoção) antes que sejam perdidos.
