package com.bytedance.sdk.openadsdk.downloadnew.a.a;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.n;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.b.a.b.i;
import d.c.b.a.b.j;
import d.c.b.a.e.p;
import d.c.b.a.f.b;
import d.k.a.a.a.a.e;
import d.k.a.a.a.a.k;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* compiled from: LibNetwork.java */
/* loaded from: classes.dex */
public class c implements e {

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<Context> f2953a;

    public c(Context context) {
        this.f2953a = new WeakReference<>(context);
    }

    /* renamed from: ًًٌٌٌٍَََُُُِْْٜٖٕٜٜٕٕ٘ٞٞٛ٘ٙٛٚٗٔ٘ٞٓٙ٘ٔٙ٘  reason: not valid java name and contains not printable characters */
    private static String m1967(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 51939));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 22402));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 9763));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍََُُُّّْْْٜٕٜٟٖٜٟٖٗٞٗٗٚٚٝٚ٘ٔ٘٘٘ٝٛٗٚ  reason: not valid java name and contains not printable characters */
    private static int m1968(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2005383618;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // d.k.a.a.a.a.e
    public void a(String str, String str2, final Map<String, Object> map, k kVar) {
        char c2;
        p pVar;
        String str3;
        int hashCode = str.hashCode();
        boolean z = false;
        if (hashCode != 70454) {
            if (hashCode == 2461856 && str.equals(m1967("쪳埍♰ﾫ").intern())) {
                c2 = 1;
            }
            c2 = 65535;
        } else {
            if (str.equals(m1967("쪤埇♷").intern())) {
                c2 = 0;
            }
            c2 = 65535;
        }
        int i2 = (c2 == 0 || c2 != 1) ? 0 : 1;
        i a2 = i.a();
        new j(i2, str2, a2) { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.a.c.1
            /* renamed from: ًًًٌٌٍٍُُِِِّْْْْٖٖٜٕٕٕٖٕٖٕٕٟٜٓٗٓٗٛٞٗٝٔٞ  reason: not valid java name and contains not printable characters */
            private static int m1969(int i3) {
                int[] iArr = new int[4];
                iArr[3] = (i3 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i3 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i3 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i3 & ISdkLite.REGION_UNSET;
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    iArr[i4] = iArr[i4] ^ 1394372329;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٍَََُِّْٖٜٟٖٕٟٖٕٓٝ٘ٚٞٓٔٓٓ٘ٙٔٔٚٝٝٞٞٚٛٔٔٛ  reason: not valid java name and contains not printable characters */
            private static String m1970(String str4) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str4.toCharArray();
                for (int i3 = 0; i3 < charArray.length; i3++) {
                    switch (i3 % 4) {
                        case 0:
                            sb.append((char) (charArray[i3] ^ 14405));
                            break;
                        case 1:
                            sb.append((char) (charArray[i3] ^ 46409));
                            break;
                        case 2:
                            sb.append((char) (charArray[i3] ^ 5304));
                            break;
                        default:
                            sb.append((char) (charArray[i3] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // d.c.b.a.e.c
            protected Map<String, String> c() throws b {
                HashMap hashMap = new HashMap();
                for (Map.Entry entry : map.entrySet()) {
                    hashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
                }
                return hashMap;
            }
        }.build(com.bytedance.sdk.openadsdk.g.e.a(n.a()).d());
        String str4 = null;
        try {
            pVar = a2.get();
        } catch (Throwable unused) {
            pVar = null;
        }
        if (pVar == null || !pVar.a()) {
            if (!(pVar == null || pVar.f7464c == null)) {
                z = true;
            }
            if (z) {
                str4 = pVar.f7464c.getMessage();
            }
            boolean z2 = !TextUtils.isEmpty(str4);
            if (kVar != null) {
                if (z2) {
                    str3 = pVar.f7464c.getMessage();
                } else {
                    str3 = pVar != null ? String.valueOf(pVar.f7468g) : "";
                }
                kVar.a(new Exception(str3));
            }
        } else if (kVar != null) {
            kVar.a((String) pVar.f7462a);
        }
    }
}
