import java.util.Scanner;

class PROUTO {
    private int numeroProduto;
    private double precoProduto;

    public double calcularDesconto() {
        return precoProduto > 100 ? precoProduto * .15 : precoProduto * .05;
    }

    public int getNumeroProduto() { return numeroProduto; }
    public void setNumeroProduto(int n) { numeroProduto = n; }
    public double getPrecoProduto() { return precoProduto; }
    public void setPrecoProduto(double p) { precoProduto = p; }
}

class CLIENTE {
    private int numeroCliente;
    private String nomeCliente;
    private char sexoCliente;

    public double calcularDescontoAdicional(double preco) {
        return sexoCliente == 'F' || sexoCliente == 'f' ? preco * .05 : 0;
    }

    public int getNumeroCliente() { return numeroCliente; }
    public void setNumeroCliente(int n) { numeroCliente = n; }
    public void setNomeCliente(String n) { nomeCliente = n; }
    public void setSexoCliente(char s) { sexoCliente = s; }
}

class COMPRA {
    private int numeroProduto, numeroCliente, quantidade;
    private double valorTotal;

    public void calcularValorTotal(double preco) {
        valorTotal = quantidade * preco;
    }

    public void setNumeroProduto(int n) { numeroProduto = n; }
    public void setNumeroCliente(int n) { numeroCliente = n; }
    public void setQuantidade(int n) { quantidade = n; }
    public double getValorTotal() { return valorTotal; }
}

public class Q03 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        PRODUTO[] p = new PRODUTO[3];
        CLIENTE[] c = new CLIENTE[3];

        for (int i = 0; i < 3; i++) {
            p[i] = new PRODUTO();
            p[i].setNumeroProduto(s.nextInt());

            double preco;
            do preco = s.nextDouble();
            while (preco < 20 || preco > 350);

            p[i].setPrecoProduto(preco);
        }

        for (int i = 0; i < 3; i++) {
            c[i] = new CLIENTE();
            c[i].setNumeroCliente(s.nextInt());
            c[i].setNomeCliente(s.next());
            c[i].setSexoCliente(s.next().charAt(0));
        }

        COMPRA compra = new COMPRA();
        int np = s.nextInt(), nc = s.nextInt(), qtd = s.nextInt();

        compra.setNumeroProduto(np);
        compra.setNumeroCliente(nc);
        compra.setQuantidade(qtd);

        PRODUTO produto = null;
        CLIENTE cliente = null;

        for (PRODUTO x : p)
            if (x.getNumeroProduto() == np) produto = x;

        for (CLIENTE x : c)
            if (x.getNumeroCliente() == nc) cliente = x;

        double preco = produto.getPrecoProduto();
        preco -= produto.calcularDesconto();
        preco -= cliente.calcularDescontoAdicional(preco);

        compra.calcularValorTotal(preco);

        System.out.printf("Preco final: %.2f%nTotal: %.2f%n",
                preco, compra.getValorTotal());

        s.close();
    }
}