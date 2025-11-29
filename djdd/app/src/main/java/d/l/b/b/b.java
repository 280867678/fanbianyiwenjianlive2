package d.l.b.b;

import android.content.Context;
import d.l.b.a.a;
import d.l.b.a.c;
import d.l.b.a.d;
import d.l.c.a0;
import d.l.c.c0;
import d.l.c.d0;
import d.l.c.e0;
import d.l.c.g0;
import d.l.c.j;
import d.l.c.j0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public class b {

    /* renamed from: h  reason: collision with root package name */
    private static volatile b f10017h;

    /* renamed from: a  reason: collision with root package name */
    private ExecutorService f10018a = Executors.newSingleThreadExecutor();

    /* renamed from: b  reason: collision with root package name */
    private HashMap<String, HashMap<String, d>> f10019b = new HashMap<>();

    /* renamed from: c  reason: collision with root package name */
    private HashMap<String, ArrayList<d>> f10020c = new HashMap<>();

    /* renamed from: d  reason: collision with root package name */
    private Context f10021d;

    /* renamed from: e  reason: collision with root package name */
    private a f10022e;

    /* renamed from: f  reason: collision with root package name */
    private d.l.b.c.a f10023f;

    /* renamed from: g  reason: collision with root package name */
    private d.l.b.c.b f10024g;

    private b(Context context) {
        this.f10021d = context;
    }

    public static b a(Context context) {
        if (f10017h == null) {
            synchronized (b.class) {
                if (f10017h == null) {
                    f10017h = new b(context);
                }
            }
        }
        return f10017h;
    }

    private void a(Runnable runnable, int i2) {
        j.a(this.f10021d).a(runnable, i2);
    }

    private void d() {
        if (a(this.f10021d).a().e()) {
            c0 c0Var = new c0(this.f10021d);
            int a2 = (int) a(this.f10021d).a().a();
            int i2 = 1800;
            if (a2 >= 1800) {
                i2 = a2;
            }
            if (System.currentTimeMillis() - j0.a(this.f10021d).a("sp_client_report_status", "event_last_upload_time", 0L) > i2 * 1000) {
                j.a(this.f10021d).a(new e(this, c0Var), 10);
            }
            synchronized (b.class) {
                if (!j.a(this.f10021d).a((j.a) c0Var, i2)) {
                    j.a(this.f10021d).m5747a(100886);
                    j.a(this.f10021d).a((j.a) c0Var, i2);
                }
            }
        }
    }

    private void e() {
        if (a(this.f10021d).a().f()) {
            d0 d0Var = new d0(this.f10021d);
            int c2 = (int) a(this.f10021d).a().c();
            int i2 = 1800;
            if (c2 >= 1800) {
                i2 = c2;
            }
            if (System.currentTimeMillis() - j0.a(this.f10021d).a("sp_client_report_status", "perf_last_upload_time", 0L) > i2 * 1000) {
                j.a(this.f10021d).a(new f(this, d0Var), 15);
            }
            synchronized (b.class) {
                if (!j.a(this.f10021d).a((j.a) d0Var, i2)) {
                    j.a(this.f10021d).m5747a(100887);
                    j.a(this.f10021d).a((j.a) d0Var, i2);
                }
            }
        }
    }

    public synchronized a a() {
        if (this.f10022e == null) {
            this.f10022e = a.a(this.f10021d);
        }
        return this.f10022e;
    }

    /* renamed from: a  reason: collision with other method in class */
    public void m5605a() {
        a(this.f10021d).d();
        a(this.f10021d).e();
    }

    public void a(a aVar, d.l.b.c.a aVar2, d.l.b.c.b bVar) {
        this.f10022e = aVar;
        this.f10023f = aVar2;
        this.f10024g = bVar;
        this.f10023f.a(this.f10020c);
        this.f10024g.b(this.f10019b);
    }

    public void a(d.l.b.a.b bVar) {
        if (a().e()) {
            this.f10018a.execute(new a0(this.f10021d, bVar, this.f10023f));
            a(new c(this), 30);
        }
    }

    public void a(c cVar) {
        if (a().f()) {
            this.f10018a.execute(new a0(this.f10021d, cVar, this.f10024g));
            a(new d(this), 30);
        }
    }

    public void a(boolean z, boolean z2, long j2, long j3) {
        a aVar = this.f10022e;
        if (aVar == null) {
            return;
        }
        if (z != aVar.e() || z2 != this.f10022e.f() || j2 != this.f10022e.a() || j3 != this.f10022e.c()) {
            long a2 = this.f10022e.a();
            long c2 = this.f10022e.c();
            a a3 = a.g().a(g0.a(this.f10021d)).a(this.f10022e.d()).b(z).a(j2).c(z2).c(j3).a(this.f10021d);
            this.f10022e = a3;
            if (!this.f10022e.e()) {
                j.a(this.f10021d).m5747a(100886);
            } else if (a2 != a3.a()) {
                d.l.a.a.a.c.c(this.f10021d.getPackageName() + "reset event job " + a3.a());
                d();
            }
            if (!this.f10022e.f()) {
                j.a(this.f10021d).m5747a(100887);
            } else if (c2 != a3.c()) {
                d.l.a.a.a.c.c(this.f10021d.getPackageName() + "reset perf job " + a3.c());
                e();
            }
        }
    }

    public void b() {
        if (a().e()) {
            e0 e0Var = new e0();
            e0Var.a(this.f10021d);
            e0Var.a(this.f10023f);
            this.f10018a.execute(e0Var);
        }
    }

    public void c() {
        if (a().f()) {
            e0 e0Var = new e0();
            e0Var.a(this.f10024g);
            e0Var.a(this.f10021d);
            this.f10018a.execute(e0Var);
        }
    }
}
