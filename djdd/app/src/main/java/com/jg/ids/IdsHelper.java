package com.jg.ids;

import android.content.Context;
import android.os.Build;
import com.jg.ids.e.d;
import com.jg.ids.h.a;
import com.jg.ids.meizu.c;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class IdsHelper {
    public static Context CONTEXT = null;
    private static final IdsHelper ourInstance = new IdsHelper();
    private k provider = null;

    /* renamed from: ًًًًٌٌٍَََُُِِِّّّْٕٟٜٕٖٕٖٝٛٝ٘ٓٚٔٙٝٗٓٝ٘ٝ  reason: not valid java name and contains not printable characters */
    private static int m4461(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-513199330);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٌٍَِِِِّّْْْْٖٟٖٖٖٟٟٚٙٞٚ٘ٙ٘ٞٞٝٚٛٗٚ٘٘ٞٓ  reason: not valid java name and contains not printable characters */
    private static String m4462(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 10323));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 1371));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 8805));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static IdsHelper getInstance() {
        return ourInstance;
    }

    private IdsHelper() {
    }

    public void init(Context context) {
        if (context != null) {
            l.a().a(context);
            CONTEXT = context;
            switch (i.f5472a[j.a(Build.MANUFACTURER).ordinal()]) {
                case 1:
                    this.provider = new a();
                    return;
                case 2:
                    this.provider = new com.jg.ids.g.a(context, m4462("⡢ի≕ￍ⡢ծ≕\uffc8⡪").intern());
                    return;
                case 3:
                    this.provider = new com.jg.ids.b.a(context);
                    return;
                case 4:
                    this.provider = new d(context);
                    return;
                case 5:
                case 6:
                    this.provider = new com.jg.ids.c.d(context);
                    return;
                case 7:
                    this.provider = new com.jg.ids.a.a(context);
                    return;
                case 8:
                    this.provider = new com.jg.ids.f.d(context);
                    return;
                case 9:
                case 10:
                    this.provider = new c(context);
                    return;
                case 11:
                    this.provider = new com.jg.ids.d.a(context);
                    return;
                default:
                    return;
            }
        }
    }

    public String getOAID() {
        return this.provider != null ? this.provider.b(CONTEXT) : "";
    }

    public String getVAID() {
        return this.provider != null ? this.provider.a(CONTEXT) : "";
    }

    public String getAAID() {
        return this.provider != null ? this.provider.c(CONTEXT) : "";
    }
}
