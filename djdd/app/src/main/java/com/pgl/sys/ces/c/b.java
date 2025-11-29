package com.pgl.sys.ces.c;

import android.content.Context;
import com.pgl.sys.ces.a.c;
import com.pgl.sys.ces.out.ISdkLite;
import d.i.a.a.a;

/* loaded from: classes.dex */
public class b extends d.i.a.a.b {
    private Context r;

    public b(Context context, String str) {
        super(context, str);
        this.r = null;
        this.r = context;
        this.f9536c = a.a() + m4612("强䶋\u1cb5\uffd0彦").intern() + a();
    }

    /* renamed from: ًًًٌٍٍٍََُُُِِّّّْْٖٜٕٟٖٖ٘ٛٛٙٙٗٚٗٚٚٙٝٗٞٙ  reason: not valid java name and contains not printable characters */
    private static int m4611(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1801498746);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍَُُُّٜٖٖٖٖٖٜٕٟٜٖٝٙٙٝٔٞٛٛٙٗٞٗٙٗٓٞٞٓٓٓ  reason: not valid java name and contains not printable characters */
    private static String m4612(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24341));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 19965));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 7303));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public String a() {
        String str;
        try {
            str = this.r.getPackageManager().getPackageInfo(this.r.getPackageName(), 0).versionName;
        } catch (Exception e2) {
            e2.printStackTrace();
            str = "";
        }
        return (((m4612("弪䶒᳴ￂ弥䷛ᳱﾚ彧䷀\u1cb7\uffd1弣䷓\u1cb7ￇ弻䷏\u1cb0\uffd1弥䷎\u1caaﾯ归䶱\u1caaﾻ彚䷛ᳪￂ弧").intern() + m4612("弳䶜\u1cf7ﾏ彊䶋᳢ﾍ弨").intern() + str) + m4612("弳䶏᳢ﾘ彼䶒ᳩￂ").intern() + c.c(this.r)) + m4612("弳䶜\u1cf7ﾏ彾䶘\u1cfeￂ").intern() + com.pgl.sys.ces.b.b()) + m4612("弳䶙ᳮﾛ弨").intern() + com.pgl.sys.ces.b.c();
    }

    @Override // d.i.a.a.b
    public boolean a(int i2, byte[] bArr) {
        String str;
        boolean z = false;
        if (i2 == 200 && bArr != null) {
            try {
                if (bArr.length > 0 && (str = (String) com.pgl.sys.ces.a.meta(200, this.r, bArr)) != null && str.length() > 0) {
                    if (str.equalsIgnoreCase(m4612("彔䶤᳂").intern())) {
                        com.pgl.sys.ces.b.f5538h = true;
                        z = true;
                    } else {
                        com.pgl.sys.ces.b.f5538h = false;
                    }
                }
            } catch (Throwable unused) {
                com.pgl.sys.ces.b.f5538h = z;
            }
        }
        return z;
    }
}
