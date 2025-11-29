package p063c.p118i.p187c;

import java.math.BigInteger;
import p063c.p118i.p187c.p190y.C2797a;
import p063c.p118i.p187c.p190y.C2821g;

/* renamed from: c.i.c.q */
/* loaded from: classes.dex */
public final class C2782q extends AbstractC2777l {

    /* renamed from: a */
    private static final Class<?>[] f12228a = {Integer.TYPE, Long.TYPE, Short.TYPE, Float.TYPE, Double.TYPE, Byte.TYPE, Boolean.TYPE, Character.TYPE, Integer.class, Long.class, Short.class, Float.class, Double.class, Byte.class, Boolean.class, Character.class};

    /* renamed from: b */
    private Object f12229b;

    public C2782q(Boolean bool) {
        mo9930u(bool);
    }

    public C2782q(Number number) {
        mo9930u(number);
    }

    public C2782q(String str) {
        mo9930u(str);
    }

    /* renamed from: q */
    private static boolean m13581q(C2782q c2782q) {
        Object obj = c2782q.f12229b;
        if (obj instanceof Number) {
            Number number = (Number) obj;
            return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
        }
        return false;
    }

    /* renamed from: s */
    private static boolean m13582s(Object obj) {
        if (obj instanceof String) {
            return true;
        }
        Class<?> cls = obj.getClass();
        for (Class<?> cls2 : f12228a) {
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
        if (obj == null || C2782q.class != obj.getClass()) {
            return false;
        }
        C2782q c2782q = (C2782q) obj;
        if (this.f12229b == null) {
            return c2782q.f12229b == null;
        } else if (m13581q(this) && m13581q(c2782q)) {
            return mo9925n().longValue() == c2782q.mo9925n().longValue();
        } else {
            Object obj2 = this.f12229b;
            if (!(obj2 instanceof Number) || !(c2782q.f12229b instanceof Number)) {
                return obj2.equals(c2782q.f12229b);
            }
            double doubleValue = mo9925n().doubleValue();
            double doubleValue2 = c2782q.mo9925n().doubleValue();
            if (doubleValue == doubleValue2) {
                return true;
            }
            return Double.isNaN(doubleValue) && Double.isNaN(doubleValue2);
        }
    }

    public int hashCode() {
        long doubleToLongBits;
        if (this.f12229b == null) {
            return 31;
        }
        if (m13581q(this)) {
            doubleToLongBits = mo9925n().longValue();
        } else {
            Object obj = this.f12229b;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            doubleToLongBits = Double.doubleToLongBits(mo9925n().doubleValue());
        }
        return (int) ((doubleToLongBits >>> 32) ^ doubleToLongBits);
    }

    /* renamed from: i */
    public boolean mo9920i() {
        return mo9927p() ? mo9921j().booleanValue() : Boolean.parseBoolean(mo9926o());
    }

    /* renamed from: j */
    Boolean mo9921j() {
        return (Boolean) this.f12229b;
    }

    /* renamed from: k */
    public double mo9922k() {
        return mo9928r() ? mo9925n().doubleValue() : Double.parseDouble(mo9926o());
    }

    /* renamed from: l */
    public int mo9923l() {
        return mo9928r() ? mo9925n().intValue() : Integer.parseInt(mo9926o());
    }

    /* renamed from: m */
    public long mo9924m() {
        return mo9928r() ? mo9925n().longValue() : Long.parseLong(mo9926o());
    }

    /* renamed from: n */
    public Number mo9925n() {
        Object obj = this.f12229b;
        return obj instanceof String ? new C2821g((String) this.f12229b) : (Number) obj;
    }

    /* renamed from: o */
    public String mo9926o() {
        return mo9928r() ? mo9925n().toString() : mo9927p() ? mo9921j().toString() : (String) this.f12229b;
    }

    /* renamed from: p */
    public boolean mo9927p() {
        return this.f12229b instanceof Boolean;
    }

    /* renamed from: r */
    public boolean mo9928r() {
        return this.f12229b instanceof Number;
    }

    /* renamed from: t */
    public boolean mo9929t() {
        return this.f12229b instanceof String;
    }

    /* renamed from: u */
    void mo9930u(Object obj) {
        if (obj instanceof Character) {
            obj = String.valueOf(((Character) obj).charValue());
        } else {
            C2797a.m13604a((obj instanceof Number) || m13582s(obj));
        }
        this.f12229b = obj;
    }
}
