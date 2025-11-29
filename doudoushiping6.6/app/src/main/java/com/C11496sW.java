package com;

import java.math.BigInteger;

/* compiled from: ۢۖۢۢۢۖۖۖۢۖۢۢۢۢۢۢۖۢۖۢۖۢۢۖۢۖۖۖۖۖ */
/* renamed from: com.sW */
/* loaded from: classes6.dex */
public final class C11496sW extends AbstractC8512mz {

    /* renamed from: a */
    public final Object f39329a;

    public C11496sW(Boolean bool) {
        if (bool != null) {
            this.f39329a = bool;
            return;
        }
        throw null;
    }

    /* renamed from: a */
    public static boolean m33436a(C11496sW sWVar) {
        Object obj = sWVar.f39329a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    /* renamed from: b */
    public boolean m33435b() {
        Object obj = this.f39329a;
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(m33433d());
    }

    /* renamed from: c */
    public Number m33434c() {
        Object obj = this.f39329a;
        return obj instanceof String ? new C2404aX((String) this.f39329a) : (Number) obj;
    }

    /* renamed from: d */
    public String m33433d() {
        Object obj = this.f39329a;
        if (obj instanceof Number) {
            return m33434c().toString();
        }
        return obj instanceof Boolean ? ((Boolean) obj).toString() : (String) obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C11496sW.class != obj.getClass()) {
            return false;
        }
        C11496sW sWVar = (C11496sW) obj;
        if (this.f39329a == null) {
            return sWVar.f39329a == null;
        }
        if (m33436a(this) && m33436a(sWVar)) {
            return m33434c().longValue() == sWVar.m33434c().longValue();
        }
        if (!(this.f39329a instanceof Number) || !(sWVar.f39329a instanceof Number)) {
            return this.f39329a.equals(sWVar.f39329a);
        }
        double doubleValue = m33434c().doubleValue();
        double doubleValue2 = sWVar.m33434c().doubleValue();
        if (doubleValue != doubleValue2) {
            return Double.isNaN(doubleValue) && Double.isNaN(doubleValue2);
        }
        return true;
    }

    public int hashCode() {
        long doubleToLongBits;
        if (this.f39329a == null) {
            return 31;
        }
        if (m33436a(this)) {
            doubleToLongBits = m33434c().longValue();
        } else {
            Object obj = this.f39329a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            doubleToLongBits = Double.doubleToLongBits(m33434c().doubleValue());
        }
        return (int) ((doubleToLongBits >>> 32) ^ doubleToLongBits);
    }

    public C11496sW(Number number) {
        if (number != null) {
            this.f39329a = number;
            return;
        }
        throw null;
    }

    public C11496sW(String str) {
        if (str != null) {
            this.f39329a = str;
            return;
        }
        throw null;
    }
}
