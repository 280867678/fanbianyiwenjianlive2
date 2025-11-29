package tencent.p801z2;

import tencent.p801z2.RequestCoordinator;

/* renamed from: tencent.z2.b */
/* loaded from: classes.dex */
public final class ErrorRequestCoordinator implements RequestCoordinator, AbstractC7120c {

    /* renamed from: a */
    public final Object f26869a;

    /* renamed from: b */
    public final RequestCoordinator f26870b;

    /* renamed from: c */
    public volatile AbstractC7120c f26871c;

    /* renamed from: d */
    public volatile AbstractC7120c f26872d;

    /* renamed from: e */
    public RequestCoordinator.EnumC7121a f26873e;

    /* renamed from: f */
    public RequestCoordinator.EnumC7121a f26874f;

    public ErrorRequestCoordinator(Object obj, RequestCoordinator dVar) {
        RequestCoordinator.EnumC7121a aVar = RequestCoordinator.EnumC7121a.CLEARED;
        this.f26873e = aVar;
        this.f26874f = aVar;
        this.f26869a = obj;
        this.f26870b = dVar;
    }

    @Override // tencent.p801z2.RequestCoordinator, tencent.p801z2.AbstractC7120c
    /* renamed from: a */
    public boolean mo394a() {
        boolean z;
        synchronized (this.f26869a) {
            if (!this.f26871c.mo394a() && !this.f26872d.mo394a()) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // tencent.p801z2.RequestCoordinator
    /* renamed from: b */
    public void mo393b(AbstractC7120c cVar) {
        RequestCoordinator.EnumC7121a aVar = RequestCoordinator.EnumC7121a.FAILED;
        synchronized (this.f26869a) {
            if (!cVar.equals(this.f26872d)) {
                this.f26873e = aVar;
                RequestCoordinator.EnumC7121a aVar2 = this.f26874f;
                RequestCoordinator.EnumC7121a aVar3 = RequestCoordinator.EnumC7121a.RUNNING;
                if (aVar2 != aVar3) {
                    this.f26874f = aVar3;
                    this.f26872d.mo387h();
                }
                return;
            }
            this.f26874f = aVar;
            RequestCoordinator dVar = this.f26870b;
            if (dVar != null) {
                dVar.mo393b(this);
            }
        }
    }

    @Override // tencent.p801z2.AbstractC7120c
    /* renamed from: c */
    public boolean mo392c(AbstractC7120c cVar) {
        if (!(cVar instanceof ErrorRequestCoordinator)) {
            return false;
        }
        ErrorRequestCoordinator bVar = (ErrorRequestCoordinator) cVar;
        return this.f26871c.mo392c(bVar.f26871c) && this.f26872d.mo392c(bVar.f26872d);
    }

    @Override // tencent.p801z2.AbstractC7120c
    public void clear() {
        synchronized (this.f26869a) {
            RequestCoordinator.EnumC7121a aVar = RequestCoordinator.EnumC7121a.CLEARED;
            this.f26873e = aVar;
            this.f26871c.clear();
            if (this.f26874f != aVar) {
                this.f26874f = aVar;
                this.f26872d.clear();
            }
        }
    }

    @Override // tencent.p801z2.AbstractC7120c
    /* renamed from: d */
    public boolean mo391d() {
        boolean z;
        synchronized (this.f26869a) {
            RequestCoordinator.EnumC7121a aVar = this.f26873e;
            RequestCoordinator.EnumC7121a aVar2 = RequestCoordinator.EnumC7121a.CLEARED;
            z = aVar == aVar2 && this.f26874f == aVar2;
        }
        return z;
    }

    @Override // tencent.p801z2.RequestCoordinator
    /* renamed from: e */
    public boolean mo390e(AbstractC7120c cVar) {
        boolean z;
        boolean z2;
        synchronized (this.f26869a) {
            RequestCoordinator dVar = this.f26870b;
            z = false;
            if (dVar != null && !dVar.mo390e(this)) {
                z2 = false;
                if (z2 && m410l(cVar)) {
                    z = true;
                }
            }
            z2 = true;
            if (z2) {
                z = true;
            }
        }
        return z;
    }

    @Override // tencent.p801z2.RequestCoordinator
    /* renamed from: f */
    public boolean mo389f(AbstractC7120c cVar) {
        boolean z;
        boolean z2;
        synchronized (this.f26869a) {
            RequestCoordinator dVar = this.f26870b;
            z = false;
            if (dVar != null && !dVar.mo389f(this)) {
                z2 = false;
                if (z2 && m410l(cVar)) {
                    z = true;
                }
            }
            z2 = true;
            if (z2) {
                z = true;
            }
        }
        return z;
    }

    @Override // tencent.p801z2.RequestCoordinator
    /* renamed from: g */
    public RequestCoordinator mo388g() {
        RequestCoordinator g;
        synchronized (this.f26869a) {
            RequestCoordinator dVar = this.f26870b;
            g = dVar != null ? dVar.mo388g() : this;
        }
        return g;
    }

    @Override // tencent.p801z2.AbstractC7120c
    /* renamed from: h */
    public void mo387h() {
        synchronized (this.f26869a) {
            RequestCoordinator.EnumC7121a aVar = this.f26873e;
            RequestCoordinator.EnumC7121a aVar2 = RequestCoordinator.EnumC7121a.RUNNING;
            if (aVar != aVar2) {
                this.f26873e = aVar2;
                this.f26871c.mo387h();
            }
        }
    }

    @Override // tencent.p801z2.RequestCoordinator
    /* renamed from: i */
    public void mo386i(AbstractC7120c cVar) {
        RequestCoordinator.EnumC7121a aVar = RequestCoordinator.EnumC7121a.SUCCESS;
        synchronized (this.f26869a) {
            if (cVar.equals(this.f26871c)) {
                this.f26873e = aVar;
            } else if (cVar.equals(this.f26872d)) {
                this.f26874f = aVar;
            }
            RequestCoordinator dVar = this.f26870b;
            if (dVar != null) {
                dVar.mo386i(this);
            }
        }
    }

    @Override // tencent.p801z2.AbstractC7120c
    public boolean isRunning() {
        boolean z;
        synchronized (this.f26869a) {
            RequestCoordinator.EnumC7121a aVar = this.f26873e;
            RequestCoordinator.EnumC7121a aVar2 = RequestCoordinator.EnumC7121a.RUNNING;
            if (!(aVar == aVar2 || this.f26874f == aVar2)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // tencent.p801z2.AbstractC7120c
    /* renamed from: j */
    public boolean mo385j() {
        boolean z;
        synchronized (this.f26869a) {
            RequestCoordinator.EnumC7121a aVar = this.f26873e;
            RequestCoordinator.EnumC7121a aVar2 = RequestCoordinator.EnumC7121a.SUCCESS;
            if (!(aVar == aVar2 || this.f26874f == aVar2)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // tencent.p801z2.RequestCoordinator
    /* renamed from: k */
    public boolean mo384k(AbstractC7120c cVar) {
        boolean z;
        boolean z2;
        synchronized (this.f26869a) {
            RequestCoordinator dVar = this.f26870b;
            z = false;
            if (dVar != null && !dVar.mo384k(this)) {
                z2 = false;
                if (z2 && m410l(cVar)) {
                    z = true;
                }
            }
            z2 = true;
            if (z2) {
                z = true;
            }
        }
        return z;
    }

    /* renamed from: l */
    public final boolean m410l(AbstractC7120c cVar) {
        return cVar.equals(this.f26871c) || (this.f26873e == RequestCoordinator.EnumC7121a.FAILED && cVar.equals(this.f26872d));
    }

    @Override // tencent.p801z2.AbstractC7120c
    public void pause() {
        RequestCoordinator.EnumC7121a aVar = RequestCoordinator.EnumC7121a.PAUSED;
        synchronized (this.f26869a) {
            RequestCoordinator.EnumC7121a aVar2 = this.f26873e;
            RequestCoordinator.EnumC7121a aVar3 = RequestCoordinator.EnumC7121a.RUNNING;
            if (aVar2 == aVar3) {
                this.f26873e = aVar;
                this.f26871c.pause();
            }
            if (this.f26874f == aVar3) {
                this.f26874f = aVar;
                this.f26872d.pause();
            }
        }
    }
}
