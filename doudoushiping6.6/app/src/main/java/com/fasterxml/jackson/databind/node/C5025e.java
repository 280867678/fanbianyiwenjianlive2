package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.tencent.bugly.Bugly;
import java.io.IOException;

/* renamed from: com.fasterxml.jackson.databind.node.e */
/* loaded from: classes3.dex */
public class C5025e extends AbstractC5046v {

    /* renamed from: a */
    public static final C5025e f14882a = new C5025e(true);

    /* renamed from: b */
    public static final C5025e f14883b = new C5025e(false);

    /* renamed from: c */
    private final boolean f14884c;

    protected C5025e(boolean z) {
        this.f14884c = z;
    }

    /* renamed from: V */
    public static C5025e m53146V() {
        return f14882a;
    }

    /* renamed from: W */
    public static C5025e m53145W() {
        return f14883b;
    }

    /* renamed from: b */
    public static C5025e m53144b(boolean z) {
        return z ? f14882a : f14883b;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: l */
    public JsonNodeType mo53029l() {
        return JsonNodeType.BOOLEAN;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5046v, com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: a */
    public JsonToken mo53024a() {
        return this.f14884c ? JsonToken.VALUE_TRUE : JsonToken.VALUE_FALSE;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: F */
    public boolean mo53148F() {
        return this.f14884c;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: O */
    public String mo53037O() {
        return this.f14884c ? "true" : Bugly.SDK_IS_DEV;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: S */
    public boolean mo53147S() {
        return this.f14884c;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: a */
    public boolean mo53032a(boolean z) {
        return this.f14884c;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: e */
    public int mo53031e(int i) {
        return this.f14884c ? 1 : 0;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: a */
    public long mo53035a(long j) {
        return this.f14884c ? 1L : 0L;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: a */
    public double mo53036a(double d) {
        return this.f14884c ? 1.0d : 0.0d;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.databind.AbstractC4924f
    public final void serialize(JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        jsonGenerator.mo52631a(this.f14884c);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b
    public int hashCode() {
        return this.f14884c ? 3 : 1;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && (obj instanceof C5025e) && this.f14884c == ((C5025e) obj).f14884c;
    }
}
