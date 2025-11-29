package com.jg.bh.d;

import android.content.Context;
import com.jg.bh.QVMProtect;
import com.jg.bh.e.c;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import org.json.JSONObject;

@QVMProtect
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static c f5411a = null;

    /* renamed from: b  reason: collision with root package name */
    private static boolean f5412b = false;

    private static native JSONObject a(String str);

    public static native void a(Context context);

    public static native void a(Context context, String str);

    public static native String b(Context context);

    public static native void b(Context context, String str);

    public static native String c(Context context, String str);

    public static native void c(Context context);

    public static native void d(Context context);

    public static native String e(Context context);

    private static native int f(Context context);

    /* renamed from: ٌٍٍَِّْٟٕٕٕٜٕٕٟٖٕٟٕٔٛٔٗٔٗٝ٘ٚٞٛٝٗ٘ٓٝٞٛٔٚٛ  reason: not valid java name and contains not printable characters */
    private static String m4441(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 4466));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 41251));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 47167));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍٍٍُّْْْٟٖٖٕٟٟٕٟٕٜٚ٘٘ٔٚ٘ٔٚٛ٘ٗٛٞٛ٘ٙٔ  reason: not valid java name and contains not printable characters */
    private static int m4442(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1933018002;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    static {
        StubApp.interface11(11131);
    }
}
