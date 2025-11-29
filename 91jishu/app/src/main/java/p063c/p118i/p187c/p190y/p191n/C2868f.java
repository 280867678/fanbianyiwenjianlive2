package p063c.p118i.p187c.p190y.p191n;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import p063c.p118i.p187c.AbstractC2795l;
import p063c.p118i.p187c.C2792i;
import p063c.p118i.p187c.C2797n;
import p063c.p118i.p187c.C2798o;
import p063c.p118i.p187c.C2800q;
import p063c.p118i.p187c.p188a0.C2771c;

/* renamed from: c.i.c.y.n.f */
/* loaded from: classes.dex */
public final class C2868f extends C2771c {

    /* renamed from: l */
    private static final Writer f12334l = new C2869a();

    /* renamed from: m */
    private static final C2800q f12335m = new C2800q("closed");

    /* renamed from: o */
    private String f12337o;

    /* renamed from: n */
    private final List<AbstractC2795l> f12336n = new ArrayList();

    /* renamed from: p */
    private AbstractC2795l f12338p = C2797n.f12232a;

    /* renamed from: c.i.c.y.n.f$a */
    /* loaded from: classes.dex */
    static class C2869a extends Writer {
        C2869a() {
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

    public C2868f() {
        super(f12334l);
    }

    /* renamed from: b0 */
    private AbstractC2795l m15870b0() {
        List<AbstractC2795l> list = this.f12336n;
        return list.get(list.size() - 1);
    }

    /* renamed from: c0 */
    private void m15869c0(AbstractC2795l abstractC2795l) {
        if (this.f12337o != null) {
            if (!abstractC2795l.m16005f() || m16069F()) {
                ((C2798o) m15870b0()).m16002i(this.f12337o, abstractC2795l);
            }
            this.f12337o = null;
        } else if (this.f12336n.isEmpty()) {
            this.f12338p = abstractC2795l;
        } else {
            AbstractC2795l m15870b0 = m15870b0();
            if (!(m15870b0 instanceof C2792i)) {
                throw new IllegalStateException();
            }
            ((C2792i) m15870b0).m16011i(abstractC2795l);
        }
    }

    @Override // p063c.p118i.p187c.p188a0.C2771c
    /* renamed from: B */
    public C2771c mo15881B() {
        C2798o c2798o = new C2798o();
        m15869c0(c2798o);
        this.f12336n.add(c2798o);
        return this;
    }

    @Override // p063c.p118i.p187c.p188a0.C2771c
    /* renamed from: D */
    public C2771c mo15880D() {
        if (this.f12336n.isEmpty() || this.f12337o != null) {
            throw new IllegalStateException();
        }
        if (!(m15870b0() instanceof C2792i)) {
            throw new IllegalStateException();
        }
        List<AbstractC2795l> list = this.f12336n;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // p063c.p118i.p187c.p188a0.C2771c
    /* renamed from: E */
    public C2771c mo15879E() {
        if (this.f12336n.isEmpty() || this.f12337o != null) {
            throw new IllegalStateException();
        }
        if (!(m15870b0() instanceof C2798o)) {
            throw new IllegalStateException();
        }
        List<AbstractC2795l> list = this.f12336n;
        list.remove(list.size() - 1);
        return this;
    }

    @Override // p063c.p118i.p187c.p188a0.C2771c
    /* renamed from: I */
    public C2771c mo15878I(String str) {
        if (this.f12336n.isEmpty() || this.f12337o != null) {
            throw new IllegalStateException();
        }
        if (!(m15870b0() instanceof C2798o)) {
            throw new IllegalStateException();
        }
        this.f12337o = str;
        return this;
    }

    @Override // p063c.p118i.p187c.p188a0.C2771c
    /* renamed from: K */
    public C2771c mo15877K() {
        m15869c0(C2797n.f12232a);
        return this;
    }

    @Override // p063c.p118i.p187c.p188a0.C2771c
    /* renamed from: U */
    public C2771c mo15876U(long j) {
        m15869c0(new C2800q(Long.valueOf(j)));
        return this;
    }

    @Override // p063c.p118i.p187c.p188a0.C2771c
    /* renamed from: V */
    public C2771c mo15875V(Boolean bool) {
        if (bool == null) {
            return mo15877K();
        }
        m15869c0(new C2800q(bool));
        return this;
    }

    @Override // p063c.p118i.p187c.p188a0.C2771c
    /* renamed from: W */
    public C2771c mo15874W(Number number) {
        if (number == null) {
            return mo15877K();
        }
        if (!m16067H()) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        m15869c0(new C2800q(number));
        return this;
    }

    @Override // p063c.p118i.p187c.p188a0.C2771c
    /* renamed from: X */
    public C2771c mo15873X(String str) {
        if (str == null) {
            return mo15877K();
        }
        m15869c0(new C2800q(str));
        return this;
    }

    @Override // p063c.p118i.p187c.p188a0.C2771c
    /* renamed from: Y */
    public C2771c mo15872Y(boolean z) {
        m15869c0(new C2800q(Boolean.valueOf(z)));
        return this;
    }

    /* renamed from: a0 */
    public AbstractC2795l m15871a0() {
        if (this.f12336n.isEmpty()) {
            return this.f12338p;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f12336n);
    }

    @Override // p063c.p118i.p187c.p188a0.C2771c, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f12336n.isEmpty()) {
            this.f12336n.add(f12335m);
            return;
        }
        throw new IOException("Incomplete document");
    }

    @Override // p063c.p118i.p187c.p188a0.C2771c, java.io.Flushable
    public void flush() {
    }

    @Override // p063c.p118i.p187c.p188a0.C2771c
    /* renamed from: l */
    public C2771c mo15868l() {
        C2792i c2792i = new C2792i();
        m15869c0(c2792i);
        this.f12336n.add(c2792i);
        return this;
    }
}
