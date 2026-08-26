import java.io.*;
import java.util.*;

public class Main {

    static long calcPrice(long c) {
        long ans = 0;

        if (c <= 100) {
            ans += c * 2;
            c = 0;
        } else {
            ans += 100 * 2;
            c -= 100;
        }

        if (c <= 9900) { // 10000 - 100
            ans += c * 3;
            c = 0;
        } else {
            ans += 9900 * 3;
            c -= 9900;
        }

        if (c <= 990000) { // 1000000 - 10000
            ans += c * 5;
            c = 0;
        } else {
            ans += 990000 * 5;
            c -= 990000;
        }

        ans += c * 7;

        return ans;
    }

    static long calcConsumption(long price) {
        // Inverso de calcPrice usando busca binária
        // para encontrar os kWh a partir do preço
        long low = 0;
        long high = 1_000_000_000L;

        while (low <= high) {
            long mid = (low + high) / 2;
            long p = calcPrice(mid);

            if (p == price) {
                return mid;
            } else if (p < price) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return low;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );

        while (true) {
            StringTokenizer st = new StringTokenizer(br.readLine());

            long a = Long.parseLong(st.nextToken());
            long b = Long.parseLong(st.nextToken());

            if (a == 0 && b == 0) {
                break;
            }

            long totalKwh = calcConsumption(a);

            // Busca binária para encontrar o consumo y
            long low = 0;
            long high = totalKwh;
            long ansY = 0;

            while (low <= high) {
                long mid = (low + high) / 2;

                // consumo de x = totalKwh - mid
                // diferença = preço(mid) - preço(totalKwh - mid)
                long diff = calcPrice(mid)
                        - calcPrice(totalKwh - mid);

                if (diff == b) {
                    ansY = mid;
                    break;
                } else if (diff < b) {
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }

            System.out.println(calcPrice(totalKwh - ansY));
        }
    }
}