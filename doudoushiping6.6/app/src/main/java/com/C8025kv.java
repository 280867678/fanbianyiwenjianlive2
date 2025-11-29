package com;

import com.amazonaws.services.p092s3.internal.Constants;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import kotlin.text.C19749ac;

/* compiled from: ۢۖۖۢۖۢۖۢۖۢۖۖۖۢۖۖۖۖۢۢۖۢۢۢۢۢۢۖۢۖ */
/* renamed from: com.kv */
/* loaded from: classes6.dex */
public final class C8025kv extends C4682fX {

    /* renamed from: u */
    public static final Object f26159u = new Object();

    /* renamed from: q */
    public Object[] f26160q;

    /* renamed from: r */
    public int f26161r;

    /* renamed from: s */
    public String[] f26162s;

    /* renamed from: t */
    public int[] f26163t;

    static {
        new C8024ku();
    }

    /* renamed from: r */
    private String m43589r() {
        StringBuilder a = C7565hQ.m44562a(" at path ");
        a.append(mo43591p());
        return a.toString();
    }

    @Override // com.C4682fX
    /* renamed from: A */
    public EnumC5175gF mo43601A() {
        if (this.f26161r == 0) {
            return EnumC5175gF.END_DOCUMENT;
        }
        Object E = m43599E();
        if (E instanceof Iterator) {
            boolean z = this.f26160q[this.f26161r - 2] instanceof C11464rr;
            Iterator it2 = (Iterator) E;
            if (!it2.hasNext()) {
                return z ? EnumC5175gF.END_OBJECT : EnumC5175gF.END_ARRAY;
            }
            if (z) {
                return EnumC5175gF.NAME;
            }
            m43596a(it2.next());
            return mo43601A();
        } else if (E instanceof C11464rr) {
            return EnumC5175gF.BEGIN_OBJECT;
        } else {
            if (E instanceof C8084mA) {
                return EnumC5175gF.BEGIN_ARRAY;
            }
            if (E instanceof C11496sW) {
                Object obj = ((C11496sW) E).f39329a;
                if (obj instanceof String) {
                    return EnumC5175gF.STRING;
                }
                if (obj instanceof Boolean) {
                    return EnumC5175gF.BOOLEAN;
                }
                if (obj instanceof Number) {
                    return EnumC5175gF.NUMBER;
                }
                throw new AssertionError();
            } else if (E instanceof C11372qE) {
                return EnumC5175gF.NULL;
            } else {
                if (E == f26159u) {
                    throw new IllegalStateException("JsonReader is closed");
                }
                throw new AssertionError();
            }
        }
    }

    @Override // com.C4682fX
    /* renamed from: D */
    public void mo43600D() {
        if (mo43601A() == EnumC5175gF.NAME) {
            mo43584w();
            this.f26162s[this.f26161r - 2] = Constants.f8361n;
        } else {
            m43598F();
            int i = this.f26161r;
            if (i > 0) {
                this.f26162s[i - 1] = Constants.f8361n;
            }
        }
        int i2 = this.f26161r;
        if (i2 > 0) {
            int[] iArr = this.f26163t;
            int i3 = i2 - 1;
            iArr[i3] = iArr[i3] + 1;
        }
    }

    /* renamed from: E */
    public final Object m43599E() {
        return this.f26160q[this.f26161r - 1];
    }

    /* renamed from: F */
    public final Object m43598F() {
        Object[] objArr = this.f26160q;
        int i = this.f26161r - 1;
        this.f26161r = i;
        Object obj = objArr[i];
        objArr[i] = null;
        return obj;
    }

    /* renamed from: a */
    public final void m43597a(EnumC5175gF gFVar) {
        if (mo43601A() != gFVar) {
            throw new IllegalStateException("Expected " + gFVar + " but was " + mo43601A() + m43589r());
        }
    }

    /* renamed from: a */
    public final void m43596a(Object obj) {
        int i = this.f26161r;
        Object[] objArr = this.f26160q;
        if (i == objArr.length) {
            int i2 = i * 2;
            this.f26160q = Arrays.copyOf(objArr, i2);
            this.f26163t = Arrays.copyOf(this.f26163t, i2);
            this.f26162s = (String[]) Arrays.copyOf(this.f26162s, i2);
        }
        Object[] objArr2 = this.f26160q;
        int i3 = this.f26161r;
        this.f26161r = i3 + 1;
        objArr2[i3] = obj;
    }

    @Override // com.C4682fX, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f26160q = new Object[]{f26159u};
        this.f26161r = 1;
    }

    @Override // com.C4682fX
    /* renamed from: j */
    public void mo43595j() {
        m43597a(EnumC5175gF.BEGIN_ARRAY);
        m43596a(((C8084mA) m43599E()).iterator());
        this.f26163t[this.f26161r - 1] = 0;
    }

    @Override // com.C4682fX
    /* renamed from: k */
    public void mo43594k() {
        m43597a(EnumC5175gF.BEGIN_OBJECT);
        m43596a(((C11464rr) m43599E()).f39215a.entrySet().iterator());
    }

    @Override // com.C4682fX
    /* renamed from: n */
    public void mo43593n() {
        m43597a(EnumC5175gF.END_ARRAY);
        m43598F();
        m43598F();
        int i = this.f26161r;
        if (i > 0) {
            int[] iArr = this.f26163t;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.C4682fX
    /* renamed from: o */
    public void mo43592o() {
        m43597a(EnumC5175gF.END_OBJECT);
        m43598F();
        m43598F();
        int i = this.f26161r;
        if (i > 0) {
            int[] iArr = this.f26163t;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.C4682fX
    /* renamed from: p */
    public String mo43591p() {
        StringBuilder sb = new StringBuilder();
        sb.append(C19749ac.f60352b);
        int i = 0;
        while (i < this.f26161r) {
            Object[] objArr = this.f26160q;
            if (objArr[i] instanceof C8084mA) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('[');
                    sb.append(this.f26163t[i]);
                    sb.append(']');
                }
            } else if (objArr[i] instanceof C11464rr) {
                i++;
                if (objArr[i] instanceof Iterator) {
                    sb.append('.');
                    String[] strArr = this.f26162s;
                    if (strArr[i] != null) {
                        sb.append(strArr[i]);
                    }
                }
            }
            i++;
        }
        return sb.toString();
    }

    @Override // com.C4682fX
    /* renamed from: q */
    public boolean mo43590q() {
        EnumC5175gF A = mo43601A();
        return (A == EnumC5175gF.END_OBJECT || A == EnumC5175gF.END_ARRAY) ? false : true;
    }

    @Override // com.C4682fX
    /* renamed from: s */
    public boolean mo43588s() {
        m43597a(EnumC5175gF.BOOLEAN);
        boolean b = ((C11496sW) m43598F()).m33435b();
        int i = this.f26161r;
        if (i > 0) {
            int[] iArr = this.f26163t;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
        return b;
    }

    @Override // com.C4682fX
    /* renamed from: t */
    public double mo43587t() {
        EnumC5175gF A = mo43601A();
        if (A == EnumC5175gF.NUMBER || A == EnumC5175gF.STRING) {
            C11496sW sWVar = (C11496sW) m43599E();
            double doubleValue = sWVar.f39329a instanceof Number ? sWVar.m33434c().doubleValue() : Double.parseDouble(sWVar.m33433d());
            if (this.f13628b || (!Double.isNaN(doubleValue) && !Double.isInfinite(doubleValue))) {
                m43598F();
                int i = this.f26161r;
                if (i > 0) {
                    int[] iArr = this.f26163t;
                    int i2 = i - 1;
                    iArr[i2] = iArr[i2] + 1;
                }
                return doubleValue;
            }
            throw new NumberFormatException("JSON forbids NaN and infinities: " + doubleValue);
        }
        StringBuilder a = C7565hQ.m44562a("Expected ");
        a.append(EnumC5175gF.NUMBER);
        a.append(" but was ");
        a.append(A);
        a.append(m43589r());
        throw new IllegalStateException(a.toString());
    }

    @Override // com.C4682fX
    public String toString() {
        return C8025kv.class.getSimpleName();
    }

    @Override // com.C4682fX
    /* renamed from: u */
    public int mo43586u() {
        EnumC5175gF A = mo43601A();
        if (A == EnumC5175gF.NUMBER || A == EnumC5175gF.STRING) {
            C11496sW sWVar = (C11496sW) m43599E();
            int intValue = sWVar.f39329a instanceof Number ? sWVar.m33434c().intValue() : Integer.parseInt(sWVar.m33433d());
            m43598F();
            int i = this.f26161r;
            if (i > 0) {
                int[] iArr = this.f26163t;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return intValue;
        }
        StringBuilder a = C7565hQ.m44562a("Expected ");
        a.append(EnumC5175gF.NUMBER);
        a.append(" but was ");
        a.append(A);
        a.append(m43589r());
        throw new IllegalStateException(a.toString());
    }

    @Override // com.C4682fX
    /* renamed from: v */
    public long mo43585v() {
        EnumC5175gF A = mo43601A();
        if (A == EnumC5175gF.NUMBER || A == EnumC5175gF.STRING) {
            C11496sW sWVar = (C11496sW) m43599E();
            long longValue = sWVar.f39329a instanceof Number ? sWVar.m33434c().longValue() : Long.parseLong(sWVar.m33433d());
            m43598F();
            int i = this.f26161r;
            if (i > 0) {
                int[] iArr = this.f26163t;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return longValue;
        }
        StringBuilder a = C7565hQ.m44562a("Expected ");
        a.append(EnumC5175gF.NUMBER);
        a.append(" but was ");
        a.append(A);
        a.append(m43589r());
        throw new IllegalStateException(a.toString());
    }

    @Override // com.C4682fX
    /* renamed from: w */
    public String mo43584w() {
        m43597a(EnumC5175gF.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m43599E()).next();
        String str = (String) entry.getKey();
        this.f26162s[this.f26161r - 1] = str;
        m43596a(entry.getValue());
        return str;
    }

    @Override // com.C4682fX
    /* renamed from: x */
    public void mo43583x() {
        m43597a(EnumC5175gF.NULL);
        m43598F();
        int i = this.f26161r;
        if (i > 0) {
            int[] iArr = this.f26163t;
            int i2 = i - 1;
            iArr[i2] = iArr[i2] + 1;
        }
    }

    @Override // com.C4682fX
    /* renamed from: y */
    public String mo43582y() {
        EnumC5175gF A = mo43601A();
        if (A == EnumC5175gF.STRING || A == EnumC5175gF.NUMBER) {
            String d = ((C11496sW) m43598F()).m33433d();
            int i = this.f26161r;
            if (i > 0) {
                int[] iArr = this.f26163t;
                int i2 = i - 1;
                iArr[i2] = iArr[i2] + 1;
            }
            return d;
        }
        StringBuilder a = C7565hQ.m44562a("Expected ");
        a.append(EnumC5175gF.STRING);
        a.append(" but was ");
        a.append(A);
        a.append(m43589r());
        throw new IllegalStateException(a.toString());
    }
}
