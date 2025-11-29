package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.databind.AbstractC4846a;
import com.fasterxml.jackson.databind.AbstractC4862b;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.AbstractC4928h;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import com.fasterxml.jackson.databind.type.ReferenceType;

/* renamed from: com.fasterxml.jackson.databind.deser.g */
/* loaded from: classes3.dex */
public abstract class AbstractC4883g {
    protected static final AbstractC4884h[] NO_DESERIALIZERS = new AbstractC4884h[0];

    public abstract AbstractC4869d<?> createArrayDeserializer(DeserializationContext deserializationContext, ArrayType arrayType, AbstractC4862b bVar) throws JsonMappingException;

    public abstract AbstractC4869d<Object> createBeanDeserializer(DeserializationContext deserializationContext, JavaType javaType, AbstractC4862b bVar) throws JsonMappingException;

    public abstract AbstractC4869d<Object> createBuilderBasedDeserializer(DeserializationContext deserializationContext, JavaType javaType, AbstractC4862b bVar, Class<?> cls) throws JsonMappingException;

    public abstract AbstractC4869d<?> createCollectionDeserializer(DeserializationContext deserializationContext, CollectionType collectionType, AbstractC4862b bVar) throws JsonMappingException;

    public abstract AbstractC4869d<?> createCollectionLikeDeserializer(DeserializationContext deserializationContext, CollectionLikeType collectionLikeType, AbstractC4862b bVar) throws JsonMappingException;

    public abstract AbstractC4869d<?> createEnumDeserializer(DeserializationContext deserializationContext, JavaType javaType, AbstractC4862b bVar) throws JsonMappingException;

    public abstract AbstractC4928h createKeyDeserializer(DeserializationContext deserializationContext, JavaType javaType) throws JsonMappingException;

    public abstract AbstractC4869d<?> createMapDeserializer(DeserializationContext deserializationContext, MapType mapType, AbstractC4862b bVar) throws JsonMappingException;

    public abstract AbstractC4869d<?> createMapLikeDeserializer(DeserializationContext deserializationContext, MapLikeType mapLikeType, AbstractC4862b bVar) throws JsonMappingException;

    public abstract AbstractC4869d<?> createReferenceDeserializer(DeserializationContext deserializationContext, ReferenceType referenceType, AbstractC4862b bVar) throws JsonMappingException;

    public abstract AbstractC4869d<?> createTreeDeserializer(DeserializationConfig deserializationConfig, JavaType javaType, AbstractC4862b bVar) throws JsonMappingException;

    public abstract AbstractC5000b findTypeDeserializer(DeserializationConfig deserializationConfig, JavaType javaType) throws JsonMappingException;

    public abstract AbstractC4908m findValueInstantiator(DeserializationContext deserializationContext, AbstractC4862b bVar) throws JsonMappingException;

    public abstract JavaType mapAbstractType(DeserializationConfig deserializationConfig, JavaType javaType) throws JsonMappingException;

    public abstract AbstractC4883g withAbstractTypeResolver(AbstractC4846a aVar);

    public abstract AbstractC4883g withAdditionalDeserializers(AbstractC4884h hVar);

    public abstract AbstractC4883g withAdditionalKeyDeserializers(AbstractC4886i iVar);

    public abstract AbstractC4883g withDeserializerModifier(AbstractC4876b bVar);

    public abstract AbstractC4883g withValueInstantiators(AbstractC4911n nVar);
}
