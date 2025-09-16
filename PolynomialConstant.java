import java.io.*;
import java.math.BigInteger;
import java.nio.file.*;
import java.util.*;
import org.json.JSONObject;

public class PolynomialConstant {
    public static void main(String[] args) throws Exception {
        String inputFile = "input.json";
        if (args.length > 0) {
            inputFile = args[0];
        }

        // Read file content
        String content = new String(Files.readAllBytes(Paths.get(inputFile)));
        JSONObject json = new JSONObject(content);

        JSONObject keys = json.getJSONObject("keys");
        int n = keys.getInt("n");
        int k = keys.getInt("k");  // number of roots to use

        // Sort keys numerically
        List<String> rootKeys = new ArrayList<>();
        for (String key : json.keySet()) {
            if (!key.equals("keys")) rootKeys.add(key);
        }
        Collections.sort(rootKeys, (a, b) -> Integer.parseInt(a) - Integer.parseInt(b));

        BigInteger product = BigInteger.ONE;
        int count = 0;

        for (String key : rootKeys) {
            if (count >= k) break;  // use only first k roots
            JSONObject root = json.getJSONObject(key);

            int base = Integer.parseInt(root.getString("base"));
            String value = root.getString("value");
            BigInteger rootValue = new BigInteger(value, base);
            product = product.multiply(rootValue);
            count++;
        }

        // Apply sign
        if (n % 2 != 0) product = product.negate();

        // Print only constant
        System.out.println(product);
    }
}
