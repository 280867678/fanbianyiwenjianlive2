package com.duoduo.util.w0;

import com.pgl.sys.ces.out.ISdkLite;
import java.io.PrintWriter;
import java.io.StringWriter;

/* compiled from: NetworkError.java */
/* loaded from: classes.dex */
public class g {
    public static final int CANCEL = -5;
    public static final int CONNECT_ERROR = -10;
    public static final int CONNECT_TIMEOUT_FOR_CONN = -2;
    public static final int CONNECT_TIMEOUT_FOR_IO_ERROR = -4;
    public static Exception EXCEPTION = null;
    public static final int HOST_NAME_RESOLVE_ERROR = -7;
    public static final int NOT_FOUND_404 = -3;
    public static final int NO_AVALIABLE_NETWORK_BEFORE_CONN = -6;
    public static final int OPEN_CONN_ERROR = -9;
    public static final int SUCCESS = 0;
    public static final int UNCOMPRESS_ERROR = -8;
    public static final int UNKNOWN = -1;

    public static String a() {
        Exception exc = EXCEPTION;
        return exc == null ? "" : exc.toString();
    }

    public static String b() {
        if (EXCEPTION == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        EXCEPTION.printStackTrace(new PrintWriter(stringWriter));
        return m4169("ंμ\uf5b7ﾺगΰ\uf5bdﾰउϙ").intern() + stringWriter.toString();
    }

    /* renamed from: ٌٌٌٍُُِِِِٟٟٟٖٖٕٙٙٞٗٛٓٞٝٞٚٚ٘ٓٝٛ٘ٝٓٝٔٝٔٔٗ  reason: not valid java name and contains not printable characters */
    private static String m4169(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 2375));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 996));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 62964));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٌٍََُُّّّّْٜٖٖٕٕٟٖٛ٘ٗٔ٘ٙ٘ٝٝٙٔٚٞ٘ٚٚٔ  reason: not valid java name and contains not printable characters */
    private static int m4170(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 198832338;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
