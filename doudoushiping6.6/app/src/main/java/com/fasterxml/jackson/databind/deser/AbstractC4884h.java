package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.databind.AbstractC4862b;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.AbstractC4928h;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import com.fasterxml.jackson.databind.type.ReferenceType;

/* renamed from: com.fasterxml.jackson.databind.deser.h */
/* loaded from: classes3.dex */
public interface AbstractC4884h {
    AbstractC4869d<?> findArrayDeserializer(ArrayType arrayType, DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC5000b bVar2, AbstractC4869d<?> dVar) throws JsonMappingException;

    AbstractC4869d<?> findBeanDeserializer(JavaType javaType, DeserializationConfig deserializationConfig, AbstractC4862b bVar) throws JsonMappingException;

    AbstractC4869d<?> findCollectionDeserializer(CollectionType collectionType, DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC5000b bVar2, AbstractC4869d<?> dVar) throws JsonMappingException;

    AbstractC4869d<?> findCollectionLikeDeserializer(CollectionLikeType collectionLikeType, DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC5000b bVar2, AbstractC4869d<?> dVar) throws JsonMappingException;

    AbstractC4869d<?> findEnumDeserializer(Class<?> cls, DeserializationConfig deserializationConfig, AbstractC4862b bVar) throws JsonMappingException;

    AbstractC4869d<?> findMapDeserializer(MapType mapType, DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC4928h hVar, AbstractC5000b bVar2, AbstractC4869d<?> dVar) throws JsonMappingException;

    AbstractC4869d<?> findMapLikeDeserializer(MapLikeType mapLikeType, DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC4928h hVar, AbstractC5000b bVar2, AbstractC4869d<?> dVar) throws JsonMappingException;

    AbstractC4869d<?> findReferenceDeserializer(ReferenceType referenceType, DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC5000b bVar2, AbstractC4869d<?> dVar) throws JsonMappingException;

    AbstractC4869d<?> findTreeNodeDeserializer(Class<? extends AbstractC4920e> cls, DeserializationConfig deserializationConfig, AbstractC4862b bVar) throws JsonMappingException;

    /* renamed from: com.fasterxml.jackson.databind.deser.h$a */
    /* loaded from: classes4.dex */
    public static class C4885a implements AbstractC4884h {
        @Override // com.fasterxml.jackson.databind.deser.AbstractC4884h
        public AbstractC4869d<?> findArrayDeserializer(ArrayType arrayType, DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC5000b bVar2, AbstractC4869d<?> dVar) throws JsonMappingException {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.deser.AbstractC4884h
        public AbstractC4869d<?> findBeanDeserializer(JavaType javaType, DeserializationConfig deserializationConfig, AbstractC4862b bVar) throws JsonMappingException {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.deser.AbstractC4884h
        public AbstractC4869d<?> findCollectionDeserializer(CollectionType collectionType, DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC5000b bVar2, AbstractC4869d<?> dVar) throws JsonMappingException {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.deser.AbstractC4884h
        public AbstractC4869d<?> findCollectionLikeDeserializer(CollectionLikeType collectionLikeType, DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC5000b bVar2, AbstractC4869d<?> dVar) throws JsonMappingException {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.deser.AbstractC4884h
        public AbstractC4869d<?> findEnumDeserializer(Class<?> cls, DeserializationConfig deserializationConfig, AbstractC4862b bVar) throws JsonMappingException {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.deser.AbstractC4884h
        public AbstractC4869d<?> findMapDeserializer(MapType mapType, DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC4928h hVar, AbstractC5000b bVar2, AbstractC4869d<?> dVar) throws JsonMappingException {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.deser.AbstractC4884h
        public AbstractC4869d<?> findMapLikeDeserializer(MapLikeType mapLikeType, DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC4928h hVar, AbstractC5000b bVar2, AbstractC4869d<?> dVar) throws JsonMappingException {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.deser.AbstractC4884h
        public AbstractC4869d<?> findTreeNodeDeserializer(Class<? extends AbstractC4920e> cls, DeserializationConfig deserializationConfig, AbstractC4862b bVar) throws JsonMappingException {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.deser.AbstractC4884h
        public AbstractC4869d<?> findReferenceDeserializer(ReferenceType referenceType, DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC5000b bVar2, AbstractC4869d<?> dVar) throws JsonMappingException {
            return findBeanDeserializer(referenceType, deserializationConfig, bVar);
        }
    }
}
