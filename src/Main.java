
void main() {
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    System.out.println("Digite 3 numeros: ");
    int num1 = sc.nextInt();
    int num2 = sc.nextInt();
    int num3 = sc.nextInt();

    int maior = numMax(num1, num2, num3);

    mostrarResutado(maior);

    sc.close();
}

public static int numMax(int x, int y, int z){
    int aux;
    if (x > y && x > z){
        aux = x;
    } else if (y > z) {
        aux = y;
    } else {
        aux = z;
    }
    return aux;
}

public static void mostrarResutado(int valor){
    System.out.println("Maior = " + valor);
}