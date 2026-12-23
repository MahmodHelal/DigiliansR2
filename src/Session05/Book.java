package Session05;

public class Book {
    private String title;
    private int price;
    private boolean available;

public Book(String title, int price) {
    setTitle(title);
    setPrice(price);
    available =true;
}

    public String getTitle() {
        return title;
    }

    public int getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    public  void setTitle(String title){
        if (title != null && title != ""){
            this.title = title;
        }else {
            System.out.println("متعملش كدا تاني");
        }
    }

    public void setPrice(int price){
        if (price >0 ){
            this.price = price;
        }else {
            System.out.println("متعملش كدا تاني");
        }
    }

    public void borrowBook(){

    if (available == true){
        available = false;
        System.out.println(title + " : Borrowed");
    }else {
        System.out.println(title + ": Already borrowed");
    }
    }

    public void returnBook(){
    if (available == false ){
        available = true;
        System.out.println(title + " : Returned");
    }else {
        System.out.println(title + " : Not borrowed");
        System.out.println(title + " : Already available");
    }
    }

    public void displayInfo(){
        System.out.println("Title: " + title);
        System.out.println("Price: " + price);
        System.out.println("Available: " + available);
    }

}
