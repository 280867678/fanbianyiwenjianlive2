package p063c.p258p.p259a;

import android.content.Context;

/* renamed from: c.p.a.b */
/* loaded from: classes.dex */
public class C3207b {

    /* renamed from: a */
    private static final C3207b f13264a = new C3207b();

    /* renamed from: b */
    private Context f13265b = null;

    /* renamed from: c */
    private long f13266c = 0;

    private C3207b() {
    }

    /* renamed from: b */
    public static C3207b m15875b() {
        return f13264a;
    }

    /* renamed from: a */
    public long m15876a() {
        return System.currentTimeMillis() + this.f13266c;
    }

    /* renamed from: c */
    public String m15874c() {
        return "" + m15876a();
    }

    /* renamed from: d */
    public void m15873d(long j) {
        this.f13266c = j - System.currentTimeMillis();
    }

    /* renamed from: e */
    public synchronized void m15872e(Context context) {
        if (this.f13265b == null) {
            if (context == null) {
                return;
            }
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            this.f13265b = context;
        }
    }

    /* renamed from: f */
    public Context m15871f() {
        return this.f13265b;
    }
}
