package utils;

import java.util.Base64;

public class CredentialUtils {
	public static String decode(String encodedValue) {
        return new String(Base64.getDecoder().decode(encodedValue));
    }
}
