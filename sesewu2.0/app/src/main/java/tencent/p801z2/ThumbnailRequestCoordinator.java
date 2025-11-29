package tencent.p801z2;

import tencent.p801z2.RequestCoordinator;

/* renamed from: tencent.z2.i */
/* loaded from: classes.dex */
public class ThumbnailRequestCoordinator implements RequestCoordinator, AbstractC7120c {

    /* renamed from: a */
    public final RequestCoordinator f26918a;

    /* renamed from: b */
    public final Object f26919b;

    /* renamed from: c */
    public volatile AbstractC7120c f26920c;

    /* renamed from: d */
    public volatile AbstractC7120c f26921d;

    /* renamed from: e */
    public RequestCoordinator.EnumC7121a f26922e;

    /* renamed from: f */
    public RequestCoordinator.EnumC7121a f26923f;

    /* renamed from: g */
    public boolean f26924g;

    public ThumbnailRequestCoordinator(Object obj, RequestCoordinator dVar) {
        RequestCoordinator.EnumC7121a aVar = RequestCoordinator.EnumC7121a.CLEARED;
        this.f26922e = aVar;
        this.f26923f = aVar;
        this.f26919b = obj;
        this.f26918a = dVar;
    }

    @Override // tencent.p801z2.RequestCoordinator, tencent.p801z2.AbstractC7120c
    /* renamed from: a */
    public boolean mo394a() {
        boolean z;
        synchronized (this.f26919b) {
            if (!this.f26921d.mo394a() && !this.f26920c.mo394a()) {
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
        synchronized (this.f26919b) {
            if (!cVar.equals(this.f26920c)) {
                this.f26923f = aVar;
                return;
            }
            this.f26922e = aVar;
            RequestCoordinator dVar = this.f26918a;
            if (dVar != null) {
                dVar.mo393b(this);
            }
        }
    }

    @Override // tencent.p801z2.AbstractC7120c
    /* renamed from: c */
    public boolean mo392c(AbstractC7120c cVar) {
        if (!(cVar instanceof ThumbnailRequestCoordinator)) {
            return false;
        }
        ThumbnailRequestCoordinator iVar = (ThumbnailRequestCoordinator) cVar;
        if (this.f26920c == null) {
            if (iVar.f26920c != null) {
                return false;
            }
        } else if (!this.f26920c.mo392c(iVar.f26920c)) {
            return false;
        }
        if (this.f26921d == null) {
            if (iVar.f26921d != null) {
                return false;
            }
        } else if (!this.f26921d.mo392c(iVar.f26921d)) {
            return false;
        }
        return true;
    }

    @Override // tencent.p801z2.AbstractC7120c
    public void clear() {
        synchronized (this.f26919b) {
            this.f26924g = false;
            RequestCoordinator.EnumC7121a aVar = RequestCoordinator.EnumC7121a.CLEARED;
            this.f26922e = aVar;
            this.f26923f = aVar;
            this.f26921d.clear();
            this.f26920c.clear();
        }
    }

    @Override // tencent.p801z2.AbstractC7120c
    /* renamed from: d */
    public boolean mo391d() {
        boolean z;
        synchronized (this.f26919b) {
            z = this.f26922e == RequestCoordinator.EnumC7121a.CLEARED;
        }
        return z;
    }

    @Override // tencent.p801z2.RequestCoordinator
    /* renamed from: e */
    public boolean mo390e(AbstractC7120c cVar) {
        boolean z;
        boolean z2;
        synchronized (this.f26919b) {
            RequestCoordinator dVar = this.f26918a;
            z = false;
            if (dVar != null && !dVar.mo390e(this)) {
                z2 = false;
                if (z2 && cVar.equals(this.f26920c) && !mo394a()) {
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
        synchronized (this.f26919b) {
            RequestCoordinator dVar = this.f26918a;
            z = false;
            if (dVar != null && !dVar.mo389f(this)) {
                z2 = false;
                if (z2 && (cVar.equals(this.f26920c) || this.f26922e != RequestCoordinator.EnumC7121a.SUCCESS)) {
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
        synchronized (this.f26919b) {
            RequestCoordinator dVar = this.f26918a;
            g = dVar != null ? dVar.mo388g() : this;
        }
        return g;
    }

    @Override // tencent.p801z2.AbstractC7120c
    /* renamed from: h */
    public void mo387h() {
        RequestCoordinator.EnumC7121a aVar = RequestCoordinator.EnumC7121a.RUNNING;
        synchronized (this.f26919b) {
            this.f26924g = true;
            if (!(this.f26922e == RequestCoordinator.EnumC7121a.SUCCESS || this.f26923f == aVar)) {
                this.f26923f = aVar;
                this.f26921d.mo387h();
            }
            if (this.f26924g && this.f26922e != aVar) {
                this.f26922e = aVar;
                this.f26920c.mo387h();
            }
            this.f26924g = false;
        }
    }

    @Override // tencent.p801z2.RequestCoordinator
    /* renamed from: i */
    public void mo386i(AbstractC7120c cVar) {
        RequestCoordinator.EnumC7121a aVar = RequestCoordinator.EnumC7121a.SUCCESS;
        synchronized (this.f26919b) {
            if (cVar.equals(this.f26921d)) {
                this.f26923f = aVar;
                return;
            }
            this.f26922e = aVar;
            RequestCoordinator dVar = this.f26918a;
            if (dVar != null) {
                dVar.mo386i(this);
            }
            if (!this.f26923f.m409a()) {
                this.f26921d.clear();
            }
        }
    }

    @Override // tencent.p801z2.AbstractC7120c
    public boolean isRunning() {
        boolean z;
        synchronized (this.f26919b) {
            z = this.f26922e == RequestCoordinator.EnumC7121a.RUNNING;
        }
        return z;
    }

    @Override // tencent.p801z2.AbstractC7120c
    /* renamed from: j */
    public boolean mo385j() {
        boolean z;
        synchronized (this.f26919b) {
            z = this.f26922e == RequestCoordinator.EnumC7121a.SUCCESS;
        }
        return z;
    }

    @Override // tencent.p801z2.RequestCoordinator
    /* renamed from: k */
    public boolean mo384k(AbstractC7120c cVar) {
        boolean z;
        boolean z2;
        synchronized (this.f26919b) {
            RequestCoordinator dVar = this.f26918a;
            z = false;
            if (dVar != null && !dVar.mo384k(this)) {
                z2 = false;
                if (z2 && cVar.equals(this.f26920c) && this.f26922e != RequestCoordinator.EnumC7121a.PAUSED) {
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

    @Override // tencent.p801z2.AbstractC7120c
    public void pause() {
        RequestCoordinator.EnumC7121a aVar = RequestCoordinator.EnumC7121a.PAUSED;
        synchronized (this.f26919b) {
            if (!this.f26923f.m409a()) {
                this.f26923f = aVar;
                this.f26921d.pause();
            }
            if (!this.f26922e.m409a()) {
                this.f26922e = aVar;
                this.f26920c.pause();
            }
        }
    }
}
