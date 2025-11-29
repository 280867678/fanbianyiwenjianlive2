package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.p168io.C4820g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* renamed from: com.fasterxml.jackson.databind.node.i */
/* loaded from: classes3.dex */
public class C5029i extends AbstractC5039p {

    /* renamed from: a */
    protected final float f14893a;

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: p */
    public boolean mo53127p() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: t */
    public boolean mo53126t() {
        return true;
    }

    public C5029i(float f) {
        this.f14893a = f;
    }

    /* renamed from: a */
    public static C5029i m53128a(float f) {
        return new C5029i(f);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5046v, com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: a */
    public JsonToken mo53024a() {
        return JsonToken.VALUE_NUMBER_FLOAT;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: b */
    public JsonParser.NumberType mo53042b() {
        return JsonParser.NumberType.FLOAT;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: B */
    public boolean mo53053B() {
        float f = this.f14893a;
        return f >= -2.14748365E9f && f <= 2.14748365E9f;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: C */
    public boolean mo53052C() {
        float f = this.f14893a;
        return f >= -9.223372E18f && f <= 9.223372E18f;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: G */
    public Number mo53051G() {
        return Float.valueOf(this.f14893a);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: H */
    public short mo53050H() {
        return (short) this.f14893a;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: I */
    public int mo53049I() {
        return (int) this.f14893a;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: J */
    public long mo53048J() {
        return this.f14893a;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: K */
    public float mo53047K() {
        return this.f14893a;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: L */
    public double mo53046L() {
        return this.f14893a;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: M */
    public BigDecimal mo53045M() {
        return BigDecimal.valueOf(this.f14893a);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: N */
    public BigInteger mo53044N() {
        return mo53045M().toBigInteger();
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: O */
    public String mo53037O() {
        return C4820g.m54067a(this.f14893a);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p
    /* renamed from: V */
    public boolean mo53107V() {
        return Float.isNaN(this.f14893a) || Float.isInfinite(this.f14893a);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.databind.AbstractC4924f
    public final void serialize(JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        jsonGenerator.mo52652a(this.f14893a);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C5029i)) {
            return false;
        }
        return Float.compare(this.f14893a, ((C5029i) obj).f14893a) == 0;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b
    public int hashCode() {
        return Float.floatToIntBits(this.f14893a);
    }
}
