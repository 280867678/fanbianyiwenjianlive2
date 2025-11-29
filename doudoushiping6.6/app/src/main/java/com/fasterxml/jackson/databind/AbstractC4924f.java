package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import java.io.IOException;

/* renamed from: com.fasterxml.jackson.databind.f */
/* loaded from: classes3.dex */
public interface AbstractC4924f {

    /* renamed from: com.fasterxml.jackson.databind.f$a */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC4925a implements AbstractC4924f {
        /* renamed from: a */
        public boolean mo53102a(AbstractC5020l lVar) {
            return false;
        }
    }

    void serialize(JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException;

    void serializeWithType(JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException;
}
