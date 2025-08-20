import javax.swing.JOptionPane;

class MyInterface {
	
    public static void main(String[] args) {
        
        String nome; //Declaração de variáveis.
        nome = JOptionPane.showInputDialog("Qual seu nome?"); //Entrada de dados
        JOptionPane.showMessageDialog(null, "Seu nome é: " + nome); //saída de dados
    }
}

// Em java, o método é uma açã. O método faz uma tarefa, uma ação, referente a uma classe.