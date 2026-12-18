import java.security.SecureRandom;

/** Prints the default SecureRandom algorithm and the first value after seeding a fresh instance. */
public class SeedCheck {
    public static void main(String[] a) {
        SecureRandom r = new SecureRandom();
        r.setSeed(Long.parseLong(a[0]));
        System.out.println(System.getProperty("os.name") + " | java " + System.getProperty("java.version") + " " + System.getProperty("java.vendor")
                + " | default algorithm: " + r.getAlgorithm() + " | provider: " + r.getProvider().getName() + " | seed " + a[0] + " -> " + r.nextLong());
    }
}
