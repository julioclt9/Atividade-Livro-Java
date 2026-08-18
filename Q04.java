import java.util.*;

class Aluno {
    int cod; String nome;
    Aluno(int c,String n){cod=c;nome=n;}
}

class Disciplina {
    int cod,ch; String nome;
    Disciplina(int c,String n,int h){cod=c;nome=n;ch=h;}
    double media(double[] n){return (n[0]+n[1]+n[2]+n[3])/4;}
}

class Pratica extends Disciplina {
    int chP;
    Pratica(int c,String n,int h,int p){super(c,n,h);chP=p;}
    double media(double[] n){return (n[0]+2*n[1]+n[2]+2*n[3])/6;}
}

class Matricula {
    int ano; Aluno a; Disciplina d;
    double[] n={0,0,0,0};
    Matricula(int y,Aluno x,Disciplina z){ano=y;a=x;d=z;}
}

public class Q04 {
    static Scanner s=new Scanner(System.in);
    static Aluno[] a=new Aluno[10];
    static Disciplina[] d=new Disciplina[5];
    static Matricula[] m=new Matricula[30];
    static int na,nd,nm;

    public static void main(String[] x){
        while(true){
            System.out.println("1-Disc 2-Aluno 3-Matricula 4-Nota 5-Boletim 0-Sair");
            int op=s.nextInt();
            if(op==0)break;

            if(op==1){
                int c=s.nextInt();
                String n=s.next();
                int h=s.nextInt(),p=s.nextInt();
                d[nd++]=p==1?new Pratica(c,n,h,s.nextInt()):new Disciplina(c,n,h);
            }

            if(op==2)
                a[na++]=new Aluno(s.nextInt(),s.next());

            if(op==3){
                int ca=s.nextInt(),cd=s.nextInt(),ano=s.nextInt();
                Aluno al=null;
                Disciplina di=null;

                for(int i=0;i<na;i++)
                    if(a[i].cod==ca)al=a[i];

                for(int i=0;i<nd;i++)
                    if(d[i].cod==cd)di=d[i];

                m[nm++]=new Matricula(ano,al,di);
            }

            if(op==4){
                int ca=s.nextInt(),cd=s.nextInt(),ano=s.nextInt(),b=s.nextInt();
                double n=s.nextDouble();

                for(int i=0;i<nm;i++)
                    if(m[i].a.cod==ca&&m[i].d.cod==cd&&m[i].ano==ano)
                        m[i].n[b-1]=n;
            }

            if(op==5){
                int ca=s.nextInt(),ano=s.nextInt();

                for(int i=0;i<nm;i++)
                    if(m[i].a.cod==ca&&m[i].ano==ano){
                        Matricula mat=m[i];

                        System.out.printf(
                            "%s %d %s %.1f %.1f %.1f %.1f %.2f%n",
                            mat.a.nome,mat.d.cod,mat.d.nome,
                            mat.n[0],mat.n[1],mat.n[2],mat.n[3],
                            mat.d.media(mat.n)
                        );
                    }
            }
        }
    }
}