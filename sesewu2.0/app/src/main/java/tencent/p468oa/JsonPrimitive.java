package tencent.p468oa;

import java.math.BigInteger;
import java.util.Objects;
import tencent.p530qa.LazilyParsedNumber;

/* renamed from: tencent.oa.t */
/* loaded from: classes.dex */
public final class JsonPrimitive extends JsonElement {

    /* renamed from: a */
    public final Object f16363a;

    public JsonPrimitive(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f16363a = bool;
    }

    /* renamed from: j */
    public static boolean m5353j(JsonPrimitive tVar) {
        Object obj = tVar.f16363a;
        if (obj instanceof Number) {
            Number number = (Number) obj;
            if ((number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || JsonPrimitive.class != obj.getClass()) {
            return false;
        }
        JsonPrimitive tVar = (JsonPrimitive) obj;
        if (this.f16363a == null) {
            return tVar.f16363a == null;
        }
        if (m5353j(this) && m5353j(tVar)) {
            return m5355h().longValue() == tVar.m5355h().longValue();
        }
        Object obj2 = this.f16363a;
        if (!(obj2 instanceof Number) || !(tVar.f16363a instanceof Number)) {
            return obj2.equals(tVar.f16363a);
        }
        double doubleValue = m5355h().doubleValue();
        double doubleValue2 = tVar.m5355h().doubleValue();
        if (doubleValue != doubleValue2) {
            return Double.isNaN(doubleValue) && Double.isNaN(doubleValue2);
        }
        return true;
    }

    /* renamed from: g */
    public boolean m5356g() {
        Object obj = this.f16363a;
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return Boolean.parseBoolean(m5354i());
    }

    /* renamed from: h */
    public Number m5355h() {
        Object obj = this.f16363a;
        return obj instanceof String ? new LazilyParsedNumber((String) this.f16363a) : (Number) obj;
    }

    public int hashCode() {
        long doubleToLongBits;
        if (this.f16363a == null) {
            return 31;
        }
        if (m5353j(this)) {
            doubleToLongBits = m5355h().longValue();
        } else {
            Object obj = this.f16363a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            doubleToLongBits = Double.doubleToLongBits(m5355h().doubleValue());
        }
        return (int) ((doubleToLongBits >>> 32) ^ doubleToLongBits);
    }

    /* renamed from: i */
    public String m5354i() {
        Object obj = this.f16363a;
        if (obj instanceof Number) {
            return m5355h().toString();
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).toString();
        }
        return (String) obj;
    }

    public JsonPrimitive(Number number) {
        Objects.requireNonNull(number);
        this.f16363a = number;
    }

    public JsonPrimitive(String str) {
        Objects.requireNonNull(str);
        this.f16363a = str;
    }
}
