import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st;

        int a = Integer.parseInt(br.readLine());

        Map<String, String> firstToLast = new LinkedHashMap<>();
        Map<String, String> firstToAccount = new LinkedHashMap<>();

        for (int i = 0; i < a; i++) {
            st = new StringTokenizer(br.readLine(), " ");
            String key = st.nextToken();
            String last = st.nextToken();
            firstToLast.put(
                    key, last
            );

            st = new StringTokenizer(br.readLine(), " ");
            String account = st.nextToken();
            firstToAccount.put(
                    key, account
            );
        }

        for (Map.Entry<String, String> entry : firstToLast.entrySet()) {
            String first = entry.getKey();
            String last = entry.getValue();
            String account = firstToAccount.get(first);

            bw.write(last + " " + account);
            bw.write("\n");
        }

        bw.flush();
        bw.close();
        br.close();
    }
}