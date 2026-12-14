public class BloodPressure {
    public static void validate(int sys, int dia) {
        if (sys < 70 || sys > 250 || dia < 40 || dia > 150 || sys <= dia) {
            throw new IllegalArgumentException();
        }
    }

    public static double map(int sys, int dia) {
        validate(sys, dia);
        return Math.round(((sys + 2.0 * dia) / 3.0) * 10.0) / 10.0;
    }

    public static String classify(int sys, int dia) {
        validate(sys, dia);
        if (sys >= 140 || dia >= 90) return "HIGH";
        if (sys < 90 || dia < 60) return "LOW";
        if (sys >= 120 || dia >= 80) return "AT_RISK";
        return "NORMAL";
    }
}