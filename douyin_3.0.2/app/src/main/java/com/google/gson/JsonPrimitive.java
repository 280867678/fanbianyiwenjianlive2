package com.google.gson;

import com.google.gson.internal.C$Gson$Preconditions;
import com.google.gson.internal.LazilyParsedNumber;
import java.math.BigDecimal;
import java.math.BigInteger;

/* renamed from: com.google.gson.o */
/* loaded from: classes.dex */
public final class JsonPrimitive extends JsonElement {

    /* renamed from: a */
    private static final Class<?>[] f23560a = {Integer.TYPE, Long.TYPE, Short.TYPE, Float.TYPE, Double.TYPE, Byte.TYPE, Boolean.TYPE, Character.TYPE, Integer.class, Long.class, Short.class, Float.class, Double.class, Byte.class, Boolean.class, Character.class};

    /* renamed from: b */
    private Object f23561b;

    /* renamed from: a */
    public JsonPrimitive mo13502o() {
        return this;
    }

    public JsonPrimitive(Boolean bool) {
        m13517a(bool);
    }

    public JsonPrimitive(Number number) {
        m13517a(number);
    }

    public JsonPrimitive(String str) {
        m13517a(str);
    }

    public JsonPrimitive(Character ch) {
        m13517a(ch);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JsonPrimitive(Object obj) {
        m13517a(obj);
    }

    /* renamed from: a */
    void m13517a(Object obj) {
        if (obj instanceof Character) {
            this.f23561b = String.valueOf(((Character) obj).charValue());
            return;
        }
        C$Gson$Preconditions.m13729a((obj instanceof Number) || m13515b(obj));
        this.f23561b = obj;
    }

    /* renamed from: b */
    public boolean m13516b() {
        return this.f23561b instanceof Boolean;
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: x */
    Boolean mo13501x() {
        return (Boolean) this.f23561b;
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: n */
    public boolean mo13503n() {
        if (m13516b()) {
            return mo13501x().booleanValue();
        }
        return Boolean.parseBoolean(mo13513d());
    }

    /* renamed from: y */
    public boolean m13500y() {
        return this.f23561b instanceof Number;
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: c */
    public Number mo13514c() {
        Object obj = this.f23561b;
        return obj instanceof String ? new LazilyParsedNumber((String) obj) : (Number) obj;
    }

    /* renamed from: z */
    public boolean m13499z() {
        return this.f23561b instanceof String;
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: d */
    public String mo13513d() {
        if (m13500y()) {
            return mo13514c().toString();
        }
        if (m13516b()) {
            return mo13501x().toString();
        }
        return (String) this.f23561b;
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: e */
    public double mo13512e() {
        return m13500y() ? mo13514c().doubleValue() : Double.parseDouble(mo13513d());
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: f */
    public BigDecimal mo13511f() {
        Object obj = this.f23561b;
        return obj instanceof BigDecimal ? (BigDecimal) obj : new BigDecimal(obj.toString());
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: g */
    public BigInteger mo13510g() {
        Object obj = this.f23561b;
        return obj instanceof BigInteger ? (BigInteger) obj : new BigInteger(obj.toString());
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: h */
    public float mo13509h() {
        return m13500y() ? mo13514c().floatValue() : Float.parseFloat(mo13513d());
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: i */
    public long mo13508i() {
        return m13500y() ? mo13514c().longValue() : Long.parseLong(mo13513d());
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: m */
    public short mo13504m() {
        return m13500y() ? mo13514c().shortValue() : Short.parseShort(mo13513d());
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: j */
    public int mo13507j() {
        return m13500y() ? mo13514c().intValue() : Integer.parseInt(mo13513d());
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: k */
    public byte mo13506k() {
        return m13500y() ? mo13514c().byteValue() : Byte.parseByte(mo13513d());
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: l */
    public char mo13505l() {
        return mo13513d().charAt(0);
    }

    /* renamed from: b */
    private static boolean m13515b(Object obj) {
        if (obj instanceof String) {
            return true;
        }
        Class<?> cls = obj.getClass();
        for (Class<?> cls2 : f23560a) {
            if (cls2.isAssignableFrom(cls)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f23561b == null) {
            return 31;
        }
        if (m13518a(this)) {
            long longValue = mo13514c().longValue();
            return (int) ((longValue >>> 32) ^ longValue);
        }
        Object obj = this.f23561b;
        if (!(obj instanceof Number)) {
            return obj.hashCode();
        }
        long doubleToLongBits = Double.doubleToLongBits(mo13514c().doubleValue());
        return (int) ((doubleToLongBits >>> 32) ^ doubleToLongBits);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        JsonPrimitive oVar = (JsonPrimitive) obj;
        if (this.f23561b == null) {
            return oVar.f23561b == null;
        }
        if (m13518a(this) && m13518a(oVar)) {
            return mo13514c().longValue() == oVar.mo13514c().longValue();
        }
        if (!(this.f23561b instanceof Number) || !(oVar.f23561b instanceof Number)) {
            return this.f23561b.equals(oVar.f23561b);
        }
        double doubleValue = mo13514c().doubleValue();
        double doubleValue2 = oVar.mo13514c().doubleValue();
        if (doubleValue != doubleValue2) {
            return Double.isNaN(doubleValue) && Double.isNaN(doubleValue2);
        }
        return true;
    }

    /* renamed from: a */
    private static boolean m13518a(JsonPrimitive oVar) {
        Object obj = oVar.f23561b;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }
}
