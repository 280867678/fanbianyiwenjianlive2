package com.bumptech.glide.p237e;

/* renamed from: com.bumptech.glide.e.k */
/* loaded from: classes.dex */
public class ThumbnailRequestCoordinator implements AbstractC2707d, RequestCoordinator {

    /* renamed from: a */
    private final RequestCoordinator f13615a;

    /* renamed from: b */
    private AbstractC2707d f13616b;

    /* renamed from: c */
    private AbstractC2707d f13617c;

    /* renamed from: d */
    private boolean f13618d;

    ThumbnailRequestCoordinator() {
        this(null);
    }

    public ThumbnailRequestCoordinator(RequestCoordinator eVar) {
        this.f13615a = eVar;
    }

    /* renamed from: a */
    public void m11283a(AbstractC2707d dVar, AbstractC2707d dVar2) {
        this.f13616b = dVar;
        this.f13617c = dVar2;
    }

    @Override // com.bumptech.glide.p237e.RequestCoordinator
    /* renamed from: b */
    public boolean mo11281b(AbstractC2707d dVar) {
        return m11269j() && (dVar.equals(this.f13616b) || !this.f13616b.mo11276e());
    }

    /* renamed from: j */
    private boolean m11269j() {
        RequestCoordinator eVar = this.f13615a;
        return eVar == null || eVar.mo11281b(this);
    }

    @Override // com.bumptech.glide.p237e.RequestCoordinator
    /* renamed from: c */
    public boolean mo11279c(AbstractC2707d dVar) {
        return m11267l() && dVar.equals(this.f13616b) && !mo11270i();
    }

    @Override // com.bumptech.glide.p237e.RequestCoordinator
    /* renamed from: d */
    public boolean mo11277d(AbstractC2707d dVar) {
        return m11268k() && dVar.equals(this.f13616b);
    }

    /* renamed from: k */
    private boolean m11268k() {
        RequestCoordinator eVar = this.f13615a;
        return eVar == null || eVar.mo11277d(this);
    }

    /* renamed from: l */
    private boolean m11267l() {
        RequestCoordinator eVar = this.f13615a;
        return eVar == null || eVar.mo11279c(this);
    }

    @Override // com.bumptech.glide.p237e.RequestCoordinator
    /* renamed from: i */
    public boolean mo11270i() {
        return m11266m() || mo11276e();
    }

    @Override // com.bumptech.glide.p237e.RequestCoordinator
    /* renamed from: e */
    public void mo11275e(AbstractC2707d dVar) {
        if (!dVar.equals(this.f13617c)) {
            RequestCoordinator eVar = this.f13615a;
            if (eVar != null) {
                eVar.mo11275e(this);
            }
            if (!this.f13617c.mo11278d()) {
                this.f13617c.mo11282b();
            }
        }
    }

    @Override // com.bumptech.glide.p237e.RequestCoordinator
    /* renamed from: f */
    public void mo11273f(AbstractC2707d dVar) {
        RequestCoordinator eVar;
        if (dVar.equals(this.f13616b) && (eVar = this.f13615a) != null) {
            eVar.mo11273f(this);
        }
    }

    /* renamed from: m */
    private boolean m11266m() {
        RequestCoordinator eVar = this.f13615a;
        return eVar != null && eVar.mo11270i();
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: a */
    public void mo11285a() {
        this.f13618d = true;
        if (!this.f13616b.mo11278d() && !this.f13617c.mo11280c()) {
            this.f13617c.mo11285a();
        }
        if (this.f13618d && !this.f13616b.mo11280c()) {
            this.f13616b.mo11285a();
        }
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: b */
    public void mo11282b() {
        this.f13618d = false;
        this.f13617c.mo11282b();
        this.f13616b.mo11282b();
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: c */
    public boolean mo11280c() {
        return this.f13616b.mo11280c();
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: d */
    public boolean mo11278d() {
        return this.f13616b.mo11278d() || this.f13617c.mo11278d();
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: e */
    public boolean mo11276e() {
        return this.f13616b.mo11276e() || this.f13617c.mo11276e();
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: f */
    public boolean mo11274f() {
        return this.f13616b.mo11274f();
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: g */
    public boolean mo11272g() {
        return this.f13616b.mo11272g();
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: h */
    public void mo11271h() {
        this.f13616b.mo11271h();
        this.f13617c.mo11271h();
    }

    @Override // com.bumptech.glide.p237e.AbstractC2707d
    /* renamed from: a */
    public boolean mo11284a(AbstractC2707d dVar) {
        if (!(dVar instanceof ThumbnailRequestCoordinator)) {
            return false;
        }
        ThumbnailRequestCoordinator kVar = (ThumbnailRequestCoordinator) dVar;
        AbstractC2707d dVar2 = this.f13616b;
        if (dVar2 == null) {
            if (kVar.f13616b != null) {
                return false;
            }
        } else if (!dVar2.mo11284a(kVar.f13616b)) {
            return false;
        }
        AbstractC2707d dVar3 = this.f13617c;
        if (dVar3 == null) {
            if (kVar.f13617c != null) {
                return false;
            }
        } else if (!dVar3.mo11284a(kVar.f13617c)) {
            return false;
        }
        return true;
    }
}
