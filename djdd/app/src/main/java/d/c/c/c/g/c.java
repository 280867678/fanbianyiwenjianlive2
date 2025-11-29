package d.c.c.c.g;

import android.content.Context;
import d.c.c.c.e.a;
import d.c.c.c.f;
import d.c.c.c.i.a.e;
import d.c.c.c.m.d;

/* compiled from: JavaCrash.java */
/* loaded from: classes.dex */
public class c implements b {

    /* renamed from: a  reason: collision with root package name */
    private Context f7567a;

    public c(Context context) {
        this.f7567a = context;
    }

    @Override // d.c.c.c.g.b
    public void a(long j2, Thread thread, Throwable th) {
        a a2 = a.a(j2, this.f7567a, thread, th);
        d.a(this.f7567a, f.JAVA.a(), Thread.currentThread().getName());
        com.bytedance.tea.crash.upload.a.a().a(e.a().a(f.JAVA, a2).a());
    }

    @Override // d.c.c.c.g.b
    public boolean a(Throwable th) {
        return true;
    }
}
