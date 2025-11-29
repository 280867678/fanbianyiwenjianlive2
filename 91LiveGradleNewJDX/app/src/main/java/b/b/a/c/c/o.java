package b.b.a.c.c;

import android.text.TextUtils;
import b.b.a.K;
import b.b.a.a.a;
import b.b.a.a.f;
import b.b.a.c.b;
import b.b.a.c.d;
import b.b.a.l;
import b.b.a.n;
import b.b.a.r;
import com.bumptech.glide.load.Key;
import com.gen.mh.webapp_extensions.fragments.MainFragment;
import com.koushikdutta.async.AsyncServer;
import com.koushikdutta.async.http.Protocol;
import java.io.UnsupportedEncodingException;
import java.util.Locale;

/* loaded from: classes2.dex */
public class o implements n {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ boolean f92a = !o.class.desiredAssertionStatus();
    public l d;
    public m e;
    public r g;
    public f h;
    public boolean i;
    public boolean j;
    public a m;

    /* renamed from: b  reason: collision with root package name */
    public b f93b = new b();
    public long c = -1;
    public boolean f = false;
    public int k = 200;
    public String l = "HTTP/1.1";

    public o(l lVar, m mVar) {
        this.d = lVar;
        this.e = mVar;
        if (d.a(Protocol.HTTP_1_1, mVar.i())) {
            this.f93b.b("Connection", "Keep-Alive");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(n nVar, String str) {
        this.c = nVar.m();
        this.f93b.b("Content-Length", Long.toString(this.c));
        if (str != null) {
            this.f93b.b("Content-Type", str);
        }
        K.a(this, nVar, new a() { // from class: b.b.a.c.c.-$$Lambda$o$Hf744OLCCdzOKnFnkoBqnKCbfjc
            @Override // b.b.a.a.a
            public final void a(Exception exc) {
                o.this.c(exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7, types: [b.b.a.m, b.b.a.c.b.b] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ void a(boolean z, Exception exc) {
        l lVar;
        if (exc != null) {
            b(exc);
            return;
        }
        if (z) {
            ?? bVar = new b.b.a.c.b.b(this.d);
            bVar.b(0);
            lVar = bVar;
        } else {
            lVar = this.d;
        }
        this.g = lVar;
        this.g.b(this.m);
        this.m = null;
        this.g.a(this.h);
        this.h = null;
        if (this.i) {
            end();
        } else {
            c().a(new Runnable() { // from class: b.b.a.c.c.-$$Lambda$o$Z93X3wAW_KSgttngjhPiaGXuCsc
                @Override // java.lang.Runnable
                public final void run() {
                    o.this.i();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Exception exc) {
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        f h = h();
        if (h != null) {
            h.a();
        }
    }

    @Override // b.b.a.c.c.n
    public int a() {
        return this.k;
    }

    @Override // b.b.a.c.c.n
    public n a(int i) {
        this.k = i;
        return this;
    }

    @Override // b.b.a.r
    public void a(f fVar) {
        r rVar = this.g;
        if (rVar != null) {
            rVar.a(fVar);
        } else {
            this.h = fVar;
        }
    }

    @Override // b.b.a.r
    public void a(n nVar) {
        r rVar;
        if (f92a || !this.j) {
            if (!this.f) {
                e();
            }
            if (nVar.m() != 0 && (rVar = this.g) != null) {
                rVar.a(nVar);
                return;
            }
            return;
        }
        throw new AssertionError();
    }

    @Override // b.b.a.a.a
    public void a(Exception exc) {
        end();
    }

    public void a(final String str, final n nVar) {
        c().a(new Runnable() { // from class: b.b.a.c.c.-$$Lambda$o$jWAdlB1Cnv9oZwARgyH7eluwpxI
            @Override // java.lang.Runnable
            public final void run() {
                o.this.a(nVar, str);
            }
        });
    }

    public void a(String str, String str2) {
        try {
            a(str, str2.getBytes(Key.STRING_CHARSET_NAME));
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    public void a(String str, byte[] bArr) {
        a(str, new n(bArr));
    }

    @Override // b.b.a.c.c.n
    public String b() {
        return this.l;
    }

    @Override // b.b.a.r
    public void b(a aVar) {
        r rVar = this.g;
        if (rVar != null) {
            rVar.b(aVar);
        } else {
            this.m = aVar;
        }
    }

    public void b(Exception exc) {
    }

    @Override // b.b.a.r
    public AsyncServer c() {
        return this.d.c();
    }

    public j d() {
        return this.e;
    }

    public void e() {
        final boolean z;
        if (!this.f) {
            this.f = true;
            String b2 = this.f93b.b("Transfer-Encoding");
            if ("".equals(b2)) {
                this.f93b.d("Transfer-Encoding");
            }
            boolean z2 = ("Chunked".equalsIgnoreCase(b2) || b2 == null) && !MainFragment.CLOSE_EVENT.equalsIgnoreCase(this.f93b.b("Connection"));
            if (this.c < 0) {
                String b3 = this.f93b.b("Content-Length");
                if (!TextUtils.isEmpty(b3)) {
                    this.c = Long.valueOf(b3).longValue();
                }
            }
            if (this.c >= 0 || !z2) {
                z = false;
            } else {
                this.f93b.b("Transfer-Encoding", "Chunked");
                z = true;
            }
            K.a(this.d, this.f93b.e(String.format(Locale.ENGLISH, "%s %s %s", this.l, Integer.valueOf(this.k), i.a(this.k))).getBytes(), new a() { // from class: b.b.a.c.c.-$$Lambda$o$YlZ9jPHA3tr51p2zQiA7m7LalG8
                @Override // b.b.a.a.a
                public final void a(Exception exc) {
                    o.this.a(z, exc);
                }
            });
        }
    }

    @Override // b.b.a.c.c.n, b.b.a.r
    public void end() {
        if (!this.i) {
            this.i = true;
            if (!this.f || this.g != null) {
                if (!this.f) {
                    this.f93b.c("Transfer-Encoding");
                }
                r rVar = this.g;
                if (rVar instanceof b.b.a.c.b.b) {
                    rVar.end();
                    return;
                }
                if (!this.f) {
                    if (!this.e.getMethod().equalsIgnoreCase("HEAD")) {
                        a("text/html", "");
                        return;
                    }
                    g();
                }
                f();
            }
        }
    }

    public void f() {
        this.j = true;
    }

    public void g() {
        e();
    }

    @Override // b.b.a.c.c.n
    public l getSocket() {
        return this.d;
    }

    @Override // b.b.a.r
    public f h() {
        r rVar = this.g;
        return rVar != null ? rVar.h() : this.h;
    }

    public String toString() {
        return this.f93b == null ? super.toString() : this.f93b.e(String.format(Locale.ENGLISH, "%s %s %s", this.l, Integer.valueOf(this.k), i.a(this.k)));
    }
}
