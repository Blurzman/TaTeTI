import java.util.Scanner;

public class TaTeTi {
    private TaTeTi(){}
    private static char[][] juego = new char[3][3];
    private static boolean turno = false;
    private static int contadorDeTurnos = 0;
    private static final char X = 'X';
    private static final char O = 'O';




    public static void iniciar(){
        reiniciar();
        System.out.println("Bienvenido a TaTeTi");
        tablero();
        int x, y;
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                System.out.printf("Turno de %s\n", poner());
                System.out.println("Columna: ");
                System.out.print('>');
                x = sc.nextInt() - 1;
                System.out.print('\n');
                System.out.println("Fila: ");
                System.out.print('>');
                y = sc.nextInt() - 1;
                System.out.print('\n');

                colocar(x, y);
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
                continue;
            }

            if (alguienGano()) {
                System.out.printf("HAY GANADOR!! Gano %s  \n", poner());
                reiniciar();
                continue;
            }

            if (hayEmpate()) {
                System.out.println("HAY EMPATE!!!");
                reiniciar();
                continue;
            }
            contadorDeTurnos++;
            turno = !turno;
            tablero();
        }


    }

    private static void colocar(int x, int y){
        if (estaFueraDeLimites(x, y)) throw new RuntimeException("Posicion Invalida");
        if (estaOcupado(x,y)) throw new RuntimeException("Ese lugar esta Ocupado");
        juego[x][y] = poner();

    }

    private static boolean estaFueraDeLimites(int x, int y) {
        return x < 0 || x > 2 || y < 0  || y > 2;
    }

    private static boolean estaOcupado(int x, int y){
        return Character.isLetter(juego[x][y]);
    }

    private static char poner(){
        if (turno) return O;
        return X;
    }

    private static boolean hayEmpate(){
        return contadorDeTurnos > 7;
    }

    private static boolean alguienGano() {
        return hayFila() || hayColumna() || hayDiagonal();
    }

    private static boolean hayFila() {
        for (int i = 0; i < 3; i++) {
            if (juego[i][0] != ' ' &&
                    juego[i][0] == juego[i][1] &&
                    juego[i][1] == juego[i][2]) {
                return true;
            }
        }
        return false;
    }

    private  static boolean hayColumna() {
        for (int i = 0; i < 3; i++) {
            if (juego[0][i] != ' ' &&
                    juego[0][i] == juego[1][i] &&
                    juego[1][i] == juego[2][i]) {
                return true;
            }
        }
        return false;
    }

    private static boolean hayDiagonal() {

        if (juego[1][1] != ' ') {

            if (juego[0][0] == juego[1][1] &&
                    juego[1][1] == juego[2][2]) {
                return true;
            }

            if (juego[0][2] == juego[1][1] &&
                    juego[1][1] == juego[2][0]) {
                return true;
            }
        }

        return false;
    }

    private static void tablero(){
        System.out.printf("%s|%s|%s\n", juego[0][0],juego[1][0],juego[2][0]);
        System.out.printf("%s|%s|%s\n", juego[0][1],juego[1][1],juego[2][1]);
        System.out.printf("%s|%s|%s\n", juego[0][2],juego[1][2],juego[2][2]);
    }

    private static void reiniciar(){
        for (int i = 0; i < juego.length; i++) {
            for (int j = 0; j < juego.length; j++) {
                juego[i][j] = ' ';
            }
        }
        turno = false;
        contadorDeTurnos = 0;
    }
}
