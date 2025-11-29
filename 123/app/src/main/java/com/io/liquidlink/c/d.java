package com.io.liquidlink.c;

import android.content.Context;
import android.hardware.SensorManager;
import android.os.Build;
import android.text.TextUtils;
import com.alipay.sdk.util.i;
import com.eclipsesource.v8.Platform;
import com.io.liquidlink.i.a;
import java.io.File;

/* loaded from: classes6.dex */
public class d {
    private static d f;
    private static final Object g = new Object();
    private final int a = 1;
    private final int b = 3;
    private final int c = 5;
    private final int d = 5;
    private com.pm.liquidlink.c.d e = com.pm.liquidlink.c.d.a(d.class);

    private d() {
    }

    private int a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        return str.split("package:").length;
    }

    public static d a() {
        synchronized (g) {
            if (f == null) {
                f = new d();
            }
        }
        return f;
    }

    private String b(String str) {
        String a = a.a().a(str);
        if (TextUtils.isEmpty(a)) {
            return null;
        }
        return a;
    }

    public boolean a(Context context) {
        String b = b(a.a("Z3NtLnZlcnNpb24uYmFzZWJhbmQ="));
        int i = (b == null || b.contains("1.0.0.0")) ? 1 : 0;
        String b2 = b(a.a("cm8uYnVpbGQuZmxhdm9y"));
        if (b2 == null || b2.contains("vbox") || b2.contains("sdk_gphone") || b2.contains("sdk_phone")) {
            i++;
        }
        String b3 = b(a.a("cm8ucHJvZHVjdC5ib2FyZA=="));
        if (b3 == null || b3.contains(Platform.ANDROID) || b3.contains("goldfish")) {
            i++;
        }
        String b4 = b(a.a("cm8uYm9hcmQucGxhdGZvcm0="));
        if (b4 == null || b4.contains(Platform.ANDROID)) {
            i++;
        }
        String b5 = b(a.a("cm8uaGFyZHdhcmU="));
        if (b5 == null) {
            i++;
        } else if (b5.toLowerCase().contains("ttvm") || b5.toLowerCase().contains("nox")) {
            i += 5;
        }
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        for (String str : new String[]{"L3N5c3RlbS9iaW4vZHJvaWQ0eC1wcm9w", "L3N5c3RlbS9saWIvbGlibm94ZC5zbw==", "L3N5c3RlbS9iaW4vdHRWTS1wcm9w", "L3N5c3RlbS9iaW4vYnN0c2h1dGRvd24=", "L3N5c3RlbS9iaW4vbWljcm92aXJ0LXByb3A=", "L3N5c3RlbS9iaW4vbmVtdVZNLXByb3A=", "L3N5c3RlbS9iaW4vYW5kcm9WTS1wcm9w", "L3N5c3RlbS9iaW4vZ2VueW1vdGlvbi12Ym94LXNm"}) {
            String a = a.a(str);
            if (new File(a).exists()) {
                sb.append(a);
                sb.append(i.b);
                z = true;
            }
        }
        if (z) {
            i += 5;
        }
        if (new File(a.a("L3N5c3RlbS9ldGMvZXhjbHVkZWQtaW5wdXQtZGV2aWNlcy54bWw=")).exists()) {
            i = Build.VERSION.SDK_INT < 26 ? i + 3 : i + 1;
        }
        if (!context.getPackageManager().hasSystemFeature(a.a("YW5kcm9pZC5oYXJkd2FyZS5ibHVldG9vdGg="))) {
            i += 3;
        }
        if (!context.getPackageManager().hasSystemFeature(a.a("YW5kcm9pZC5oYXJkd2FyZS5jYW1lcmEuZmxhc2g="))) {
            i += 3;
        }
        if (((SensorManager) context.getSystemService("sensor")).getSensorList(-1).size() < 9) {
            i++;
        }
        if (a(a.a().b(a.a("cG0gbGlzdCBwYWNrYWdlIC0z"))) < 5) {
            i++;
        }
        return i >= 5;
    }
}
