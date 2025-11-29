package com.io.liquidlink.p068c;

import android.content.Context;
import android.hardware.SensorManager;
import android.os.Build;
import android.text.TextUtils;
import com.eclipsesource.p057v8.Platform;
import com.io.liquidlink.p074i.C2106a;
import com.pm.liquidlink.p089c.C2719d;
import java.io.File;

/* renamed from: com.io.liquidlink.c.d */
public class C2066d {

    /* renamed from: f */
    private static C2066d f1441f;

    /* renamed from: g */
    private static final Object f1442g = new Object();

    private C2066d() {
        C2719d.m2095a(C2066d.class);
    }

    /* renamed from: a */
    private int m1786a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        return str.split("package:").length;
    }

    /* renamed from: a */
    public static C2066d m1787a() {
        synchronized (f1442g) {
            if (f1441f == null) {
                f1441f = new C2066d();
            }
        }
        return f1441f;
    }

    /* renamed from: b */
    private String m1788b(String str) {
        String a = C2063a.m1781a().mo33399a(str);
        if (TextUtils.isEmpty(a)) {
            return null;
        }
        return a;
    }

    /* renamed from: a */
    public boolean mo33401a(Context context) {
        String b = m1788b(C2106a.m1921a("Z3NtLnZlcnNpb24uYmFzZWJhbmQ="));
        int i = (b == null || b.contains("1.0.0.0")) ? 1 : 0;
        String b2 = m1788b(C2106a.m1921a("cm8uYnVpbGQuZmxhdm9y"));
        if (b2 == null || b2.contains("vbox") || b2.contains("sdk_gphone") || b2.contains("sdk_phone")) {
            i++;
        }
        String b3 = m1788b(C2106a.m1921a("cm8ucHJvZHVjdC5ib2FyZA=="));
        if (b3 == null || b3.contains(Platform.ANDROID) || b3.contains("goldfish")) {
            i++;
        }
        String b4 = m1788b(C2106a.m1921a("cm8uYm9hcmQucGxhdGZvcm0="));
        if (b4 == null || b4.contains(Platform.ANDROID)) {
            i++;
        }
        String b5 = m1788b(C2106a.m1921a("cm8uaGFyZHdhcmU="));
        if (b5 == null) {
            i++;
        } else if (b5.toLowerCase().contains("ttvm") || b5.toLowerCase().contains("nox")) {
            i += 5;
        }
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        for (String str : new String[]{"L3N5c3RlbS9iaW4vZHJvaWQ0eC1wcm9w", "L3N5c3RlbS9saWIvbGlibm94ZC5zbw==", "L3N5c3RlbS9iaW4vdHRWTS1wcm9w", "L3N5c3RlbS9iaW4vYnN0c2h1dGRvd24=", "L3N5c3RlbS9iaW4vbWljcm92aXJ0LXByb3A=", "L3N5c3RlbS9iaW4vbmVtdVZNLXByb3A=", "L3N5c3RlbS9iaW4vYW5kcm9WTS1wcm9w", "L3N5c3RlbS9iaW4vZ2VueW1vdGlvbi12Ym94LXNm"}) {
            String a = C2106a.m1921a(str);
            if (new File(a).exists()) {
                sb.append(a);
                sb.append(";");
                z = true;
            }
        }
        if (z) {
            i += 5;
        }
        if (new File(C2106a.m1921a("L3N5c3RlbS9ldGMvZXhjbHVkZWQtaW5wdXQtZGV2aWNlcy54bWw=")).exists()) {
            i = Build.VERSION.SDK_INT < 26 ? i + 3 : i + 1;
        }
        if (!context.getPackageManager().hasSystemFeature(C2106a.m1921a("YW5kcm9pZC5oYXJkd2FyZS5ibHVldG9vdGg="))) {
            i += 3;
        }
        if (!context.getPackageManager().hasSystemFeature(C2106a.m1921a("YW5kcm9pZC5oYXJkd2FyZS5jYW1lcmEuZmxhc2g="))) {
            i += 3;
        }
        if (((SensorManager) context.getSystemService("sensor")).getSensorList(-1).size() < 9) {
            i++;
        }
        if (m1786a(C2063a.m1781a().mo33400b(C2106a.m1921a("cG0gbGlzdCBwYWNrYWdlIC0z"))) < 5) {
            i++;
        }
        return i >= 5;
    }
}
