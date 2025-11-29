package p054c;

import java.io.IOException;
import java.util.ArrayList;
import p054c.EventListener;
import p054c.p055a.NamedRunnable;
import p054c.p055a.p056a.CacheInterceptor;
import p054c.p055a.p057b.ConnectInterceptor;
import p054c.p055a.p058c.BridgeInterceptor;
import p054c.p055a.p058c.CallServerInterceptor;
import p054c.p055a.p058c.RealInterceptorChain;
import p054c.p055a.p058c.RetryAndFollowUpInterceptor;
import p054c.p055a.p062g.Platform;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.z */
/* loaded from: classes.dex */
public final class RealCall implements Call {

    /* renamed from: a */
    final OkHttpClient f5177a;

    /* renamed from: b */
    final RetryAndFollowUpInterceptor f5178b;

    /* renamed from: c */
    final EventListener f5179c;

    /* renamed from: d */
    final Request f5180d;

    /* renamed from: e */
    final boolean f5181e;

    /* renamed from: f */
    private boolean f5182f;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RealCall(OkHttpClient xVar, Request aaVar, boolean z) {
        EventListener.AbstractC0890a x = xVar.m20930x();
        this.f5177a = xVar;
        this.f5180d = aaVar;
        this.f5181e = z;
        this.f5178b = new RetryAndFollowUpInterceptor(xVar, z);
        this.f5179c = x.mo21055a(this);
    }

    @Override // p054c.Call
    /* renamed from: a */
    public Request mo20906a() {
        return this.f5180d;
    }

    @Override // p054c.Call
    /* renamed from: b */
    public Response mo20904b() throws IOException {
        synchronized (this) {
            if (!this.f5182f) {
                this.f5182f = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        m20897i();
        try {
            this.f5177a.m20935s().m21067a(this);
            Response h = m20898h();
            if (h != null) {
                return h;
            }
            throw new IOException("Canceled");
        } finally {
            this.f5177a.m20935s().m21063b(this);
        }
    }

    /* renamed from: i */
    private void m20897i() {
        this.f5178b.m21427a(Platform.m21225b().mo21232a("response.body().close()"));
    }

    @Override // p054c.Call
    /* renamed from: a */
    public void mo20905a(Callback fVar) {
        synchronized (this) {
            if (!this.f5182f) {
                this.f5182f = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        m20897i();
        this.f5177a.m20935s().m21068a(new C0900a(fVar));
    }

    @Override // p054c.Call
    /* renamed from: c */
    public void mo20903c() {
        this.f5178b.m21433a();
    }

    @Override // p054c.Call
    /* renamed from: d */
    public boolean mo20902d() {
        return this.f5178b.m21426b();
    }

    /* renamed from: e */
    public RealCall clone() {
        return new RealCall(this.f5177a, this.f5180d, this.f5181e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RealCall.java */
    /* renamed from: c.z$a */
    /* loaded from: classes.dex */
    public final class C0900a extends NamedRunnable {

        /* renamed from: c */
        private final Callback f5184c;

        C0900a(Callback fVar) {
            super("OkHttp %s", RealCall.this.m20899g());
            this.f5184c = fVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public String m20896a() {
            return RealCall.this.f5180d.m21196a().m21009g();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: b */
        public RealCall m20895b() {
            return RealCall.this;
        }

        @Override // p054c.p055a.NamedRunnable
        /* renamed from: c */
        protected void mo20894c() {
            IOException e;
            boolean z = true;
            try {
                try {
                    Response h = RealCall.this.m20898h();
                    try {
                        if (RealCall.this.f5178b.m21426b()) {
                            this.f5184c.mo385a(RealCall.this, new IOException("Canceled"));
                        } else {
                            this.f5184c.mo386a(RealCall.this, h);
                        }
                    } catch (IOException e2) {
                        e = e2;
                        if (z) {
                            Platform b = Platform.m21225b();
                            b.mo21233a(4, "Callback failure for " + RealCall.this.m20900f(), e);
                        } else {
                            this.f5184c.mo385a(RealCall.this, e);
                        }
                    }
                } finally {
                    RealCall.this.f5177a.m20935s().m21064b(this);
                }
            } catch (IOException e3) {
                e = e3;
                z = false;
            }
        }
    }

    /* renamed from: f */
    String m20900f() {
        StringBuilder sb = new StringBuilder();
        sb.append(mo20902d() ? "canceled " : "");
        sb.append(this.f5181e ? "web socket" : "call");
        sb.append(" to ");
        sb.append(m20899g());
        return sb.toString();
    }

    /* renamed from: g */
    String m20899g() {
        return this.f5180d.m21196a().m21002n();
    }

    /* renamed from: h */
    Response m20898h() throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f5177a.m20932v());
        arrayList.add(this.f5178b);
        arrayList.add(new BridgeInterceptor(this.f5177a.m20948f()));
        arrayList.add(new CacheInterceptor(this.f5177a.m20947g()));
        arrayList.add(new ConnectInterceptor(this.f5177a));
        if (!this.f5181e) {
            arrayList.addAll(this.f5177a.m20931w());
        }
        arrayList.add(new CallServerInterceptor(this.f5181e));
        return new RealInterceptorChain(arrayList, null, null, null, 0, this.f5180d).mo20972a(this.f5180d);
    }
}
