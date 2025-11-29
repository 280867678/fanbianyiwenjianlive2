package org.eclipse.jetty.p561io;

import java.io.IOException;

/* renamed from: org.eclipse.jetty.io.k */
/* loaded from: classes.dex */
public class C20601k implements AbstractC20602l {

    /* renamed from: a */
    protected byte[] f63988a;

    /* renamed from: b */
    protected C20599j f63989b;

    /* renamed from: c */
    protected C20599j f63990c;

    /* renamed from: d */
    protected boolean f63991d;

    /* renamed from: e */
    protected boolean f63992e;

    /* renamed from: f */
    protected boolean f63993f;

    /* renamed from: g */
    protected AbstractC20603m f63994g;

    /* renamed from: h */
    protected int f63995h;

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: a */
    public boolean mo5392a(long j) {
        return true;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: b */
    public boolean mo5391b(long j) {
        return true;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: m */
    public String mo5388m() {
        return null;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: n */
    public String mo5387n() {
        return null;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: o */
    public int mo5386o() {
        return 0;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: p */
    public String mo5385p() {
        return null;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: q */
    public String mo5384q() {
        return null;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: r */
    public int mo5383r() {
        return 0;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: v */
    public void mo5379v() throws IOException {
    }

    public C20601k() {
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20602l
    /* renamed from: b */
    public AbstractC20603m mo4647b() {
        return this.f63994g;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20602l
    /* renamed from: a */
    public void mo4228a(AbstractC20603m mVar) {
        this.f63994g = mVar;
    }

    /* renamed from: a */
    public boolean m5402a() {
        return this.f63992e;
    }

    /* renamed from: a */
    public void m5400a(boolean z) {
        this.f63992e = z;
    }

    public C20601k(byte[] bArr, int i) {
        this.f63988a = bArr;
        this.f63989b = new C20599j(bArr);
        this.f63990c = new C20599j(i);
    }

    /* renamed from: d */
    public C20599j m5397d() {
        return this.f63989b;
    }

    /* renamed from: a */
    public void m5401a(C20599j jVar) {
        this.f63989b = jVar;
    }

    /* renamed from: e */
    public C20599j m5396e() {
        return this.f63990c;
    }

    /* renamed from: b */
    public void m5399b(C20599j jVar) {
        this.f63990c = jVar;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: t */
    public boolean mo5381t() {
        return !this.f63991d;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: i */
    public boolean mo5389i() {
        return this.f63991d;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: f */
    public boolean mo5390f() {
        return this.f63991d;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: s */
    public boolean mo5382s() {
        return !this.f63992e;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: c */
    public void mo4646c() throws IOException {
        mo4644j();
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: g */
    public void mo4645g() throws IOException {
        mo4644j();
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: j */
    public void mo4644j() throws IOException {
        this.f63991d = true;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: a */
    public int mo4648a(AbstractC20592e eVar) throws IOException {
        if (!this.f63991d) {
            C20599j jVar = this.f63989b;
            if (jVar == null || jVar.mo5441o() <= 0) {
                C20599j jVar2 = this.f63989b;
                if (jVar2 != null && jVar2.mo5441o() == 0 && this.f63992e) {
                    return 0;
                }
                mo4644j();
                return -1;
            }
            int b = eVar.mo5455b(this.f63989b);
            this.f63989b.mo5446g(b);
            return b;
        }
        throw new IOException("CLOSED");
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: b */
    public int mo4953b(AbstractC20592e eVar) throws IOException {
        if (!this.f63991d) {
            if (this.f63993f && eVar.mo5441o() > this.f63990c.mo5403x()) {
                this.f63990c.mo5354h();
                if (eVar.mo5441o() > this.f63990c.mo5403x()) {
                    C20599j jVar = new C20599j(this.f63990c.mo5437s() + eVar.mo5441o());
                    C20599j jVar2 = this.f63990c;
                    jVar.mo5455b(jVar2.mo5362a(0, jVar2.mo5437s()));
                    if (this.f63990c.mo5444j() > 0) {
                        jVar.mo5440p();
                        jVar.mo5450d(this.f63990c.mo5444j());
                    }
                    this.f63990c = jVar;
                }
            }
            int b = this.f63990c.mo5455b(eVar);
            if (!eVar.mo5442l()) {
                eVar.mo5446g(b);
            }
            return b;
        }
        throw new IOException("CLOSED");
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: a */
    public int mo4954a(AbstractC20592e eVar, AbstractC20592e eVar2, AbstractC20592e eVar3) throws IOException {
        if (!this.f63991d) {
            int i = 0;
            if (eVar != null && eVar.mo5441o() > 0) {
                i = mo4953b(eVar);
            }
            if (eVar != null && eVar.mo5441o() != 0) {
                return i;
            }
            if (eVar2 != null && eVar2.mo5441o() > 0) {
                i += mo4953b(eVar2);
            }
            return ((eVar2 == null || eVar2.mo5441o() == 0) && eVar3 != null && eVar3.mo5441o() > 0) ? i + mo4953b(eVar3) : i;
        }
        throw new IOException("CLOSED");
    }

    /* renamed from: h */
    public void m5395h() {
        this.f63991d = false;
        this.f63989b.mo5355g();
        this.f63990c.mo5355g();
        byte[] bArr = this.f63988a;
        if (bArr != null) {
            this.f63989b.mo5447f(bArr.length);
        }
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: u */
    public Object mo5380u() {
        return this.f63988a;
    }

    /* renamed from: k */
    public boolean m5394k() {
        return this.f63993f;
    }

    /* renamed from: b */
    public void m5398b(boolean z) {
        this.f63993f = z;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: w */
    public int mo5378w() {
        return this.f63995h;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20604n
    /* renamed from: a */
    public void mo5393a(int i) throws IOException {
        this.f63995h = i;
    }
}
