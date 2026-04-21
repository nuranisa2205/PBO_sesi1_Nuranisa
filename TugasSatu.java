import javax.swing.JOptionPane;

public class TugasSatu {
    public static void main(String[] args) {
        // Kotak Input sesuai gambar
        String input = JOptionPane.showInputDialog(null, 
            "Anda sedang belajar apa?", 
            "Input", 
            JOptionPane.QUESTION_MESSAGE);

        // Kotak Message sesuai gambar
        if (input != null) {
            JOptionPane.showMessageDialog(null, 
                "Belajar " + input + " sangat mudah", 
                "Message", 
                JOptionPane.INFORMATION_MESSAGE);
        }
    }
}