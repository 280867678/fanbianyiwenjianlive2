package com.heytap.mcssdk.o;

import android.util.Log;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class e {
    public static final String TAG = "mcssdk---";

    /* renamed from: a  reason: collision with root package name */
    private static String f5365a = "MCS";

    /* renamed from: b  reason: collision with root package name */
    private static boolean f5366b = false;

    /* renamed from: c  reason: collision with root package name */
    private static boolean f5367c = false;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f5368d = true;

    /* renamed from: e  reason: collision with root package name */
    private static boolean f5369e = true;

    /* renamed from: f  reason: collision with root package name */
    private static boolean f5370f = true;

    /* renamed from: g  reason: collision with root package name */
    private static String f5371g = "-->";

    /* renamed from: h  reason: collision with root package name */
    private static boolean f5372h = true;

    public static String a() {
        return f5371g;
    }

    public static void a(Exception exc) {
        if (f5370f) {
            exc.printStackTrace();
        }
    }

    public static void a(String str) {
        if (f5368d && f5372h) {
            Log.d(m4399("죅Ẇ⁜ﾌ죌Ẏ\u2002ￒ종").intern(), f5365a + f5371g + str);
        }
    }

    public static void a(String str, String str2) {
        if (f5368d && f5372h) {
            Log.d(str, f5365a + f5371g + str2);
        }
    }

    public static void a(String str, Throwable th) {
        if (f5370f) {
            Log.e(str, th.toString());
        }
    }

    public static void a(boolean z) {
        f5368d = z;
    }

    public static String b() {
        return f5365a;
    }

    public static void b(String str) {
        if (f5370f && f5372h) {
            Log.e(m4399("죅Ẇ⁜ﾌ죌Ẏ\u2002ￒ종").intern(), f5365a + f5371g + str);
        }
    }

    public static void b(String str, String str2) {
        if (f5370f && f5372h) {
            Log.e(str, f5365a + f5371g + str2);
        }
    }

    public static void b(boolean z) {
        f5372h = z;
        boolean z2 = z;
        f5366b = z2;
        f5368d = z2;
        f5367c = z2;
        f5369e = z2;
        f5370f = z2;
    }

    public static void c(String str) {
        if (f5367c && f5372h) {
            Log.i(m4399("죅Ẇ⁜ﾌ죌Ẏ\u2002ￒ종").intern(), f5365a + f5371g + str);
        }
    }

    public static void c(String str, String str2) {
        if (f5367c && f5372h) {
            Log.i(str, f5365a + f5371g + str2);
        }
    }

    public static void c(boolean z) {
        f5370f = z;
    }

    public static boolean c() {
        return f5368d;
    }

    public static void d(String str) {
        f5371g = str;
    }

    public static void d(String str, String str2) {
        if (f5366b && f5372h) {
            Log.v(str, f5365a + f5371g + str2);
        }
    }

    public static void d(boolean z) {
        f5367c = z;
    }

    public static boolean d() {
        return f5372h;
    }

    public static void e(String str) {
        f5365a = str;
    }

    public static void e(String str, String str2) {
        if (f5369e && f5372h) {
            Log.w(str, f5365a + f5371g + str2);
        }
    }

    public static void e(boolean z) {
        f5366b = z;
    }

    public static boolean e() {
        return f5370f;
    }

    public static void f(String str) {
        if (f5366b && f5372h) {
            Log.v(m4399("죅Ẇ⁜ﾌ죌Ẏ\u2002ￒ종").intern(), f5365a + f5371g + str);
        }
    }

    public static void f(boolean z) {
        f5369e = z;
    }

    public static boolean f() {
        return f5367c;
    }

    public static void g(String str) {
        if (f5369e && f5372h) {
            Log.w(m4399("죅Ẇ⁜ﾌ죌Ẏ\u2002ￒ종").intern(), f5365a + f5371g + str);
        }
    }

    public static boolean g() {
        return f5366b;
    }

    public static boolean h() {
        return f5369e;
    }

    /* renamed from: ًًًٌٌٍٍَََُُِِّْْٟٟٜٖٛٓٞٙٛٝٗٗٙٛٛٔٛٛ٘ٝٛٞٞ  reason: not valid java name and contains not printable characters */
    private static String m4399(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 51368));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 7909));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 8239));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌََُُِّّّٕٕٟٖٝٗٗٙ٘ٝٙٙٚٓٝٛٞٗٙٞٝٚٞٔٝٝٛٛ  reason: not valid java name and contains not printable characters */
    private static int m4400(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1778018054;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
