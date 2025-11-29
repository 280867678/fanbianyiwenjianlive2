package com.bumptech.glide.p237e;

/* renamed from: com.bumptech.glide.e.b */
/* loaded from: classes.dex */
public final class ErrorRequestCoordinator implements AbstractC2707d, RequestCoordinator {

    /* renamed from: a */
    private final RequestCoordinator f13553a;

    /* renamed from: b */
    private AbstractC2707d f13554b;

    /* renamed from: c */
    private AbstractC2707d f13555c;

    public ErrorRequestCoordinator(RequestCoordinator eVar) {
        this.f13553a = eVar;
    }

    /* renamed from: a */
    public void m11338a(AbstractC2707d dVar, AbstractC2707d dVar2) {
        this.f13554b = dVar;
        this.f13555c = dVar2;
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: a */
    public void mo11285a() {
        if (!this.f13554b.mo11280c()) {
            this.f13554b.mo11285a();
        }
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: b */
    public void mo11282b() {
        this.f13554b.mo11282b();
        if (this.f13555c.mo11280c()) {
            this.f13555c.mo11282b();
        }
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: c */
    public boolean mo11280c() {
        return (this.f13554b.mo11272g() ? this.f13555c : this.f13554b).mo11280c();
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: d */
    public boolean mo11278d() {
        return (this.f13554b.mo11272g() ? this.f13555c : this.f13554b).mo11278d();
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: e */
    public boolean mo11276e() {
        return (this.f13554b.mo11272g() ? this.f13555c : this.f13554b).mo11276e();
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: f */
    public boolean mo11274f() {
        return (this.f13554b.mo11272g() ? this.f13555c : this.f13554b).mo11274f();
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: g */
    public boolean mo11272g() {
        return this.f13554b.mo11272g() && this.f13555c.mo11272g();
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: h */
    public void mo11271h() {
        this.f13554b.mo11271h();
        this.f13555c.mo11271h();
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: a */
    public boolean mo11284a(AbstractC2707d dVar) {
        if (!(dVar instanceof ErrorRequestCoordinator)) {
            return false;
        }
        ErrorRequestCoordinator bVar = (ErrorRequestCoordinator) dVar;
        return this.f13554b.mo11284a(bVar.f13554b) && this.f13555c.mo11284a(bVar.f13555c);
    }

    @Override // com.bumptech.glide.p237e.RequestCoordinator
    /* renamed from: b */
    public boolean mo11281b(AbstractC2707d dVar) {
        return m11336j() && m11337g(dVar);
    }

    /* renamed from: j */
    private boolean m11336j() {
        RequestCoordinator eVar = this.f13553a;
        return eVar == null || eVar.mo11281b(this);
    }

    @Override // com.bumptech.glide.p237e.RequestCoordinator
    /* renamed from: c */
    public boolean mo11279c(AbstractC2707d dVar) {
        return m11334l() && m11337g(dVar);
    }

    @Override // com.bumptech.glide.p237e.RequestCoordinator
    /* renamed from: d */
    public boolean mo11277d(AbstractC2707d dVar) {
        return m11335k() && m11337g(dVar);
    }

    /* renamed from: k */
    private boolean m11335k() {
        RequestCoordinator eVar = this.f13553a;
        return eVar == null || eVar.mo11277d(this);
    }

    /* renamed from: l */
    private boolean m11334l() {
        RequestCoordinator eVar = this.f13553a;
        return eVar == null || eVar.mo11279c(this);
    }

    /* renamed from: g */
    private boolean m11337g(AbstractC2707d dVar) {
        return dVar.equals(this.f13554b) || (this.f13554b.mo11272g() && dVar.equals(this.f13555c));
    }

    @Override // com.bumptech.glide.p237e.RequestCoordinator
    /* renamed from: i */
    public boolean mo11270i() {
        return m11333m() || mo11276e();
    }

    /* renamed from: m */
    private boolean m11333m() {
        RequestCoordinator eVar = this.f13553a;
        return eVar != null && eVar.mo11270i();
    }

    @Override // com.bumptech.glide.p237e.RequestCoordinator
    /* renamed from: e */
    public void mo11275e(AbstractC2707d dVar) {
        RequestCoordinator eVar = this.f13553a;
        if (eVar != null) {
            eVar.mo11275e(this);
        }
    }

    @Override // com.bumptech.glide.p237e.RequestCoordinator
    /* renamed from: f */
    public void mo11273f(AbstractC2707d dVar) {
        if (dVar.equals(this.f13555c)) {
            RequestCoordinator eVar = this.f13553a;
            if (eVar != null) {
                eVar.mo11273f(this);
            }
        } else if (!this.f13555c.mo11280c()) {
            this.f13555c.mo11285a();
        }
    }
}
