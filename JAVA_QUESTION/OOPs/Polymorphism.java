package JAVA_QUESTION.OOPs;

public class Polymorphism {
    public static void main(String[] args) {
        
        Player myPlayer = new MusicPlayer();
        myPlayer.play();//music player


        myPlayer = new VideoPlayer();

        myPlayer.play();// video player 


    }
}


class Player{
    void play(){
        System.out.println(" Something Play... ");
    }
}



class MusicPlayer extends  Player{
    
    @Override
    void play() {
        System.out.println("music play...");
    }
}



class VideoPlayer extends  Player{
    
    @Override
    void play() {
        System.out.println("Video player");
    }
}