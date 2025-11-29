package p063c.p120j.p189c.p192y.p193n;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import p063c.p120j.p189c.AbstractC2819l;
import p063c.p120j.p189c.C2816i;
import p063c.p120j.p189c.C2821n;
import p063c.p120j.p189c.C2822o;
import p063c.p120j.p189c.C2824q;
import p063c.p120j.p189c.p190a0.C2795c;

/* renamed from: c.j.c.y.n.f */
/* loaded from: classes.dex */
public final class C2892f extends C2795c {

    /* renamed from: l */
    private static final Writer f12362l = new C2893a();

    /* renamed from: m */
    private static final C2824q f12363m = new C2824q("closed");

    /* renamed from: o */
    private String f12365o;

    /* renamed from: n */
    private final List<AbstractC2819l> f12364n = new ArrayList();

    /* renamed from: p */
    private AbstractC2819l f12366p = C2821n.f12260a;

    /* renamed from: c.j.c.y.n.f$a */
    /* loaded from: classes.dex */
    static class C2893a extends Writer {
        C2893a() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    }

    public C2892f() {
        super(f12362l);
    }

    /* renamed from: d0 */
    private AbstractC2819l m16877d0() {
        List<AbstractC2819l> list = this.f12364n;
        return list.get(list.size() - 1);
    }

    /* renamed from: e0 */
    private void m16876e0(AbstractC2819l abstractC2819l) {
        if (this.f12365o != null) {
            if (!abstractC2819l.m17012f() || m17076H()) {
                ((C2822o) m16877d0()).m17009i(this.f12365o, abstractC2819l);
            }
            this.f12365o = null;
        } else if (this.f12364n.isEmpty()) {
            this.f12366p = abstractC2819l;
        } else {
            AbstractC2819l m16877d0 = m16877d0();
            if (!(m16877d0 instanceof C2816i)) {
                throw new IllegalStateException();
            }
            ((C2816i) m16877d0).m17018i(abstractC2819l);
        }
    }

    @Override // p063c.p120j.p189c.p190a0.C2795c
    /* renamed from: D */
    public C2795c mo16888D() {
        C2822o c2822o = new C2822o();
        m16876e0(c2822o);
        this.f12364n.add(c2822o);
        return this;
    }

    @Override // p063c.p120j.p189c.p190a0.C2795c
    /* renamed from: F */
    public C2795c mo16887F() {
        if (this.f12364n.isEmpty() || this.f12365o != null) {
            throw new IllegalStateException();
        }
        if (!(m16877d0() instanceof C2816i)) {
            throw new IllegalStateException();
        }
        List<AbstractC2819l> list = this.f12364n;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // p063c.p120j.p189c.p190a0.C2795c
    /* renamed from: G */
    public C2795c mo16886G() {
        if (this.f12364n.isEmpty() || this.f12365o != null) {
            throw new IllegalStateException();
        }
        if (!(m16877d0() instanceof C2822o)) {
            throw new IllegalStateException();
        }
        List<AbstractC2819l> list = this.f12364n;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // p063c.p120j.p189c.p190a0.C2795c
    /* renamed from: K */
    public C2795c mo16885K(String str) {
        if (this.f12364n.isEmpty() || this.f12365o != null) {
            throw new IllegalStateException();
        }
        if (!(m16877d0() instanceof C2822o)) {
            throw new IllegalStateException();
        }
        this.f12365o = str;
        return this;
    }

    @Override // p063c.p120j.p189c.p190a0.C2795c
    /* renamed from: M */
    public C2795c mo16884M() {
        m16876e0(C2821n.f12260a);
        return this;
    }

    @Override // p063c.p120j.p189c.p190a0.C2795c
    /* renamed from: W */
    public C2795c mo16883W(long j) {
        m16876e0(new C2824q(Long.valueOf(j)));
        return this;
    }

    @Override // p063c.p120j.p189c.p190a0.C2795c
    /* renamed from: X */
    public C2795c mo16882X(Boolean bool) {
        if (bool == null) {
            return mo16884M();
        }
        m16876e0(new C2824q(bool));
        return this;
    }

    @Override // p063c.p120j.p189c.p190a0.C2795c
    /* renamed from: Y */
    public C2795c mo16881Y(Number number) {
        if (number == null) {
            return mo16884M();
        }
        if (!m17074J()) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        m16876e0(new C2824q(number));
        return this;
    }

    @Override // p063c.p120j.p189c.p190a0.C2795c
    /* renamed from: Z */
    public C2795c mo16880Z(String str) {
        if (str == null) {
            return mo16884M();
        }
        m16876e0(new C2824q(str));
        return this;
    }

    @Override // p063c.p120j.p189c.p190a0.C2795c
    /* renamed from: a0 */
    public C2795c mo16879a0(boolean z) {
        m16876e0(new C2824q(Boolean.valueOf(z)));
        return this;
    }

    /* renamed from: c0 */
    public AbstractC2819l m16878c0() {
        if (this.f12364n.isEmpty()) {
            return this.f12366p;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f12364n);
    }

    @Override // p063c.p120j.p189c.p190a0.C2795c, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f12364n.isEmpty()) {
            this.f12364n.add(f12363m);
            return;
        }
        throw new IOException("Incomplete document");
    }

    @Override // p063c.p120j.p189c.p190a0.C2795c, java.io.Flushable
    public void flush() {
    }

    @Override // p063c.p120j.p189c.p190a0.C2795c
    /* renamed from: n */
    public C2795c mo16875n() {
        C2816i c2816i = new C2816i();
        m16876e0(c2816i);
        this.f12364n.add(c2816i);
        return this;
    }
}
