package p063c.p118i.p187c.p190y.p191n;

import java.io.Reader;
import java.util.Iterator;
import java.util.Map;
import p063c.p118i.p187c.C2774i;
import p063c.p118i.p187c.C2779n;
import p063c.p118i.p187c.C2780o;
import p063c.p118i.p187c.C2782q;
import p063c.p118i.p187c.p188a0.C2750a;
import p063c.p118i.p187c.p188a0.EnumC2752b;

/* renamed from: c.i.c.y.n.e */
/* loaded from: classes.dex */
public final class C2848e extends C2750a {

    /* renamed from: q */
    private static final Reader f12322q = new C2849a();

    /* renamed from: r */
    private static final Object f12323r = new Object();

    /* renamed from: s */
    private Object[] f12324s;

    /* renamed from: t */
    private int f12325t;

    /* renamed from: u */
    private String[] f12326u;

    /* renamed from: v */
    private int[] f12327v;

    /* renamed from: c.i.c.y.n.e$a */
    /* loaded from: classes.dex */
    static class C2849a extends Reader {
        C2849a() {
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

    /* renamed from: K */
    private String m13715K() {
        return " at path " + mo9824G();
    }

    /* renamed from: h0 */
    private void m13716h0(EnumC2752b enumC2752b) {
        if (mo9835V() == enumC2752b) {
            return;
        }
        throw new IllegalStateException("Expected " + enumC2752b + " but was " + mo9835V() + m13715K());
    }

    /* renamed from: i0 */
    private Object m13717i0() {
        return this.f12324s[this.f12325t - 1];
    }

    /* renamed from: j0 */
    private Object m13718j0() {
        Object[] objArr = this.f12324s;
        int i = this.f12325t - 1;
        this.f12325t = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    /* renamed from: l0 */
    private void m13719l0(Object obj) {
        int i = this.f12325t;
        Object[] objArr = this.f12324s;
        if (i == objArr.length) {
            Object[] objArr2 = new Object[i * 2];
            int[] iArr = new int[i * 2];
            String[] strArr = new String[i * 2];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.f12327v, 0, iArr, 0, this.f12325t);
            System.arraycopy(this.f12326u, 0, strArr, 0, this.f12325t);
            this.f12324s = objArr2;
            this.f12327v = iArr;
            this.f12326u = strArr;
        }
        Object[] objArr3 = this.f12324s;
        int i2 = this.f12325t;
        this.f12325t = i2 + 1;
        objArr3[i2] = obj;
    }

    @Override // p063c.p118i.p187c.p188a0.C2750a
    /* renamed from: D */
    public void mo9822D() {
        m13716h0(EnumC2752b.END_ARRAY);
        m13718j0();
        m13718j0();
        int i = this.f12325t;
        if (i > 0) {
            int[] iArr = this.f12327v;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // p063c.p118i.p187c.p188a0.C2750a
    /* renamed from: E */
    public void mo9823E() {
        m13716h0(EnumC2752b.END_OBJECT);
        m13718j0();
        m13718j0();
        int i = this.f12325t;
        if (i > 0) {
            int[] iArr = this.f12327v;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // p063c.p118i.p187c.p188a0.C2750a
    /* renamed from: G */
    public String mo9824G() {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i = 0;
        while (i < this.f12325t) {
            Object[] objArr = this.f12324s;
            if (objArr[i] instanceof C2774i) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('[');
                    sb.append(this.f12327v[i]);
                    sb.append(']');
                }
            } else if (objArr[i] instanceof C2780o) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('.');
                    String[] strArr = this.f12326u;
                    if (strArr[i] != null) {
                        sb.append(strArr[i]);
                    }
                }
            }
            i++;
        }
        return sb.toString();
    }

    @Override // p063c.p118i.p187c.p188a0.C2750a
    /* renamed from: H */
    public boolean mo9825H() {
        EnumC2752b mo9835V = mo9835V();
        return (mo9835V == EnumC2752b.END_OBJECT || mo9835V == EnumC2752b.END_ARRAY) ? false : true;
    }

    @Override // p063c.p118i.p187c.p188a0.C2750a
    /* renamed from: L */
    public boolean mo9828L() {
        m13716h0(EnumC2752b.BOOLEAN);
        boolean mo9920i = ((C2782q) m13718j0()).mo9920i();
        int i = this.f12325t;
        if (i > 0) {
            int[] iArr = this.f12327v;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return mo9920i;
    }

    @Override // p063c.p118i.p187c.p188a0.C2750a
    /* renamed from: M */
    public double mo9829M() {
        EnumC2752b mo9835V = mo9835V();
        EnumC2752b enumC2752b = EnumC2752b.NUMBER;
        if (mo9835V != enumC2752b && mo9835V != EnumC2752b.STRING) {
            throw new IllegalStateException("Expected " + enumC2752b + " but was " + mo9835V + m13715K());
        }
        double mo9922k = ((C2782q) m13717i0()).mo9922k();
        if (!mo9826I() && (Double.isNaN(mo9922k) || Double.isInfinite(mo9922k))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: " + mo9922k);
        }
        m13718j0();
        int i = this.f12325t;
        if (i > 0) {
            int[] iArr = this.f12327v;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return mo9922k;
    }

    @Override // p063c.p118i.p187c.p188a0.C2750a
    /* renamed from: N */
    public int mo9830N() {
        EnumC2752b mo9835V = mo9835V();
        EnumC2752b enumC2752b = EnumC2752b.NUMBER;
        if (mo9835V != enumC2752b && mo9835V != EnumC2752b.STRING) {
            throw new IllegalStateException("Expected " + enumC2752b + " but was " + mo9835V + m13715K());
        }
        int mo9923l = ((C2782q) m13717i0()).mo9923l();
        m13718j0();
        int i = this.f12325t;
        if (i > 0) {
            int[] iArr = this.f12327v;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return mo9923l;
    }

    @Override // p063c.p118i.p187c.p188a0.C2750a
    /* renamed from: O */
    public long mo9831O() {
        EnumC2752b mo9835V = mo9835V();
        EnumC2752b enumC2752b = EnumC2752b.NUMBER;
        if (mo9835V != enumC2752b && mo9835V != EnumC2752b.STRING) {
            throw new IllegalStateException("Expected " + enumC2752b + " but was " + mo9835V + m13715K());
        }
        long mo9924m = ((C2782q) m13717i0()).mo9924m();
        m13718j0();
        int i = this.f12325t;
        if (i > 0) {
            int[] iArr = this.f12327v;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return mo9924m;
    }

    @Override // p063c.p118i.p187c.p188a0.C2750a
    /* renamed from: P */
    public String mo9832P() {
        m13716h0(EnumC2752b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m13717i0()).next();
        String str = (String) entry.getKey();
        this.f12326u[this.f12325t - 1] = str;
        m13719l0(entry.getValue());
        return str;
    }

    @Override // p063c.p118i.p187c.p188a0.C2750a
    /* renamed from: R */
    public void mo9833R() {
        m13716h0(EnumC2752b.NULL);
        m13718j0();
        int i = this.f12325t;
        if (i > 0) {
            int[] iArr = this.f12327v;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // p063c.p118i.p187c.p188a0.C2750a
    /* renamed from: T */
    public String mo9834T() {
        EnumC2752b mo9835V = mo9835V();
        EnumC2752b enumC2752b = EnumC2752b.STRING;
        if (mo9835V == enumC2752b || mo9835V == EnumC2752b.NUMBER) {
            String mo9926o = ((C2782q) m13718j0()).mo9926o();
            int i = this.f12325t;
            if (i > 0) {
                int[] iArr = this.f12327v;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return mo9926o;
        }
        throw new IllegalStateException("Expected " + enumC2752b + " but was " + mo9835V + m13715K());
    }

    @Override // p063c.p118i.p187c.p188a0.C2750a
    /* renamed from: V */
    public EnumC2752b mo9835V() {
        if (this.f12325t == 0) {
            return EnumC2752b.END_DOCUMENT;
        }
        Object m13717i0 = m13717i0();
        if (m13717i0 instanceof Iterator) {
            boolean z = this.f12324s[this.f12325t - 2] instanceof C2780o;
            Iterator it = (Iterator) m13717i0;
            if (!it.hasNext()) {
                return z ? EnumC2752b.END_OBJECT : EnumC2752b.END_ARRAY;
            } else if (z) {
                return EnumC2752b.NAME;
            } else {
                m13719l0(it.next());
                return mo9835V();
            }
        } else if (m13717i0 instanceof C2780o) {
            return EnumC2752b.BEGIN_OBJECT;
        } else {
            if (m13717i0 instanceof C2774i) {
                return EnumC2752b.BEGIN_ARRAY;
            }
            if (!(m13717i0 instanceof C2782q)) {
                if (m13717i0 instanceof C2779n) {
                    return EnumC2752b.NULL;
                }
                if (m13717i0 != f12323r) {
                    throw new AssertionError();
                }
                throw new IllegalStateException("JsonReader is closed");
            }
            C2782q c2782q = (C2782q) m13717i0;
            if (c2782q.mo9929t()) {
                return EnumC2752b.STRING;
            }
            if (c2782q.mo9927p()) {
                return EnumC2752b.BOOLEAN;
            }
            if (!c2782q.mo9928r()) {
                throw new AssertionError();
            }
            return EnumC2752b.NUMBER;
        }
    }

    @Override // p063c.p118i.p187c.p188a0.C2750a
    /* renamed from: b */
    public void mo9837b() {
        m13716h0(EnumC2752b.BEGIN_ARRAY);
        m13719l0(((C2774i) m13717i0()).iterator());
        this.f12327v[this.f12325t - 1] = 0;
    }

    @Override // p063c.p118i.p187c.p188a0.C2750a, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f12324s = new Object[]{f12323r};
        this.f12325t = 1;
    }

    @Override // p063c.p118i.p187c.p188a0.C2750a
    /* renamed from: d */
    public void mo9839d() {
        m13716h0(EnumC2752b.BEGIN_OBJECT);
        m13719l0(((C2780o) m13717i0()).mo9917j().iterator());
    }

    @Override // p063c.p118i.p187c.p188a0.C2750a
    /* renamed from: f0 */
    public void mo9840f0() {
        if (mo9835V() == EnumC2752b.NAME) {
            mo9832P();
            this.f12326u[this.f12325t - 2] = "null";
        } else {
            m13718j0();
            int i = this.f12325t;
            if (i > 0) {
                this.f12326u[i - 1] = "null";
            }
        }
        int i2 = this.f12325t;
        if (i2 > 0) {
            int[] iArr = this.f12327v;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    /* renamed from: k0 */
    public void mo10027k0() {
        m13716h0(EnumC2752b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m13717i0()).next();
        m13719l0(entry.getValue());
        m13719l0(new C2782q((String) entry.getKey()));
    }

    @Override // p063c.p118i.p187c.p188a0.C2750a
    public String toString() {
        return C2848e.class.getSimpleName();
    }
}
