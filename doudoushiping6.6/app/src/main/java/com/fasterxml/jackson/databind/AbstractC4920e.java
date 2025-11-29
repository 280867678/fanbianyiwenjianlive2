package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.AbstractC4825k;
import com.fasterxml.jackson.core.C4781d;
import com.fasterxml.jackson.databind.AbstractC4924f;
import com.fasterxml.jackson.databind.node.C5033m;
import com.fasterxml.jackson.databind.node.JsonNodeType;
import com.fasterxml.jackson.databind.util.C5105g;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.fasterxml.jackson.databind.e */
/* loaded from: classes3.dex */
public abstract class AbstractC4920e extends AbstractC4924f.AbstractC4925a implements AbstractC4825k, Iterable<AbstractC4920e> {
    /* renamed from: B */
    public boolean mo53053B() {
        return false;
    }

    /* renamed from: C */
    public boolean mo53052C() {
        return false;
    }

    /* renamed from: D */
    public String mo53039D() {
        return null;
    }

    /* renamed from: E */
    public byte[] mo53038E() throws IOException {
        return null;
    }

    /* renamed from: F */
    public boolean mo53148F() {
        return false;
    }

    /* renamed from: G */
    public Number mo53051G() {
        return null;
    }

    /* renamed from: H */
    public short mo53050H() {
        return (short) 0;
    }

    /* renamed from: I */
    public int mo53049I() {
        return 0;
    }

    /* renamed from: J */
    public long mo53048J() {
        return 0L;
    }

    /* renamed from: K */
    public float mo53047K() {
        return 0.0f;
    }

    /* renamed from: L */
    public double mo53046L() {
        return 0.0d;
    }

    /* renamed from: O */
    public abstract String mo53037O();

    /* renamed from: a */
    public double mo53036a(double d) {
        return d;
    }

    /* renamed from: a */
    public long mo53035a(long j) {
        return j;
    }

    /* renamed from: a */
    public abstract List<AbstractC4920e> mo53021a(String str, List<AbstractC4920e> list);

    /* renamed from: a */
    public boolean mo53032a(boolean z) {
        return z;
    }

    /* renamed from: b */
    public abstract List<String> mo53018b(String str, List<String> list);

    @Override // com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: c */
    public int mo53072c() {
        return 0;
    }

    /* renamed from: c */
    public abstract AbstractC4920e mo53023a(int i);

    /* renamed from: c */
    protected abstract AbstractC4920e mo53016c(C4781d dVar);

    /* renamed from: c */
    public abstract List<AbstractC4920e> mo53015c(String str, List<AbstractC4920e> list);

    /* renamed from: d */
    public abstract AbstractC4920e mo53020b(int i);

    /* renamed from: d */
    public AbstractC4920e mo53022a(String str) {
        return null;
    }

    /* renamed from: e */
    public int mo53031e(int i) {
        return i;
    }

    /* renamed from: e */
    public abstract AbstractC4920e mo53019b(String str);

    public abstract boolean equals(Object obj);

    @Override // com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: f */
    public boolean mo53120f() {
        return false;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: g */
    public boolean mo53163g() {
        return false;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: h */
    public boolean mo53067h() {
        return false;
    }

    /* renamed from: j */
    public abstract AbstractC4920e mo53007j(String str);

    /* renamed from: k */
    public abstract <T extends AbstractC4920e> T mo53006k();

    /* renamed from: l */
    public abstract JsonNodeType mo53029l();

    /* renamed from: m */
    public abstract AbstractC4920e mo53153m(String str);

    /* renamed from: n */
    public abstract AbstractC4920e mo53005n(String str);

    /* renamed from: o */
    public boolean mo53041o() {
        return false;
    }

    /* renamed from: p */
    public boolean mo53127p() {
        return false;
    }

    /* renamed from: q */
    public boolean mo53040q() {
        return false;
    }

    /* renamed from: r */
    public boolean mo53124r() {
        return false;
    }

    /* renamed from: s */
    public boolean mo53122s() {
        return false;
    }

    /* renamed from: t */
    public boolean mo53126t() {
        return false;
    }

    public abstract String toString();

    /* renamed from: u */
    public boolean mo53129u() {
        return false;
    }

    /* renamed from: v */
    public boolean mo53131v() {
        return false;
    }

    /* renamed from: w */
    public boolean mo53151w() {
        return false;
    }

    /* renamed from: com.fasterxml.jackson.databind.e$1 */
    /* loaded from: classes3.dex */
    static /* synthetic */ class C49211 {

        /* renamed from: a */
        static final /* synthetic */ int[] f14680a = new int[JsonNodeType.values().length];

        static {
            try {
                f14680a[JsonNodeType.ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14680a[JsonNodeType.OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14680a[JsonNodeType.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: d */
    public final boolean mo53581d() {
        int i = C49211.f14680a[mo53029l().ordinal()];
        return (i == 1 || i == 2 || i == 3) ? false : true;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: e */
    public final boolean mo53580e() {
        JsonNodeType l = mo53029l();
        return l == JsonNodeType.OBJECT || l == JsonNodeType.ARRAY;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: i */
    public Iterator<String> mo53066i() {
        return C5105g.m52812a();
    }

    /* renamed from: b */
    public final AbstractC4920e mo53584a(C4781d dVar) {
        if (dVar.m54671a()) {
            return this;
        }
        AbstractC4920e c = mo53016c(dVar);
        if (c == null) {
            return C5033m.m53121V();
        }
        return c.mo53584a(dVar.m54650g());
    }

    /* renamed from: f */
    public final AbstractC4920e mo53582c(String str) {
        return mo53584a(C4781d.m54665a(str));
    }

    /* renamed from: m */
    public final boolean m53576m() {
        return mo53029l() == JsonNodeType.POJO;
    }

    /* renamed from: n */
    public final boolean m53575n() {
        return mo53029l() == JsonNodeType.NUMBER;
    }

    /* renamed from: x */
    public final boolean m53573x() {
        return mo53029l() == JsonNodeType.STRING;
    }

    /* renamed from: y */
    public final boolean m53572y() {
        return mo53029l() == JsonNodeType.BOOLEAN;
    }

    /* renamed from: z */
    public final boolean m53571z() {
        return mo53029l() == JsonNodeType.NULL;
    }

    /* renamed from: A */
    public final boolean m53585A() {
        return mo53029l() == JsonNodeType.BINARY;
    }

    /* renamed from: M */
    public BigDecimal mo53045M() {
        return BigDecimal.ZERO;
    }

    /* renamed from: N */
    public BigInteger mo53044N() {
        return BigInteger.ZERO;
    }

    /* renamed from: g */
    public String mo53030g(String str) {
        String O = mo53037O();
        return O == null ? str : O;
    }

    /* renamed from: P */
    public int mo53110P() {
        return mo53031e(0);
    }

    /* renamed from: Q */
    public long mo53109Q() {
        return mo53035a(0L);
    }

    /* renamed from: R */
    public double mo53108R() {
        return mo53036a(0.0d);
    }

    /* renamed from: S */
    public boolean mo53147S() {
        return mo53032a(false);
    }

    /* renamed from: h */
    public boolean mo53009h(String str) {
        return mo53022a(str) != null;
    }

    /* renamed from: f */
    public boolean mo53011f(int i) {
        return mo53023a(i) != null;
    }

    /* renamed from: i */
    public boolean mo53008i(String str) {
        AbstractC4920e d = mo53022a(str);
        return d != null && !d.m53571z();
    }

    /* renamed from: g */
    public boolean mo53010g(int i) {
        AbstractC4920e c = mo53023a(i);
        return c != null && !c.m53571z();
    }

    @Override // java.lang.Iterable
    public final Iterator<AbstractC4920e> iterator() {
        return mo53106T();
    }

    /* renamed from: T */
    public Iterator<AbstractC4920e> mo53106T() {
        return C5105g.m52812a();
    }

    /* renamed from: U */
    public Iterator<Map.Entry<String, AbstractC4920e>> mo53105U() {
        return C5105g.m52812a();
    }

    /* renamed from: k */
    public final List<AbstractC4920e> m53578k(String str) {
        List<AbstractC4920e> a = mo53021a(str, (List<AbstractC4920e>) null);
        return a == null ? Collections.emptyList() : a;
    }

    /* renamed from: l */
    public final List<String> m53577l(String str) {
        List<String> b = mo53018b(str, null);
        return b == null ? Collections.emptyList() : b;
    }

    /* renamed from: o */
    public final List<AbstractC4920e> m53574o(String str) {
        List<AbstractC4920e> c = mo53015c(str, null);
        return c == null ? Collections.emptyList() : c;
    }

    /* renamed from: p */
    public AbstractC4920e mo53065p(String str) {
        throw new UnsupportedOperationException("JsonNode not of type ObjectNode (but " + getClass().getName() + "), cannot call with() on it");
    }

    /* renamed from: q */
    public AbstractC4920e mo53064q(String str) {
        throw new UnsupportedOperationException("JsonNode not of type ObjectNode (but " + getClass().getName() + "), cannot call withArray() on it");
    }

    /* renamed from: a */
    public boolean mo53080a(Comparator<AbstractC4920e> comparator, AbstractC4920e eVar) {
        return comparator.compare(this, eVar) == 0;
    }
}
