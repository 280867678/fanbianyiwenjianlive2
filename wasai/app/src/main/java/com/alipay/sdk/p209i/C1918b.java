package com.alipay.sdk.p209i;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p208h.C1916b;
import com.alipay.sdk.p210j.C1920b;

/* renamed from: com.alipay.sdk.i.b */
/* loaded from: classes.dex */
public final class C1918b {

    /* renamed from: c */
    private static C1918b f8295c;

    /* renamed from: a */
    public String f8296a;

    /* renamed from: b */
    public String f8297b;

    private C1918b() {
    }

    /* renamed from: a */
    public static synchronized C1918b m16391a() {
        C1918b bVar;
        synchronized (C1918b.class) {
            if (f8295c == null) {
                f8295c = new C1918b();
                Context context = C1916b.m16403a().f8293a;
                C1917a aVar = new C1917a(context);
                String a = C1920b.m16387a(context).m16388a();
                String b = C1920b.m16387a(context).m16385b();
                f8295c.f8296a = aVar.m16395a(a, b);
                f8295c.f8297b = aVar.m16393b(a, b);
                if (TextUtils.isEmpty(f8295c.f8297b)) {
                    C1918b bVar2 = f8295c;
                    String hexString = Long.toHexString(System.currentTimeMillis());
                    if (hexString.length() > 10) {
                        hexString = hexString.substring(hexString.length() - 10);
                    }
                    bVar2.f8297b = hexString;
                }
                aVar.m16394a(a, b, f8295c.f8296a, f8295c.f8297b);
            }
            bVar = f8295c;
        }
        return bVar;
    }
}
