package d.b.a.u;

import a.b.a.h0;
import a.b.a.w0;

/* compiled from: ThumbnailRequestCoordinator.java */
/* loaded from: classes.dex */
public class j implements d, c {
    @h0

    /* renamed from: a  reason: collision with root package name */
    private final d f7181a;

    /* renamed from: b  reason: collision with root package name */
    private c f7182b;

    /* renamed from: c  reason: collision with root package name */
    private c f7183c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f7184d;

    @w0
    j() {
        this(null);
    }

    private boolean i() {
        d dVar = this.f7181a;
        return dVar == null || dVar.c(this);
    }

    private boolean j() {
        d dVar = this.f7181a;
        return dVar == null || dVar.d(this);
    }

    private boolean k() {
        d dVar = this.f7181a;
        return dVar != null && dVar.b();
    }

    public void a(c cVar, c cVar2) {
        this.f7182b = cVar;
        this.f7183c = cVar2;
    }

    @Override // d.b.a.u.d
    public boolean b() {
        return k() || e();
    }

    @Override // d.b.a.u.d
    public boolean c(c cVar) {
        return i() && cVar.equals(this.f7182b) && !b();
    }

    @Override // d.b.a.u.c
    public void clear() {
        this.f7184d = false;
        this.f7183c.clear();
        this.f7182b.clear();
    }

    @Override // d.b.a.u.d
    public boolean d(c cVar) {
        return j() && (cVar.equals(this.f7182b) || !this.f7182b.e());
    }

    @Override // d.b.a.u.d
    public void e(c cVar) {
        if (!cVar.equals(this.f7183c)) {
            d dVar = this.f7181a;
            if (dVar != null) {
                dVar.e(this);
            }
            if (!this.f7183c.h()) {
                this.f7183c.clear();
            }
        }
    }

    @Override // d.b.a.u.d
    public boolean f(c cVar) {
        return d() && cVar.equals(this.f7182b);
    }

    @Override // d.b.a.u.c
    public void g() {
        this.f7184d = true;
        if (!this.f7182b.h() && !this.f7183c.isRunning()) {
            this.f7183c.g();
        }
        if (this.f7184d && !this.f7182b.isRunning()) {
            this.f7182b.g();
        }
    }

    @Override // d.b.a.u.c
    public boolean h() {
        return this.f7182b.h() || this.f7183c.h();
    }

    @Override // d.b.a.u.c
    public boolean isCancelled() {
        return this.f7182b.isCancelled();
    }

    @Override // d.b.a.u.c
    public boolean isRunning() {
        return this.f7182b.isRunning();
    }

    @Override // d.b.a.u.c
    public void pause() {
        this.f7184d = false;
        this.f7182b.pause();
        this.f7183c.pause();
    }

    public j(@h0 d dVar) {
        this.f7181a = dVar;
    }

    private boolean d() {
        d dVar = this.f7181a;
        return dVar == null || dVar.f(this);
    }

    @Override // d.b.a.u.d
    public void b(c cVar) {
        d dVar;
        if (cVar.equals(this.f7182b) && (dVar = this.f7181a) != null) {
            dVar.b(this);
        }
    }

    @Override // d.b.a.u.c
    public boolean c() {
        return this.f7182b.c();
    }

    @Override // d.b.a.u.c
    public boolean f() {
        return this.f7182b.f();
    }

    @Override // d.b.a.u.c
    public void a() {
        this.f7182b.a();
        this.f7183c.a();
    }

    @Override // d.b.a.u.c
    public boolean a(c cVar) {
        if (!(cVar instanceof j)) {
            return false;
        }
        j jVar = (j) cVar;
        c cVar2 = this.f7182b;
        if (cVar2 == null) {
            if (jVar.f7182b != null) {
                return false;
            }
        } else if (!cVar2.a(jVar.f7182b)) {
            return false;
        }
        c cVar3 = this.f7183c;
        c cVar4 = jVar.f7183c;
        if (cVar3 == null) {
            if (cVar4 != null) {
                return false;
            }
        } else if (!cVar3.a(cVar4)) {
            return false;
        }
        return true;
    }

    @Override // d.b.a.u.c
    public boolean e() {
        return this.f7182b.e() || this.f7183c.e();
    }
}
