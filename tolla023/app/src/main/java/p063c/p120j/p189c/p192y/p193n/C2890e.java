package p063c.p120j.p189c.p192y.p193n;

import java.io.Reader;
import java.util.Iterator;
import java.util.Map;
import p063c.p120j.p189c.C2816i;
import p063c.p120j.p189c.C2821n;
import p063c.p120j.p189c.C2822o;
import p063c.p120j.p189c.C2824q;
import p063c.p120j.p189c.p190a0.C2792a;
import p063c.p120j.p189c.p190a0.EnumC2794b;

/* renamed from: c.j.c.y.n.e */
/* loaded from: classes.dex */
public final class C2890e extends C2792a {

    /* renamed from: q */
    private static final Reader f12356q = new C2891a();

    /* renamed from: r */
    private static final Object f12357r = new Object();

    /* renamed from: s */
    private Object[] f12358s;

    /* renamed from: t */
    private int f12359t;

    /* renamed from: u */
    private String[] f12360u;

    /* renamed from: v */
    private int[] f12361v;

    /* renamed from: c.j.c.y.n.e$a */
    /* loaded from: classes.dex */
    static class C2891a extends Reader {
        C2891a() {
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    }

    /* renamed from: M */
    private String m16905M() {
        return " at path " + mo16907I();
    }

    /* renamed from: j0 */
    private void m16893j0(EnumC2794b enumC2794b) {
        if (mo16897X() == enumC2794b) {
            return;
        }
        throw new IllegalStateException("Expected " + enumC2794b + " but was " + mo16897X() + m16905M());
    }

    /* renamed from: k0 */
    private Object m16892k0() {
        return this.f12358s[this.f12359t - 1];
    }

    /* renamed from: l0 */
    private Object m16891l0() {
        Object[] objArr = this.f12358s;
        int i = this.f12359t - 1;
        this.f12359t = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    /* renamed from: n0 */
    private void m16889n0(Object obj) {
        int i = this.f12359t;
        Object[] objArr = this.f12358s;
        if (i == objArr.length) {
            Object[] objArr2 = new Object[i * 2];
            int[] iArr = new int[i * 2];
            String[] strArr = new String[i * 2];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.f12361v, 0, iArr, 0, this.f12359t);
            System.arraycopy(this.f12360u, 0, strArr, 0, this.f12359t);
            this.f12358s = objArr2;
            this.f12361v = iArr;
            this.f12360u = strArr;
        }
        Object[] objArr3 = this.f12358s;
        int i2 = this.f12359t;
        this.f12359t = i2 + 1;
        objArr3[i2] = obj;
    }

    @Override // p063c.p120j.p189c.p190a0.C2792a
    /* renamed from: F */
    public void mo16909F() {
        m16893j0(EnumC2794b.END_ARRAY);
        m16891l0();
        m16891l0();
        int i = this.f12359t;
        if (i > 0) {
            int[] iArr = this.f12361v;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // p063c.p120j.p189c.p190a0.C2792a
    /* renamed from: G */
    public void mo16908G() {
        m16893j0(EnumC2794b.END_OBJECT);
        m16891l0();
        m16891l0();
        int i = this.f12359t;
        if (i > 0) {
            int[] iArr = this.f12361v;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // p063c.p120j.p189c.p190a0.C2792a
    /* renamed from: I */
    public String mo16907I() {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i = 0;
        while (i < this.f12359t) {
            Object[] objArr = this.f12358s;
            if (objArr[i] instanceof C2816i) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('[');
                    sb.append(this.f12361v[i]);
                    sb.append(']');
                }
            } else if (objArr[i] instanceof C2822o) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('.');
                    String[] strArr = this.f12360u;
                    if (strArr[i] != null) {
                        sb.append(strArr[i]);
                    }
                }
            }
            i++;
        }
        return sb.toString();
    }

    @Override // p063c.p120j.p189c.p190a0.C2792a
    /* renamed from: J */
    public boolean mo16906J() {
        EnumC2794b mo16897X = mo16897X();
        return (mo16897X == EnumC2794b.END_OBJECT || mo16897X == EnumC2794b.END_ARRAY) ? false : true;
    }

    @Override // p063c.p120j.p189c.p190a0.C2792a
    /* renamed from: N */
    public boolean mo16904N() {
        m16893j0(EnumC2794b.BOOLEAN);
        boolean m17007i = ((C2824q) m16891l0()).m17007i();
        int i = this.f12359t;
        if (i > 0) {
            int[] iArr = this.f12361v;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return m17007i;
    }

    @Override // p063c.p120j.p189c.p190a0.C2792a
    /* renamed from: O */
    public double mo16903O() {
        EnumC2794b mo16897X = mo16897X();
        EnumC2794b enumC2794b = EnumC2794b.NUMBER;
        if (mo16897X != enumC2794b && mo16897X != EnumC2794b.STRING) {
            throw new IllegalStateException("Expected " + enumC2794b + " but was " + mo16897X + m16905M());
        }
        double m17005k = ((C2824q) m16892k0()).m17005k();
        if (!m17094K() && (Double.isNaN(m17005k) || Double.isInfinite(m17005k))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: " + m17005k);
        }
        m16891l0();
        int i = this.f12359t;
        if (i > 0) {
            int[] iArr = this.f12361v;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return m17005k;
    }

    @Override // p063c.p120j.p189c.p190a0.C2792a
    /* renamed from: P */
    public int mo16902P() {
        EnumC2794b mo16897X = mo16897X();
        EnumC2794b enumC2794b = EnumC2794b.NUMBER;
        if (mo16897X != enumC2794b && mo16897X != EnumC2794b.STRING) {
            throw new IllegalStateException("Expected " + enumC2794b + " but was " + mo16897X + m16905M());
        }
        int m17004l = ((C2824q) m16892k0()).m17004l();
        m16891l0();
        int i = this.f12359t;
        if (i > 0) {
            int[] iArr = this.f12361v;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return m17004l;
    }

    @Override // p063c.p120j.p189c.p190a0.C2792a
    /* renamed from: Q */
    public long mo16901Q() {
        EnumC2794b mo16897X = mo16897X();
        EnumC2794b enumC2794b = EnumC2794b.NUMBER;
        if (mo16897X != enumC2794b && mo16897X != EnumC2794b.STRING) {
            throw new IllegalStateException("Expected " + enumC2794b + " but was " + mo16897X + m16905M());
        }
        long m17003m = ((C2824q) m16892k0()).m17003m();
        m16891l0();
        int i = this.f12359t;
        if (i > 0) {
            int[] iArr = this.f12361v;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return m17003m;
    }

    @Override // p063c.p120j.p189c.p190a0.C2792a
    /* renamed from: R */
    public String mo16900R() {
        m16893j0(EnumC2794b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m16892k0()).next();
        String str = (String) entry.getKey();
        this.f12360u[this.f12359t - 1] = str;
        m16889n0(entry.getValue());
        return str;
    }

    @Override // p063c.p120j.p189c.p190a0.C2792a
    /* renamed from: T */
    public void mo16899T() {
        m16893j0(EnumC2794b.NULL);
        m16891l0();
        int i = this.f12359t;
        if (i > 0) {
            int[] iArr = this.f12361v;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // p063c.p120j.p189c.p190a0.C2792a
    /* renamed from: V */
    public String mo16898V() {
        EnumC2794b mo16897X = mo16897X();
        EnumC2794b enumC2794b = EnumC2794b.STRING;
        if (mo16897X == enumC2794b || mo16897X == EnumC2794b.NUMBER) {
            String m17001o = ((C2824q) m16891l0()).m17001o();
            int i = this.f12359t;
            if (i > 0) {
                int[] iArr = this.f12361v;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return m17001o;
        }
        throw new IllegalStateException("Expected " + enumC2794b + " but was " + mo16897X + m16905M());
    }

    @Override // p063c.p120j.p189c.p190a0.C2792a
    /* renamed from: X */
    public EnumC2794b mo16897X() {
        if (this.f12359t == 0) {
            return EnumC2794b.END_DOCUMENT;
        }
        Object m16892k0 = m16892k0();
        if (m16892k0 instanceof Iterator) {
            boolean z = this.f12358s[this.f12359t - 2] instanceof C2822o;
            Iterator it = (Iterator) m16892k0;
            if (!it.hasNext()) {
                return z ? EnumC2794b.END_OBJECT : EnumC2794b.END_ARRAY;
            } else if (z) {
                return EnumC2794b.NAME;
            } else {
                m16889n0(it.next());
                return mo16897X();
            }
        } else if (m16892k0 instanceof C2822o) {
            return EnumC2794b.BEGIN_OBJECT;
        } else {
            if (m16892k0 instanceof C2816i) {
                return EnumC2794b.BEGIN_ARRAY;
            }
            if (!(m16892k0 instanceof C2824q)) {
                if (m16892k0 instanceof C2821n) {
                    return EnumC2794b.NULL;
                }
                if (m16892k0 != f12357r) {
                    throw new AssertionError();
                }
                throw new IllegalStateException("JsonReader is closed");
            }
            C2824q c2824q = (C2824q) m16892k0;
            if (c2824q.m16996t()) {
                return EnumC2794b.STRING;
            }
            if (c2824q.m17000p()) {
                return EnumC2794b.BOOLEAN;
            }
            if (!c2824q.m16998r()) {
                throw new AssertionError();
            }
            return EnumC2794b.NUMBER;
        }
    }

    @Override // p063c.p120j.p189c.p190a0.C2792a
    /* renamed from: b */
    public void mo16896b() {
        m16893j0(EnumC2794b.BEGIN_ARRAY);
        m16889n0(((C2816i) m16892k0()).iterator());
        this.f12361v[this.f12359t - 1] = 0;
    }

    @Override // p063c.p120j.p189c.p190a0.C2792a, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f12358s = new Object[]{f12357r};
        this.f12359t = 1;
    }

    @Override // p063c.p120j.p189c.p190a0.C2792a
    /* renamed from: d */
    public void mo16895d() {
        m16893j0(EnumC2794b.BEGIN_OBJECT);
        m16889n0(((C2822o) m16892k0()).m17008j().iterator());
    }

    @Override // p063c.p120j.p189c.p190a0.C2792a
    /* renamed from: h0 */
    public void mo16894h0() {
        if (mo16897X() == EnumC2794b.NAME) {
            mo16900R();
            this.f12360u[this.f12359t - 2] = "null";
        } else {
            m16891l0();
            int i = this.f12359t;
            if (i > 0) {
                this.f12360u[i - 1] = "null";
            }
        }
        int i2 = this.f12359t;
        if (i2 > 0) {
            int[] iArr = this.f12361v;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    /* renamed from: m0 */
    public void m16890m0() {
        m16893j0(EnumC2794b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m16892k0()).next();
        m16889n0(entry.getValue());
        m16889n0(new C2824q((String) entry.getKey()));
    }

    @Override // p063c.p120j.p189c.p190a0.C2792a
    public String toString() {
        return C2890e.class.getSimpleName();
    }
}
