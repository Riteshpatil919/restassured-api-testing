package utils;

import org.json.JSONObject;

public class PayloadUtil {
    public static String createUserPayload(String username) {
        JSONObject user = new JSONObject();
        user.put("id", 101);
        user.put("username", username);
        user.put("firstName", "Ritesh");
        user.put("lastName", "Patil");
        user.put("email", "ritesh@example.com");
        user.put("password", "test123");
        user.put("phone", "1234567890");
        user.put("userStatus", 1);
        return user.toString();
    }
}
