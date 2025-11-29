package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.type.AbstractC4827a;
import com.fasterxml.jackson.core.type.AbstractC4828b;
import java.io.IOException;
import java.util.Iterator;

/* renamed from: com.fasterxml.jackson.core.g */
/* loaded from: classes3.dex */
public abstract class AbstractC4811g extends AbstractC4824j implements AbstractC4826l {
    @Override // com.fasterxml.jackson.core.AbstractC4824j
    public abstract AbstractC4825k createArrayNode();

    @Override // com.fasterxml.jackson.core.AbstractC4824j
    public abstract AbstractC4825k createObjectNode();

    @Override // com.fasterxml.jackson.core.AbstractC4824j
    public abstract <T extends AbstractC4825k> T readTree(JsonParser jsonParser) throws IOException;

    public abstract <T> T readValue(JsonParser jsonParser, AbstractC4827a aVar) throws IOException;

    public abstract <T> T readValue(JsonParser jsonParser, AbstractC4828b<?> bVar) throws IOException;

    public abstract <T> T readValue(JsonParser jsonParser, Class<T> cls) throws IOException;

    public abstract <T> Iterator<T> readValues(JsonParser jsonParser, AbstractC4827a aVar) throws IOException;

    public abstract <T> Iterator<T> readValues(JsonParser jsonParser, AbstractC4828b<?> bVar) throws IOException;

    public abstract <T> Iterator<T> readValues(JsonParser jsonParser, Class<T> cls) throws IOException;

    @Override // com.fasterxml.jackson.core.AbstractC4824j
    public abstract JsonParser treeAsTokens(AbstractC4825k kVar);

    public abstract <T> T treeToValue(AbstractC4825k kVar, Class<T> cls) throws JsonProcessingException;

    @Override // com.fasterxml.jackson.core.AbstractC4826l
    public abstract Version version();

    @Override // com.fasterxml.jackson.core.AbstractC4824j
    public abstract void writeTree(JsonGenerator jsonGenerator, AbstractC4825k kVar) throws IOException;

    public abstract void writeValue(JsonGenerator jsonGenerator, Object obj) throws IOException;

    @Deprecated
    public JsonFactory getJsonFactory() {
        return getFactory();
    }

    public JsonFactory getFactory() {
        return getJsonFactory();
    }
}
