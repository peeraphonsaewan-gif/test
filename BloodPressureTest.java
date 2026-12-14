public class BloodPressureTest {
    public static void main(String[] args) {
        try {
            BloodPressure.validate(65, 50);
            throw new AssertionError("Should throw");
        } catch (IllegalArgumentException ignored) {}

        assertEqualsDouble(83.3, BloodPressure.map(110, 70));
        assertEqualsStr("HIGH", BloodPressure.classify(145, 85));
        assertEqualsStr("LOW", BloodPressure.classify(85, 70));
        assertEqualsStr("AT_RISK", BloodPressure.classify(125, 75));
        assertEqualsStr("NORMAL", BloodPressure.classify(110, 70));
        assertEqualsStr("LOW", BloodPressure.classify(70, 40));
        assertEqualsStr("AT_RISK", BloodPressure.classify(120, 79));

        System.out.println("ALL TESTS PASSED");
    }

    static void assertEqualsStr(String exp, String act) {
        if (!exp.equals(act)) throw new AssertionError(exp + " != " + act);
    }

    static void assertEqualsDouble(double exp, double act) {
        if (Math.abs(exp - act) > 0.01) throw new AssertionError(exp + " != " + act);
    }
}
