package com.google.gson;

import com.google.gson.internal.C$Gson$Preconditions;
import com.google.gson.internal.LazilyParsedNumber;
import java.math.BigDecimal;
import java.math.BigInteger;

/* renamed from: com.google.gson.o */
/* loaded from: classes2.dex */
public final class JsonPrimitive extends JsonElement {

    /* renamed from: a */
    private static final Class<?>[] f25586a = {Integer.TYPE, Long.TYPE, Short.TYPE, Float.TYPE, Double.TYPE, Byte.TYPE, Boolean.TYPE, Character.TYPE, Integer.class, Long.class, Short.class, Float.class, Double.class, Byte.class, Boolean.class, Character.class};

    /* renamed from: b */
    private Object f25587b;

    /* renamed from: a */
    public JsonPrimitive mo16087o() {
        return this;
    }

    public JsonPrimitive(Boolean bool) {
        m16102a(bool);
    }

    public JsonPrimitive(Number number) {
        m16102a(number);
    }

    public JsonPrimitive(String str) {
        m16102a(str);
    }

    public JsonPrimitive(Character ch) {
        m16102a(ch);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JsonPrimitive(Object obj) {
        m16102a(obj);
    }

    /* renamed from: a */
    void m16102a(Object obj) {
        if (obj instanceof Character) {
            this.f25587b = String.valueOf(((Character) obj).charValue());
            return;
        }
        C$Gson$Preconditions.m16314a((obj instanceof Number) || m16100b(obj));
        this.f25587b = obj;
    }

    /* renamed from: b */
    public boolean m16101b() {
        return this.f25587b instanceof Boolean;
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: x */
    Boolean mo16086x() {
        return (Boolean) this.f25587b;
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: n */
    public boolean mo16088n() {
        if (m16101b()) {
            return mo16086x().booleanValue();
        }
        return Boolean.parseBoolean(mo16098d());
    }

    /* renamed from: y */
    public boolean m16085y() {
        return this.f25587b instanceof Number;
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: c */
    public Number mo16099c() {
        Object obj = this.f25587b;
        return obj instanceof String ? new LazilyParsedNumber((String) obj) : (Number) obj;
    }

    /* renamed from: z */
    public boolean m16084z() {
        return this.f25587b instanceof String;
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: d */
    public String mo16098d() {
        if (m16085y()) {
            return mo16099c().toString();
        }
        if (m16101b()) {
            return mo16086x().toString();
        }
        return (String) this.f25587b;
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: e */
    public double mo16097e() {
        return m16085y() ? mo16099c().doubleValue() : Double.parseDouble(mo16098d());
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: f */
    public BigDecimal mo16096f() {
        Object obj = this.f25587b;
        return obj instanceof BigDecimal ? (BigDecimal) obj : new BigDecimal(obj.toString());
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: g */
    public BigInteger mo16095g() {
        Object obj = this.f25587b;
        return obj instanceof BigInteger ? (BigInteger) obj : new BigInteger(obj.toString());
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: h */
    public float mo16094h() {
        return m16085y() ? mo16099c().floatValue() : Float.parseFloat(mo16098d());
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: i */
    public long mo16093i() {
        return m16085y() ? mo16099c().longValue() : Long.parseLong(mo16098d());
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: m */
    public short mo16089m() {
        return m16085y() ? mo16099c().shortValue() : Short.parseShort(mo16098d());
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: j */
    public int mo16092j() {
        return m16085y() ? mo16099c().intValue() : Integer.parseInt(mo16098d());
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: k */
    public byte mo16091k() {
        return m16085y() ? mo16099c().byteValue() : Byte.parseByte(mo16098d());
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: l */
    public char mo16090l() {
        return mo16098d().charAt(0);
    }

    /* renamed from: b */
    private static boolean m16100b(Object obj) {
        if (obj instanceof String) {
            return true;
        }
        Class<?> cls = obj.getClass();
        for (Class<?> cls2 : f25586a) {
            if (cls2.isAssignableFrom(cls)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f25587b == null) {
            return 31;
        }
        if (m16103a(this)) {
            long longValue = mo16099c().longValue();
            return (int) ((longValue >>> 32) ^ longValue);
        }
        Object obj = this.f25587b;
        if (!(obj instanceof Number)) {
            return obj.hashCode();
        }
        long doubleToLongBits = Double.doubleToLongBits(mo16099c().doubleValue());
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
        if (this.f25587b == null) {
            return oVar.f25587b == null;
        }
        if (m16103a(this) && m16103a(oVar)) {
            return mo16099c().longValue() == oVar.mo16099c().longValue();
        }
        if (!(this.f25587b instanceof Number) || !(oVar.f25587b instanceof Number)) {
            return this.f25587b.equals(oVar.f25587b);
        }
        double doubleValue = mo16099c().doubleValue();
        double doubleValue2 = oVar.mo16099c().doubleValue();
        if (doubleValue != doubleValue2) {
            return Double.isNaN(doubleValue) && Double.isNaN(doubleValue2);
        }
        return true;
    }

    /* renamed from: a */
    private static boolean m16103a(JsonPrimitive oVar) {
        Object obj = oVar.f25587b;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }
}
