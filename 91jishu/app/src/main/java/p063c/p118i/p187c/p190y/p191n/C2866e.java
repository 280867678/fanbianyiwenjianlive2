package p063c.p118i.p187c.p190y.p191n;

import java.io.Reader;
import java.util.Iterator;
import java.util.Map;
import p063c.p118i.p187c.C2792i;
import p063c.p118i.p187c.C2797n;
import p063c.p118i.p187c.C2798o;
import p063c.p118i.p187c.C2800q;
import p063c.p118i.p187c.p188a0.C2768a;
import p063c.p118i.p187c.p188a0.EnumC2770b;

/* renamed from: c.i.c.y.n.e */
/* loaded from: classes.dex */
public final class C2866e extends C2768a {

    /* renamed from: q */
    private static final Reader f12328q = new C2867a();

    /* renamed from: r */
    private static final Object f12329r = new Object();

    /* renamed from: s */
    private Object[] f12330s;

    /* renamed from: t */
    private int f12331t;

    /* renamed from: u */
    private String[] f12332u;

    /* renamed from: v */
    private int[] f12333v;

    /* renamed from: c.i.c.y.n.e$a */
    /* loaded from: classes.dex */
    static class C2867a extends Reader {
        C2867a() {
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
    private String m15898K() {
        return " at path " + mo15900G();
    }

    /* renamed from: h0 */
    private void m15886h0(EnumC2770b enumC2770b) {
        if (mo15890V() == enumC2770b) {
            return;
        }
        throw new IllegalStateException("Expected " + enumC2770b + " but was " + mo15890V() + m15898K());
    }

    /* renamed from: i0 */
    private Object m15885i0() {
        return this.f12330s[this.f12331t - 1];
    }

    /* renamed from: j0 */
    private Object m15884j0() {
        Object[] objArr = this.f12330s;
        int i = this.f12331t - 1;
        this.f12331t = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    /* renamed from: l0 */
    private void m15882l0(Object obj) {
        int i = this.f12331t;
        Object[] objArr = this.f12330s;
        if (i == objArr.length) {
            Object[] objArr2 = new Object[i * 2];
            int[] iArr = new int[i * 2];
            String[] strArr = new String[i * 2];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.f12333v, 0, iArr, 0, this.f12331t);
            System.arraycopy(this.f12332u, 0, strArr, 0, this.f12331t);
            this.f12330s = objArr2;
            this.f12333v = iArr;
            this.f12332u = strArr;
        }
        Object[] objArr3 = this.f12330s;
        int i2 = this.f12331t;
        this.f12331t = i2 + 1;
        objArr3[i2] = obj;
    }

    @Override // p063c.p118i.p187c.p188a0.C2768a
    /* renamed from: D */
    public void mo15902D() {
        m15886h0(EnumC2770b.END_ARRAY);
        m15884j0();
        m15884j0();
        int i = this.f12331t;
        if (i > 0) {
            int[] iArr = this.f12333v;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // p063c.p118i.p187c.p188a0.C2768a
    /* renamed from: E */
    public void mo15901E() {
        m15886h0(EnumC2770b.END_OBJECT);
        m15884j0();
        m15884j0();
        int i = this.f12331t;
        if (i > 0) {
            int[] iArr = this.f12333v;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // p063c.p118i.p187c.p188a0.C2768a
    /* renamed from: G */
    public String mo15900G() {
        StringBuilder sb = new StringBuilder();
        sb.append('$');
        int i = 0;
        while (i < this.f12331t) {
            Object[] objArr = this.f12330s;
            if (objArr[i] instanceof C2792i) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('[');
                    sb.append(this.f12333v[i]);
                    sb.append(']');
                }
            } else if (objArr[i] instanceof C2798o) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('.');
                    String[] strArr = this.f12332u;
                    if (strArr[i] != null) {
                        sb.append(strArr[i]);
                    }
                }
            }
            i++;
        }
        return sb.toString();
    }

    @Override // p063c.p118i.p187c.p188a0.C2768a
    /* renamed from: H */
    public boolean mo15899H() {
        EnumC2770b mo15890V = mo15890V();
        return (mo15890V == EnumC2770b.END_OBJECT || mo15890V == EnumC2770b.END_ARRAY) ? false : true;
    }

    @Override // p063c.p118i.p187c.p188a0.C2768a
    /* renamed from: L */
    public boolean mo15897L() {
        m15886h0(EnumC2770b.BOOLEAN);
        boolean m16000i = ((C2800q) m15884j0()).m16000i();
        int i = this.f12331t;
        if (i > 0) {
            int[] iArr = this.f12333v;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return m16000i;
    }

    @Override // p063c.p118i.p187c.p188a0.C2768a
    /* renamed from: M */
    public double mo15896M() {
        EnumC2770b mo15890V = mo15890V();
        EnumC2770b enumC2770b = EnumC2770b.NUMBER;
        if (mo15890V != enumC2770b && mo15890V != EnumC2770b.STRING) {
            throw new IllegalStateException("Expected " + enumC2770b + " but was " + mo15890V + m15898K());
        }
        double m15998k = ((C2800q) m15885i0()).m15998k();
        if (!m16087I() && (Double.isNaN(m15998k) || Double.isInfinite(m15998k))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: " + m15998k);
        }
        m15884j0();
        int i = this.f12331t;
        if (i > 0) {
            int[] iArr = this.f12333v;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return m15998k;
    }

    @Override // p063c.p118i.p187c.p188a0.C2768a
    /* renamed from: N */
    public int mo15895N() {
        EnumC2770b mo15890V = mo15890V();
        EnumC2770b enumC2770b = EnumC2770b.NUMBER;
        if (mo15890V != enumC2770b && mo15890V != EnumC2770b.STRING) {
            throw new IllegalStateException("Expected " + enumC2770b + " but was " + mo15890V + m15898K());
        }
        int m15997l = ((C2800q) m15885i0()).m15997l();
        m15884j0();
        int i = this.f12331t;
        if (i > 0) {
            int[] iArr = this.f12333v;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return m15997l;
    }

    @Override // p063c.p118i.p187c.p188a0.C2768a
    /* renamed from: O */
    public long mo15894O() {
        EnumC2770b mo15890V = mo15890V();
        EnumC2770b enumC2770b = EnumC2770b.NUMBER;
        if (mo15890V != enumC2770b && mo15890V != EnumC2770b.STRING) {
            throw new IllegalStateException("Expected " + enumC2770b + " but was " + mo15890V + m15898K());
        }
        long m15996m = ((C2800q) m15885i0()).m15996m();
        m15884j0();
        int i = this.f12331t;
        if (i > 0) {
            int[] iArr = this.f12333v;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return m15996m;
    }

    @Override // p063c.p118i.p187c.p188a0.C2768a
    /* renamed from: P */
    public String mo15893P() {
        m15886h0(EnumC2770b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m15885i0()).next();
        String str = (String) entry.getKey();
        this.f12332u[this.f12331t - 1] = str;
        m15882l0(entry.getValue());
        return str;
    }

    @Override // p063c.p118i.p187c.p188a0.C2768a
    /* renamed from: R */
    public void mo15892R() {
        m15886h0(EnumC2770b.NULL);
        m15884j0();
        int i = this.f12331t;
        if (i > 0) {
            int[] iArr = this.f12333v;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // p063c.p118i.p187c.p188a0.C2768a
    /* renamed from: T */
    public String mo15891T() {
        EnumC2770b mo15890V = mo15890V();
        EnumC2770b enumC2770b = EnumC2770b.STRING;
        if (mo15890V == enumC2770b || mo15890V == EnumC2770b.NUMBER) {
            String m15994o = ((C2800q) m15884j0()).m15994o();
            int i = this.f12331t;
            if (i > 0) {
                int[] iArr = this.f12333v;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return m15994o;
        }
        throw new IllegalStateException("Expected " + enumC2770b + " but was " + mo15890V + m15898K());
    }

    @Override // p063c.p118i.p187c.p188a0.C2768a
    /* renamed from: V */
    public EnumC2770b mo15890V() {
        if (this.f12331t == 0) {
            return EnumC2770b.END_DOCUMENT;
        }
        Object m15885i0 = m15885i0();
        if (m15885i0 instanceof Iterator) {
            boolean z = this.f12330s[this.f12331t - 2] instanceof C2798o;
            Iterator it = (Iterator) m15885i0;
            if (!it.hasNext()) {
                return z ? EnumC2770b.END_OBJECT : EnumC2770b.END_ARRAY;
            } else if (z) {
                return EnumC2770b.NAME;
            } else {
                m15882l0(it.next());
                return mo15890V();
            }
        } else if (m15885i0 instanceof C2798o) {
            return EnumC2770b.BEGIN_OBJECT;
        } else {
            if (m15885i0 instanceof C2792i) {
                return EnumC2770b.BEGIN_ARRAY;
            }
            if (!(m15885i0 instanceof C2800q)) {
                if (m15885i0 instanceof C2797n) {
                    return EnumC2770b.NULL;
                }
                if (m15885i0 != f12329r) {
                    throw new AssertionError();
                }
                throw new IllegalStateException("JsonReader is closed");
            }
            C2800q c2800q = (C2800q) m15885i0;
            if (c2800q.m15989t()) {
                return EnumC2770b.STRING;
            }
            if (c2800q.m15993p()) {
                return EnumC2770b.BOOLEAN;
            }
            if (!c2800q.m15991r()) {
                throw new AssertionError();
            }
            return EnumC2770b.NUMBER;
        }
    }

    @Override // p063c.p118i.p187c.p188a0.C2768a
    /* renamed from: b */
    public void mo15889b() {
        m15886h0(EnumC2770b.BEGIN_ARRAY);
        m15882l0(((C2792i) m15885i0()).iterator());
        this.f12333v[this.f12331t - 1] = 0;
    }

    @Override // p063c.p118i.p187c.p188a0.C2768a, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f12330s = new Object[]{f12329r};
        this.f12331t = 1;
    }

    @Override // p063c.p118i.p187c.p188a0.C2768a
    /* renamed from: d */
    public void mo15888d() {
        m15886h0(EnumC2770b.BEGIN_OBJECT);
        m15882l0(((C2798o) m15885i0()).m16001j().iterator());
    }

    @Override // p063c.p118i.p187c.p188a0.C2768a
    /* renamed from: f0 */
    public void mo15887f0() {
        if (mo15890V() == EnumC2770b.NAME) {
            mo15893P();
            this.f12332u[this.f12331t - 2] = "null";
        } else {
            m15884j0();
            int i = this.f12331t;
            if (i > 0) {
                this.f12332u[i - 1] = "null";
            }
        }
        int i2 = this.f12331t;
        if (i2 > 0) {
            int[] iArr = this.f12333v;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    /* renamed from: k0 */
    public void m15883k0() {
        m15886h0(EnumC2770b.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m15885i0()).next();
        m15882l0(entry.getValue());
        m15882l0(new C2800q((String) entry.getKey()));
    }

    @Override // p063c.p118i.p187c.p188a0.C2768a
    public String toString() {
        return C2866e.class.getSimpleName();
    }
}
