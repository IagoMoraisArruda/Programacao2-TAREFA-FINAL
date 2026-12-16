# 🏠 Sistema de Gerenciamento Imobiliário

![Java](https://img.shields.io/badge/Java-27-orange?logo=openjdk)
![POO](https://img.shields.io/badge/Paradigma-POO-blue)
![Status](https://img.shields.io/badge/Status-Concluído-brightgreen)

Uma aplicação de gerenciamento imobiliário desenvolvida inteiramente em **Java**, utilizando os conceitos de Programação Orientada a Objetos (POO). O sistema permite administrar clientes, funcionários, imóveis e transações imobiliárias por meio de uma interface executada no terminal.

---

## 📑 Sumário

- [📌 Sobre o Projeto](#-sobre-o-projeto)
- [✨ Funcionalidades](#-funcionalidades)
- [🧱 Estrutura do Projeto](#-estrutura-do-projeto)
- [🛠️ Tecnologias Utilizadas](#️-tecnologias-utilizadas)
- [📋 Pré-requisitos](#-pré-requisitos)
- [⚙️ Instalação e Execução](#️-instalação-e-execução)
  - [🪟 Windows](#-windows)
  - [🐧 Linux](#-linux)
  - [🍎 macOS](#-macos)
- [📂 Organização das Classes](#-organização-das-classes)
- [⚠️ Observações](#️-observações)
- [📄 Considerações Finais](#-considerações-finais)

---

## 📌 Sobre o Projeto

O **Sistema de Gerenciamento Imobiliário** foi desenvolvido com o objetivo de aplicar conceitos fundamentais da linguagem Java e da Programação Orientada a Objetos em um cenário prático de administração imobiliária.

A aplicação reúne funcionalidades para cadastrar e gerenciar clientes, funcionários e diferentes categorias de imóveis, além de realizar operações de venda e locação.

O projeto utiliza uma estrutura orientada a objetos, com classes abstratas, herança, encapsulamento, enumerações e relacionamentos entre entidades.

O sistema possui execução em terminal e mantém os dados durante a execução da aplicação por meio de coleções em memória.

## ✨ Funcionalidades

### 👥 Gerenciamento de pessoas

- Cadastro e gerenciamento de clientes.
- Cadastro e gerenciamento de funcionários.
- Armazenamento de informações pessoais e de contato.
- Registro de dados profissionais dos funcionários.
- Associação de fiadores e indicações aos clientes.

### 🏘️ Gerenciamento de imóveis

O sistema contempla diferentes categorias de imóveis:

- **Casa:** gerenciamento de características de imóveis residenciais.
- **Apartamento:** informações adicionais de andar, condomínio e portaria.
- **Terreno:** gerenciamento de área, largura, comprimento e aclive ou declive.
- **Sala Comercial:** gerenciamento de área, banheiros e cômodos.

Também são contempladas informações como endereço, proprietários, datas, valores e situação do imóvel.

### 💰 Gerenciamento de transações

- Registro de operações de venda.
- Registro de operações de locação.
- Associação de imóveis, clientes e funcionários responsáveis.
- Numeração de contratos.
- Registro de valores negociados.
- Cálculo e registro de comissões da imobiliária e dos funcionários.
- Identificação da forma de pagamento utilizada.

### 🔎 Consultas e gerenciamento

- Consulta de informações cadastradas.
- Busca de imóveis e pessoas.
- Gerenciamento dos registros realizados durante a execução.
- Controle da disponibilidade dos imóveis para venda e locação.

---

## 🧱 Estrutura do Projeto

A organização do código-fonte está dividida em três diretórios principais:

```text
ProjetoImobiliaria/
│
└── src/
    │
    ├── Classes/
    │   ├── Pessoa.java
    │   ├── Cliente.java
    │   ├── Funcionario.java
    │   ├── Endereco.java
    │   ├── Imovel.java
    │   ├── ImovelResidencial.java
    │   ├── Casa.java
    │   ├── Apartamento.java
    │   ├── Terreno.java
    │   ├── SalaComercial.java
    │   ├── Transacao.java
    │   ├── Venda.java
    │   ├── Locacao.java
    │   ├── CategoriaImovel.java
    │   ├── StatusImovel.java
    │   └── FormaPagamento.java
    │
    ├── service/
    │   └── Imobiliaria.java
    │
    └── Main/
        └── Main.java
```

---

## 🛠️ Tecnologias Utilizadas

| Tecnologia | Aplicação |
|---|---|
| Java | Linguagem de programação |
| Programação Orientada a Objetos | Organização e modelagem do sistema |
| Collections Framework | Armazenamento e gerenciamento de dados em memória |
| Git | Controle de versão |
| GitHub | Hospedagem do código-fonte |

---

## 📋 Pré-requisitos

Antes de executar o projeto, é necessário possuir:

- **Oracle JDK 27:** ambiente de desenvolvimento Java.
- **Terminal:** Prompt de Comando, PowerShell ou terminal do sistema operacional.
- **Git (opcional):** para clonar o repositório.

### Download do Java

O projeto utiliza o **Oracle JDK 27**, disponibilizado gratuitamente pela Oracle sob a licença Oracle No-Fee Terms and Conditions (NFTC).

Acesse a página oficial:

**[Oracle JDK 27 — Downloads](https://www.oracle.com/java/technologies/downloads/)**

Selecione o instalador correspondente ao seu sistema operacional e arquitetura.

Para verificar se o Java está instalado corretamente, execute:

```bash
java -version
javac -version
```

Os dois comandos devem apresentar a versão instalada do Java.

---

## ⚙️ Instalação e Execução

O projeto pode ser compilado e executado nos sistemas operacionais Windows, Linux e macOS.

### 🪟 Windows

**1. Instalar o Oracle JDK 27**

1. Acesse a página oficial de [downloads da Oracle](https://www.oracle.com/java/technologies/downloads/).
2. Selecione a versão JDK 27.
3. Na seção Windows, baixe o instalador x64 `.exe` ou `.msi`.
4. Execute o instalador e siga as instruções apresentadas.

**2. Verificar a instalação**

Abra o PowerShell e execute:

```powershell
java -version
javac -version
```

**3. Acessar o diretório do projeto**

Abra o PowerShell na pasta principal do projeto:

```powershell
cd caminho\para\ProjetoImobiliaria
```

**4. Compilar o projeto**

Execute:

```powershell
New-Item -ItemType Directory -Force -Path out
$arquivos = Get-ChildItem -Path .\src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -d out $arquivos
```

**5. Executar o sistema**

Após a compilação, execute:

```powershell
java -cp out Main.Main
```

O menu principal será exibido no terminal.

---

### 🐧 Linux

**1. Instalar o Oracle JDK 27**

1. Acesse a página oficial de [downloads da Oracle](https://www.oracle.com/java/technologies/downloads/).
2. Selecione a versão JDK 27.
3. Na seção Linux, escolha o pacote correspondente à sua distribuição e arquitetura.

Para distribuições baseadas em Debian ou Ubuntu, baixe o pacote `.deb` e instale com:

```bash
sudo apt install ./jdk-27_linux-x64_bin.deb
```

Para distribuições baseadas em Fedora, baixe o pacote `.rpm` e instale com:

```bash
sudo dnf install ./jdk-27_linux-x64_bin.rpm
```

Os nomes dos arquivos podem variar conforme a arquitetura e a atualização disponibilizada.

**2. Verificar a instalação**

Execute:

```bash
java -version
javac -version
```

**3. Acessar o diretório do projeto**

Navegue até a pasta principal:

```bash
cd caminho/para/ProjetoImobiliaria
```

**4. Compilar o projeto**

Execute:

```bash
mkdir -p out
javac -d out src/Classes/*.java src/service/*.java src/Main/*.java
```

**5. Executar o sistema**

Execute:

```bash
java -cp out Main.Main
```

**⚠️ Aviso de compatibilidade no Linux**

Dependendo da distribuição Linux e da configuração do ambiente Java, podem ocorrer problemas durante a compilação ou execução do projeto.

Caso encontre erros, verifique se o JDK 27 está instalado corretamente e se os comandos `java` e `javac` estão apontando para a mesma instalação.

Também confira as mensagens de erro apresentadas pelo compilador e pelo terminal antes de realizar alterações na configuração do ambiente.

---

### 🍎 macOS

**1. Instalar o Oracle JDK 27**

1. Acesse a página oficial de [downloads da Oracle](https://www.oracle.com/java/technologies/downloads/).
2. Selecione a versão JDK 27.
3. Na seção macOS, escolha a arquitetura correspondente ao computador:
   - **ARM64:** para computadores Apple Silicon (M1, M2, M3, M4 e posteriores).
   - **x64:** para computadores Mac com processadores Intel.
4. Baixe o instalador `.dmg`.
5. Abra o arquivo baixado e siga as instruções de instalação.

**2. Verificar a instalação**

Abra o Terminal e execute:

```bash
java -version
javac -version
```

**3. Configurar o JAVA_HOME (opcional)**

Caso seja necessário configurar manualmente o caminho do Java, execute:

```bash
export JAVA_HOME=$(/usr/libexec/java_home -v 27)
export PATH="$JAVA_HOME/bin:$PATH"
```

Para manter essa configuração entre sessões, adicione as duas linhas ao arquivo `~/.zshrc` e execute:

```bash
source ~/.zshrc
```

**4. Acessar o diretório do projeto**

Navegue até a pasta principal:

```bash
cd caminho/para/ProjetoImobiliaria
```

**5. Compilar o projeto**

Execute:

```bash
mkdir -p out
javac -d out src/Classes/*.java src/service/*.java src/Main/*.java
```

**6. Executar o sistema**

Execute:

```bash
java -cp out Main.Main
```

O menu principal será exibido no Terminal.

---

## 📂 Organização das Classes

O sistema foi estruturado para separar as responsabilidades de cada parte da aplicação.

### Classes principais

| Classe | Responsabilidade |
|---|---|
| `Pessoa` | Classe abstrata que reúne informações comuns de pessoas. |
| `Cliente` | Representa os clientes da imobiliária. |
| `Funcionario` | Representa os funcionários e suas informações profissionais. |
| `Endereco` | Armazena os dados de endereço. |
| `Imovel` | Classe abstrata que representa as características gerais de um imóvel. |
| `ImovelResidencial` | Classe abstrata para imóveis residenciais. |
| `Casa` | Representa imóveis do tipo casa. |
| `Apartamento` | Representa imóveis do tipo apartamento. |
| `Terreno` | Representa imóveis do tipo terreno. |
| `SalaComercial` | Representa imóveis comerciais. |
| `Transacao` | Classe abstrata que representa operações imobiliárias. |
| `Venda` | Representa uma operação de venda. |
| `Locacao` | Representa uma operação de locação. |
| `Imobiliaria` | Serviço responsável pelo gerenciamento dos registros e operações do sistema. |
| `Main` | Responsável pelo menu principal e interação com o usuário. |

### Enumerações

O projeto utiliza enumerações para padronizar informações:

- `CategoriaImovel`: identifica a categoria do imóvel.
- `StatusImovel`: identifica a situação do imóvel, como disponível para venda, disponível para locação, vendido ou alugado.
- `FormaPagamento`: identifica as formas de pagamento disponíveis.

---

## ⚠️ Observações

- O sistema possui interface baseada em terminal.
- Os dados são armazenados em coleções na memória durante a execução.
- Ao encerrar a aplicação, os dados cadastrados durante aquela execução não são preservados.
- O projeto não possui integração com banco de dados.
- O projeto não possui interface gráfica.
- A execução depende da instalação e configuração adequada do Oracle JDK.
- Os comandos de compilação pressupõem que a estrutura de diretórios apresentada neste documento seja mantida.

---

## 📄 Considerações Finais

O desenvolvimento do Sistema de Gerenciamento Imobiliário permitiu aplicar conceitos importantes da linguagem Java e da Programação Orientada a Objetos, incluindo abstração, encapsulamento, herança, polimorfismo, enumerações e organização em classes.

O resultado é uma aplicação funcional em terminal, organizada em diferentes componentes e capaz de realizar operações básicas de gerenciamento imobiliário.

**Status do projeto: Concluído.**

