package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.p168io.C4820g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* renamed from: com.fasterxml.jackson.databind.node.s */
/* loaded from: classes3.dex */
public class C5042s extends AbstractC5039p {

    /* renamed from: a */
    protected final short f14913a;

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: B */
    public boolean mo53053B() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: C */
    public boolean mo53052C() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: o */
    public boolean mo53041o() {
        return true;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: q */
    public boolean mo53040q() {
        return true;
    }

    public C5042s(short s) {
        this.f14913a = s;
    }

    /* renamed from: a */
    public static C5042s m53043a(short s) {
        return new C5042s(s);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5046v, com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: a */
    public JsonToken mo53024a() {
        return JsonToken.VALUE_NUMBER_INT;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: b */
    public JsonParser.NumberType mo53042b() {
        return JsonParser.NumberType.INT;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: G */
    public Number mo53051G() {
        return Short.valueOf(this.f14913a);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: H */
    public short mo53050H() {
        return this.f14913a;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: I */
    public int mo53049I() {
        return this.f14913a;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: J */
    public long mo53048J() {
        return this.f14913a;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: K */
    public float mo53047K() {
        return this.f14913a;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: L */
    public double mo53046L() {
        return this.f14913a;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: M */
    public BigDecimal mo53045M() {
        return BigDecimal.valueOf(this.f14913a);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: N */
    public BigInteger mo53044N() {
        return BigInteger.valueOf(this.f14913a);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: O */
    public String mo53037O() {
        return C4820g.m54066a((int) this.f14913a);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: a */
    public boolean mo53032a(boolean z) {
        return this.f14913a != 0;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.databind.AbstractC4924f
    public final void serialize(JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException, JsonProcessingException {
        jsonGenerator.mo52632a(this.f14913a);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && (obj instanceof C5042s) && ((C5042s) obj).f14913a == this.f14913a;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b
    public int hashCode() {
        return this.f14913a;
    }
}
