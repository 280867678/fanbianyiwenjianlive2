package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4983f;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.ser.PropertyWriter;
import com.fasterxml.jackson.databind.util.C5105g;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.io.IOException;
import java.util.Iterator;

/* renamed from: com.fasterxml.jackson.databind.g */
/* loaded from: classes3.dex */
public abstract class AbstractC4926g<T> implements AbstractC4981d {

    /* renamed from: com.fasterxml.jackson.databind.g$a */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC4927a extends AbstractC4926g<Object> {
    }

    public AbstractC4926g<?> getDelegatee() {
        return null;
    }

    public Class<T> handledType() {
        return null;
    }

    public boolean isEmpty(AbstractC5020l lVar, T t) {
        return t == null;
    }

    public boolean isUnwrappingSerializer() {
        return false;
    }

    public abstract void serialize(T t, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException;

    public AbstractC4926g<T> unwrappingSerializer(NameTransformer nameTransformer) {
        return this;
    }

    public boolean usesObjectId() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC4926g<?> withFilterId(Object obj) {
        return this;
    }

    public AbstractC4926g<T> replaceDelegatee(AbstractC4926g<?> gVar) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void serializeWithType(T t, JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException {
        Class handledType = handledType();
        if (handledType == null) {
            handledType = t.getClass();
        }
        lVar.reportBadDefinition(handledType, String.format("Type id handling not implemented for type %s (by serializer of type %s)", handledType.getName(), getClass().getName()));
    }

    @Deprecated
    public boolean isEmpty(T t) {
        return isEmpty(null, t);
    }

    public Iterator<PropertyWriter> properties() {
        return C5105g.m52812a();
    }

    @Override // com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
    public void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
        fVar.mo53267h(javaType);
    }
}
