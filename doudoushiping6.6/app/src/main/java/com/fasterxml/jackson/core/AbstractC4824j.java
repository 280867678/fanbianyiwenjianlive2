package com.fasterxml.jackson.core;

import java.io.IOException;

/* renamed from: com.fasterxml.jackson.core.j */
/* loaded from: classes3.dex */
public abstract class AbstractC4824j {
    public abstract AbstractC4825k createArrayNode();

    public abstract AbstractC4825k createObjectNode();

    public abstract <T extends AbstractC4825k> T readTree(JsonParser jsonParser) throws IOException, JsonProcessingException;

    public abstract JsonParser treeAsTokens(AbstractC4825k kVar);

    public abstract void writeTree(JsonGenerator jsonGenerator, AbstractC4825k kVar) throws IOException, JsonProcessingException;
}
