public class App {
    public static void main(String[] args) throws Exception {

        double kb = 0;
        System.out.print("Por favor, introduzca el número de Kb: ");
        kb = Double.parseDouble(System.console().readLine());
        System.out.printf("%fkB son %.1fMb", kb, kb/1024);
    }
}
