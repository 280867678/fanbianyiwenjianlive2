package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.databind.AbstractC4862b;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import com.fasterxml.jackson.databind.type.ReferenceType;

/* renamed from: com.fasterxml.jackson.databind.ser.l */
/* loaded from: classes3.dex */
public interface AbstractC5075l {
    AbstractC4926g<?> findArraySerializer(SerializationConfig serializationConfig, ArrayType arrayType, AbstractC4862b bVar, AbstractC5004e eVar, AbstractC4926g<Object> gVar);

    AbstractC4926g<?> findCollectionLikeSerializer(SerializationConfig serializationConfig, CollectionLikeType collectionLikeType, AbstractC4862b bVar, AbstractC5004e eVar, AbstractC4926g<Object> gVar);

    AbstractC4926g<?> findCollectionSerializer(SerializationConfig serializationConfig, CollectionType collectionType, AbstractC4862b bVar, AbstractC5004e eVar, AbstractC4926g<Object> gVar);

    AbstractC4926g<?> findMapLikeSerializer(SerializationConfig serializationConfig, MapLikeType mapLikeType, AbstractC4862b bVar, AbstractC4926g<Object> gVar, AbstractC5004e eVar, AbstractC4926g<Object> gVar2);

    AbstractC4926g<?> findMapSerializer(SerializationConfig serializationConfig, MapType mapType, AbstractC4862b bVar, AbstractC4926g<Object> gVar, AbstractC5004e eVar, AbstractC4926g<Object> gVar2);

    AbstractC4926g<?> findReferenceSerializer(SerializationConfig serializationConfig, ReferenceType referenceType, AbstractC4862b bVar, AbstractC5004e eVar, AbstractC4926g<Object> gVar);

    AbstractC4926g<?> findSerializer(SerializationConfig serializationConfig, JavaType javaType, AbstractC4862b bVar);

    /* renamed from: com.fasterxml.jackson.databind.ser.l$a */
    /* loaded from: classes4.dex */
    public static class C5076a implements AbstractC5075l {
        @Override // com.fasterxml.jackson.databind.ser.AbstractC5075l
        public AbstractC4926g<?> findArraySerializer(SerializationConfig serializationConfig, ArrayType arrayType, AbstractC4862b bVar, AbstractC5004e eVar, AbstractC4926g<Object> gVar) {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.ser.AbstractC5075l
        public AbstractC4926g<?> findCollectionLikeSerializer(SerializationConfig serializationConfig, CollectionLikeType collectionLikeType, AbstractC4862b bVar, AbstractC5004e eVar, AbstractC4926g<Object> gVar) {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.ser.AbstractC5075l
        public AbstractC4926g<?> findCollectionSerializer(SerializationConfig serializationConfig, CollectionType collectionType, AbstractC4862b bVar, AbstractC5004e eVar, AbstractC4926g<Object> gVar) {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.ser.AbstractC5075l
        public AbstractC4926g<?> findMapLikeSerializer(SerializationConfig serializationConfig, MapLikeType mapLikeType, AbstractC4862b bVar, AbstractC4926g<Object> gVar, AbstractC5004e eVar, AbstractC4926g<Object> gVar2) {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.ser.AbstractC5075l
        public AbstractC4926g<?> findMapSerializer(SerializationConfig serializationConfig, MapType mapType, AbstractC4862b bVar, AbstractC4926g<Object> gVar, AbstractC5004e eVar, AbstractC4926g<Object> gVar2) {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.ser.AbstractC5075l
        public AbstractC4926g<?> findSerializer(SerializationConfig serializationConfig, JavaType javaType, AbstractC4862b bVar) {
            return null;
        }

        @Override // com.fasterxml.jackson.databind.ser.AbstractC5075l
        public AbstractC4926g<?> findReferenceSerializer(SerializationConfig serializationConfig, ReferenceType referenceType, AbstractC4862b bVar, AbstractC5004e eVar, AbstractC4926g<Object> gVar) {
            return findSerializer(serializationConfig, referenceType, bVar);
        }
    }
}
