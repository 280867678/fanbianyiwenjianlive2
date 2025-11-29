package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.p168io.SerializedString;
import com.fasterxml.jackson.core.util.Separators;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.IOException;

/* renamed from: com.fasterxml.jackson.core.h */
/* loaded from: classes3.dex */
public interface AbstractC4812h {

    /* renamed from: a */
    public static final Separators f14357a = Separators.createDefaultInstance();

    /* renamed from: b */
    public static final SerializedString f14358b = new SerializedString(ConstantUtils.PLACEHOLDER_STR_ONE);

    void beforeArrayValues(JsonGenerator jsonGenerator) throws IOException;

    void beforeObjectEntries(JsonGenerator jsonGenerator) throws IOException;

    void writeArrayValueSeparator(JsonGenerator jsonGenerator) throws IOException;

    void writeEndArray(JsonGenerator jsonGenerator, int i) throws IOException;

    void writeEndObject(JsonGenerator jsonGenerator, int i) throws IOException;

    void writeObjectEntrySeparator(JsonGenerator jsonGenerator) throws IOException;

    void writeObjectFieldValueSeparator(JsonGenerator jsonGenerator) throws IOException;

    void writeRootValueSeparator(JsonGenerator jsonGenerator) throws IOException;

    void writeStartArray(JsonGenerator jsonGenerator) throws IOException;

    void writeStartObject(JsonGenerator jsonGenerator) throws IOException;
}
