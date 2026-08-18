import java.util.*;

class Funcionario {
    private int num;
    private String nome,cargo;
    private double salario;

    Funcionario(int n,String no,String c,double s){
        num=n;nome=no;cargo=c;salario=s;
    }

    public int getNum(){return num;}
    public String getNome(){return nome;}
    public double getSalario(){return salario;}
    public void setSalario(double s){salario=s;}
}

class Dependente {
    private Funcionario f;
    private String nome;

    Dependente(Funcionario f,String n){this.f=f;nome=n;}
    public Funcionario getF(){return f;}
}

public class Q05 {
    static Scanner s=new Scanner(System.in);
    static Funcionario[] f=new Funcionario[50];
    static Dependente[] d=new Dependente[150];
    static int nf,nd;

    public static void main(String[] x){
        while(true){
            int op=s.nextInt();
            if(op==0)break;

            if(op==1){
                int n=s.nextInt();
                String no=s.next(),c=s.next();
                double sal=s.nextDouble();

                boolean existe=false;
                for(int i=0;i<nf;i++)
                    if(f[i].getNum()==n)existe=true;

                if(!existe){
                    Funcionario fun=new Funcionario(n,no,c,sal);
                    f[nf++]=fun;

                    int q=s.nextInt();
                    for(int i=0;i<q;i++)
                        d[nd++]=new Dependente(fun,s.next());
                }
            }

            if(op==2){
                for(int i=0;i<nf;i++){
                    int q=0;
                    for(int j=0;j<nd;j++)
                        if(d[j].getF()==f[i])q++;

                    System.out.printf("%s %d %.2f%n",
                        f[i].getNome(),q,f[i].getSalario()*.02*q);
                }
            }

            if(op==3||op==4){
                int n=s.nextInt(),p=-1;

                for(int i=0;i<nf;i++)
                    if(f[i].getNum()==n)p=i;

                if(p>=0){
                    if(op==4)
                        f[p].setSalario(s.nextDouble());
                    else{
                        for(int i=0;i<nd;i++)
                            if(d[i].getF()==f[p]){
                                d[i]=d[--nd];
                                i--;
                            }
                        f[p]=f[--nf];
                    }
                }
            }
        }
    }
}