package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.p168io.C4820g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* renamed from: com.fasterxml.jackson.databind.node.h */
/* loaded from: classes3.dex */
public class C5028h extends AbstractC5039p {

    /* renamed from: a */
    protected final double f14892a;

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: p */
    public boolean mo53127p() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: u */
    public boolean mo53129u() {
        return true;
    }

    public C5028h(double d) {
        this.f14892a = d;
    }

    /* renamed from: b */
    public static C5028h m53130b(double d) {
        return new C5028h(d);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5046v, com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: a */
    public JsonToken mo53024a() {
        return JsonToken.VALUE_NUMBER_FLOAT;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: b */
    public JsonParser.NumberType mo53042b() {
        return JsonParser.NumberType.DOUBLE;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: B */
    public boolean mo53053B() {
        double d = this.f14892a;
        return d >= -2.147483648E9d && d <= 2.147483647E9d;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: C */
    public boolean mo53052C() {
        double d = this.f14892a;
        return d >= -9.223372036854776E18d && d <= 9.223372036854776E18d;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: G */
    public Number mo53051G() {
        return Double.valueOf(this.f14892a);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: H */
    public short mo53050H() {
        return (short) this.f14892a;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: I */
    public int mo53049I() {
        return (int) this.f14892a;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: J */
    public long mo53048J() {
        return (long) this.f14892a;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: K */
    public float mo53047K() {
        return (float) this.f14892a;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: L */
    public double mo53046L() {
        return this.f14892a;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: M */
    public BigDecimal mo53045M() {
        return BigDecimal.valueOf(this.f14892a);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: N */
    public BigInteger mo53044N() {
        return mo53045M().toBigInteger();
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: O */
    public String mo53037O() {
        return C4820g.m54068a(this.f14892a);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p
    /* renamed from: V */
    public boolean mo53107V() {
        return Double.isNaN(this.f14892a) || Double.isInfinite(this.f14892a);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.databind.AbstractC4924f
    public final void serialize(JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        jsonGenerator.mo52653a(this.f14892a);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C5028h)) {
            return false;
        }
        return Double.compare(this.f14892a, ((C5028h) obj).f14892a) == 0;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b
    public int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f14892a);
        return ((int) doubleToLongBits) ^ ((int) (doubleToLongBits >> 32));
    }
}
