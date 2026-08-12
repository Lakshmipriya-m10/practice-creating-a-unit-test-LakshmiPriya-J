public class Student {
    String name;
    int score;

    public boolean studentTest()

    {
        if (score >= 60) {
            return true;
        } else {
            return false;
        }
    }
        public String studentScore(){
            if (score >= 90 ){
                return "A";
            }else if (score >= 80 ){
                return "B";
            }else{
                return "P";
            }
        }
    }
