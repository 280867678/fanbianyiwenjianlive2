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

/* renamed from: com.fasterxml.jackson.databind.node.j */
/* loaded from: classes3.dex */
public class C5030j extends AbstractC5039p {

    /* renamed from: a */
    static final int f14894a = -1;

    /* renamed from: b */
    static final int f14895b = 10;

    /* renamed from: d */
    private static final C5030j[] f14896d = new C5030j[12];

    /* renamed from: c */
    protected final int f14897c;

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
    /* renamed from: r */
    public boolean mo53124r() {
        return true;
    }

    static {
        for (int i = 0; i < 12; i++) {
            f14896d[i] = new C5030j(i - 1);
        }
    }

    public C5030j(int i) {
        this.f14897c = i;
    }

    /* renamed from: h */
    public static C5030j m53125h(int i) {
        if (i > 10 || i < -1) {
            return new C5030j(i);
        }
        return f14896d[i - (-1)];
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
        return Integer.valueOf(this.f14897c);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: H */
    public short mo53050H() {
        return (short) this.f14897c;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: I */
    public int mo53049I() {
        return this.f14897c;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: J */
    public long mo53048J() {
        return this.f14897c;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: K */
    public float mo53047K() {
        return this.f14897c;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: L */
    public double mo53046L() {
        return this.f14897c;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: M */
    public BigDecimal mo53045M() {
        return BigDecimal.valueOf(this.f14897c);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: N */
    public BigInteger mo53044N() {
        return BigInteger.valueOf(this.f14897c);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5039p, com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: O */
    public String mo53037O() {
        return C4820g.m54066a(this.f14897c);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: a */
    public boolean mo53032a(boolean z) {
        return this.f14897c != 0;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.databind.AbstractC4924f
    public final void serialize(JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException, JsonProcessingException {
        jsonGenerator.mo52608d(this.f14897c);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && (obj instanceof C5030j) && ((C5030j) obj).f14897c == this.f14897c;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b
    public int hashCode() {
        return this.f14897c;
    }
}
