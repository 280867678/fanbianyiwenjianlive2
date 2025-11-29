package p063c.p254o.p255a;

import android.content.Context;

/* renamed from: c.o.a.b */
/* loaded from: classes.dex */
public class C3160b {

    /* renamed from: a */
    private static final C3160b f13203a = new C3160b();

    /* renamed from: b */
    private Context f13204b = null;

    /* renamed from: c */
    private long f13205c = 0;

    private C3160b() {
    }

    /* renamed from: b */
    public static C3160b m14889b() {
        return f13203a;
    }

    /* renamed from: a */
    public long mo10640a() {
        return System.currentTimeMillis() + this.f13205c;
    }

    /* renamed from: c */
    public String mo10641c() {
        return "" + mo10640a();
    }

    /* renamed from: d */
    public void mo10642d(long j) {
        this.f13205c = j - System.currentTimeMillis();
    }

    /* renamed from: e */
    public synchronized void mo10643e(Context context) {
        if (this.f13204b == null) {
            if (context == null) {
                return;
            }
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            this.f13204b = context;
        }
    }

    /* renamed from: f */
    public Context mo10644f() {
        return this.f13204b;
    }
}
