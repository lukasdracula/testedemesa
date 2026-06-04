public class testedemesa {
    public static void main(String[] args) {
        int hora = 10; // Altere aqui para testar (ex: 9, 14, 21)
        boolean existeClienteNaFila = true; // true = sim, false = não

        // 1. Validação do Horário (Bom dia / Boa tarde / Boa noite)
        if (hora >= 8 && hora <= 12) {
            System.out.println("Bom dia!");
        } else if (hora > 12 && hora <= 18) {
            System.out.println("Boa tarde!");
        } else {
            System.out.println("Boa noite!");
        }

        // 2. Validação da Fila (Aberto / Aguardar pelo próximo)
        if (existeClienteNaFila) {
            System.out.println("Está aberto.");
        } else {
            System.out.println("Aguardar pelo próximo.");
        }
    }
}
