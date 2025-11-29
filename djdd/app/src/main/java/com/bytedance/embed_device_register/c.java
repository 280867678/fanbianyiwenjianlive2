package com.bytedance.embed_device_register;

import com.bytedance.embed_device_register.DrLogWriter;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
final class c {

    /* renamed from: a  reason: collision with root package name */
    private static int f1230a;

    /* renamed from: b  reason: collision with root package name */
    private static DrLogWriter f1231b;

    static {
        a(2);
        a(new DrLogWriter.a());
    }

    public static void a(DrLogWriter drLogWriter) {
        f1231b = drLogWriter;
    }

    public static void b(String str, String str2, Throwable th) {
        DrLogWriter drLogWriter = f1231b;
        if (drLogWriter != null && f1230a <= 6) {
            drLogWriter.logE(str, str2, th);
        }
    }

    /* renamed from: ًًٌٌٍٍَُِّْٟٟٕٜٖٕٓٝٝٚٚٓٗ٘ٔ٘ٗٞٙٚٞٙٝٞٛ٘ٓ٘ٚ  reason: not valid java name and contains not printable characters */
    private static int m533(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1415251979);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٌٍََُِّْْٕٜٜٖٟٕٖٖٜٕٜٟٖٜٞٛٞٔٛٓٛٓٓٞٚ  reason: not valid java name and contains not printable characters */
    private static String m534(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 63928));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 58220));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 3286));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static void a(int i2) {
        f1230a = i2;
    }

    public static void a(String str, String str2) {
        a(str, str2, null);
    }

    public static void a(String str, String str2, Throwable th) {
        DrLogWriter drLogWriter = f1231b;
        if (drLogWriter != null && f1230a <= 3) {
            drLogWriter.logD(str, str2, th);
        }
    }
}
