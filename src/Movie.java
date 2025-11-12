public class Movie {
    String title;
    int rating;

    public Movie(String title, int rating){
        this.title = title;
        this.rating = rating;
    }

    public void displayRating(){
        if(rating>8){
            System.out.println("Title: "+title+ " -Rating: Excellent");
        } else if (rating>5 && rating<8) {
            System.out.println("Title: "+title+" -Rating: Good");
        }else {
            System.out.println("Title: "+title+" -Rating: Poor");
        }
    }
}
