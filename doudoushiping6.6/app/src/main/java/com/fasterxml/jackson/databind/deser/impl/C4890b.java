package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.DeserializationContext;
import java.io.IOException;

/* renamed from: com.fasterxml.jackson.databind.deser.impl.b */
/* loaded from: classes3.dex */
public class C4890b extends AbstractC4869d<Object> {

    /* renamed from: a */
    private final Error f14604a;

    public C4890b(NoClassDefFoundError noClassDefFoundError) {
        this.f14604a = noClassDefFoundError;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        throw this.f14604a;
    }
}
