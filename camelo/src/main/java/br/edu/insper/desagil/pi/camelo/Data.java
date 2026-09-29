package br.edu.insper.desagil.pi.camelo;

public class Data {
    private int ano;
    private int mes;
    private int dia;

    public Data(int ano, int mes, int dia) {
        if (ano < 1970) {
            this.ano = 1970;
        } else {
            this.ano = ano;
        }

        if (mes < 1) {
            this.mes = 1;
        } else if(mes > 12) {
            this.mes = 12;
        } else {
            this.mes = mes;
        }

        if (dia < 1) {
            this.dia = 1;
        } else {
            if (dia > maximoDias(mes,ano)) {
                this.dia = maximoDias(mes,ano);
            } else {
                this.dia = dia;
            }
        }
    }

    public int getAno() {
        return ano;
    }

    public int getMes() {
        return mes;
    }

    public int getDia() {
        return dia;
    }

    private boolean bissexto(int ano) {
        boolean bissexto;
        if ((ano%400 == 0) || (ano%4 == 0 && ano%100 != 0)) {
            bissexto = true;
        } else {
            bissexto = false;
        }
        return bissexto;
    }

    private int maximoDias(int mes, int ano) {
        switch (mes) {
            case 1: // janeiro
            case 3: // março
            case 5: // maio
            case 7: // julho
            case 8: // agosto
            case 10: // outubro
            case 12: // dezembro
                return 31;
            case 4: // abril
            case 6: // junho
            case 9: // setembro
            case 11: // novembro
                return 30;
        }
        // fevereiro
        if (bissexto(ano)) {
            return 29;
        }
        return 28;
    }

    public int timestamp() {
        int ano = getAno();
        int mes = getMes();
        int dia = getDia();
        int delta = 0;
        int ano_inicio = 1970;
        int mes_inicio = 1;

        while (ano_inicio <= ano-1) {
            if (bissexto(ano_inicio)) {
                delta += 366;
            } else {
                delta += 365;
            }
            ano_inicio ++;
        }

        while (mes_inicio <= mes-1) {
            delta+=maximoDias(mes_inicio, ano);
            mes_inicio ++;
        }

        delta += dia - 1;
        return delta;
    }
}
