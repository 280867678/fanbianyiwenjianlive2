package com.bytedance.sdk.openadsdk.core;

import a.b.a.g0;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTSecAbs;
import com.bytedance.sdk.openadsdk.utils.e;
import com.bytedance.sdk.openadsdk.utils.j;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: SecSdkHelper.java */
/* loaded from: classes.dex */
public class r {

    /* renamed from: a  reason: collision with root package name */
    private static r f2402a;

    /* renamed from: b  reason: collision with root package name */
    private static s f2403b;

    /* renamed from: c  reason: collision with root package name */
    private volatile boolean f2404c = false;

    /* renamed from: d  reason: collision with root package name */
    private volatile boolean f2405d;

    /* renamed from: e  reason: collision with root package name */
    private String f2406e;

    private r(String str) {
        this.f2405d = false;
        this.f2406e = null;
        this.f2406e = str;
        if (b() == null) {
            f2403b = s.b(str);
        } else if (!TextUtils.isEmpty(this.f2406e)) {
            this.f2405d = true;
            b().NM_setParams(this.f2406e);
        }
    }

    public static r b(String str) {
        if (f2402a == null) {
            synchronized (r.class) {
                if (f2402a == null) {
                    f2402a = new r(str);
                }
            }
        }
        return f2402a;
    }

    private boolean e(String str) {
        String[] split;
        if (TextUtils.isEmpty(str) || (split = str.split(m1534("螃").intern())) == null || split.length < 20) {
            return false;
        }
        for (String str2 : split) {
            if (!m1534("螉\u0a31").intern().equals(str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ًًٌٍٍٍََُُِِّّّّْٜٖٖٕٖٖٝٛٚٚٞٗٗٚٙٙٓٗٗٛٙٝ٘  reason: not valid java name and contains not printable characters */
    private static int m1533(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-401469933);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٍٍَََُُِِِّّْٟٕٕٟٟٛٚٝٗٙٚٗ٘ٛٗٚٝٗٝٓٙ  reason: not valid java name and contains not printable characters */
    private static String m1534(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 34745));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 2561));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33148));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void a(String str) {
        s sVar = f2403b;
        if (sVar != null) {
            sVar.a(str);
        }
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(this.f2406e)) {
                this.f2406e = str;
            }
            if (!this.f2405d && b() != null) {
                this.f2405d = true;
                b().NM_setParams(str);
            }
        }
    }

    public void c(@g0 String str) {
        s sVar = f2403b;
        if (sVar != null) {
            sVar.c(str);
        }
        if (!this.f2404c && b() != null) {
            b().NM_reportNow(str);
            this.f2404c = true;
        }
    }

    public String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String a2 = j.a(str);
        if (TextUtils.isEmpty(a2)) {
            return "";
        }
        if (b() != null) {
            return b().NM_pullVer(a2);
        }
        s sVar = f2403b;
        return sVar != null ? sVar.d(str) : "";
    }

    private TTSecAbs b() {
        return h.b().m();
    }

    public String a() {
        String str = null;
        try {
            if (b() != null) {
                str = b().NM_pullSg();
            } else if (f2403b != null) {
                str = f2403b.a();
            }
            if (e(str)) {
                return str.toUpperCase();
            }
            String a2 = e.a(n.a());
            if (e(a2)) {
                return a2.toUpperCase();
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }
}
