package com.p037io.liquidlink.p040c;

import android.content.Context;
import android.hardware.SensorManager;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.util.C1047i;
import com.eclipsesource.p029v8.Platform;
import com.p037io.liquidlink.p046i.C3088a;
import com.p054pm.liquidlink.p057c.C3579d;
import java.io.File;

/* renamed from: com.io.liquidlink.c.d */
/* loaded from: classes7.dex */
public class C3048d {

    /* renamed from: f */
    private static C3048d f1265f;

    /* renamed from: g */
    private static final Object f1266g = new Object();

    /* renamed from: a */
    private final int f1267a = 1;

    /* renamed from: b */
    private final int f1268b = 3;

    /* renamed from: c */
    private final int f1269c = 5;

    /* renamed from: d */
    private final int f1270d = 5;

    /* renamed from: e */
    private C3579d f1271e = C3579d.m1260a(C3048d.class);

    private C3048d() {
    }

    /* renamed from: a */
    private int m1451a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        return str.split("package:").length;
    }

    /* renamed from: a */
    public static C3048d m1453a() {
        synchronized (f1266g) {
            if (f1265f == null) {
                f1265f = new C3048d();
            }
        }
        return f1265f;
    }

    /* renamed from: b */
    private String m1450b(String str) {
        String a = C3045a.m1458a().m1456a(str);
        if (TextUtils.isEmpty(a)) {
            return null;
        }
        return a;
    }

    /* renamed from: a */
    public boolean m1452a(Context context) {
        String b = m1450b(C3088a.m1331a("Z3NtLnZlcnNpb24uYmFzZWJhbmQ="));
        int i = (b == null || b.contains("1.0.0.0")) ? 1 : 0;
        String b2 = m1450b(C3088a.m1331a("cm8uYnVpbGQuZmxhdm9y"));
        if (b2 == null || b2.contains("vbox") || b2.contains("sdk_gphone") || b2.contains("sdk_phone")) {
            i++;
        }
        String b3 = m1450b(C3088a.m1331a("cm8ucHJvZHVjdC5ib2FyZA=="));
        if (b3 == null || b3.contains(Platform.ANDROID) || b3.contains("goldfish")) {
            i++;
        }
        String b4 = m1450b(C3088a.m1331a("cm8uYm9hcmQucGxhdGZvcm0="));
        if (b4 == null || b4.contains(Platform.ANDROID)) {
            i++;
        }
        String b5 = m1450b(C3088a.m1331a("cm8uaGFyZHdhcmU="));
        if (b5 == null) {
            i++;
        } else if (b5.toLowerCase().contains("ttvm") || b5.toLowerCase().contains("nox")) {
            i += 5;
        }
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        for (String str : new String[]{"L3N5c3RlbS9iaW4vZHJvaWQ0eC1wcm9w", "L3N5c3RlbS9saWIvbGlibm94ZC5zbw==", "L3N5c3RlbS9iaW4vdHRWTS1wcm9w", "L3N5c3RlbS9iaW4vYnN0c2h1dGRvd24=", "L3N5c3RlbS9iaW4vbWljcm92aXJ0LXByb3A=", "L3N5c3RlbS9iaW4vbmVtdVZNLXByb3A=", "L3N5c3RlbS9iaW4vYW5kcm9WTS1wcm9w", "L3N5c3RlbS9iaW4vZ2VueW1vdGlvbi12Ym94LXNm"}) {
            String a = C3088a.m1331a(str);
            if (new File(a).exists()) {
                sb.append(a);
                sb.append(C1047i.f649b);
                z = true;
            }
        }
        if (z) {
            i += 5;
        }
        if (new File(C3088a.m1331a("L3N5c3RlbS9ldGMvZXhjbHVkZWQtaW5wdXQtZGV2aWNlcy54bWw=")).exists()) {
            i = Build.VERSION.SDK_INT < 26 ? i + 3 : i + 1;
        }
        if (!context.getPackageManager().hasSystemFeature(C3088a.m1331a("YW5kcm9pZC5oYXJkd2FyZS5ibHVldG9vdGg="))) {
            i += 3;
        }
        if (!context.getPackageManager().hasSystemFeature(C3088a.m1331a("YW5kcm9pZC5oYXJkd2FyZS5jYW1lcmEuZmxhc2g="))) {
            i += 3;
        }
        if (((SensorManager) context.getSystemService("sensor")).getSensorList(-1).size() < 9) {
            i++;
        }
        if (m1451a(C3045a.m1458a().m1455b(C3088a.m1331a("cG0gbGlzdCBwYWNrYWdlIC0z"))) < 5) {
            i++;
        }
        return i >= 5;
    }
}
