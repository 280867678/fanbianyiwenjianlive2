package p007b.p012b.p013a.p016c.p019c;

import android.text.TextUtils;
import com.bumptech.glide.load.Key;
import com.gen.p060mh.webapp_extensions.fragments.MainFragment;
import com.koushikdutta.async.AsyncServer;
import com.koushikdutta.async.http.Protocol;
import java.io.UnsupportedEncodingException;
import java.util.Locale;
import p007b.p012b.p013a.AbstractC0705l;
import p007b.p012b.p013a.AbstractC0712r;
import p007b.p012b.p013a.C0601K;
import p007b.p012b.p013a.C0707n;
import p007b.p012b.p013a.p014a.AbstractC0603a;
import p007b.p012b.p013a.p014a.AbstractC0610f;
import p007b.p012b.p013a.p016c.C0642b;
import p007b.p012b.p013a.p016c.C0679d;
import p007b.p012b.p013a.p016c.p018b.C0644b;

/* renamed from: b.b.a.c.c.o */
public class C0668o implements AbstractC0667n {

    /* renamed from: a */
    public static final /* synthetic */ boolean f263a = (!C0668o.class.desiredAssertionStatus());

    /* renamed from: b */
    public C0642b f264b = new C0642b();

    /* renamed from: c */
    public long f265c = -1;

    /* renamed from: d */
    public AbstractC0705l f266d;

    /* renamed from: e */
    public AbstractC0666m f267e;

    /* renamed from: f */
    public boolean f268f = false;

    /* renamed from: g */
    public AbstractC0712r f269g;

    /* renamed from: h */
    public AbstractC0610f f270h;

    /* renamed from: i */
    public boolean f271i;

    /* renamed from: j */
    public boolean f272j;

    /* renamed from: k */
    public int f273k = 200;

    /* renamed from: l */
    public String f274l = "HTTP/1.1";

    /* renamed from: m */
    public AbstractC0603a f275m;

    public C0668o(AbstractC0705l lVar, AbstractC0666m mVar) {
        this.f266d = lVar;
        this.f267e = mVar;
        if (C0679d.m288a(Protocol.HTTP_1_1, mVar.mo11372i())) {
            this.f264b.mo11332b("Connection", "Keep-Alive");
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m251a(C0707n nVar, String str) {
        this.f265c = (long) nVar.mo11463m();
        this.f264b.mo11332b("Content-Length", Long.toString(this.f265c));
        if (str != null) {
            this.f264b.mo11332b("Content-Type", str);
        }
        C0601K.m94a(this, nVar, new AbstractC0603a() {
            /* class p007b.p012b.p013a.p016c.p019c.$$Lambda$o$Hf744OLCCdzOKnFnkoBqnKCbfjc */

            @Override // p007b.p012b.p013a.p014a.AbstractC0603a
            /* renamed from: a */
            public final void mo11271a(Exception exc) {
                C0668o.this.m253c(exc);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [b.b.a.m, b.b.a.c.b.b] */
    /* access modifiers changed from: private */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* renamed from: a */
    public /* synthetic */ void m252a(boolean z, Exception exc) {
        AbstractC0705l lVar;
        if (exc != null) {
            mo11353b(exc);
            return;
        }
        if (z) {
            ?? bVar = new C0644b(this.f266d);
            bVar.mo11436b(0);
            lVar = bVar;
        } else {
            lVar = this.f266d;
        }
        this.f269g = lVar;
        this.f269g.mo11392b(this.f275m);
        this.f275m = null;
        this.f269g.mo11387a(this.f270h);
        this.f270h = null;
        if (this.f271i) {
            end();
        } else {
            mo11393c().mo34553a(new Runnable() {
                /* class p007b.p012b.p013a.p016c.p019c.$$Lambda$o$Z93X3wAW_KSgttngjhPiaGXuCsc */

                public final void run() {
                    C0668o.this.m254i();
                }
            });
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m253c(Exception exc) {
        mo11354f();
    }

    /* access modifiers changed from: private */
    /* renamed from: i */
    public /* synthetic */ void m254i() {
        AbstractC0610f h = mo11397h();
        if (h != null) {
            h.mo11243a();
        }
    }

    @Override // p007b.p012b.p013a.p016c.p019c.AbstractC0667n
    /* renamed from: a */
    public int mo11383a() {
        return this.f273k;
    }

    @Override // p007b.p012b.p013a.p016c.p019c.AbstractC0667n
    /* renamed from: a */
    public AbstractC0667n mo11384a(int i) {
        this.f273k = i;
        return this;
    }

    @Override // p007b.p012b.p013a.AbstractC0712r
    /* renamed from: a */
    public void mo11387a(AbstractC0610f fVar) {
        AbstractC0712r rVar = this.f269g;
        if (rVar != null) {
            rVar.mo11387a(fVar);
        } else {
            this.f270h = fVar;
        }
    }

    @Override // p007b.p012b.p013a.AbstractC0712r
    /* renamed from: a */
    public void mo11388a(C0707n nVar) {
        AbstractC0712r rVar;
        if (f263a || !this.f272j) {
            if (!this.f268f) {
                mo11395e();
            }
            if (nVar.mo11463m() != 0 && (rVar = this.f269g) != null) {
                rVar.mo11388a(nVar);
                return;
            }
            return;
        }
        throw new AssertionError();
    }

    @Override // p007b.p012b.p013a.p014a.AbstractC0603a
    /* renamed from: a */
    public void mo11271a(Exception exc) {
        end();
    }

    /* renamed from: a */
    public void mo11389a(String str, C0707n nVar) {
        mo11393c().mo34553a(new Runnable(nVar, str) {
            /* class p007b.p012b.p013a.p016c.p019c.$$Lambda$o$jWAdlB1Cnv9oZwARgyH7eluwpxI */
            private final /* synthetic */ C0707n f$1;
            private final /* synthetic */ String f$2;

            {
                this.f$1 = r2;
                this.f$2 = r3;
            }

            public final void run() {
                C0668o.this.m251a((C0668o) this.f$1, (C0707n) this.f$2);
            }
        });
    }

    /* renamed from: a */
    public void mo11390a(String str, String str2) {
        try {
            mo11391a(str, str2.getBytes(Key.STRING_CHARSET_NAME));
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: a */
    public void mo11391a(String str, byte[] bArr) {
        mo11389a(str, new C0707n(bArr));
    }

    @Override // p007b.p012b.p013a.p016c.p019c.AbstractC0667n
    /* renamed from: b */
    public String mo11385b() {
        return this.f274l;
    }

    @Override // p007b.p012b.p013a.AbstractC0712r
    /* renamed from: b */
    public void mo11392b(AbstractC0603a aVar) {
        AbstractC0712r rVar = this.f269g;
        if (rVar != null) {
            rVar.mo11392b(aVar);
        } else {
            this.f275m = aVar;
        }
    }

    /* renamed from: b */
    public void mo11353b(Exception exc) {
    }

    @Override // p007b.p012b.p013a.AbstractC0712r
    /* renamed from: c */
    public AsyncServer mo11393c() {
        return this.f266d.mo11393c();
    }

    /* renamed from: d */
    public AbstractC0663j mo11394d() {
        return this.f267e;
    }

    /* renamed from: e */
    public void mo11395e() {
        boolean z;
        if (!this.f268f) {
            this.f268f = true;
            String b = this.f264b.mo11333b("Transfer-Encoding");
            if ("".equals(b)) {
                this.f264b.mo11336d("Transfer-Encoding");
            }
            boolean z2 = ("Chunked".equalsIgnoreCase(b) || b == null) && !MainFragment.CLOSE_EVENT.equalsIgnoreCase(this.f264b.mo11333b("Connection"));
            if (this.f265c < 0) {
                String b2 = this.f264b.mo11333b("Content-Length");
                if (!TextUtils.isEmpty(b2)) {
                    this.f265c = Long.valueOf(b2).longValue();
                }
            }
            if (this.f265c >= 0 || !z2) {
                z = false;
            } else {
                this.f264b.mo11332b("Transfer-Encoding", "Chunked");
                z = true;
            }
            C0601K.m95a(this.f266d, this.f264b.mo11337e(String.format(Locale.ENGLISH, "%s %s %s", this.f274l, Integer.valueOf(this.f273k), C0662i.m215a(this.f273k))).getBytes(), new AbstractC0603a(z) {
                /* class p007b.p012b.p013a.p016c.p019c.$$Lambda$o$YlZ9jPHA3tr51p2zQiA7m7LalG8 */
                private final /* synthetic */ boolean f$1;

                {
                    this.f$1 = r2;
                }

                @Override // p007b.p012b.p013a.p014a.AbstractC0603a
                /* renamed from: a */
                public final void mo11271a(Exception exc) {
                    C0668o.this.m252a((C0668o) this.f$1, (boolean) exc);
                }
            });
        }
    }

    @Override // p007b.p012b.p013a.AbstractC0712r, p007b.p012b.p013a.p016c.p019c.AbstractC0667n
    public void end() {
        if (!this.f271i) {
            this.f271i = true;
            if (!this.f268f || this.f269g != null) {
                if (!this.f268f) {
                    this.f264b.mo11335c("Transfer-Encoding");
                }
                AbstractC0712r rVar = this.f269g;
                if (rVar instanceof C0644b) {
                    rVar.end();
                    return;
                }
                if (!this.f268f) {
                    if (!this.f267e.getMethod().equalsIgnoreCase("HEAD")) {
                        mo11390a("text/html", "");
                        return;
                    }
                    mo11396g();
                }
                mo11354f();
            }
        }
    }

    /* renamed from: f */
    public void mo11354f() {
        this.f272j = true;
    }

    /* renamed from: g */
    public void mo11396g() {
        mo11395e();
    }

    @Override // p007b.p012b.p013a.p016c.p019c.AbstractC0667n
    public AbstractC0705l getSocket() {
        return this.f266d;
    }

    @Override // p007b.p012b.p013a.AbstractC0712r
    /* renamed from: h */
    public AbstractC0610f mo11397h() {
        AbstractC0712r rVar = this.f269g;
        return rVar != null ? rVar.mo11397h() : this.f270h;
    }

    public String toString() {
        if (this.f264b == null) {
            return super.toString();
        }
        return this.f264b.mo11337e(String.format(Locale.ENGLISH, "%s %s %s", this.f274l, Integer.valueOf(this.f273k), C0662i.m215a(this.f273k)));
    }
}
