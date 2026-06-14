import java.util.regex.Pattern;

public class Regex {
    public boolean nameRegex( String name){
        return ( Pattern.matches("[a-zA-Z ]+" , name));
    }
    public boolean valuRegex(String number){
        return( Pattern.matches("[0-9]+",number));
    }
    public boolean numberRegex(String number){
        return( Pattern.matches("[1]|[2]|[3]|[4]|[5]|[6]|[7]|[8]+",number));
    }
}
