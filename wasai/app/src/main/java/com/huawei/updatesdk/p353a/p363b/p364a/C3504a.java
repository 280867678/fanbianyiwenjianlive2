package com.huawei.updatesdk.p353a.p363b.p364a;

import android.content.Context;
import android.net.ConnectivityManager;

/* renamed from: com.huawei.updatesdk.a.b.a.a */
/* loaded from: classes.dex */
public class C3504a {

    /* renamed from: a */
    private static final Object f16446a = new Object();

    /* renamed from: b */
    private static C3504a f16447b = null;

    /* renamed from: c */
    private Context f16448c;

    /* renamed from: d */
    private ConnectivityManager f16449d = null;

    public C3504a(Context context) {
        this.f16448c = context.getApplicationContext();
    }

    /* renamed from: a */
    public static C3504a m7692a() {
        C3504a aVar;
        synchronized (f16446a) {
            aVar = f16447b;
        }
        return aVar;
    }

    /* renamed from: a */
    public static void m7691a(Context context) {
        synchronized (f16446a) {
            if (f16447b == null) {
                f16447b = new C3504a(context);
            }
        }
    }

    /* renamed from: b */
    public Context m7690b() {
        return this.f16448c;
    }

    /* renamed from: c */
    public String m7689c() {
        Context context = this.f16448c;
        return (context == null || context.getFilesDir() == null) ? "" : this.f16448c.getFilesDir().getAbsolutePath();
    }
}
