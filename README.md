# Projeto CEP - AWS Learning Platform

Projeto educacional desenvolvido para o **Curso Assurance Academy** com foco em aprendizado de tecnologias AWS integradas a uma aplicação Quarkus.

## 📋 Objetivo

Este projeto demonstra a integração prática de diversos serviços AWS com uma aplicação Java moderna usando **Quarkus**, proporcionando uma experiência hands-on com:

- **Amazon DynamoDB** - Banco de dados NoSQL
- **Amazon S3** - Armazenamento em nuvem
- **Amazon SNS** - Sistema de notificações
- **Amazon SQS** - Fila de mensagens
- **AWS SDK** - Integração nativa com serviços AWS

## 🏗️ Arquitetura do Projeto

O projeto está organizado em módulos temáticos:

### Módulos Principais

| Módulo | Descrição |
|--------|-----------|
| **cep** | Integração com ViaCEP API para consulta de endereços por CEP |
| **geo** | Serviços de geolocalização e coordenadas |
| **distancia** | Cálculo de distâncias entre coordenadas geográficas |
| **dynamodb** | Exemplos de integração com Amazon DynamoDB |
| **s3** | Upload e gerenciamento de arquivos no Amazon S3 |
| **sns** | Serviço de notificações (SNS) para envio de mensagens |
| **sqs** | Fila de mensagens (SQS) para processamento assíncrono |

## 🚀 Pré-requisitos

- **Java 21+**
- **Maven 3.8+**
- **AWS Account** (para usar serviços AWS)
- **AWS CLI** configurada com credenciais locais

## 🏃 Rodando a Aplicação

### Modo Desenvolvimento (com live coding)

```shell script
./mvnw quarkus:dev
```

A aplicação iniciará em `http://localhost:8080`

> **Dev UI**: Acesse `http://localhost:8080/q/dev/` para a interface de desenvolvimento Quarkus com métricas e logs em tempo real.

### Modo Produção (Empacotamento)

```shell script
./mvnw package
```

Executa a aplicação empacotada:

```shell script
java -jar target/quarkus-app/quarkus-run.jar
```

### Build Nativo (GraalVM)

Para criar um executável nativo com melhor performance:

```shell script
./mvnw package -Dnative
```

Ou com build em container (sem GraalVM instalado):

```shell script
./mvnw package -Dnative -Dquarkus.native.container-build=true
```

Executar:

```shell script
./target/cep-1.0.0-SNAPSHOT-runner
```

## 📡 Endpoints Disponíveis

### CEP
- `GET /cep/{cep}` - Consultar informações de CEP

### Distância
- `GET /distancia/calcular` - Calcular distância entre dois pontos (com query params lat1, lon1, lat2, lon2)

### Geo
- `GET /geo/coordinates` - Obter coordenadas geográficas

### DynamoDB
- `GET /dynamodb` - Operações com DynamoDB
- `POST /dynamodb` - Inserir dados

### S3
- `POST /upload` - Upload de arquivos
- `GET /upload/{arquivo}` - Download de arquivos

### SNS
- `POST /sns/enviar` - Enviar notificações

### SQS
- `POST /sqs/enviar` - Enviar mensagens para fila
- `GET /sqs/receber` - Receber mensagens da fila

## ⚙️ Configuração AWS

Crie um arquivo `.env` na raiz do projeto ou configure as variáveis de ambiente:

```properties
# AWS Credentials
AWS_ACCESS_KEY_ID=seu_access_key
AWS_SECRET_ACCESS_KEY=sua_secret_key
AWS_REGION=us-east-1

# AWS Services
AWS_DYNAMODB_ENDPOINT=http://localhost:8000  # Para DynamoDB local
AWS_S3_BUCKET=seu-bucket-name
AWS_SNS_TOPIC_ARN=arn:aws:sns:region:account:topic-name
AWS_SQS_QUEUE_URL=https://sqs.region.amazonaws.com/account/queue-name
```

## 📚 Referências e Documentação

- [Quarkus](https://quarkus.io/) - Framework Java Supersônico
- [Quarkus Amazon Services](https://quarkus.io/guides/amazon-services) - Guia AWS com Quarkus
- [AWS SDK for Java](https://docs.aws.amazon.com/sdk-for-java/) - Documentação SDK AWS
- [Jakarta REST (JAX-RS)](https://quarkus.io/guides/rest) - REST Web Services

## 🐳 Docker

Exemplos de Dockerfile fornecidos em `src/main/docker/`:

- `Dockerfile.jvm` - Build para JVM
- `Dockerfile.native` - Build nativo (GraalVM)
- `Dockerfile.native-micro` - Build nativo otimizado para micro

## 📝 Notas de Aprendizado

Este projeto é um ambiente educacional. Para desenvolvimento de produção, considere:

- Implementar tratamento robusto de exceções
- Adicionar testes unitários e de integração
- Configurar logging estruturado
- Implementar autenticação e autorização
- Adicionar validação de dados de entrada
