package com.google.gson;

import com.google.gson.internal.C$Gson$Preconditions;
import com.google.gson.internal.LazilyParsedNumber;
import java.math.BigInteger;

/* loaded from: classes2.dex */
public final class JsonPrimitive extends JsonElement {

    /* renamed from: a */
    public final Object f27674a;

    public JsonPrimitive(Boolean bool) {
        C$Gson$Preconditions.m15390a(bool);
        this.f27674a = bool;
    }

    /* renamed from: a */
    public static boolean m15403a(JsonPrimitive jsonPrimitive) {
        Object obj = jsonPrimitive.f27674a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || JsonPrimitive.class != obj.getClass()) {
            return false;
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) obj;
        if (this.f27674a == null) {
            return jsonPrimitive.f27674a == null;
        }
        if (m15403a(this) && m15403a(jsonPrimitive)) {
            return m15398r().longValue() == jsonPrimitive.m15398r().longValue();
        }
        if (!(this.f27674a instanceof Number) || !(jsonPrimitive.f27674a instanceof Number)) {
            return this.f27674a.equals(jsonPrimitive.f27674a);
        }
        double doubleValue = m15398r().doubleValue();
        double doubleValue2 = jsonPrimitive.m15398r().doubleValue();
        if (doubleValue != doubleValue2) {
            return Double.isNaN(doubleValue) && Double.isNaN(doubleValue2);
        }
        return true;
    }

    public int hashCode() {
        long doubleToLongBits;
        if (this.f27674a == null) {
            return 31;
        }
        if (m15403a(this)) {
            doubleToLongBits = m15398r().longValue();
        } else {
            Object obj = this.f27674a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            doubleToLongBits = Double.doubleToLongBits(m15398r().doubleValue());
        }
        return (int) ((doubleToLongBits >>> 32) ^ doubleToLongBits);
    }

    /* renamed from: n */
    public boolean m15402n() {
        if (m15396t()) {
            return ((Boolean) this.f27674a).booleanValue();
        }
        return Boolean.parseBoolean(m15397s());
    }

    /* renamed from: o */
    public double m15401o() {
        return m15395u() ? m15398r().doubleValue() : Double.parseDouble(m15397s());
    }

    /* renamed from: p */
    public int m15400p() {
        return m15395u() ? m15398r().intValue() : Integer.parseInt(m15397s());
    }

    /* renamed from: q */
    public long m15399q() {
        return m15395u() ? m15398r().longValue() : Long.parseLong(m15397s());
    }

    /* renamed from: r */
    public Number m15398r() {
        Object obj = this.f27674a;
        return obj instanceof String ? new LazilyParsedNumber((String) obj) : (Number) obj;
    }

    /* renamed from: s */
    public String m15397s() {
        if (m15395u()) {
            return m15398r().toString();
        }
        if (m15396t()) {
            return ((Boolean) this.f27674a).toString();
        }
        return (String) this.f27674a;
    }

    /* renamed from: t */
    public boolean m15396t() {
        return this.f27674a instanceof Boolean;
    }

    /* renamed from: u */
    public boolean m15395u() {
        return this.f27674a instanceof Number;
    }

    /* renamed from: v */
    public boolean m15394v() {
        return this.f27674a instanceof String;
    }

    public JsonPrimitive(Number number) {
        C$Gson$Preconditions.m15390a(number);
        this.f27674a = number;
    }

    public JsonPrimitive(String str) {
        C$Gson$Preconditions.m15390a(str);
        this.f27674a = str;
    }
}
