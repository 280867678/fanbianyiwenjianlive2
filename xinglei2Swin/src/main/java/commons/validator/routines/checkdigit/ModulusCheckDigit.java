package commons.validator.routines.checkdigit;

import java.io.Serializable;

public abstract class ModulusCheckDigit implements CheckDigit, Serializable {
    private static final long serialVersionUID = 2948962251251528941L;
    private final int modulus;

    protected abstract int weightedValue(int i, int i2, int i3) throws CheckDigitException;

    public ModulusCheckDigit(int i) {
        this.modulus = i;
    }

    public int getModulus() {
        return this.modulus;
    }

    public boolean isValid(java.lang.String r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        r0 = 0;
        if (r3 == 0) goto L_0x0012;
    L_0x0003:
        r1 = r3.length();
        if (r1 != 0) goto L_0x000a;
    L_0x0009:
        goto L_0x0012;
    L_0x000a:
        r1 = 1;
        r3 = r2.calculateModulus(r3, r1);	 Catch:{ CheckDigitException -> 0x0012 }
        if (r3 != 0) goto L_0x0012;
    L_0x0011:
        r0 = 1;
    L_0x0012:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: commons.validator.routines.checkdigit.ModulusCheckDigit.isValid(java.lang.String):boolean");
    }

    public String calculate(String str) throws CheckDigitException {
        if (str == null || str.length() == 0) {
            throw new CheckDigitException("Code is missing");
        }
        str = calculateModulus(str, false);
        int i = this.modulus;
        return toCheckDigit((i - str) % i);
    }

    protected int calculateModulus(String str, boolean z) throws CheckDigitException {
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            int i3 = i + 1;
            int length = (str.length() + (z ^ 1)) - i;
            i2 += weightedValue(toInt(str.charAt(i), i3, length), i3, length);
            i = i3;
        }
        if (i2 != 0) {
            return i2 % this.modulus;
        }
        throw new CheckDigitException("Invalid code, sum is zero");
    }

    protected int toInt(char c, int i, int i2) throws CheckDigitException {
        if (Character.isDigit(c) != 0) {
            return Character.getNumericValue(c);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid Character[");
        stringBuilder.append(i);
        stringBuilder.append("] = '");
        stringBuilder.append(c);
        stringBuilder.append("'");
        throw new CheckDigitException(stringBuilder.toString());
    }

    protected String toCheckDigit(int i) throws CheckDigitException {
        if (i >= 0 && i <= 9) {
            return Integer.toString(i);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid Check Digit Value =");
        stringBuilder.append(i);
        throw new CheckDigitException(stringBuilder.toString());
    }

    public static int sumDigits(int i) {
        int i2 = 0;
        while (i > 0) {
            i2 += i % 10;
            i /= 10;
        }
        return i2;
    }
}
