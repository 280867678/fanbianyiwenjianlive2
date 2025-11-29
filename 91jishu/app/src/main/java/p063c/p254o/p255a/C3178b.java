package p063c.p254o.p255a;

import android.content.Context;

/* renamed from: c.o.a.b */
/* loaded from: classes.dex */
public class C3178b {

    /* renamed from: a */
    private static final C3178b f13209a = new C3178b();

    /* renamed from: b */
    private Context f13210b = null;

    /* renamed from: c */
    private long f13211c = 0;

    private C3178b() {
    }

    /* renamed from: b */
    public static C3178b m14888b() {
        return f13209a;
    }

    /* renamed from: a */
    public long m14889a() {
        return System.currentTimeMillis() + this.f13211c;
    }

    /* renamed from: c */
    public String m14887c() {
        return "" + m14889a();
    }

    /* renamed from: d */
    public void m14886d(long j) {
        this.f13211c = j - System.currentTimeMillis();
    }

    /* renamed from: e */
    public synchronized void m14885e(Context context) {
        if (this.f13210b == null) {
            if (context == null) {
                return;
            }
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            this.f13210b = context;
        }
    }

    /* renamed from: f */
    public Context m14884f() {
        return this.f13210b;
    }
}
