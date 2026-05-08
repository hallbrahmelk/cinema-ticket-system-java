
import javax.swing.JLabel;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author halil
 */
abstract class ticketInfo {
    
    
    
    // SİSTEM BOYUNCA GİRİLEN BİLGİLER
    private static int moviePrice;
    private static String cinema;
    private static String seanceDay;
    private static String seanceHours;
    private static String movieName;
    public static String chairCode;
    private static int normalticketPiece;
    private static int normalticketPrice;
    private static int studentTicketPrice;
    private static int studentTicketPiece;
    
    
                    // DATABASE İ OLUŞTURURKEN OVERLOADİNG KULLANILDI. BİLGİ ALINAN İÇ EKRAN İÇİN FARKLI PARAMETRELER ALAN CONSTRUCTORLAR OLUŞUTURULDU 
    
    // BİRİNCİ ERKAN İÇİN
    public ticketInfo (String filmAdi, String salonAdi, String gün, String seans, int moviePrice){
        this.movieName = filmAdi;
        this.cinema = salonAdi;
        this.seanceDay = gün;
        this.seanceHours = seans;
        this.moviePrice = moviePrice;
    }
    
    // İKİMCİ EKRAN İÇİN
    public ticketInfo (String chairCode){
       this.chairCode = chairCode;
    }
    
    
    // ÜÇÜNCÜ EKRAN İÇİN
    public ticketInfo(int ticketPiece, int ticketPrice,int studentTicketPrice , int studentTicketPiece ){
        this.normalticketPiece = ticketPiece;
        this.normalticketPrice = ticketPrice;
        this.studentTicketPrice = studentTicketPrice;
        this.studentTicketPiece = studentTicketPiece;
        }

    
                                         // GÜVENLİK İÇİN DEĞİŞKENLERİN ERİŞİM BELİRLEYİCİSİ PRİVATE OLARAK AYARLANDI VE HER DEĞİŞKEN İÇİN GETTER METOTU YAZILDI
    
    
    public static int getMoviePrice() {
        
        int totalPrice = moviePrice + (normalticketPiece*normalticketPrice) + (studentTicketPrice*studentTicketPiece);
        return totalPrice;
    }

    public static String getCinema() {
        return cinema;
    }

    public static String getSeanceDay() {
        return seanceDay;
    }

    public static String getSeanceHours() {
        return seanceHours;
    }

    public static String getMovieName() {
        return movieName;
    }

    public static String getChairCode() {
        return chairCode;
    }
    public static int getTicketPiece(){
        int totalTicketPiece = normalticketPiece + studentTicketPiece;
        return totalTicketPiece;
    }
    
    
    // BELİRLİ BİR SALON NUMARASI OLMADIĞI İÇİN PROGRAM HER BAŞLATILDIĞINDA DEĞİŞEN BİR SALON NUMARASI VAR
    public static String salonName(){
        int salonNo = (int) Math.random()*9 + 1;
        String salonName= "Salon "+ salonNo;
        return salonName;
    }
  
}
