package p063c.p118i.p187c;

import java.math.BigInteger;
import p063c.p118i.p187c.p190y.C2815a;
import p063c.p118i.p187c.p190y.C2839g;

/* renamed from: c.i.c.q */
/* loaded from: classes.dex */
public final class C2800q extends AbstractC2795l {

    /* renamed from: a */
    private static final Class<?>[] f12234a = {Integer.TYPE, Long.TYPE, Short.TYPE, Float.TYPE, Double.TYPE, Byte.TYPE, Boolean.TYPE, Character.TYPE, Integer.class, Long.class, Short.class, Float.class, Double.class, Byte.class, Boolean.class, Character.class};

    /* renamed from: b */
    private Object f12235b;

    public C2800q(Boolean bool) {
        m15988u(bool);
    }

    public C2800q(Number number) {
        m15988u(number);
    }

    public C2800q(String str) {
        m15988u(str);
    }

    /* renamed from: q */
    private static boolean m15992q(C2800q c2800q) {
        Object obj = c2800q.f12235b;
        if (obj instanceof Number) {
            Number number = (Number) obj;
            return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
        }
        return false;
    }

    /* renamed from: s */
    private static boolean m15990s(Object obj) {
        if (obj instanceof String) {
            return true;
        }
        Class<?> cls = obj.getClass();
        for (Class<?> cls2 : f12234a) {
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
        if (obj == null || C2800q.class != obj.getClass()) {
            return false;
        }
        C2800q c2800q = (C2800q) obj;
        if (this.f12235b == null) {
            return c2800q.f12235b == null;
        } else if (m15992q(this) && m15992q(c2800q)) {
            return m15995n().longValue() == c2800q.m15995n().longValue();
        } else {
            Object obj2 = this.f12235b;
            if (!(obj2 instanceof Number) || !(c2800q.f12235b instanceof Number)) {
                return obj2.equals(c2800q.f12235b);
            }
            double doubleValue = m15995n().doubleValue();
            double doubleValue2 = c2800q.m15995n().doubleValue();
            if (doubleValue == doubleValue2) {
                return true;
            }
            return Double.isNaN(doubleValue) && Double.isNaN(doubleValue2);
        }
    }

    public int hashCode() {
        long doubleToLongBits;
        if (this.f12235b == null) {
            return 31;
        }
        if (m15992q(this)) {
            doubleToLongBits = m15995n().longValue();
        } else {
            Object obj = this.f12235b;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            doubleToLongBits = Double.doubleToLongBits(m15995n().doubleValue());
        }
        return (int) ((doubleToLongBits >>> 32) ^ doubleToLongBits);
    }

    /* renamed from: i */
    public boolean m16000i() {
        return m15993p() ? m15999j().booleanValue() : Boolean.parseBoolean(m15994o());
    }

    /* renamed from: j */
    Boolean m15999j() {
        return (Boolean) this.f12235b;
    }

    /* renamed from: k */
    public double m15998k() {
        return m15991r() ? m15995n().doubleValue() : Double.parseDouble(m15994o());
    }

    /* renamed from: l */
    public int m15997l() {
        return m15991r() ? m15995n().intValue() : Integer.parseInt(m15994o());
    }

    /* renamed from: m */
    public long m15996m() {
        return m15991r() ? m15995n().longValue() : Long.parseLong(m15994o());
    }

    /* renamed from: n */
    public Number m15995n() {
        Object obj = this.f12235b;
        return obj instanceof String ? new C2839g((String) this.f12235b) : (Number) obj;
    }

    /* renamed from: o */
    public String m15994o() {
        return m15991r() ? m15995n().toString() : m15993p() ? m15999j().toString() : (String) this.f12235b;
    }

    /* renamed from: p */
    public boolean m15993p() {
        return this.f12235b instanceof Boolean;
    }

    /* renamed from: r */
    public boolean m15991r() {
        return this.f12235b instanceof Number;
    }

    /* renamed from: t */
    public boolean m15989t() {
        return this.f12235b instanceof String;
    }

    /* renamed from: u */
    void m15988u(Object obj) {
        if (obj instanceof Character) {
            obj = String.valueOf(((Character) obj).charValue());
        } else {
            C2815a.m15982a((obj instanceof Number) || m15990s(obj));
        }
        this.f12235b = obj;
    }
}
