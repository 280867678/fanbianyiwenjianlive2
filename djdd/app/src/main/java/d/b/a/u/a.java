package d.b.a.u;

import a.b.a.h0;

/* compiled from: ErrorRequestCoordinator.java */
/* loaded from: classes.dex */
public final class a implements d, c {
    @h0

    /* renamed from: a  reason: collision with root package name */
    private final d f7144a;

    /* renamed from: b  reason: collision with root package name */
    private c f7145b;

    /* renamed from: c  reason: collision with root package name */
    private c f7146c;

    public a(@h0 d dVar) {
        this.f7144a = dVar;
    }

    private boolean i() {
        d dVar = this.f7144a;
        return dVar == null || dVar.c(this);
    }

    private boolean j() {
        d dVar = this.f7144a;
        return dVar == null || dVar.d(this);
    }

    private boolean k() {
        d dVar = this.f7144a;
        return dVar != null && dVar.b();
    }

    public void a(c cVar, c cVar2) {
        this.f7145b = cVar;
        this.f7146c = cVar2;
    }

    @Override // d.b.a.u.d
    public boolean b() {
        return k() || e();
    }

    @Override // d.b.a.u.c
    public boolean c() {
        return (this.f7145b.f() ? this.f7146c : this.f7145b).c();
    }

    @Override // d.b.a.u.c
    public void clear() {
        this.f7145b.clear();
        if (this.f7146c.isRunning()) {
            this.f7146c.clear();
        }
    }

    @Override // d.b.a.u.d
    public boolean d(c cVar) {
        return j() && g(cVar);
    }

    @Override // d.b.a.u.c
    public boolean e() {
        return (this.f7145b.f() ? this.f7146c : this.f7145b).e();
    }

    @Override // d.b.a.u.c
    public boolean f() {
        return this.f7145b.f() && this.f7146c.f();
    }

    @Override // d.b.a.u.c
    public void g() {
        if (!this.f7145b.isRunning()) {
            this.f7145b.g();
        }
    }

    @Override // d.b.a.u.c
    public boolean h() {
        return (this.f7145b.f() ? this.f7146c : this.f7145b).h();
    }

    @Override // d.b.a.u.c
    public boolean isCancelled() {
        return (this.f7145b.f() ? this.f7146c : this.f7145b).isCancelled();
    }

    @Override // d.b.a.u.c
    public boolean isRunning() {
        return (this.f7145b.f() ? this.f7146c : this.f7145b).isRunning();
    }

    @Override // d.b.a.u.c
    public void pause() {
        if (!this.f7145b.f()) {
            this.f7145b.pause();
        }
        if (this.f7146c.isRunning()) {
            this.f7146c.pause();
        }
    }

    private boolean d() {
        d dVar = this.f7144a;
        return dVar == null || dVar.f(this);
    }

    @Override // d.b.a.u.d
    public void b(c cVar) {
        if (cVar.equals(this.f7146c)) {
            d dVar = this.f7144a;
            if (dVar != null) {
                dVar.b(this);
            }
        } else if (!this.f7146c.isRunning()) {
            this.f7146c.g();
        }
    }

    @Override // d.b.a.u.d
    public boolean c(c cVar) {
        return i() && g(cVar);
    }

    @Override // d.b.a.u.d
    public void e(c cVar) {
        d dVar = this.f7144a;
        if (dVar != null) {
            dVar.e(this);
        }
    }

    @Override // d.b.a.u.d
    public boolean f(c cVar) {
        return d() && g(cVar);
    }

    private boolean g(c cVar) {
        return cVar.equals(this.f7145b) || (this.f7145b.f() && cVar.equals(this.f7146c));
    }

    @Override // d.b.a.u.c
    public void a() {
        this.f7145b.a();
        this.f7146c.a();
    }

    @Override // d.b.a.u.c
    public boolean a(c cVar) {
        if (!(cVar instanceof a)) {
            return false;
        }
        a aVar = (a) cVar;
        return this.f7145b.a(aVar.f7145b) && this.f7146c.a(aVar.f7146c);
    }
}
