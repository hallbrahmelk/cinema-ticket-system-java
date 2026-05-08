/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author halil
 */
public class main {
    
    // PROGRAMI EXE DOSYASINDA ÇALIŞTIRABİLMEK İÇİN BİR MAİN METODUNA İHTİYAÇ VAR
    
    public static void main(String args[]) {
        // Swing arayüzünü güvenli bir şekilde başlatmak için gereken standart kod
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                // Sınıfından bir nesne oluşturup görünürlüğünü açıyoruz
                new screen1().setVisible(true); 
            }
        });
    }
}
