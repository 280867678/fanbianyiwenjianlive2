package p063c.p118i.p187c.p190y.p191n;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import p063c.p118i.p187c.AbstractC2777l;
import p063c.p118i.p187c.C2774i;
import p063c.p118i.p187c.C2779n;
import p063c.p118i.p187c.C2780o;
import p063c.p118i.p187c.C2782q;
import p063c.p118i.p187c.p188a0.C2753c;

/* renamed from: c.i.c.y.n.f */
/* loaded from: classes.dex */
public final class C2850f extends C2753c {

    /* renamed from: l */
    private static final Writer f12328l = new C2851a();

    /* renamed from: m */
    private static final C2782q f12329m = new C2782q("closed");

    /* renamed from: o */
    private String f12331o;

    /* renamed from: n */
    private final List<AbstractC2777l> f12330n = new ArrayList();

    /* renamed from: p */
    private AbstractC2777l f12332p = C2779n.f12226a;

    /* renamed from: c.i.c.y.n.f$a */
    /* loaded from: classes.dex */
    static class C2851a extends Writer {
        C2851a() {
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

    public C2850f() {
        super(f12328l);
    }

    /* renamed from: b0 */
    private AbstractC2777l m13736b0() {
        List<AbstractC2777l> list = this.f12330n;
        return list.get(list.size() - 1);
    }

    /* renamed from: c0 */
    private void m13737c0(AbstractC2777l abstractC2777l) {
        if (this.f12331o != null) {
            if (!abstractC2777l.mo9908f() || mo9846F()) {
                ((C2780o) m13736b0()).mo9916i(this.f12331o, abstractC2777l);
            }
            this.f12331o = null;
        } else if (this.f12330n.isEmpty()) {
            this.f12332p = abstractC2777l;
        } else {
            AbstractC2777l m13736b0 = m13736b0();
            if (!(m13736b0 instanceof C2774i)) {
                throw new IllegalStateException();
            }
            ((C2774i) m13736b0).mo9901i(abstractC2777l);
        }
    }

    @Override // p063c.p118i.p187c.p188a0.C2753c
    /* renamed from: B */
    public C2753c mo9843B() {
        C2780o c2780o = new C2780o();
        m13737c0(c2780o);
        this.f12330n.add(c2780o);
        return this;
    }

    @Override // p063c.p118i.p187c.p188a0.C2753c
    /* renamed from: D */
    public C2753c mo9844D() {
        if (this.f12330n.isEmpty() || this.f12331o != null) {
            throw new IllegalStateException();
        }
        if (!(m13736b0() instanceof C2774i)) {
            throw new IllegalStateException();
        }
        List<AbstractC2777l> list = this.f12330n;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // p063c.p118i.p187c.p188a0.C2753c
    /* renamed from: E */
    public C2753c mo9845E() {
        if (this.f12330n.isEmpty() || this.f12331o != null) {
            throw new IllegalStateException();
        }
        if (!(m13736b0() instanceof C2780o)) {
            throw new IllegalStateException();
        }
        List<AbstractC2777l> list = this.f12330n;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // p063c.p118i.p187c.p188a0.C2753c
    /* renamed from: I */
    public C2753c mo9849I(String str) {
        if (this.f12330n.isEmpty() || this.f12331o != null) {
            throw new IllegalStateException();
        }
        if (!(m13736b0() instanceof C2780o)) {
            throw new IllegalStateException();
        }
        this.f12331o = str;
        return this;
    }

    @Override // p063c.p118i.p187c.p188a0.C2753c
    /* renamed from: K */
    public C2753c mo9850K() {
        m13737c0(C2779n.f12226a);
        return this;
    }

    @Override // p063c.p118i.p187c.p188a0.C2753c
    /* renamed from: U */
    public C2753c mo9855U(long j) {
        m13737c0(new C2782q(Long.valueOf(j)));
        return this;
    }

    @Override // p063c.p118i.p187c.p188a0.C2753c
    /* renamed from: V */
    public C2753c mo9856V(Boolean bool) {
        if (bool == null) {
            return mo9850K();
        }
        m13737c0(new C2782q(bool));
        return this;
    }

    @Override // p063c.p118i.p187c.p188a0.C2753c
    /* renamed from: W */
    public C2753c mo9857W(Number number) {
        if (number == null) {
            return mo9850K();
        }
        if (!mo9848H()) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        m13737c0(new C2782q(number));
        return this;
    }

    @Override // p063c.p118i.p187c.p188a0.C2753c
    /* renamed from: X */
    public C2753c mo9858X(String str) {
        if (str == null) {
            return mo9850K();
        }
        m13737c0(new C2782q(str));
        return this;
    }

    @Override // p063c.p118i.p187c.p188a0.C2753c
    /* renamed from: Y */
    public C2753c mo9859Y(boolean z) {
        m13737c0(new C2782q(Boolean.valueOf(z)));
        return this;
    }

    /* renamed from: a0 */
    public AbstractC2777l mo10030a0() {
        if (this.f12330n.isEmpty()) {
            return this.f12332p;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f12330n);
    }

    @Override // p063c.p118i.p187c.p188a0.C2753c, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f12330n.isEmpty()) {
            this.f12330n.add(f12329m);
            return;
        }
        throw new IOException("Incomplete document");
    }

    @Override // p063c.p118i.p187c.p188a0.C2753c, java.io.Flushable
    public void flush() {
    }

    @Override // p063c.p118i.p187c.p188a0.C2753c
    /* renamed from: l */
    public C2753c mo9862l() {
        C2774i c2774i = new C2774i();
        m13737c0(c2774i);
        this.f12330n.add(c2774i);
        return this;
    }
}
