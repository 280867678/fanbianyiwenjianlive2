package com.ali.auth.third.core.exception;

import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class SecRuntimeException extends RuntimeException {
    private static final long serialVersionUID = -2429061914258524220L;
    private int secCode;

    public SecRuntimeException(int i2, Throwable th) {
        super(th);
        this.secCode = i2;
    }

    /* renamed from: ًًٌٌٍٍٍٍََََِِّّّْٖٖٜٕٖٟٕٞٛٝٞٚٝٛٔٓٞ٘ٓٞٚٗ  reason: not valid java name and contains not printable characters */
    private static String m56(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 54414));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 11618));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 11764));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍََُُُِِّْْٟٖٕٕٗ٘ٝٛٚٔٗٚٗٞٙٞٛٗٝٔٞٓٞٙٓ  reason: not valid java name and contains not printable characters */
    private static int m57(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2123214345);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public int getErrorCode() {
        return this.secCode;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return super.getMessage() + m56("풮ⴑⶑﾜ퓍ⴍⶐﾚ풮ⵟⷔ").intern() + this.secCode;
    }
}
