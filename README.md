# 📌 API REST de Consulta de Endereços com ViaCEP e OpenFeign

Projeto Back-End desenvolvido com Spring Boot para integração com a API pública ViaCEP utilizando Spring Cloud OpenFeign.

---

## 🚀 Tecnologias Utilizadas

* Java 17
* Spring Boot 4.2.0
* Spring Cloud OpenFeign
* Spring Web
* Spring Data JPA
* Hibernate
* Bean Validation (`jakarta.validation`)
* Maven
* MySQL
* Postman
* Spring Tool Suite (STS)

---

## 📌 Funcionalidades

* Cadastro de usuários
* Cadastro de endereços
* Consulta de CEP via API ViaCEP
* Integração REST utilizando OpenFeign
* Documentação interativa com Swagger UI / OpenAPI
* Persistência com JPA/Hibernate
* Validação de requisições
* Arquitetura em camadas

---

## 🛠️ Passo a Passo: Integração da API ViaCEP com Spring Boot usando Feign (Somente Back-End)

---

### 🛠️ 1. Instalar o Spring Tool Suite (STS)

O **Spring Tool Suite (STS)** é uma IDE especializada para desenvolver aplicações Spring Boot.

#### 🔹 Passo a Passo:

1. Acesse o site oficial:
   [Spring Tool Suite](https://spring.io/tools)

2. Baixe a versão compatível com o seu sistema operacional:

   * Windows
   * macOS
   * Linux

3. Extraia o arquivo baixado (caso seja `.zip` ou `.tar.gz`).

4. Execute o arquivo:

   * Windows: `STS.exe`
   * macOS/Linux: execute `./STS`

5. Configure o Workspace:

   * Escolha uma pasta para o ambiente de trabalho.
   * Clique em **OK**.

6. Instale plugins adicionais (opcional):

   * Vá em:

     ```text
     Help > Eclipse Marketplace
     ```

---

### 🛠️ 2. Instalar o Postman para Testes

O **Postman** é utilizado para testar APIs REST.

#### 🔹 Passo a Passo:

1. Acesse o site oficial:
   [Postman](https://www.postman.com/)

2. Baixe o instalador do seu sistema operacional.

3. Instale o Postman:

   * Windows: execute o `.exe`
   * macOS: arraste para Applications
   * Linux: execute `./Postman`

4. Crie uma conta (opcional).

5. Teste uma requisição:

   * URL:

     ```text
     https://jsonplaceholder.typicode.com/posts
     ```
   * Clique em **Send**

---

## ⚙️ Próximos Passos: Configuração da Integração ViaCEP

### 1. Criar o Projeto Spring Boot

Adicionar as dependências:

* Spring Web
* Spring Data JPA
* OpenFeign
* Validation

---

### 2. Configurar o OpenFeign

Criar a interface Feign Client para consumo da API ViaCEP.

Exemplo:

```java
@FeignClient(name = "viacep", url = "https://viacep.com.br/ws")
public interface ViaCepClient {

    @GetMapping("/{cep}/json")
    Endereco buscarCep(@PathVariable String cep);
}
```

---

### 3. Configurar Banco de Dados

Definir configurações do MySQL no arquivo:

```text
application.properties
```

---

### 4. Executar a Aplicação

Executar a aplicação Spring Boot pela IDE ou via Maven:

```powershell
$env:DB_USERNAME = "cadastro_app"
$env:DB_PASSWORD = "<senha-do-banco>"
$env:API_USER = "<usuario-da-api>"
$env:API_PASSWORD = "<senha-da-api>"
./mvnw spring-boot:run
```

Configure também `DB_URL` se o MySQL não estiver em `localhost:3306/cadastro`.
O banco e as tabelas precisam existir antes de iniciar: o Hibernate valida o
esquema (`ddl-auto=validate`) e não executa alterações automáticas. Crie um
usuário MySQL com permissões limitadas ao banco `cadastro`; não use `root`.

O cadastro de usuário (`POST /usuarios`) é público. Os demais endpoints exigem
HTTP Basic usando `API_USER` e `API_PASSWORD`; publique a API somente atrás de
HTTPS.

Com a aplicação em execução, acesse a documentação interativa em
`http://localhost:8080/swagger-ui.html` ou a especificação OpenAPI em
`http://localhost:8080/v3/api-docs`. No Swagger UI, use **Authorize** para
informar as credenciais HTTP Basic antes de executar operações protegidas.

Para abrir a página guiada de testes, ative o perfil `dev` ao iniciar a
aplicação e acesse `http://localhost:8080/dev/teste`. Essa rota também exige
autenticação HTTP Basic. No PowerShell:

```powershell
docker compose up -d mysql
$env:SPRING_PROFILES_ACTIVE = "dev"
./mvnw spring-boot:run
```

O perfil `dev` usa o banco `cadastro` do Compose (mapeado para a porta local
`3307`) e cria/atualiza as tabelas automaticamente. Para entrar na página e autorizar as chamadas, use
`dev_user` / `dev_password`. Essas credenciais são somente para desenvolvimento
local; o MySQL do Compose escuta apenas em `localhost`.

---

### 5. Testar Endpoints no Postman

Exemplo de requisição:

```http
POST /usuarios
```

Body:

```json
{
  "nome": "Felipe",
  "email": "felipe@email.com",
  "cpf": "52998224725",
  "dataNascimento": "2000-10-20"
}
```

---

## 🏗️ Arquitetura da Aplicação

O projeto segue arquitetura em camadas:

```text
Controller
   ↓
Service
   ↓
Repository
   ↓
Banco de Dados
```

Integração externa:

```text
Service
   ↓
OpenFeign Client
   ↓
API ViaCEP
```

---

## 📚 Objetivo do Projeto

Projeto desenvolvido com foco em aprendizado de:

* APIs REST
* Arquitetura em camadas
* Integração com APIs externas
* Spring Boot
* OpenFeign
* JPA/Hibernate
* Boas práticas de desenvolvimento Back-End

---

