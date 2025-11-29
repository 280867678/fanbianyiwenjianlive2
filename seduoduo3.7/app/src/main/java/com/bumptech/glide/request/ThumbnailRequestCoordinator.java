package com.bumptech.glide.request;

import androidx.annotation.Nullable;
import com.bumptech.glide.request.RequestCoordinator;

/* loaded from: classes.dex */
public class ThumbnailRequestCoordinator implements RequestCoordinator, Request {
    @Nullable

    /* renamed from: a */
    public final RequestCoordinator f12258a;

    /* renamed from: b */
    public final Object f12259b;

    /* renamed from: c */
    public volatile Request f12260c;

    /* renamed from: d */
    public volatile Request f12261d;

    /* renamed from: e */
    public RequestCoordinator.RequestState f12262e;

    /* renamed from: f */
    public RequestCoordinator.RequestState f12263f;

    /* renamed from: g */
    public boolean f12264g;

    public ThumbnailRequestCoordinator(Object obj, @Nullable RequestCoordinator requestCoordinator) {
        RequestCoordinator.RequestState requestState = RequestCoordinator.RequestState.CLEARED;
        this.f12262e = requestState;
        this.f12263f = requestState;
        this.f12259b = obj;
        this.f12258a = requestCoordinator;
    }

    /* renamed from: a */
    public void m32199a(Request request, Request request2) {
        this.f12260c = request;
        this.f12261d = request2;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: b */
    public boolean mo32197b(Request request) {
        boolean z;
        synchronized (this.f12259b) {
            z = m32190f() && request.equals(this.f12260c) && !mo32196c();
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: c */
    public boolean mo32195c(Request request) {
        boolean z;
        synchronized (this.f12259b) {
            z = m32188g() && (request.equals(this.f12260c) || this.f12262e != RequestCoordinator.RequestState.SUCCESS);
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    public void clear() {
        synchronized (this.f12259b) {
            this.f12264g = false;
            this.f12262e = RequestCoordinator.RequestState.CLEARED;
            this.f12263f = RequestCoordinator.RequestState.CLEARED;
            this.f12261d.clear();
            this.f12260c.clear();
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: d */
    public void mo32193d(Request request) {
        synchronized (this.f12259b) {
            if (!request.equals(this.f12260c)) {
                this.f12263f = RequestCoordinator.RequestState.FAILED;
                return;
            }
            this.f12262e = RequestCoordinator.RequestState.FAILED;
            if (this.f12258a != null) {
                this.f12258a.mo32193d(this);
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: e */
    public void mo32191e(Request request) {
        synchronized (this.f12259b) {
            if (request.equals(this.f12261d)) {
                this.f12263f = RequestCoordinator.RequestState.SUCCESS;
                return;
            }
            this.f12262e = RequestCoordinator.RequestState.SUCCESS;
            if (this.f12258a != null) {
                this.f12258a.mo32191e(this);
            }
            if (!this.f12263f.m32231c()) {
                this.f12261d.clear();
            }
        }
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    /* renamed from: f */
    public boolean mo32189f(Request request) {
        boolean z;
        synchronized (this.f12259b) {
            z = m32201a() && request.equals(this.f12260c) && this.f12262e != RequestCoordinator.RequestState.PAUSED;
        }
        return z;
    }

    /* renamed from: g */
    public final boolean m32188g() {
        RequestCoordinator requestCoordinator = this.f12258a;
        return requestCoordinator == null || requestCoordinator.mo32195c(this);
    }

    @Override // com.bumptech.glide.request.RequestCoordinator
    public RequestCoordinator getRoot() {
        RequestCoordinator root;
        synchronized (this.f12259b) {
            root = this.f12258a != null ? this.f12258a.getRoot() : this;
        }
        return root;
    }

    @Override // com.bumptech.glide.request.Request
    public boolean isRunning() {
        boolean z;
        synchronized (this.f12259b) {
            z = this.f12262e == RequestCoordinator.RequestState.RUNNING;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    public void pause() {
        synchronized (this.f12259b) {
            if (!this.f12263f.m32231c()) {
                this.f12263f = RequestCoordinator.RequestState.PAUSED;
                this.f12261d.pause();
            }
            if (!this.f12262e.m32231c()) {
                this.f12262e = RequestCoordinator.RequestState.PAUSED;
                this.f12260c.pause();
            }
        }
    }

    /* renamed from: a */
    public final boolean m32201a() {
        RequestCoordinator requestCoordinator = this.f12258a;
        return requestCoordinator == null || requestCoordinator.mo32189f(this);
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: a */
    public boolean mo32200a(Request request) {
        if (!(request instanceof ThumbnailRequestCoordinator)) {
            return false;
        }
        ThumbnailRequestCoordinator thumbnailRequestCoordinator = (ThumbnailRequestCoordinator) request;
        if (this.f12260c == null) {
            if (thumbnailRequestCoordinator.f12260c != null) {
                return false;
            }
        } else if (!this.f12260c.mo32200a(thumbnailRequestCoordinator.f12260c)) {
            return false;
        }
        if (this.f12261d == null) {
            if (thumbnailRequestCoordinator.f12261d != null) {
                return false;
            }
        } else if (!this.f12261d.mo32200a(thumbnailRequestCoordinator.f12261d)) {
            return false;
        }
        return true;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: b */
    public boolean mo32198b() {
        boolean z;
        synchronized (this.f12259b) {
            z = this.f12262e == RequestCoordinator.RequestState.SUCCESS;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.request.Request
    /* renamed from: c */
    public boolean mo32196c() {
        boolean z;
        synchronized (this.f12259b) {
            if (!this.f12261d.mo32196c() && !this.f12260c.mo32196c()) {
                z = false;
            }
            z = true;
        }
        return z;
    }

    /* renamed from: f */
    public final boolean m32190f() {
        RequestCoordinator requestCoordinator = this.f12258a;
        return requestCoordinator == null || requestCoordinator.mo32197b(this);
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: d */
    public boolean mo32194d() {
        boolean z;
        synchronized (this.f12259b) {
            z = this.f12262e == RequestCoordinator.RequestState.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.request.Request
    /* renamed from: e */
    public void mo32192e() {
        synchronized (this.f12259b) {
            this.f12264g = true;
            if (!(this.f12262e == RequestCoordinator.RequestState.SUCCESS || this.f12263f == RequestCoordinator.RequestState.RUNNING)) {
                this.f12263f = RequestCoordinator.RequestState.RUNNING;
                this.f12261d.mo32192e();
            }
            if (this.f12264g && this.f12262e != RequestCoordinator.RequestState.RUNNING) {
                this.f12262e = RequestCoordinator.RequestState.RUNNING;
                this.f12260c.mo32192e();
            }
            this.f12264g = false;
        }
    }
}
