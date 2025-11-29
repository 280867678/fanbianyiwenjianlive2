package com.bytedance.sdk.openadsdk.downloadnew;

import a.b.a.g0;
import android.content.Context;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.core.i.l;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.downloadnew.a.b;
import com.bytedance.sdk.openadsdk.downloadnew.a.c;
import com.bytedance.sdk.openadsdk.downloadnew.a.d;
import com.bytedance.sdk.openadsdk.downloadnew.core.ExitInstallListener;
import com.bytedance.sdk.openadsdk.utils.s;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.downloadlib.b$e.a;

/* compiled from: TTDownloadFactory.java */
/* loaded from: classes.dex */
public class a {
    public static com.bytedance.sdk.openadsdk.downloadnew.core.a a(Context context, k kVar, String str) {
        return new b(context, kVar, str);
    }

    public static com.bytedance.sdk.openadsdk.downloadnew.core.b b(Context context, k kVar, String str) {
        return new com.bytedance.sdk.openadsdk.downloadnew.a.a(context, kVar, str);
    }

    public static com.bytedance.sdk.openadsdk.downloadnew.core.a a(Context context, String str, String str2) {
        return new c(context, str, str2);
    }

    public static boolean a(Context context, final ExitInstallListener exitInstallListener) {
        l h2 = n.h();
        if (!(h2 != null ? h2.s() : true)) {
            return false;
        }
        return com.ss.android.downloadlib.b$e.a.a().a(context, false, new a.b() { // from class: com.bytedance.sdk.openadsdk.downloadnew.a.1
            /* renamed from: ٌٌٍََُُِِّّّْٜٜٟٖٜٕٜٖٚٓ٘ٞٛٙ٘٘ٔٔٓٗٞٗٞٗٔٗٞ  reason: not valid java name and contains not printable characters */
            private static int m1959(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1290223833);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًٌٌٌٌٍٍَََُِّّْْْٕٕٕٟٕٓٔٙٓٗٔٔٙٛٙٓٛٛٔ٘٘ٞ  reason: not valid java name and contains not printable characters */
            private static String m1960(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 2835));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 25858));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 21547));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // com.ss.android.downloadlib.b$e.a.b
            public void a() {
                ExitInstallListener exitInstallListener2 = ExitInstallListener.this;
                if (exitInstallListener2 != null) {
                    exitInstallListener2.onExitInstall();
                }
            }
        });
    }

    @g0
    public static String a() {
        try {
            return d.c().e();
        } catch (Exception e2) {
            s.a("TTDownloadFactory", "get download sdk version error", e2);
            return "0.0.0";
        }
    }
}
