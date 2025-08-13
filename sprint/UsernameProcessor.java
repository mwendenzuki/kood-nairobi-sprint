package sprint;
import java.util.List;

public class UsernameProcessor {
    public String findFirstUsername(List <String> usernameList){
		return usernameList.stream()
		.findFirst()
		.orElse("Anonymous");
    }
}