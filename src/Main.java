
class Player {
    private String playerName;
    private int playerScore;
    private int[] history;
    private int changeCount;

   public Player(String playerName, int playerScore) {
        if(playerName == null ||  playerName.isEmpty()){
           throw new IllegalArgumentException("Player name is invalid");
        }
        if(playerScore < 0) {
           throw new IllegalArgumentException("Score cannot be negative");
        }

        this.playerName = playerName;
        this.playerScore = playerScore;

        this.history = new int[100];
        this.changeCount = 0;
    }

    public String getPlayerName(){
        return playerName;
    }

    public int getPlayerScore(){
        return playerScore;
    }

    public void setPlayerName(String playerName){
        if(playerName != null && !playerName.isEmpty()){
            this.playerName = playerName;
        }
    }

    public void addPoints(int amount){
        if(amount > 0){
            playerScore += amount;

            history[changeCount] = amount;
            changeCount++;
        }
    }

    public void deductPoints(int amount){
        if(amount > 0){
            playerScore -= amount;

            history[changeCount] = - amount;
            changeCount++;
        }
    }

    public double averageGain(){
       int sum = 0;
       int positiveCount = 0;
       for(int i = 0; i < changeCount; i++){
           if(history[i] > 0){
               sum += history[i];
               positiveCount++;
           }
       }

       if(positiveCount != 0){
           return (double) sum / positiveCount;
       }
       else{
           return 0;
       }
    }

    public void printHistory(){
       for(int i = 0; i < changeCount; i++){
           System.out.println(history[i]);
       }
    }

    public boolean isStar(){
        return playerScore > 100;
    }

    public String status(){
        if(playerScore > 100){
            return "Star";
        }
        else if(playerScore < 20){
            return "Needs training!";
        }
        else{
            return "Normal";
        }
    }



}
public class Main {
    public static void main(String[] args) {

        Player player1 = new Player("Ali", 30);
        Player player2 = new Player("Mohsen", 110);

        player1.setPlayerName("Amir");
        player1.deductPoints(15);
        player1.addPoints(60);
        player1.addPoints(30);
        player1.printHistory();
        System.out.println(player1.averageGain());


        System.out.println("player1: " + player1.getPlayerName() + "\n" + "Score: " + player1.getPlayerScore());
        System.out.println(player1.status());

        player2.addPoints(10);
        System.out.println("player2: " + player2.getPlayerName() + "\n" + "Score: " + player2.getPlayerScore());
        System.out.println(player2.status());


        }
    }
