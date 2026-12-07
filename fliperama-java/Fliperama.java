/*
* Disciplina : PCAP-2026
* Projeto    : MeuApp v5.0 - o Fliperama em Java (Aula 33)
* Autor      : Pedro André Paes de Andrade Blaka
* LIAC       : Menu com validação, cadastro de jogadores em fichas (classe
*              Jogador) numa lista que cresce e um jogo que conta as
*              partidas de quem jogou.
*/
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

class Jogador {
    String apelido;
    int partidas;
}

public class Fliperama {
    static final String DONO = "Pedro Blaka";
    static final String ARQUIVO = "jogadores.csv";
    static Scanner teclado = new Scanner(System.in);
    static Random sorteio = new Random();

    static void linha(){
        System.out.println("=================================");
    }

    static void titulo(String texto) {
        linha();
        System.out.println("   " + texto);
        linha();
    }

    static int lerInteiro() {
        int numero = -1;

        if (teclado.hasNextInt()){
            numero = teclado.nextInt();
        }
        teclado.nextLine();
        return numero;
    }

    static int lerNumero(String mensagem, int minimo, int maximo){
        int numero;

        System.out.print(mensagem + ": ");
        numero = lerInteiro();
        while (numero < minimo || numero > maximo){
            System.out.print("Opcao invalida! Tente novamente: ");
            numero = lerInteiro();
        }
        return numero;
    }

    static String lerTexto(String mensagem){
        System.out.print(mensagem + ": ");
        return teclado.nextLine();
    }

    static int buscar(ArrayList<Jogador> jogadores, String procurado) {
        int i, qtd = jogadores.size();

        for (i = 0; i < qtd; i++){
            if (jogadores.get(i).apelido.equals(procurado)){
                return i;
            }
        }
        return -1; 
    }

    static void salvar(ArrayList<Jogador> jogadores) throws IOException{
        PrintWriter arquivo = new PrintWriter(ARQUIVO);
        Jogador j;
        int i, qtd = jogadores.size();

        for(i = 0; i < qtd; i++){
            j = jogadores.get(i);
            arquivo.println(j.apelido + "," + j.partidas);
        }
        arquivo.close();
    }

    static void carregar(ArrayList<Jogador> jogadores) throws IOException{
        File arquivo = new File(ARQUIVO);
        Scanner leitor;
        String[] partes;
        Jogador j;

        if(!arquivo.exists()){
            return;
        }
        leitor = new Scanner(arquivo);
        while(leitor.hasNextLine()){
            partes = leitor.nextLine().split(",");
            j = new Jogador();
            j.apelido = partes[0];
            j.partidas = Integer.parseInt(partes[1]);
            jogadores.add(j);
        }
        leitor.close();
    }

    static void cadastrar(ArrayList<Jogador> jogadores) throws IOException{
        Jogador novo = new Jogador();

        titulo("NOVO JOGADOR");
        novo.apelido = lerTexto("Apelido");

        if (novo.apelido.isEmpty()){
            System.out.println("Não pode deixar em Branco!!");
            return;
        }

        if (novo.apelido.contains(",")){
            System.out.println("O apelido não pode conter vírgula!");
            return;
        }

        if (buscar(jogadores, novo.apelido) != -1){
            System.out.println("Esse apelido ja foi cadastrado!");
            return;
        }

        novo.partidas = 0;
        jogadores.add(novo);
        salvar(jogadores);
        System.out.println( "Jogador " + novo.apelido + " cadastrado");
    }

    static void listar(ArrayList<Jogador> jogadores){
        Jogador j;
        int i, qtd = jogadores.size();

        titulo("JOGADORES CADASTRADOS");
        if(qtd == 0){
            System.out.println("Nenhum Jogador cadastrado ainda.");
        }
        for (i = 0; i < qtd; i++){
            j = jogadores.get(i);
            System.out.println(j.apelido + " | " + j.partidas + " partidas");
        }
    }

    static void excluir(ArrayList<Jogador> jogadores){
        String quem;
        int pos, confirmar;

        titulo("EXCLUIR JOGADOR");

        quem = lerTexto("Qual jogador deseja excluir");
        pos = buscar(jogadores, quem);

        if (pos == -1){
            System.out.println("Jogador não encontrado!");
            return;
        }

        System.out.println("Jogador encontrado: " + jogadores.get(pos).apelido);

        confirmar = lerNumero("Deseja realmente excluir? (1- sim / 0- não)", 0, 1);

        if(confirmar == 1){
            jogadores.remove(pos);
            System.out.println("Jogador excluído com sucesso!");
        }else{
            System.out.println("Exclusão cancelada!");
        }
    }

    static void jogarAdivinhe(ArrayList<Jogador> jogadores) throws IOException{
        Jogador Jogador;
        String quem;
        int pos, segredo, palpite, tentativas;

        titulo("ADIVINHE O NUMERO");
        quem = lerTexto("Quem vai jogar");
        pos = buscar(jogadores, quem);
        if (pos == -1){
            System.out.println("Cadastre esse apelido primeiro.");
            return;
        }

        segredo = sorteio.nextInt(100) + 1;
        System.out.println("Pensei num numero de 1 a 100");

        palpite = lerNumero("Seu palpite", 1, 100);
        tentativas = 1;
        while(palpite != segredo){
            if(palpite < segredo){
                System.out.println("Maior!");
            }else{
                System.out.println("Menor!");
            }
            palpite = lerNumero("Seu palpite", 1, 100);
            tentativas = tentativas + 1;
        }
        System.out.println("Acertou em " + tentativas + " tentativas, " + quem + "!");

        Jogador = jogadores.get(pos);
        Jogador.partidas = Jogador.partidas + 1;
        salvar(jogadores);
    }

    static String sortearJogada(){
        int n = sorteio.nextInt(3);

        if (n == 0){
            return "pedra";
        } else if (n == 1){
            return "papel";
        }
        return "tesoura";
    }

    static boolean vence(String a, String b){
        return (a.equals("pedra") && b.equals("tesoura"))
        || (a.equals("papel") && b.equals("pedra"))
        || (a.equals("tesoura") && b.equals("papel"));
    }

    static String lerJogada(){
        String jogada = lerTexto("pedra, papel ou tesoura").toLowerCase();

        while(!jogada.equals("pedra") && !jogada.equals("papel") && !jogada.equals("tesoura")){
            jogada = lerTexto("Jogada Inválida! pedra, papel ou teosura").toLowerCase();
        }
        return jogada;
    }

    static void jogarPedraPapel(ArrayList<Jogador> jogadores) throws IOException{
        Jogador Jogador;
        String quem, sua, minha;
        int pos;

        titulo("PEDRA, PAPEL E TESOURA");
        quem = lerTexto("Quem vai jogar");
        pos = buscar(jogadores, quem);
        if (pos == -1){
            System.out.println("Cadastre esse apelido primeiro");
            return;
        }

        sua = lerJogada().toLowerCase();
        minha = sortearJogada();
        System.out.println("Eu joguei " + minha + ".");
        if (sua.equals(minha)){
            System.out.println("Empate!");
        }else if (vence(sua, minha)){
            System.out.println("Você venceu, " + quem + "!");
        }else{
            System.out.println("Eu venci!");
        }

        Jogador = jogadores.get(pos);
        Jogador.partidas = Jogador.partidas + 1;
        salvar(jogadores);
    } 

    static void mostrarMenu(){
        linha();
        System.out.println("   FLIPERAMA DO " + DONO);
        linha();
        System.out.println("[1] Adivnhe o Numero");
        System.out.println("[2] Cadastrar Jogador");
        System.out.println("[3] Listar jogadores");
        System.out.println("[4] Pedra, Papel e Tesoura");
        System.out.println("[5] Excliuir jogador");
        System.out.println("[0] Sair");
        linha();
    }

    public static void main(String[] args) throws IOException{
        ArrayList<Jogador> jogadores = new ArrayList<Jogador>();
        int opcao;

        carregar(jogadores);
        mostrarMenu();
        opcao = lerNumero("Sua escolha", 0, 5);
        while(opcao != 0){
            if (opcao == 1){
                jogarAdivinhe(jogadores);
            }else if (opcao == 2){
                cadastrar(jogadores);
            }else if (opcao == 3) {
                listar(jogadores);
            }else if(opcao == 4){
                jogarPedraPapel(jogadores);
            }else{
               excluir(jogadores);
            }
            mostrarMenu();
            opcao = lerNumero("Sua escolha", 0, 5);
        }

        salvar(jogadores);
        titulo("Ate a proxima!");
    }
}
