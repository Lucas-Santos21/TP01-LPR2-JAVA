public class TestApp {
    public static void main(String[] args) {
        // Testando Student
        Student s1 = new Student("Lucas", "Rua A, 123", "ADS", 2025, 1500.0);
        System.out.println();
        System.out.println("Dados do estudando padrao: ");
        System.out.println(s1);

        s1.setAddress("Rua Nova, 456");
        s1.setProgram("Engenharia");
        s1.setYear(2026);
        s1.setFee(2000.0);
        System.out.println();
        System.out.println("Modificando dados do estudante:");
        System.out.println();
        System.out.println("Nome: " + s1.getName());
        System.out.println("Endereco: " + s1.getAddress());
        System.out.println("Programa: " + s1.getProgram());
        System.out.println("Ano: " + s1.getYear());
        System.out.println("Mensalidade: " + s1.getFee());
        System.out.println();
        System.out.println("Novos dados:");
        System.out.println();
        System.out.println(s1);
        System.out.println();

        System.out.println();

        // Testando Staff
        System.out.println("Dados do funcionario:");
        
        Staff st1 = new Staff("Maria", "Rua B, 789", "Escola Técnica", 3000.0);
        System.out.println(st1);
        System.out.println();

        System.out.println("Modificando dados do funcionario:");
        System.out.println();

        st1.setAddress("Av. Central, 100");
        st1.setSchool("Universidade Federal");
        st1.setPay(4500.0);
        System.out.println("Nome: " + st1.getName());
        System.out.println("Endereco: " + st1.getAddress());
        System.out.println("Escola: " + st1.getSchool());
        System.out.println("Salário: " + st1.getPay());
        System.out.println();
        System.out.println("Novos dados:");
        System.out.println();
        System.out.println(st1);
    }
}