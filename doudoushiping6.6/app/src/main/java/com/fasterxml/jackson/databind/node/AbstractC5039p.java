package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonParser;
import java.math.BigDecimal;
import java.math.BigInteger;

/* renamed from: com.fasterxml.jackson.databind.node.p */
/* loaded from: classes3.dex */
public abstract class AbstractC5039p extends AbstractC5046v {
    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: B */
    public abstract boolean mo53053B();

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: C */
    public abstract boolean mo53052C();

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: G */
    public abstract Number mo53051G();

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: I */
    public abstract int mo53049I();

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: J */
    public abstract long mo53048J();

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: L */
    public abstract double mo53046L();

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: M */
    public abstract BigDecimal mo53045M();

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: N */
    public abstract BigInteger mo53044N();

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: O */
    public abstract String mo53037O();

    /* renamed from: V */
    public boolean mo53107V() {
        return false;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: b */
    public abstract JsonParser.NumberType mo53042b();

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: l */
    public final JsonNodeType mo53029l() {
        return JsonNodeType.NUMBER;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: P */
    public final int mo53110P() {
        return mo53049I();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: e */
    public final int mo53031e(int i) {
        return mo53049I();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: Q */
    public final long mo53109Q() {
        return mo53048J();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: a */
    public final long mo53035a(long j) {
        return mo53048J();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: R */
    public final double mo53108R() {
        return mo53046L();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: a */
    public final double mo53036a(double d) {
        return mo53046L();
    }
}
