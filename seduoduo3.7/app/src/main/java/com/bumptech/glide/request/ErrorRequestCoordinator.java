package com.bumptech.glide.request;

import androidx.annotation.Nullable;
import com.bumptech.glide.request.RequestCoordinator;

/* loaded from: classes.dex */
public final class ErrorRequestCoordinator implements RequestCoordinator, Request {

    /* renamed from: a */
    public final Object f12197a;
    @Nullable

    /* renamed from: b */
    public final RequestCoordinator f12198b;

    /* renamed from: c */
    public volatile Request f12199c;

    /* renamed from: d */
    public volatile Request f12200d;

    /* renamed from: e */
    public RequestCoordinator.RequestState f12201e;

    /* renamed from: f */
    public RequestCoordinator.RequestState f12202f;

    public ErrorRequestCoordinator(Object obj, @Nullable RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f12201e = requestState;
        this.f12202f = requestState;
        this.f12197a = obj;
        this.f12198b = requestCoordinator;
    }

    /* renamed from: a */
    public void m32235a(Request request, Request request2) {
        this.f12199c = request;
        this.f12200d = request2;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: b */
    public boolean mo32198b() {
        boolean z;
        synchronized (this.f12197a) {
            if (!(this.f12201e == RequestCoordinator.RequestState.SUCCESS || this.f12202f == RequestCoordinator.RequestState.SUCCESS)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: c */
    public boolean mo32195c(Request request) {
        boolean z;
        synchronized (this.f12197a) {
            z = m32233g() && m32232g(request);
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    public void clear() {
        synchronized (this.f12197a) {
            this.f12201e = RequestCoordinator.RequestState.CLEARED;
            this.f12199c.clear();
            if (this.f12202f != RequestCoordinator.RequestState.CLEARED) {
                this.f12202f = RequestCoordinator.RequestState.CLEARED;
                this.f12200d.clear();
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: d */
    public boolean mo32194d() {
        boolean z;
        synchronized (this.f12197a) {
            z = this.f12201e == RequestCoordinator.RequestState.CLEARED && this.f12202f == RequestCoordinator.RequestState.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: e */
    public void mo32192e() {
        synchronized (this.f12197a) {
            if (this.f12201e != RequestCoordinator.RequestState.RUNNING) {
                this.f12201e = RequestCoordinator.RequestState.RUNNING;
                this.f12199c.mo32192e();
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: f */
    public boolean mo32189f(Request request) {
        boolean z;
        synchronized (this.f12197a) {
            z = m32236a() && m32232g(request);
        }
        return z;
    }

    /* renamed from: g */
    public final boolean m32233g() {
        RequestCoordinator requestCoordinator = this.f12198b;
        return requestCoordinator == null || requestCoordinator.mo32195c(this);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        RequestCoordinator root;
        synchronized (this.f12197a) {
            root = this.f12198b != null ? this.f12198b.getRoot() : this;
        }
        return root;
    }

    @Override // com.bumptech.glide.request.Request
    public boolean isRunning() {
        boolean z;
        synchronized (this.f12197a) {
            if (!(this.f12201e == RequestCoordinator.RequestState.RUNNING || this.f12202f == RequestCoordinator.RequestState.RUNNING)) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    public void pause() {
        synchronized (this.f12197a) {
            if (this.f12201e == RequestCoordinator.RequestState.RUNNING) {
                this.f12201e = RequestCoordinator.RequestState.PAUSED;
                this.f12199c.pause();
            }
            if (this.f12202f == RequestCoordinator.RequestState.RUNNING) {
                this.f12202f = RequestCoordinator.RequestState.PAUSED;
                this.f12200d.pause();
            }
        }
    }

    /* renamed from: g */
    public final boolean m32232g(Request request) {
        return request.equals(this.f12199c) || (this.f12201e == RequestCoordinator.RequestState.FAILED && request.equals(this.f12200d));
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: a */
    public boolean mo32200a(Request request) {
        if (!(request instanceof ErrorRequestCoordinator)) {
            return false;
        }
        ErrorRequestCoordinator errorRequestCoordinator = (ErrorRequestCoordinator) request;
        return this.f12199c.mo32200a(errorRequestCoordinator.f12199c) && this.f12200d.mo32200a(errorRequestCoordinator.f12200d);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: b */
    public boolean mo32197b(Request request) {
        boolean z;
        synchronized (this.f12197a) {
            z = m32234f() && m32232g(request);
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.Request
    /* renamed from: c */
    public boolean mo32196c() {
        boolean z;
        synchronized (this.f12197a) {
            if (!this.f12199c.mo32196c() && !this.f12200d.mo32196c()) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: d */
    public void mo32193d(Request request) {
        synchronized (this.f12197a) {
            if (!request.equals(this.f12200d)) {
                this.f12201e = RequestCoordinator.RequestState.FAILED;
                if (this.f12202f != RequestCoordinator.RequestState.RUNNING) {
                    this.f12202f = RequestCoordinator.RequestState.RUNNING;
                    this.f12200d.mo32192e();
                }
                return;
            }
            this.f12202f = RequestCoordinator.RequestState.FAILED;
            if (this.f12198b != null) {
                this.f12198b.mo32193d(this);
            }
        }
    }

    /* renamed from: f */
    public final boolean m32234f() {
        RequestCoordinator requestCoordinator = this.f12198b;
        return requestCoordinator == null || requestCoordinator.mo32197b(this);
    }

    /* renamed from: a */
    public final boolean m32236a() {
        RequestCoordinator requestCoordinator = this.f12198b;
        return requestCoordinator == null || requestCoordinator.mo32189f(this);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: e */
    public void mo32191e(Request request) {
        synchronized (this.f12197a) {
            if (request.equals(this.f12199c)) {
                this.f12201e = RequestCoordinator.RequestState.SUCCESS;
            } else if (request.equals(this.f12200d)) {
                this.f12202f = RequestCoordinator.RequestState.SUCCESS;
            }
            if (this.f12198b != null) {
                this.f12198b.mo32191e(this);
            }
        }
    }
}
