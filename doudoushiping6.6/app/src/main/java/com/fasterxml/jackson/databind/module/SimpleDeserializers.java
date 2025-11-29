package com.fasterxml.jackson.databind.module;

import com.fasterxml.jackson.databind.AbstractC4862b;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.AbstractC4928h;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.AbstractC4884h;
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.ClassKey;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import com.fasterxml.jackson.databind.type.ReferenceType;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class SimpleDeserializers implements AbstractC4884h, Serializable {
    private static final long serialVersionUID = 1;
    protected HashMap<ClassKey, AbstractC4869d<?>> _classMappings = null;
    protected boolean _hasEnumDeserializer = false;

    public SimpleDeserializers() {
    }

    public SimpleDeserializers(Map<Class<?>, AbstractC4869d<?>> map) {
        addDeserializers(map);
    }

    public <T> void addDeserializer(Class<T> cls, AbstractC4869d<? extends T> dVar) {
        ClassKey classKey = new ClassKey(cls);
        if (this._classMappings == null) {
            this._classMappings = new HashMap<>();
        }
        this._classMappings.put(classKey, dVar);
        if (cls == Enum.class) {
            this._hasEnumDeserializer = true;
        }
    }

    public void addDeserializers(Map<Class<?>, AbstractC4869d<?>> map) {
        for (Map.Entry<Class<?>, AbstractC4869d<?>> entry : map.entrySet()) {
            addDeserializer(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4884h
    public AbstractC4869d<?> findArrayDeserializer(ArrayType arrayType, DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC5000b bVar2, AbstractC4869d<?> dVar) throws JsonMappingException {
        return m53206a(arrayType);
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4884h
    public AbstractC4869d<?> findBeanDeserializer(JavaType javaType, DeserializationConfig deserializationConfig, AbstractC4862b bVar) throws JsonMappingException {
        return m53206a(javaType);
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4884h
    public AbstractC4869d<?> findCollectionDeserializer(CollectionType collectionType, DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC5000b bVar2, AbstractC4869d<?> dVar) throws JsonMappingException {
        return m53206a(collectionType);
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4884h
    public AbstractC4869d<?> findCollectionLikeDeserializer(CollectionLikeType collectionLikeType, DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC5000b bVar2, AbstractC4869d<?> dVar) throws JsonMappingException {
        return m53206a(collectionLikeType);
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4884h
    public AbstractC4869d<?> findEnumDeserializer(Class<?> cls, DeserializationConfig deserializationConfig, AbstractC4862b bVar) throws JsonMappingException {
        HashMap<ClassKey, AbstractC4869d<?>> hashMap = this._classMappings;
        if (hashMap == null) {
            return null;
        }
        AbstractC4869d<?> dVar = hashMap.get(new ClassKey(cls));
        return (dVar != null || !this._hasEnumDeserializer || !cls.isEnum()) ? dVar : this._classMappings.get(new ClassKey(Enum.class));
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4884h
    public AbstractC4869d<?> findTreeNodeDeserializer(Class<? extends AbstractC4920e> cls, DeserializationConfig deserializationConfig, AbstractC4862b bVar) throws JsonMappingException {
        HashMap<ClassKey, AbstractC4869d<?>> hashMap = this._classMappings;
        if (hashMap == null) {
            return null;
        }
        return hashMap.get(new ClassKey(cls));
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4884h
    public AbstractC4869d<?> findReferenceDeserializer(ReferenceType referenceType, DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC5000b bVar2, AbstractC4869d<?> dVar) throws JsonMappingException {
        return m53206a(referenceType);
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4884h
    public AbstractC4869d<?> findMapDeserializer(MapType mapType, DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC4928h hVar, AbstractC5000b bVar2, AbstractC4869d<?> dVar) throws JsonMappingException {
        return m53206a(mapType);
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4884h
    public AbstractC4869d<?> findMapLikeDeserializer(MapLikeType mapLikeType, DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC4928h hVar, AbstractC5000b bVar2, AbstractC4869d<?> dVar) throws JsonMappingException {
        return m53206a(mapLikeType);
    }

    /* renamed from: a */
    private final AbstractC4869d<?> m53206a(JavaType javaType) {
        HashMap<ClassKey, AbstractC4869d<?>> hashMap = this._classMappings;
        if (hashMap == null) {
            return null;
        }
        return hashMap.get(new ClassKey(javaType.getRawClass()));
    }
}
