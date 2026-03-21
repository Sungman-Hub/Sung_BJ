import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader((new InputStreamReader(System.in)));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int T = Integer.parseInt(st.nextToken());
        int[] nums = new int[6];
        double l, x, y;
        int z;

        for (int i = 0; i < T; i++) {
            st = new StringTokenizer(br.readLine());

            for(int j = 0; j < 6; j++) {
                nums[j] = Integer.parseInt(st.nextToken());
            }

            x = (double) nums[0] - nums[3];
            y = (double) nums[1] - nums[4];
            z = nums[2] + nums[5];
            l = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
            
            if (nums[0] == nums[3] && nums[1] == nums[4] && nums[2] == nums[5]) {
                System.out.println(-1);
                continue;
            }
            if (l < z) {
                int M = Math.max(nums[2], nums[5]);
                int m = Math.min(nums[2], nums[5]);

                if (m + l > M) {
                    System.out.println(2);
                } else if (m+l == M) {
                    System.out.println(1);
                } else {
                    System.out.println(0);
                }

            } else if (l == z) {
                System.out.println(1);
            } else {
                System.out.println(0);
            }
        }
    }
}
