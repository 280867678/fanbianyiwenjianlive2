package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AbstractC5020l;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* renamed from: com.fasterxml.jackson.databind.node.g */
/* loaded from: classes3.dex */
public class C5027g extends AbstractC5039p {

    /* renamed from: a */
    public static final C5027g f14886a = new C5027g(BigDecimal.ZERO);

    /* renamed from: c */
    private static final BigDecimal f14887c = BigDecimal.valueOf(-2147483648L);

    /* renamed from: d */
    private static final BigDecimal f14888d = BigDecimal.valueOf(2147483647L);

    /* renamed from: e */
    private static final BigDecimal f14889e = BigDecimal.valueOf(Long.MIN_VALUE);

    /* renamed from: f */
    private static final BigDecimal f14890f = BigDecimal.valueOf(Long.MAX_VALUE);

    /* renamed from: b */
    protected final BigDecimal f14891b;

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: p */
    public boolean mo53127p() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: v */
    public boolean mo53131v() {
        return true;
    }

    public C5027g(BigDecimal bigDecimal) {
        this.f14891b = bigDecimal;
    }

    /* renamed from: a */
    public static C5027g m53132a(BigDecimal bigDecimal) {
        return new C5027g(bigDecimal);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5046v, com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: a */
    public JsonToken mo53024a() {
        return JsonToken.VALUE_NUMBER_FLOAT;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: b */
    public JsonParser.NumberType mo53042b() {
        return JsonParser.NumberType.BIG_DECIMAL;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: B */
    public boolean mo53053B() {
        return this.f14891b.compareTo(f14887c) >= 0 && this.f14891b.compareTo(f14888d) <= 0;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: C */
    public boolean mo53052C() {
        return this.f14891b.compareTo(f14889e) >= 0 && this.f14891b.compareTo(f14890f) <= 0;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: G */
    public Number mo53051G() {
        return this.f14891b;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: H */
    public short mo53050H() {
        return this.f14891b.shortValue();
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: I */
    public int mo53049I() {
        return this.f14891b.intValue();
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: J */
    public long mo53048J() {
        return this.f14891b.longValue();
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: N */
    public BigInteger mo53044N() {
        return this.f14891b.toBigInteger();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: K */
    public float mo53047K() {
        return this.f14891b.floatValue();
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: L */
    public double mo53046L() {
        return this.f14891b.doubleValue();
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: M */
    public BigDecimal mo53045M() {
        return this.f14891b;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: O */
    public String mo53037O() {
        return this.f14891b.toString();
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.databind.AbstractC4924f
    public final void serialize(JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException, JsonProcessingException {
        jsonGenerator.mo52634a(this.f14891b);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && (obj instanceof C5027g) && ((C5027g) obj).f14891b.compareTo(this.f14891b) == 0;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b
    public int hashCode() {
        return Double.valueOf(mo53046L()).hashCode();
    }
}
