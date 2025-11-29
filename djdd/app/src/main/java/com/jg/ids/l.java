package com.jg.ids;

import android.content.Context;
import android.content.SharedPreferences;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a  reason: collision with root package name */
    private static final l f5484a = new l();

    /* renamed from: b  reason: collision with root package name */
    private SharedPreferences f5485b = null;

    /* renamed from: ًٌََُُِّّّْْٜٕٕٕٜٜٜٔٔٚٞٝٙٞٗٝٚ٘ٛٙٓٛٚٓ٘ٙٔٛ  reason: not valid java name and contains not printable characters */
    private static int m4521(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1741865343;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٌٌٍََُِّّْْْٕٟٖٖٕٖٜٛٗٙ٘ٝٛٞٙٗٔٚ٘ٚٔٙٝ٘ٗٔ  reason: not valid java name and contains not printable characters */
    private static String m4522(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 48774));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 62298));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 59771));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    private l() {
    }

    public final void a(Context context) {
        if (this.f5485b == null) {
            this.f5485b = context.getSharedPreferences(m4522("뻬\uf33d\ue924ﾖ뻢\uf329").intern(), 0);
        }
    }

    public static l a() {
        return f5484a;
    }

    public final String b() {
        return this.f5485b.getString(m4522("뻬\uf33d\ue924ﾞ뻧\uf333\ue91f").intern(), "");
    }

    public final void a(String str) {
        SharedPreferences.Editor edit = this.f5485b.edit();
        edit.putString(m4522("뻬\uf33d\ue924ﾞ뻧\uf333\ue91f").intern(), str);
        edit.commit();
    }

    public final String c() {
        return this.f5485b.getString(m4522("뻬\uf33d\ue924ﾉ뻧\uf333\ue91f").intern(), "");
    }

    public final void b(String str) {
        SharedPreferences.Editor edit = this.f5485b.edit();
        edit.putString(m4522("뻬\uf33d\ue924ﾉ뻧\uf333\ue91f").intern(), str);
        edit.commit();
    }

    public final String d() {
        return this.f5485b.getString(m4522("뻬\uf33d\ue924ﾐ뻧\uf333\ue91f").intern(), "");
    }

    public final void c(String str) {
        SharedPreferences.Editor edit = this.f5485b.edit();
        edit.putString(m4522("뻬\uf33d\ue924ﾐ뻧\uf333\ue91f").intern(), str);
        edit.commit();
    }
}
