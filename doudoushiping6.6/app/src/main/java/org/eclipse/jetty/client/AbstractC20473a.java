package org.eclipse.jetty.client;

import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicBoolean;
import org.eclipse.jetty.client.p557a.AbstractC20478a;
import org.eclipse.jetty.http.C20538h;
import org.eclipse.jetty.http.C20548i;
import org.eclipse.jetty.http.C20551j;
import org.eclipse.jetty.http.C20552k;
import org.eclipse.jetty.http.C20553l;
import org.eclipse.jetty.http.C20554m;
import org.eclipse.jetty.http.C20559q;
import org.eclipse.jetty.p561io.AbstractC20590c;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.AbstractC20603m;
import org.eclipse.jetty.p561io.AbstractC20604n;
import org.eclipse.jetty.p561io.Buffers;
import org.eclipse.jetty.p561io.C20613t;
import org.eclipse.jetty.p561io.EofException;
import org.eclipse.jetty.util.p573b.AbstractC20893e;
import org.eclipse.jetty.util.p573b.C20886b;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p579h.C20946e;

/* renamed from: org.eclipse.jetty.client.a */
/* loaded from: classes.dex */
public abstract class AbstractC20473a extends AbstractC20590c implements AbstractC20893e {

    /* renamed from: k */
    private static final AbstractC20904e f63044k = C20902d.m3444a(AbstractC20473a.class);

    /* renamed from: a */
    protected C20500h f63045a;

    /* renamed from: b */
    protected C20548i f63046b;

    /* renamed from: c */
    protected C20554m f63047c;

    /* renamed from: e */
    protected int f63049e;

    /* renamed from: f */
    protected AbstractC20592e f63050f;

    /* renamed from: g */
    protected boolean f63051g;

    /* renamed from: h */
    protected volatile C20504k f63052h;

    /* renamed from: i */
    protected C20504k f63053i;

    /* renamed from: d */
    protected boolean f63048d = true;

    /* renamed from: l */
    private final C20946e.C20947a f63054l = new C20475a();

    /* renamed from: m */
    private AtomicBoolean f63055m = new AtomicBoolean(false);

    @Override // org.eclipse.jetty.p561io.AbstractC20603m
    /* renamed from: c */
    public abstract AbstractC20603m mo4533c() throws IOException;

    @Override // org.eclipse.jetty.p561io.AbstractC20603m
    /* renamed from: e */
    public boolean mo4530e() {
        return false;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20603m
    /* renamed from: f */
    public void mo4529f() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AbstractC20473a(Buffers buffers, Buffers buffers2, AbstractC20604n nVar) {
        super(nVar);
        this.f63046b = new C20548i(buffers, nVar);
        this.f63047c = new C20554m(buffers2, nVar, new C20476b());
    }

    /* renamed from: a */
    public void m5999a(boolean z) {
        this.f63051g = z;
    }

    /* renamed from: a */
    public boolean m6002a() {
        return this.f63051g;
    }

    /* renamed from: b */
    public C20500h m5998b() {
        return this.f63045a;
    }

    /* renamed from: a */
    public void m6000a(C20500h hVar) {
        this.f63045a = hVar;
    }

    /* renamed from: a */
    public boolean mo5966a(C20504k kVar) throws IOException {
        f63044k.mo3394c("Send {} on {}", kVar, this);
        synchronized (this) {
            if (this.f63052h == null) {
                this.f63052h = kVar;
                this.f63052h.associate(this);
                if (!this.f63967j.mo5381t()) {
                    this.f63052h.disassociate();
                    this.f63052h = null;
                    return false;
                }
                this.f63052h.setStatus(2);
                m5990o();
                return true;
            } else if (this.f63053i == null) {
                this.f63053i = kVar;
                return true;
            } else {
                throw new IllegalStateException(this + " PIPELINED!!!  _exchange=" + this.f63052h);
            }
        }
    }

    /* renamed from: o */
    private void m5990o() throws IOException {
        long timeout = this.f63052h.getTimeout();
        if (timeout <= 0) {
            timeout = this.f63045a.m5891a().m5951U_();
        }
        long w = this.f63967j.mo5378w();
        if (timeout > 0 && timeout > w) {
            this.f63967j.mo5393a(((int) timeout) * 2);
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20603m
    /* renamed from: d */
    public boolean mo4531d() {
        boolean z;
        synchronized (this) {
            z = this.f63052h == null;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public void m5996g() throws IOException {
        synchronized (this) {
            this.f63049e = 0;
            if (this.f63052h.getStatus() == 2) {
                this.f63052h.setStatus(3);
                this.f63046b.mo5760c(this.f63052h.getVersion());
                String method = this.f63052h.getMethod();
                String requestURI = this.f63052h.getRequestURI();
                if (this.f63045a.m5859o()) {
                    if (!C20553l.f63646h.equals(method) && requestURI.startsWith("/")) {
                        boolean c = this.f63045a.m5872c();
                        String a = this.f63045a.m5878b().m5978a();
                        int b = this.f63045a.m5878b().m5976b();
                        StringBuilder sb = new StringBuilder();
                        sb.append(c ? "https" : "http");
                        sb.append("://");
                        sb.append(a);
                        if ((!c || b != 443) && (c || b != 80)) {
                            sb.append(C16737c.f52579I);
                            sb.append(b);
                        }
                        sb.append(requestURI);
                        requestURI = sb.toString();
                    }
                    AbstractC20478a n = this.f63045a.m5860n();
                    if (n != null) {
                        n.mo5985a(this.f63052h);
                    }
                }
                this.f63046b.mo5764a(method, requestURI);
                this.f63047c.m5642a("HEAD".equalsIgnoreCase(method));
                C20538h requestFields = this.f63052h.getRequestFields();
                if (this.f63052h.getVersion() >= 11 && !requestFields.m5722a(C20552k.f63578bu)) {
                    requestFields.m5711b(C20552k.f63578bu, this.f63045a.m5870d());
                }
                AbstractC20592e requestContent = this.f63052h.getRequestContent();
                if (requestContent != null) {
                    requestFields.m5731a("Content-Length", requestContent.mo5441o());
                    this.f63046b.mo5660a(requestFields, false);
                    this.f63046b.mo5659a((AbstractC20592e) new C20613t(requestContent), true);
                    this.f63052h.setStatus(4);
                } else if (this.f63052h.getRequestContentSource() != null) {
                    this.f63046b.mo5660a(requestFields, false);
                } else {
                    requestFields.m5696f("Content-Length");
                    this.f63046b.mo5660a(requestFields, true);
                    this.f63052h.setStatus(4);
                }
            } else {
                throw new IllegalStateException();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public void mo5964h() throws IOException {
        this.f63050f = null;
        this.f63047c.mo5593o();
        this.f63046b.mo5656d();
        this.f63048d = true;
    }

    /* renamed from: org.eclipse.jetty.client.a$b */
    /* loaded from: classes.dex */
    private class C20476b extends C20554m.AbstractC20555a {
        @Override // org.eclipse.jetty.http.C20554m.AbstractC20555a
        /* renamed from: a */
        public void mo5021a(AbstractC20592e eVar, AbstractC20592e eVar2, AbstractC20592e eVar3) throws IOException {
        }

        private C20476b() {
        }

        @Override // org.eclipse.jetty.http.C20554m.AbstractC20555a
        /* renamed from: a */
        public void mo5023a(AbstractC20592e eVar, int i, AbstractC20592e eVar2) throws IOException {
            C20504k kVar = AbstractC20473a.this.f63052h;
            if (kVar == null) {
                AbstractC20473a.f63044k.mo3414a("No exchange for response", new Object[0]);
                AbstractC20473a.this.f63967j.mo4644j();
                return;
            }
            if (i == 100 || i == 102) {
                kVar.setEventListener(new C20477c(kVar));
            } else if (i == 200 && C20553l.f63646h.equalsIgnoreCase(kVar.getMethod())) {
                AbstractC20473a.this.f63047c.m5642a(true);
            }
            AbstractC20473a.this.f63048d = C20559q.f63761j.equals(eVar);
            AbstractC20473a.this.f63049e = i;
            kVar.getEventListener().mo5845a(eVar, i, eVar2);
            kVar.setStatus(5);
        }

        @Override // org.eclipse.jetty.http.C20554m.AbstractC20555a
        /* renamed from: a */
        public void mo5022a(AbstractC20592e eVar, AbstractC20592e eVar2) throws IOException {
            C20504k kVar = AbstractC20473a.this.f63052h;
            if (kVar != null) {
                if (C20552k.f63577bt.m5423d(eVar) == 1) {
                    AbstractC20473a.this.f63050f = C20551j.f63448w.m5426b(eVar2);
                }
                kVar.getEventListener().mo5844a(eVar, eVar2);
            }
        }

        @Override // org.eclipse.jetty.http.C20554m.AbstractC20555a
        /* renamed from: a */
        public void mo5026a() throws IOException {
            C20504k kVar = AbstractC20473a.this.f63052h;
            if (kVar != null) {
                kVar.setStatus(6);
                if (C20553l.f63646h.equalsIgnoreCase(kVar.getMethod())) {
                    AbstractC20473a.this.f63047c.mo5599b(true);
                }
            }
        }

        @Override // org.eclipse.jetty.http.C20554m.AbstractC20555a
        /* renamed from: a */
        public void mo5024a(AbstractC20592e eVar) throws IOException {
            C20504k kVar = AbstractC20473a.this.f63052h;
            if (kVar != null) {
                kVar.getEventListener().mo5849a(eVar);
            }
        }

        @Override // org.eclipse.jetty.http.C20554m.AbstractC20555a
        /* renamed from: a */
        public void mo5025a(long j) throws IOException {
            C20504k kVar = AbstractC20473a.this.f63052h;
            if (kVar != null) {
                kVar.setStatus(7);
            }
        }

        @Override // org.eclipse.jetty.http.C20554m.AbstractC20555a
        /* renamed from: b */
        public void mo5020b() {
            C20504k kVar = AbstractC20473a.this.f63052h;
            if (kVar != null && !kVar.isDone() && kVar.setStatus(9)) {
                kVar.getEventListener().mo5842b(new EofException("early EOF"));
            }
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20590c
    public String toString() {
        Object[] objArr = new Object[4];
        objArr[0] = super.toString();
        C20500h hVar = this.f63045a;
        objArr[1] = hVar == null ? "?.?.?.?:??" : hVar.m5878b();
        objArr[2] = this.f63046b;
        objArr[3] = this.f63047c;
        return String.format("%s %s g=%s p=%s", objArr);
    }

    /* renamed from: i */
    public String m5995i() {
        return toString() + " ex=" + this.f63052h + " idle for " + this.f63054l.m3117c();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
        if (r6.f63047c.m5645a(1) != false) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0048  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m5994j() throws java.io.IOException {
        /*
            r6 = this;
            org.eclipse.jetty.client.k r0 = r6.f63052h
            r1 = 1
            if (r0 == 0) goto L63
            boolean r2 = r0.isDone()
            if (r2 != 0) goto L63
            int r2 = r0.getStatus()
            switch(r2) {
                case 6: goto L13;
                case 7: goto L63;
                case 8: goto L63;
                case 9: goto L63;
                case 10: goto L63;
                case 11: goto L63;
                default: goto L12;
            }
        L12:
            goto L24
        L13:
            org.eclipse.jetty.io.n r2 = r6.f63967j
            boolean r2 = r2.mo5389i()
            if (r2 == 0) goto L24
            org.eclipse.jetty.http.m r2 = r6.f63047c
            boolean r2 = r2.m5645a(r1)
            if (r2 == 0) goto L24
            goto L63
        L24:
            java.lang.String r2 = r0.toString()
            org.eclipse.jetty.io.n r3 = r6.f63967j
            boolean r3 = r3.mo5381t()
            if (r3 == 0) goto L3e
            org.eclipse.jetty.io.n r3 = r6.f63967j
            boolean r3 = r3.mo5389i()
            if (r3 == 0) goto L3b
            java.lang.String r3 = "half closed: "
            goto L40
        L3b:
            java.lang.String r3 = "local close: "
            goto L40
        L3e:
            java.lang.String r3 = "closed: "
        L40:
            r4 = 9
            boolean r4 = r0.setStatus(r4)
            if (r4 == 0) goto L63
            org.eclipse.jetty.client.i r0 = r0.getEventListener()
            org.eclipse.jetty.io.EofException r4 = new org.eclipse.jetty.io.EofException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            r4.<init>(r2)
            r0.mo5842b(r4)
        L63:
            org.eclipse.jetty.io.n r0 = r6.f63967j
            boolean r0 = r0.mo5381t()
            if (r0 == 0) goto L75
            org.eclipse.jetty.io.n r0 = r6.f63967j
            r0.mo4644j()
            org.eclipse.jetty.client.h r0 = r6.f63045a
            r0.m5883a(r6, r1)
        L75:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.client.AbstractC20473a.m5994j():void");
    }

    /* renamed from: k */
    public void m5993k() {
        synchronized (this) {
            if (this.f63055m.compareAndSet(false, true)) {
                this.f63045a.m5891a().m5930b(this.f63054l);
            } else {
                throw new IllegalStateException();
            }
        }
    }

    /* renamed from: l */
    public boolean m5992l() {
        synchronized (this) {
            if (!this.f63055m.compareAndSet(true, false)) {
                return false;
            }
            this.f63045a.m5891a().m5926c(this.f63054l);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void mo5965b(C20504k kVar) {
        synchronized (this) {
            if (this.f63052h == kVar) {
                try {
                    this.f63045a.m5883a(this, true);
                } catch (IOException e) {
                    f63044k.mo3390d(e);
                }
            }
        }
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20893e
    /* renamed from: m */
    public String mo3150m() {
        return C20886b.m3490a((AbstractC20893e) this);
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20893e
    /* renamed from: a */
    public void mo3151a(Appendable appendable, String str) throws IOException {
        synchronized (this) {
            appendable.append(String.valueOf(this)).append("\n");
            C20886b.m3493a(appendable, str, Collections.singletonList(this.f63967j));
        }
    }

    /* renamed from: org.eclipse.jetty.client.a$a */
    /* loaded from: classes.dex */
    private class C20475a extends C20946e.C20947a {
        private C20475a() {
        }

        @Override // org.eclipse.jetty.util.p579h.C20946e.C20947a
        /* renamed from: a */
        public void mo3124a() {
            if (AbstractC20473a.this.f63055m.compareAndSet(true, false)) {
                AbstractC20473a.this.f63045a.m5874b(AbstractC20473a.this);
            }
        }
    }

    /* renamed from: org.eclipse.jetty.client.a$c */
    /* loaded from: classes.dex */
    private class C20477c implements AbstractC20502i {

        /* renamed from: a */
        final C20504k f63058a;

        /* renamed from: b */
        final AbstractC20502i f63059b;

        @Override // org.eclipse.jetty.client.AbstractC20502i
        /* renamed from: a */
        public void mo5850a() throws IOException {
        }

        @Override // org.eclipse.jetty.client.AbstractC20502i
        /* renamed from: a */
        public void mo5849a(AbstractC20592e eVar) throws IOException {
        }

        @Override // org.eclipse.jetty.client.AbstractC20502i
        /* renamed from: a */
        public void mo5845a(AbstractC20592e eVar, int i, AbstractC20592e eVar2) throws IOException {
        }

        @Override // org.eclipse.jetty.client.AbstractC20502i
        /* renamed from: b */
        public void mo5843b() throws IOException {
        }

        public C20477c(C20504k kVar) {
            this.f63058a = kVar;
            this.f63059b = kVar.getEventListener();
        }

        @Override // org.eclipse.jetty.client.AbstractC20502i
        /* renamed from: a */
        public void mo5844a(AbstractC20592e eVar, AbstractC20592e eVar2) throws IOException {
            this.f63059b.mo5844a(eVar, eVar2);
        }

        @Override // org.eclipse.jetty.client.AbstractC20502i
        /* renamed from: c */
        public void mo5848c() throws IOException {
            this.f63059b.mo5848c();
        }

        @Override // org.eclipse.jetty.client.AbstractC20502i
        /* renamed from: d */
        public void mo5841d() throws IOException {
            this.f63058a.setEventListener(this.f63059b);
            this.f63058a.setStatus(4);
            AbstractC20473a.this.f63047c.mo5593o();
        }

        @Override // org.eclipse.jetty.client.AbstractC20502i
        /* renamed from: a */
        public void mo5846a(Throwable th) {
            this.f63058a.setEventListener(this.f63059b);
            this.f63059b.mo5846a(th);
        }

        @Override // org.eclipse.jetty.client.AbstractC20502i
        /* renamed from: b */
        public void mo5842b(Throwable th) {
            this.f63058a.setEventListener(this.f63059b);
            this.f63059b.mo5842b(th);
        }

        @Override // org.eclipse.jetty.client.AbstractC20502i
        /* renamed from: e */
        public void mo5847e() {
            this.f63058a.setEventListener(this.f63059b);
            this.f63059b.mo5847e();
        }

        @Override // org.eclipse.jetty.client.AbstractC20502i
        /* renamed from: f */
        public void mo5840f() {
            this.f63058a.setEventListener(this.f63059b);
            this.f63059b.mo5840f();
        }
    }
}
