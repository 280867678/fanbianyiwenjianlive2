package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.jsontype.AbstractC5003d;
import java.util.Collection;

/* renamed from: com.fasterxml.jackson.databind.jsontype.d */
/* loaded from: classes3.dex */
public interface AbstractC5003d<T extends AbstractC5003d<T>> {
    AbstractC5000b buildTypeDeserializer(DeserializationConfig deserializationConfig, JavaType javaType, Collection<NamedType> collection);

    AbstractC5004e buildTypeSerializer(SerializationConfig serializationConfig, JavaType javaType, Collection<NamedType> collection);

    T defaultImpl(Class<?> cls);

    Class<?> getDefaultImpl();

    T inclusion(JsonTypeInfo.EnumC4733As as);

    T init(JsonTypeInfo.EnumC4734Id id, AbstractC5002c cVar);

    T typeIdVisibility(boolean z);

    T typeProperty(String str);
}
