# Sistema de Consulta de Informações Odontológicas – Sorria Bem

## Sobre o projeto

Este projeto foi desenvolvido como parte da disciplina Projeto Integrador III-A, do curso de Análise e Desenvolvimento de Sistemas da PUC Goiás.

O sistema tem como objetivo disponibilizar informações básicas da clínica odontológica Sorria Bem por meio de uma aplicação Java com arquitetura cliente-servidor e comunicação segura utilizando TLS.

## Funcionalidades

O sistema disponibiliza três opções de consulta:

1. **Procedimentos odontológicos:** limpeza dentária, aparelho ortodôntico, implantes dentários, prótese dentária e facetas de resina.
2. **Horários de atendimento:** informações sobre os dias e horários de funcionamento da clínica.
3. **Formas de pagamento:** Pix, cartão de crédito e cartão de débito.

## Tecnologias utilizadas

- Linguagem Java
- IntelliJ IDEA
- Comunicação cliente-servidor
- Protocolo TLS 1.3
- Biblioteca Java Secure Socket Extension (JSSE)
- Certificados digitais no formato PKCS12

## Estrutura do projeto

```text
Projeto-Integrador-III-A/
│
├── src/
│   ├── Cliente.java
│   ├── Servidor.java
│   └── InformacoesClinica.java
│
└── README.md
```

## Segurança

A comunicação entre o cliente e o servidor utiliza TLS, permitindo a proteção dos dados transmitidos durante a conexão.

O servidor utiliza um certificado digital armazenado no arquivo `servidor.p12`. O cliente utiliza o arquivo `cliente-truststore.p12` para validar o certificado apresentado pelo servidor.

O protocolo negociado pode ser visualizado durante a execução do cliente.

## Como executar o projeto

### Requisitos

- JDK 15 ou superior.
- IntelliJ IDEA ou terminal de comandos.
- Certificados digitais configurados para a comunicação TLS.

### 1. Gerar os certificados

Na pasta principal do projeto, execute os comandos abaixo para criar os certificados de demonstração.

Gerar o certificado do servidor:

```bash
keytool -genkeypair -alias servidor -keyalg RSA -keysize 2048 -storetype PKCS12 -keystore servidor.p12 -validity 365
```

Exportar o certificado:

```bash
keytool -exportcert -alias servidor -keystore servidor.p12 -storetype PKCS12 -file certificado.cer
```

Criar o repositório de certificados confiáveis do cliente:

```bash
keytool -importcert -alias servidor -file certificado.cer -keystore cliente-truststore.p12 -storetype PKCS12
```

Durante a configuração, utilize a mesma senha de demonstração definida no código do projeto.

### 2. Compilar o projeto

Na pasta principal do projeto, execute:

```bash
javac -d out src/*.java
```

### 3. Iniciar o servidor

Em um terminal, execute:

```bash
java -cp out Servidor
```

O servidor ficará aguardando conexões na porta 5000.

### 4. Iniciar o cliente

Abra outro terminal, na mesma pasta do projeto, e execute:

```bash
java -cp out Cliente
```

O cliente estabelecerá uma conexão segura com o servidor e apresentará o menu de consultas.

## Considerações finais

O desenvolvimento deste projeto permitiu aplicar conceitos de programação em Java, comunicação entre aplicações, arquitetura cliente-servidor e segurança na transmissão de informações.

O sistema foi testado, apresentando funcionamento das consultas e estabelecimento de comunicação utilizando TLS.

**Projeto Integrador III-A – PUC Goiás**  
**Curso:** Análise e Desenvolvimento de Sistemas  
**Autora:** Gisela Fogaça Duarte