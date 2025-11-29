package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AbstractC4862b;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.cfg.MapperConfig;

/* renamed from: com.fasterxml.jackson.databind.introspect.k */
/* loaded from: classes3.dex */
public abstract class AbstractC4950k {

    /* renamed from: com.fasterxml.jackson.databind.introspect.k$a */
    /* loaded from: classes3.dex */
    public interface AbstractC4951a {
        AbstractC4951a copy();

        Class<?> findMixInClassFor(Class<?> cls);
    }

    public abstract AbstractC4950k copy();

    public abstract AbstractC4862b forClassAnnotations(MapperConfig<?> mapperConfig, JavaType javaType, AbstractC4951a aVar);

    public abstract AbstractC4862b forCreation(DeserializationConfig deserializationConfig, JavaType javaType, AbstractC4951a aVar);

    public abstract AbstractC4862b forDeserialization(DeserializationConfig deserializationConfig, JavaType javaType, AbstractC4951a aVar);

    public abstract AbstractC4862b forDeserializationWithBuilder(DeserializationConfig deserializationConfig, JavaType javaType, AbstractC4951a aVar);

    public abstract AbstractC4862b forDirectClassAnnotations(MapperConfig<?> mapperConfig, JavaType javaType, AbstractC4951a aVar);

    public abstract AbstractC4862b forSerialization(SerializationConfig serializationConfig, JavaType javaType, AbstractC4951a aVar);
}
