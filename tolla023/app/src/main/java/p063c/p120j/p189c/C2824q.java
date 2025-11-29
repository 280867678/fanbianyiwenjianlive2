package p063c.p120j.p189c;

import java.math.BigInteger;
import p063c.p120j.p189c.p192y.C2839a;
import p063c.p120j.p189c.p192y.C2863g;

/* renamed from: c.j.c.q */
/* loaded from: classes.dex */
public final class C2824q extends AbstractC2819l {

    /* renamed from: a */
    private static final Class<?>[] f12262a = {Integer.TYPE, Long.TYPE, Short.TYPE, Float.TYPE, Double.TYPE, Byte.TYPE, Boolean.TYPE, Character.TYPE, Integer.class, Long.class, Short.class, Float.class, Double.class, Byte.class, Boolean.class, Character.class};

    /* renamed from: b */
    private Object f12263b;

    public C2824q(Boolean bool) {
        m16995u(bool);
    }

    public C2824q(Number number) {
        m16995u(number);
    }

    public C2824q(String str) {
        m16995u(str);
    }

    /* renamed from: q */
    private static boolean m16999q(C2824q c2824q) {
        Object obj = c2824q.f12263b;
        if (obj instanceof Number) {
            Number number = (Number) obj;
            return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
        }
        return false;
    }

    /* renamed from: s */
    private static boolean m16997s(Object obj) {
        if (obj instanceof String) {
            return true;
        }
        Class<?> cls = obj.getClass();
        for (Class<?> cls2 : f12262a) {
            if (cls2.isAssignableFrom(cls)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2824q.class != obj.getClass()) {
            return false;
        }
        C2824q c2824q = (C2824q) obj;
        if (this.f12263b == null) {
            return c2824q.f12263b == null;
        } else if (m16999q(this) && m16999q(c2824q)) {
            return m17002n().longValue() == c2824q.m17002n().longValue();
        } else {
            Object obj2 = this.f12263b;
            if (!(obj2 instanceof Number) || !(c2824q.f12263b instanceof Number)) {
                return obj2.equals(c2824q.f12263b);
            }
            double doubleValue = m17002n().doubleValue();
            double doubleValue2 = c2824q.m17002n().doubleValue();
            if (doubleValue == doubleValue2) {
                return true;
            }
            return Double.isNaN(doubleValue) && Double.isNaN(doubleValue2);
        }
    }

    public int hashCode() {
        long doubleToLongBits;
        if (this.f12263b == null) {
            return 31;
        }
        if (m16999q(this)) {
            doubleToLongBits = m17002n().longValue();
        } else {
            Object obj = this.f12263b;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            doubleToLongBits = Double.doubleToLongBits(m17002n().doubleValue());
        }
        return (int) ((doubleToLongBits >>> 32) ^ doubleToLongBits);
    }

    /* renamed from: i */
    public boolean m17007i() {
        return m17000p() ? m17006j().booleanValue() : Boolean.parseBoolean(m17001o());
    }

    /* renamed from: j */
    Boolean m17006j() {
        return (Boolean) this.f12263b;
    }

    /* renamed from: k */
    public double m17005k() {
        return m16998r() ? m17002n().doubleValue() : Double.parseDouble(m17001o());
    }

    /* renamed from: l */
    public int m17004l() {
        return m16998r() ? m17002n().intValue() : Integer.parseInt(m17001o());
    }

    /* renamed from: m */
    public long m17003m() {
        return m16998r() ? m17002n().longValue() : Long.parseLong(m17001o());
    }

    /* renamed from: n */
    public Number m17002n() {
        Object obj = this.f12263b;
        return obj instanceof String ? new C2863g((String) this.f12263b) : (Number) obj;
    }

    /* renamed from: o */
    public String m17001o() {
        return m16998r() ? m17002n().toString() : m17000p() ? m17006j().toString() : (String) this.f12263b;
    }

    /* renamed from: p */
    public boolean m17000p() {
        return this.f12263b instanceof Boolean;
    }

    /* renamed from: r */
    public boolean m16998r() {
        return this.f12263b instanceof Number;
    }

    /* renamed from: t */
    public boolean m16996t() {
        return this.f12263b instanceof String;
    }

    /* renamed from: u */
    void m16995u(Object obj) {
        if (obj instanceof Character) {
            obj = String.valueOf(((Character) obj).charValue());
        } else {
            C2839a.m16989a((obj instanceof Number) || m16997s(obj));
        }
        this.f12263b = obj;
    }
}
