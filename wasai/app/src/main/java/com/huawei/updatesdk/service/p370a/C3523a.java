package com.huawei.updatesdk.service.p370a;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.updatesdk.p353a.p363b.p364a.C3504a;

/* renamed from: com.huawei.updatesdk.service.a.a */
/* loaded from: classes.dex */
public final class C3523a {

    /* renamed from: a */
    private static final Object f16491a = new Object();

    /* renamed from: b */
    private static C3523a f16492b;

    /* renamed from: c */
    private C3524b f16493c;

    /* renamed from: d */
    private String f16494d;

    private C3523a(Context context) {
        this.f16493c = C3524b.m7591a("DeviceSessionUpdateSDK_V1", context);
    }

    /* renamed from: a */
    public static C3523a m7603a() {
        C3523a aVar;
        synchronized (f16491a) {
            if (f16492b == null) {
                f16492b = new C3523a(C3504a.m7692a().m7690b());
            }
            aVar = f16492b;
        }
        return aVar;
    }

    /* renamed from: a */
    public void m7602a(long j) {
        this.f16493c.m7592a("updatesdk.lastInitAccountTime", j);
    }

    /* renamed from: a */
    public void m7601a(String str) {
        this.f16494d = str;
    }

    /* renamed from: a */
    public void m7600a(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            this.f16493c.m7590a(str, str2);
        }
    }

    /* renamed from: b */
    public String m7599b() {
        return this.f16494d;
    }

    /* renamed from: b */
    public void m7598b(String str) {
        this.f16493c.m7590a("updatesdk.lastAccountZone", str);
    }

    /* renamed from: c */
    public long m7597c() {
        return this.f16493c.m7589b("updatesdk.lastInitAccountTime", 0L);
    }

    /* renamed from: c */
    public String m7596c(String str) {
        return TextUtils.isEmpty(str) ? "" : this.f16493c.m7588b(str, "");
    }

    /* renamed from: d */
    public String m7595d() {
        return this.f16493c.m7588b("updatesdk.lastAccountZone", "");
    }

    /* renamed from: d */
    public void m7594d(String str) {
        this.f16493c.m7593a(str);
    }
}
