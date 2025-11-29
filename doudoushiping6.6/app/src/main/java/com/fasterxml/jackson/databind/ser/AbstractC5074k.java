package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;

/* renamed from: com.fasterxml.jackson.databind.ser.k */
/* loaded from: classes3.dex */
public abstract class AbstractC5074k {
    public abstract AbstractC4926g<Object> createKeySerializer(SerializationConfig serializationConfig, JavaType javaType, AbstractC4926g<Object> gVar) throws JsonMappingException;

    public abstract AbstractC4926g<Object> createSerializer(AbstractC5020l lVar, JavaType javaType) throws JsonMappingException;

    public abstract AbstractC5004e createTypeSerializer(SerializationConfig serializationConfig, JavaType javaType) throws JsonMappingException;

    public abstract AbstractC5074k withAdditionalKeySerializers(AbstractC5075l lVar);

    public abstract AbstractC5074k withAdditionalSerializers(AbstractC5075l lVar);

    public abstract AbstractC5074k withSerializerModifier(AbstractC5051d dVar);
}
