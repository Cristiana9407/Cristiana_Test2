package Nr8;

public abstract class Fabrica {

    String nume1;
    String nume2;
    String nume3;


    public  Fabrica(String nume1, String nume2, String nume3) {
        this.nume1 = nume1;
        this.nume2 = nume2;
        this.nume3 = nume3;
    }

    public String getnume1() {
        return nume1;
    }

    public void setnume1(String nume1) {
        this.nume1 = nume1;
    }

    public String getnume2() {
        return nume2;
    }

    public void setnume2(String nume2) {
        this.nume2 = nume2;
    }
    public String getnume3() {
        return nume3;
    }

    public void setnume3(String nume3) {
        this.nume3 = nume3;
    }

    public void deplasare() {


        }
    }
