#  Manipulação de Matrizes e Ordenação em Java

##  Sobre o projeto

Esse projeto foi desenvolvido com o objetivo de trabalhar a manipulação de matrizes bidimensionais em Java, além de aplicar algoritmos de ordenação em diferentes situações.

A ideia principal foi criar um sistema que permita criar uma matriz, preencher, exibir e ordenar os valores de várias formas.

---

##  Classe Matriz

A classe Matriz é a principal do projeto, sendo responsável por armazenar e manipular os dados.

### Atributos

- dados = matriz que guarda os valores
- linhas = quantidade de linhas
- colunas = quantidade de colunas

---

##  Funcionalidades

###  Preenchimento

- Manual: o usuário digita os valores
- Automático: os valores são gerados aleatoriamente

---

###  Exibição

A matriz é mostrada no console de forma organizada, com linhas e colunas bem definidas.

---

##  Ordenações

Foram utilizados dois algoritmos diferentes:

---

###  Bubble Sort

- Utilizado para ordenar:
    - por linha
    - por coluna
    - matriz completa

- Funcionamento:
  Compara dois valores vizinhos e troca se estiverem fora de ordem. Esse processo se repete até tudo ficar ordenado.

---

###  Merge Sort

- Utilizado na ordenação da matriz completa
- É um algoritmo recursivo

- Funcionamento:
  Divide o problema em partes menores, organiza cada parte e depois junta tudo já ordenado.

---

##  Tipos de ordenação

###  Por linha
Cada linha é ordenada separadamente.

###  Por coluna
Cada coluna é ordenada individualmente.

###  Matriz completa
A matriz é transformada em um vetor, ordenada e depois reconstruída.
Neste proceso, a matriz é convertida para um vetor, para facilitar a aplicação do algoritimo de ordenação, pois vetores são estruturas lineares.
---

##  Comparação dos algoritmos

Bubble Sort
- Mais simples de entender
- Fácil de implementar
- Mais lento (principalmente com muitos dados)

Merge Sort
- Mais eficiente
- Usa recursividade
- Mais difícil de implementar

---

##  O que eu aprendi

Durante o desenvolvimento, tive algumas dificuldades principalmente com:

- entender melhor como funcionam matrizes
- organizar os loops corretamente
- implementar recursividade no Merge Sort

Mas com isso consegui melhorar bastante:

- meu raciocínio lógico
- organização do código
- entendimento de algoritmos de ordenação

---

##  Como executar

1. Compile os arquivos .java
2. Execute a classe Main
3. Use o menu para testar as funcionalidades

---

##  Autor

João Quadros