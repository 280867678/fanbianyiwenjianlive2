package org.eclipse.jetty.http;

import java.io.IOException;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.AbstractC20604n;
import org.eclipse.jetty.p561io.Buffers;
import org.eclipse.jetty.p561io.C20599j;
import org.eclipse.jetty.p561io.C20613t;
import org.eclipse.jetty.p561io.EofException;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.http.a */
/* loaded from: classes.dex */
public abstract class AbstractC20527a implements AbstractC20532c {

    /* renamed from: a */
    public static final int f63289a = 0;

    /* renamed from: b */
    public static final int f63290b = 2;

    /* renamed from: c */
    public static final int f63291c = 3;

    /* renamed from: d */
    public static final int f63292d = 4;

    /* renamed from: A */
    private boolean f63295A;

    /* renamed from: f */
    protected final Buffers f63296f;

    /* renamed from: g */
    protected final AbstractC20604n f63297g;

    /* renamed from: k */
    protected AbstractC20592e f63301k;

    /* renamed from: l */
    protected AbstractC20592e f63302l;

    /* renamed from: m */
    protected String f63303m;

    /* renamed from: t */
    protected AbstractC20592e f63310t;

    /* renamed from: u */
    protected AbstractC20592e f63311u;

    /* renamed from: v */
    protected AbstractC20592e f63312v;

    /* renamed from: w */
    protected AbstractC20592e f63313w;

    /* renamed from: z */
    private static final AbstractC20904e f63294z = C20902d.m3444a(AbstractC20527a.class);

    /* renamed from: e */
    public static final byte[] f63293e = new byte[0];

    /* renamed from: h */
    protected int f63298h = 0;

    /* renamed from: i */
    protected int f63299i = 0;

    /* renamed from: j */
    protected int f63300j = 11;

    /* renamed from: n */
    protected long f63304n = 0;

    /* renamed from: o */
    protected long f63305o = -3;

    /* renamed from: p */
    protected boolean f63306p = false;

    /* renamed from: q */
    protected boolean f63307q = false;

    /* renamed from: r */
    protected boolean f63308r = false;

    /* renamed from: s */
    protected Boolean f63309s = null;

    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: a */
    public abstract void mo5660a(C20538h hVar, boolean z) throws IOException;

    /* renamed from: a */
    public abstract boolean mo5662a();

    /* renamed from: b */
    public abstract boolean mo5658b();

    /* renamed from: q */
    public abstract int mo5653q() throws IOException;

    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: w */
    public abstract int mo5650w() throws IOException;

    public AbstractC20527a(Buffers buffers, AbstractC20604n nVar) {
        this.f63296f = buffers;
        this.f63297g = nVar;
    }

    /* renamed from: c */
    public boolean m5800c() {
        return this.f63297g.mo5381t();
    }

    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: d */
    public void mo5656d() {
        this.f63298h = 0;
        this.f63299i = 0;
        this.f63300j = 11;
        this.f63301k = null;
        this.f63306p = false;
        this.f63307q = false;
        this.f63308r = false;
        this.f63309s = null;
        this.f63304n = 0L;
        this.f63305o = -3L;
        this.f63313w = null;
        this.f63312v = null;
        this.f63302l = null;
    }

    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: e */
    public void mo5758e() {
        AbstractC20592e eVar = this.f63311u;
        if (eVar != null && eVar.mo5441o() == 0) {
            this.f63296f.mo5372c(this.f63311u);
            this.f63311u = null;
        }
        AbstractC20592e eVar2 = this.f63310t;
        if (eVar2 != null && eVar2.mo5441o() == 0) {
            this.f63296f.mo5372c(this.f63310t);
            this.f63310t = null;
        }
    }

    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: f */
    public void mo5757f() {
        if (this.f63298h < 3) {
            this.f63306p = false;
            this.f63309s = null;
            this.f63304n = 0L;
            this.f63305o = -3L;
            this.f63312v = null;
            AbstractC20592e eVar = this.f63311u;
            if (eVar != null) {
                eVar.mo5355g();
                return;
            }
            return;
        }
        throw new IllegalStateException("Flushed");
    }

    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: g */
    public int mo5756g() {
        if (this.f63311u == null) {
            this.f63311u = this.f63296f.mo5370f();
        }
        return this.f63311u.mo5364B();
    }

    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: a */
    public void mo5768a(int i) {
        if (this.f63311u == null) {
            this.f63311u = this.f63296f.mo5370f();
        }
        if (i > this.f63311u.mo5364B()) {
            AbstractC20592e b = this.f63296f.mo5373b(i);
            b.mo5455b(this.f63311u);
            this.f63296f.mo5372c(this.f63311u);
            this.f63311u = b;
        }
    }

    /* renamed from: h */
    public AbstractC20592e m5797h() {
        return this.f63311u;
    }

    /* renamed from: i */
    public boolean m5796i() {
        return this.f63295A;
    }

    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: a */
    public void mo5762a(boolean z) {
        this.f63295A = z;
    }

    /* renamed from: j */
    public int m5795j() {
        return this.f63298h;
    }

    /* renamed from: b */
    public boolean m5802b(int i) {
        return this.f63298h == i;
    }

    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: k */
    public boolean mo5755k() {
        return this.f63298h == 4;
    }

    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: l */
    public boolean mo5754l() {
        return this.f63298h == 0 && this.f63302l == null && this.f63299i == 0;
    }

    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: m */
    public boolean mo5753m() {
        return this.f63298h != 0;
    }

    /* renamed from: n */
    public boolean m5794n() {
        return this.f63307q;
    }

    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: a */
    public void mo5765a(long j) {
        if (j < 0) {
            this.f63305o = -3L;
        } else {
            this.f63305o = j;
        }
    }

    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: b */
    public void mo5761b(boolean z) {
        this.f63307q = z;
    }

    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: o */
    public boolean mo5752o() {
        Boolean bool = this.f63309s;
        return bool != null ? bool.booleanValue() : mo5662a() || this.f63300j > 10;
    }

    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: c */
    public void mo5759c(boolean z) {
        this.f63309s = Boolean.valueOf(z);
    }

    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: c */
    public void mo5760c(int i) {
        if (this.f63298h == 0) {
            this.f63300j = i;
            if (this.f63300j == 9 && this.f63302l != null) {
                this.f63308r = true;
                return;
            }
            return;
        }
        throw new IllegalStateException("STATE!=START " + this.f63298h);
    }

    /* renamed from: p */
    public int m5793p() {
        return this.f63300j;
    }

    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: a */
    public void mo5763a(AbstractC20592e eVar) {
        this.f63313w = eVar;
    }

    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: a */
    public void mo5764a(String str, String str2) {
        if (str == null || "GET".equals(str)) {
            this.f63302l = C20553l.f63658t;
        } else {
            this.f63302l = C20553l.f63657s.m5427b(str);
        }
        this.f63303m = str2;
        if (this.f63300j == 9) {
            this.f63308r = true;
        }
    }

    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: a */
    public void mo5767a(int i, String str) {
        if (this.f63298h == 0) {
            this.f63302l = null;
            this.f63299i = i;
            if (str != null) {
                int length = str.length();
                if (length > 1024) {
                    length = 1024;
                }
                this.f63301k = new C20599j(length);
                for (int i2 = 0; i2 < length; i2++) {
                    char charAt = str.charAt(i2);
                    if (charAt == '\r' || charAt == '\n') {
                        this.f63301k.mo5462a(AbstractC20557o.f63715b);
                    } else {
                        this.f63301k.mo5462a((byte) charAt);
                    }
                }
                return;
            }
            return;
        }
        throw new IllegalStateException("STATE!=START");
    }

    /* renamed from: d */
    void m5798d(int i) {
        this.f63311u.mo5462a((byte) i);
    }

    /* renamed from: r */
    public void m5792r() {
        if (this.f63308r) {
            AbstractC20592e eVar = this.f63311u;
            if (eVar != null) {
                eVar.mo5355g();
                return;
            }
            return;
        }
        this.f63304n += this.f63311u.mo5441o();
        if (this.f63307q) {
            this.f63311u.mo5355g();
        }
    }

    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: s */
    public boolean mo5652s() {
        AbstractC20592e eVar = this.f63311u;
        if (eVar == null || eVar.mo5403x() != 0) {
            AbstractC20592e eVar2 = this.f63312v;
            return eVar2 != null && eVar2.mo5441o() > 0;
        }
        if (this.f63311u.mo5441o() == 0 && !this.f63311u.mo5442l()) {
            this.f63311u.mo5354h();
        }
        return this.f63311u.mo5403x() == 0;
    }

    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: t */
    public boolean mo5751t() {
        return this.f63304n > 0;
    }

    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: u */
    public boolean mo5750u() {
        long j = this.f63305o;
        return j >= 0 && this.f63304n >= j;
    }

    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: v */
    public void mo5651v() throws IOException {
        if (this.f63298h != 0) {
            long j = this.f63305o;
            if (j >= 0 && j != this.f63304n && !this.f63307q) {
                if (f63294z.mo3403b()) {
                    AbstractC20904e eVar = f63294z;
                    eVar.mo3394c("ContentLength written==" + this.f63304n + " != contentLength==" + this.f63305o, new Object[0]);
                }
                this.f63309s = false;
                return;
            }
            return;
        }
        throw new IllegalStateException("State==HEADER");
    }

    /* renamed from: b */
    public void m5801b(long j) throws IOException {
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = j + currentTimeMillis;
        AbstractC20592e eVar = this.f63312v;
        AbstractC20592e eVar2 = this.f63311u;
        if ((eVar != null && eVar.mo5441o() > 0) || ((eVar2 != null && eVar2.mo5441o() > 0) || mo5652s())) {
            mo5650w();
            while (currentTimeMillis < j2) {
                if (((eVar != null && eVar.mo5441o() > 0) || (eVar2 != null && eVar2.mo5441o() > 0)) && this.f63297g.mo5381t() && !this.f63297g.mo5390f()) {
                    m5799c(j2 - currentTimeMillis);
                    currentTimeMillis = System.currentTimeMillis();
                } else {
                    return;
                }
            }
        }
    }

    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: a */
    public void mo5766a(int i, String str, String str2, boolean z) throws IOException {
        if (z) {
            this.f63309s = false;
        }
        if (mo5753m()) {
            f63294z.mo3394c("sendError on committed: {} {}", Integer.valueOf(i), str);
            return;
        }
        f63294z.mo3394c("sendError: {} {}", Integer.valueOf(i), str);
        mo5767a(i, str);
        if (str2 != null) {
            mo5660a((C20538h) null, false);
            mo5659a((AbstractC20592e) new C20613t(new C20599j(str2)), true);
        } else {
            mo5660a((C20538h) null, true);
        }
        mo5651v();
    }

    @Override // org.eclipse.jetty.http.AbstractC20532c
    /* renamed from: x */
    public long mo5749x() {
        return this.f63304n;
    }

    /* renamed from: c */
    public void m5799c(long j) throws IOException {
        if (this.f63297g.mo5382s()) {
            try {
                mo5650w();
            } catch (IOException e) {
                this.f63297g.mo4644j();
                throw e;
            }
        } else if (this.f63297g.mo5391b(j)) {
            mo5650w();
        } else {
            this.f63297g.mo4644j();
            throw new EofException("timeout");
        }
    }
}
