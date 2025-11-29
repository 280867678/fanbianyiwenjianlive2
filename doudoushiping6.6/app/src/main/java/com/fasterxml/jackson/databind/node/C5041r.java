package com.fasterxml.jackson.databind.node;

import com.amazonaws.services.p092s3.internal.Constants;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AbstractC4924f;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.util.C5119q;
import java.io.IOException;

/* renamed from: com.fasterxml.jackson.databind.node.r */
/* loaded from: classes3.dex */
public class C5041r extends AbstractC5046v {

    /* renamed from: a */
    protected final Object f14912a;

    public C5041r(Object obj) {
        this.f14912a = obj;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: l */
    public JsonNodeType mo53029l() {
        return JsonNodeType.POJO;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5046v, com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: a */
    public JsonToken mo53024a() {
        return JsonToken.VALUE_EMBEDDED_OBJECT;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: E */
    public byte[] mo53038E() throws IOException {
        Object obj = this.f14912a;
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        return super.mo53038E();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: O */
    public String mo53037O() {
        Object obj = this.f14912a;
        return obj == null ? Constants.f8361n : obj.toString();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: g */
    public String mo53030g(String str) {
        Object obj = this.f14912a;
        return obj == null ? str : obj.toString();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: a */
    public boolean mo53032a(boolean z) {
        Object obj = this.f14912a;
        return (obj == null || !(obj instanceof Boolean)) ? z : ((Boolean) obj).booleanValue();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: e */
    public int mo53031e(int i) {
        Object obj = this.f14912a;
        return obj instanceof Number ? ((Number) obj).intValue() : i;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: a */
    public long mo53035a(long j) {
        Object obj = this.f14912a;
        return obj instanceof Number ? ((Number) obj).longValue() : j;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: a */
    public double mo53036a(double d) {
        Object obj = this.f14912a;
        return obj instanceof Number ? ((Number) obj).doubleValue() : d;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.databind.AbstractC4924f
    public final void serialize(JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        Object obj = this.f14912a;
        if (obj == null) {
            lVar.defaultSerializeNull(jsonGenerator);
        } else if (obj instanceof AbstractC4924f) {
            ((AbstractC4924f) obj).serialize(jsonGenerator, lVar);
        } else {
            lVar.defaultSerializeValue(obj, jsonGenerator);
        }
    }

    /* renamed from: V */
    public Object m53055V() {
        return this.f14912a;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof C5041r)) {
            return m53054a((C5041r) obj);
        }
        return false;
    }

    /* renamed from: a */
    protected boolean m53054a(C5041r rVar) {
        Object obj = this.f14912a;
        if (obj == null) {
            return rVar.f14912a == null;
        }
        return obj.equals(rVar.f14912a);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b
    public int hashCode() {
        return this.f14912a.hashCode();
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5046v, com.fasterxml.jackson.databind.AbstractC4920e
    public String toString() {
        Object obj = this.f14912a;
        return obj instanceof byte[] ? String.format("(binary value of %d bytes)", Integer.valueOf(((byte[]) obj).length)) : obj instanceof C5119q ? String.format("(raw value '%s')", ((C5119q) obj).toString()) : String.valueOf(obj);
    }
}
