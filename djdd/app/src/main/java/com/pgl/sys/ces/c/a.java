package com.pgl.sys.ces.c;

import android.content.Context;
import com.pgl.sys.ces.a.c;
import com.pgl.sys.ces.out.ISdkLite;
import d.i.a.a.b;

/* loaded from: classes.dex */
public class a extends b {
    private Context r;

    public a(Context context, String str) {
        super(context, str);
        this.r = null;
        this.r = context;
        this.f9536c = d.i.a.a.a.a() + m4610("ڢ湭㍦\uffd0ۿ").intern() + a();
    }

    /* renamed from: ًًٌٌٌٌٍٍٍٍََُِِّّّّٜٟٕٜٚٓٔ٘ٗٛٛٝٗٚ٘ٝٗٝٝ٘٘  reason: not valid java name and contains not printable characters */
    private static int m4609(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 967773966;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٍٍَََُُِِِِّْٖٟٟٞٓٙٝٝٔ٘ٓٗٔٗٛٙٛٛٗٞٚ  reason: not valid java name and contains not printable characters */
    private static String m4610(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 1677));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 28187));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 13140));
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
        return (((m4610("ڲ湴㌧ￂڽ渽㌢ﾚۿ渦㍤\uffd1ڻ渵㍤ￇڣ温㍣\uffd1ڽ渨㍹ﾯۊ湗㍹ﾻۂ渽㌹ￂڿ").intern() + m4610("ګ湺㌤ﾏے湭㌱ﾍڰ").intern() + str) + m4610("ګ湩㌱ﾘۤ湴㌺ￂ").intern() + c.c(this.r)) + m4610("ګ湺㌤ﾏۦ湾㌭ￂ").intern() + com.pgl.sys.ces.b.b()) + m4610("ګ湿㌽ﾛڰ").intern() + com.pgl.sys.ces.b.c();
    }

    @Override // d.i.a.a.b
    public boolean a(int i2, byte[] bArr) {
        if (i2 == 200 && bArr != null) {
            try {
                if (bArr.length > 0 && bArr != null && bArr.length > 0) {
                    if (bArr.length == 37) {
                        com.pgl.sys.ces.b.f5537g = true;
                    } else {
                        com.pgl.sys.ces.b.f5537g = false;
                    }
                }
            } catch (Throwable unused) {
                com.pgl.sys.ces.b.f5537g = false;
            }
        }
        return true;
    }
}
