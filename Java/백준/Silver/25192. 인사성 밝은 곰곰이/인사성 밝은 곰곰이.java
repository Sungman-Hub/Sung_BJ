import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader((new InputStreamReader(System.in)));

        int N = Integer.parseInt(br.readLine());
        Set<String> nameSet = new HashSet<>();
        int result = 0;

        for (int i = 0; i < N; i++) {

            String nickname = br.readLine();
            if(nickname.equals("ENTER")) {
                nameSet.clear();
                continue;
            }
            if(nameSet.contains(nickname)) {
                continue;
            }

            result++;
            nameSet.add(nickname);
        }
        System.out.println(result);
    }
}
