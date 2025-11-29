package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.a;
import java.math.BigDecimal;
import java.math.BigInteger;

/* compiled from: JsonPrimitive.java */
/* loaded from: classes.dex */
public final class o extends k {

    /* renamed from: b  reason: collision with root package name */
    private static final Class<?>[] f7295b = {Integer.TYPE, Long.TYPE, Short.TYPE, Float.TYPE, Double.TYPE, Byte.TYPE, Boolean.TYPE, Character.TYPE, Integer.class, Long.class, Short.class, Float.class, Double.class, Byte.class, Boolean.class, Character.class};

    /* renamed from: a  reason: collision with root package name */
    private Object f7296a;

    public o(Boolean bool) {
        a(bool);
    }

    @Override // com.google.gson.k
    public o a() {
        return this;
    }

    @Override // com.google.gson.k
    public BigDecimal b() {
        Object obj = this.f7296a;
        return obj instanceof BigDecimal ? (BigDecimal) obj : new BigDecimal(obj.toString());
    }

    @Override // com.google.gson.k
    public BigInteger c() {
        Object obj = this.f7296a;
        return obj instanceof BigInteger ? (BigInteger) obj : new BigInteger(obj.toString());
    }

    @Override // com.google.gson.k
    public boolean d() {
        if (w()) {
            return e().booleanValue();
        }
        return Boolean.parseBoolean(r());
    }

    @Override // com.google.gson.k
    Boolean e() {
        return (Boolean) this.f7296a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        if (this.f7296a == null) {
            return oVar.f7296a == null;
        }
        if (a(this) && a(oVar)) {
            return p().longValue() == oVar.p().longValue();
        }
        if (!(this.f7296a instanceof Number) || !(oVar.f7296a instanceof Number)) {
            return this.f7296a.equals(oVar.f7296a);
        }
        double doubleValue = p().doubleValue();
        double doubleValue2 = oVar.p().doubleValue();
        if (doubleValue != doubleValue2) {
            return Double.isNaN(doubleValue) && Double.isNaN(doubleValue2);
        }
        return true;
    }

    @Override // com.google.gson.k
    public byte f() {
        return x() ? p().byteValue() : Byte.parseByte(r());
    }

    @Override // com.google.gson.k
    public char g() {
        return r().charAt(0);
    }

    @Override // com.google.gson.k
    public double h() {
        return x() ? p().doubleValue() : Double.parseDouble(r());
    }

    public int hashCode() {
        long doubleToLongBits;
        if (this.f7296a == null) {
            return 31;
        }
        if (a(this)) {
            doubleToLongBits = p().longValue();
        } else {
            Object obj = this.f7296a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            doubleToLongBits = Double.doubleToLongBits(p().doubleValue());
        }
        return (int) ((doubleToLongBits >>> 32) ^ doubleToLongBits);
    }

    @Override // com.google.gson.k
    public float i() {
        return x() ? p().floatValue() : Float.parseFloat(r());
    }

    @Override // com.google.gson.k
    public int j() {
        return x() ? p().intValue() : Integer.parseInt(r());
    }

    @Override // com.google.gson.k
    public long o() {
        return x() ? p().longValue() : Long.parseLong(r());
    }

    @Override // com.google.gson.k
    public Number p() {
        Object obj = this.f7296a;
        return obj instanceof String ? new LazilyParsedNumber((String) obj) : (Number) obj;
    }

    @Override // com.google.gson.k
    public short q() {
        return x() ? p().shortValue() : Short.parseShort(r());
    }

    @Override // com.google.gson.k
    public String r() {
        if (x()) {
            return p().toString();
        }
        if (w()) {
            return e().toString();
        }
        return (String) this.f7296a;
    }

    public boolean w() {
        return this.f7296a instanceof Boolean;
    }

    public boolean x() {
        return this.f7296a instanceof Number;
    }

    public boolean y() {
        return this.f7296a instanceof String;
    }

    private static boolean b(Object obj) {
        if (obj instanceof String) {
            return true;
        }
        Class<?> cls = obj.getClass();
        for (Class<?> cls2 : f7295b) {
            if (cls2.isAssignableFrom(cls)) {
                return true;
            }
        }
        return false;
    }

    void a(Object obj) {
        if (obj instanceof Character) {
            this.f7296a = String.valueOf(((Character) obj).charValue());
            return;
        }
        a.a((obj instanceof Number) || b(obj));
        this.f7296a = obj;
    }

    public o(Number number) {
        a(number);
    }

    public o(String str) {
        a(str);
    }

    public o(Character ch) {
        a(ch);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(Object obj) {
        a(obj);
    }

    private static boolean a(o oVar) {
        Object obj = oVar.f7296a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }
}
