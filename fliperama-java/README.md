# Fliperama em Java (MeuApp v5.0)

## O que é:
  O programa é uma versão do fliperama já feito anteriormente (Python, C e C++) só que agora em Java.
  Ele funciona da mesma forma que os anteriores, cadastra jogadores, lista eles e possui dois jogos o Adivinhe o Número e o Pedra, Papel e Tesoura.

  ## Como compilar e rodar:
  javac Fliperama.java --> compilar
  java Fliperama --> rodar

  ## Arquivos:
  - Fliperama.java: é onde tudo está e acontece dependendo do que você queira, os jogos, o cadastro, a listagem de jogadores,
  - jogadores.csv: onde estão guardados na primeira coluna os apelidos cadastrados e na segunda o número de partidas que cada um deles jogou.

  ## C++ x Java: o que mudou:
  | O que | No fliperama.cpp (linha) | No Fliperama.java (linha) | 
  | --- | --- | --- |
  | Guardar um jogador | apelidos.push_back(novo) (l.97) | jogadores.add(novo) (l.129) | 
  | comparar apelidos | == (l.58) | .equals(...) (l.68) |
  | a função que cadastra | void cadastrar(... &apelidos, ...) (l.54) | static void cadastrar(ArrayList<Jogador> jogadores) (l.64) |
  | Escrever em arquivo | ofstream (l.66) | PrintWriter (l.76) | 
  | Verificar se o arquivo exixte | Verificação de arbertura do arquivo (l. 75) | arquivo.exists() (l. 93) |
  | Ler dados | ifstream (l.75) | Scanner (l.96) |

  ## Por que usei throws IOException?

  O `throws IOException` indica que um método pode gerar um erro relacionado à entrada e saída de dados, como operações com arquivos.

  No meu projeto, ele permite que métodos como `cadastrar`, `jogarAdivinhe` e `jogarPedraPapel` chamem o método `salvar`, que pode gerar esse tipo de erro.

  ## O que o Java decidiu por mim:
   O Java gerencia automaticamente a memória utilizada pelos objetos, por meio do Garbage Collector.
   O Java também oferece tratamento de excesobre ções para operações de entrada e saída, permitindo identificar e tratar possíveis erros ao trabalhar com arquivos.

  ## Autoavaliação:
  | Critério | Conceito que espero | Onde se prova (arquivo e linha) |
  | --- | --- | --- |
  | 1. Estrutura, compilação e Git | A | Fliperama.java (linhas 2–6 e laços nas linhas 64–84 e 128–139); .gitignore (*.class); histórico do Git (7 commits da Aula 33 e 34).|
  | 2. Cadastro: ficha e partidas | B | Fliperama.java (classe Jogador; métodos cadastrar, listar, buscar e excluir; validação de apelidos vazios, repetidos e com vírgula; exclusão pelo menu com verificação de jogador encontrado e confirmação). |
  | 3. Jogos e partidas | B | Fliperama.java (métodos jogarAdivinhe, jogarPedraPapel e lerJogada; identificação do jogador, validação de jogadas, contagem de partidas, salvamento automático e aceitação de letras maiúsculas)|
  | 4. Persistência | B | Fliperama.java (métodos carregar e salvar; uso de Scanner e PrintWriter; carregamento na inicialização, salvamento ao sair, após cada cadastro e após cada partida). Arquivo jogadores.csv com 8 jogadores cadastrados.|
  | 5. Documentação e Comparação | B | 	README.md: tabela C++ x Java com seis comparações, explicação do throws IOException e seção “O que o Java decidiu por mim”. |


Foi utilizada Inteligência Artificial para ajudar a escrever o README e avaliação nada foi pego pronto