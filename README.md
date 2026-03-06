📍 Consulta de CEP com Java (API ViaCEP)

Este projeto é uma aplicação em Java que permite consultar endereços a partir de um CEP utilizando a API pública ViaCEP.
Os dados retornados são exibidos no terminal e armazenados em um arquivo JSON.

🚀 Funcionalidades

Consulta de CEP utilizando a API ViaCEP

Exibição dos dados do endereço no terminal

Possibilidade de consultar múltiplos CEPs

Armazenamento dos endereços consultados em um arquivo ceps.json

Conversão de JSON utilizando a biblioteca Gson

🛠️ Tecnologias utilizadas

Java 11+

API HTTP Client do Java

Biblioteca Gson (Google)

API pública ViaCEP

📂 Estrutura do projeto
src
├── Principal.java
├── Endereco.java
└── EnderecoViaCep.java
📄 Descrição das classes

Principal.java
Responsável por executar o programa, solicitar o CEP ao usuário e fazer a comunicação com a API.

EnderecoViaCep.java
Representa a estrutura de dados retornada pela API ViaCEP.

Endereco.java
Modelo interno utilizado pelo sistema para manipular os dados do endereço.

⚙️ Como executar o projeto

Clone o repositório

git clone https://github.com/seu-usuario/seu-repositorio.git

Abra o projeto em uma IDE Java
(IntelliJ IDEA, Eclipse ou VS Code)

Execute a classe:

Principal.java

Digite um CEP quando solicitado no terminal.

Exemplo:

Digite um CEP ou 'sair' para encerrar:
04515010

Saída esperada:

Endereço encontrado:
Endereco{cep='04515-010', logradouro='Avenida Lavandisca', bairro='Indianópolis', localidade='São Paulo', uf='SP'}
📄 Arquivo JSON gerado

Após as consultas, o programa cria o arquivo:

ceps.json

Exemplo de conteúdo:

[
{
"cep": "19430-011",
"logradouro": "Rua Nazareth",
"bairro": "Centro",
"localidade": "Marabá Paulista",
"uf": "SP"
},
{
"cep": "04515-010",
"logradouro": "Avenida Lavandisca",
"bairro": "Indianópolis",
"localidade": "São Paulo",
"uf": "SP"
}
]
📌 API utilizada

ViaCEP
https://viacep.com.br/

👨‍💻 Autor

Projeto desenvolvido para prática de consumo de APIs em Java, manipulação de JSON e uso de HTTP Client.