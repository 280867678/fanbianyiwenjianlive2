package com.fasterxml.jackson.databind.node;

import com.amazonaws.services.p092s3.internal.Constants;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AbstractC5020l;
import java.io.IOException;

/* renamed from: com.fasterxml.jackson.databind.node.o */
/* loaded from: classes3.dex */
public final class C5038o extends AbstractC5046v {

    /* renamed from: a */
    public static final C5038o f14910a = new C5038o();

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: O */
    public String mo53037O() {
        return Constants.f8361n;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    public boolean equals(Object obj) {
        return obj == this;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: g */
    public String mo53030g(String str) {
        return str;
    }

    protected C5038o() {
    }

    /* renamed from: V */
    public static C5038o m53111V() {
        return f14910a;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4920e
    /* renamed from: l */
    public JsonNodeType mo53029l() {
        return JsonNodeType.NULL;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5046v, com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.core.AbstractC4825k
    /* renamed from: a */
    public JsonToken mo53024a() {
        return JsonToken.VALUE_NULL;
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b, com.fasterxml.jackson.databind.AbstractC4924f
    public final void serialize(JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        lVar.defaultSerializeNull(jsonGenerator);
    }

    @Override // com.fasterxml.jackson.databind.node.AbstractC5022b
    public int hashCode() {
        return JsonNodeType.NULL.ordinal();
    }
}
