package p007b.p012b.p013a;

import com.koushikdutta.async.AsyncServer;
import p007b.p012b.p013a.p014a.AbstractC0603a;
import p007b.p012b.p013a.p014a.AbstractC0610f;

/* renamed from: b.b.a.m */
public class C0706m implements AbstractC0712r {

    /* renamed from: a */
    public static final /* synthetic */ boolean f322a = (!C0706m.class.desiredAssertionStatus());

    /* renamed from: b */
    public AbstractC0712r f323b;

    /* renamed from: c */
    public boolean f324c;

    /* renamed from: d */
    public final C0707n f325d = new C0707n();

    /* renamed from: e */
    public AbstractC0610f f326e;

    /* renamed from: f */
    public int f327f = Integer.MAX_VALUE;

    /* renamed from: g */
    public boolean f328g;

    public C0706m(AbstractC0712r rVar) {
        mo11435a(rVar);
    }

    @Override // p007b.p012b.p013a.AbstractC0712r
    /* renamed from: a */
    public void mo11387a(AbstractC0610f fVar) {
        this.f326e = fVar;
    }

    @Override // p007b.p012b.p013a.AbstractC0712r
    /* renamed from: a */
    public void mo11388a(C0707n nVar) {
        if (mo11393c().mo34557b() != Thread.currentThread()) {
            synchronized (this.f325d) {
                if (this.f325d.mo11463m() < this.f327f) {
                    mo11437b(nVar);
                    nVar.mo11446a(this.f325d);
                    mo11393c().mo34553a(new Runnable() {
                        /* class p007b.p012b.p013a.lambda */

                        public final void run() {
                            C0706m.this.mo11439e();
                        }
                    });
                    return;
                }
                return;
            }
        }
        mo11437b(nVar);
        if (!mo11438d()) {
            this.f323b.mo11388a(nVar);
        }
        synchronized (this.f325d) {
            nVar.mo11446a(this.f325d);
        }
    }

    /* renamed from: a */
    public void mo11435a(AbstractC0712r rVar) {
        this.f323b = rVar;
        this.f323b.mo11387a(new AbstractC0610f() {
            /* class p007b.p012b.p013a.$$Lambda$bEyDDXRctpYloPdpnAILUi1WAM */

            @Override // p007b.p012b.p013a.p014a.AbstractC0610f
            /* renamed from: a */
            public final void mo11243a() {
                C0706m.this.mo11439e();
            }
        });
    }

    /* renamed from: b */
    public void mo11436b(int i) {
        if (f322a || i >= 0) {
            this.f327f = i;
            return;
        }
        throw new AssertionError();
    }

    @Override // p007b.p012b.p013a.AbstractC0712r
    /* renamed from: b */
    public void mo11392b(AbstractC0603a aVar) {
        this.f323b.mo11392b(aVar);
    }

    /* renamed from: b */
    public void mo11437b(C0707n nVar) {
    }

    @Override // p007b.p012b.p013a.AbstractC0712r
    /* renamed from: c */
    public AsyncServer mo11393c() {
        return this.f323b.mo11393c();
    }

    /* renamed from: d */
    public boolean mo11438d() {
        return this.f325d.mo11458h() || this.f324c;
    }

    /* renamed from: e */
    public final void mo11439e() {
        boolean i;
        AbstractC0610f fVar;
        if (!this.f324c) {
            synchronized (this.f325d) {
                this.f323b.mo11388a(this.f325d);
                i = this.f325d.mo11459i();
            }
            if (i && this.f328g) {
                this.f323b.end();
            }
            if (i && (fVar = this.f326e) != null) {
                fVar.mo11243a();
            }
        }
    }

    @Override // p007b.p012b.p013a.AbstractC0712r
    public void end() {
        if (mo11393c().mo34557b() != Thread.currentThread()) {
            mo11393c().mo34553a(new Runnable() {
                /* class p007b.p012b.p013a.$$Lambda$CizVcAZazvfnK7zlFi6QVbPncdA */

                public final void run() {
                    C0706m.this.end();
                }
            });
            return;
        }
        synchronized (this.f325d) {
            if (this.f325d.mo11458h()) {
                this.f328g = true;
            } else {
                this.f323b.end();
            }
        }
    }

    @Override // p007b.p012b.p013a.AbstractC0712r
    /* renamed from: h */
    public AbstractC0610f mo11397h() {
        return this.f326e;
    }
}
