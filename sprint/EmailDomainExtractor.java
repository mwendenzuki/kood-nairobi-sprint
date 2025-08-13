package sprint;

import java.util.Arrays;
import java.util.List;

public class EmailDomainExtractor {
    public List <String> extractDomains(List <String> emails){
		if (emails == null) {
			return Arrays.asList();
			
		}

		return emails.stream()
			.filter(email -> {
                    if (email == null) return false;
                    int atIndex = email.indexOf('@');
                    return atIndex > 0 && atIndex == email.lastIndexOf('@') && atIndex < email.length() - 1;
                })
			.map(email -> email.substring(email.indexOf("@") + 1).toLowerCase())
			.distinct()
			.toList();
	}
}
