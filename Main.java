public class Main {

    static class Filial {
        String local;
        double faturamento;

        Filial(String local, double faturamento) {
            this.local = local;
            this.faturamento = faturamento;
        }
    }

    public static void main(String[] args) {
        
        Filial[] filiais = new Filial[5];
        filiais[0] = new Filial("São Paulo", 9500.00);
        filiais[1] = new Filial("Rio de Janeiro", 12000.50);
        filiais[2] = new Filial("Belo Horizonte", 8700.75);
        filiais[3] = new Filial("Curitiba", 15000.00);
        filiais[4] = new Filial("Porto Alegre", 10200.00);

        double somaFaturamento = 0;

        System.out.println("Filiais com faturamento acima de R$ 10.000:");
        for (int i = 0; i < filiais.length; i++) {
            if (filiais[i].faturamento > 10000) {
                System.out.println("- " + filiais[i].local + ": R$ " + filiais[i].faturamento);
            }
            somaFaturamento += filiais[i].faturamento;
        }

        double mediaFaturamento = somaFaturamento / filiais.length;
        System.out.printf("\nFaturamento médio: R$ %.2f\n", mediaFaturamento);
    }
}