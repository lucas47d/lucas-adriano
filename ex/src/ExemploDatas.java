import java.time.LocalDate;
import java.time.Period;

public class ExemploDatas {

    public static void main(String[] args) {

        LocalDate hoje = LocalDate.now();

        System.out.println(hoje);

        LocalDate dataNascimentoLucas = LocalDate.of(2010,2,11);

        LocalDate dataNascimentoCristina = LocalDate.of(2006,11,10);

        if (dataNascimentoCristina.isAfter(dataNascimentoLucas)) {
            System.out.println("Lucas é mais novo");
        } else {
            System.out.println("Cristina é mais nova");
        }

        int idadeLucas = Period.between(dataNascimentoLucas, hoje).getYears();

        int idadeCristina = Period.between(dataNascimentoCristina, hoje).getYears();

        System.out.println("O Lucas tem : " + idadeLucas + "Anos");

        System.out.println("A Cristina tem : " + idadeCristina + "Anos");
    }

}
