package com.fasterxml.jackson.databind.module;

import com.fasterxml.jackson.databind.AbstractC4862b;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.ser.AbstractC5075l;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.ClassKey;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes4.dex */
public class SimpleSerializers extends AbstractC5075l.C5076a implements Serializable {
    private static final long serialVersionUID = 8531646511998456779L;
    protected HashMap<ClassKey, AbstractC4926g<?>> _classMappings = null;
    protected HashMap<ClassKey, AbstractC4926g<?>> _interfaceMappings = null;
    protected boolean _hasEnumSerializer = false;

    public SimpleSerializers() {
    }

    public SimpleSerializers(List<AbstractC4926g<?>> list) {
        addSerializers(list);
    }

    public void addSerializer(AbstractC4926g<?> gVar) {
        Class<?> handledType = gVar.handledType();
        if (handledType == null || handledType == Object.class) {
            throw new IllegalArgumentException("JsonSerializer of type " + gVar.getClass().getName() + " does not define valid handledType() -- must either register with method that takes type argument  or make serializer extend 'com.fasterxml.jackson.databind.ser.std.StdSerializer'");
        }
        _addSerializer(handledType, gVar);
    }

    public <T> void addSerializer(Class<? extends T> cls, AbstractC4926g<T> gVar) {
        _addSerializer(cls, gVar);
    }

    public void addSerializers(List<AbstractC4926g<?>> list) {
        for (AbstractC4926g<?> gVar : list) {
            addSerializer(gVar);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5075l.C5076a, com.fasterxml.jackson.databind.ser.AbstractC5075l
    public AbstractC4926g<?> findSerializer(SerializationConfig serializationConfig, JavaType javaType, AbstractC4862b bVar) {
        AbstractC4926g<?> _findInterfaceMapping;
        AbstractC4926g<?> gVar;
        Class<?> rawClass = javaType.getRawClass();
        ClassKey classKey = new ClassKey(rawClass);
        if (rawClass.isInterface()) {
            HashMap<ClassKey, AbstractC4926g<?>> hashMap = this._interfaceMappings;
            if (!(hashMap == null || (gVar = hashMap.get(classKey)) == null)) {
                return gVar;
            }
        } else {
            HashMap<ClassKey, AbstractC4926g<?>> hashMap2 = this._classMappings;
            if (hashMap2 != null) {
                AbstractC4926g<?> gVar2 = hashMap2.get(classKey);
                if (gVar2 != null) {
                    return gVar2;
                }
                if (this._hasEnumSerializer && javaType.isEnumType()) {
                    classKey.reset(Enum.class);
                    AbstractC4926g<?> gVar3 = this._classMappings.get(classKey);
                    if (gVar3 != null) {
                        return gVar3;
                    }
                }
                for (Class<?> cls = rawClass; cls != null; cls = cls.getSuperclass()) {
                    classKey.reset(cls);
                    AbstractC4926g<?> gVar4 = this._classMappings.get(classKey);
                    if (gVar4 != null) {
                        return gVar4;
                    }
                }
            }
        }
        if (this._interfaceMappings == null) {
            return null;
        }
        AbstractC4926g<?> _findInterfaceMapping2 = _findInterfaceMapping(rawClass, classKey);
        if (_findInterfaceMapping2 != null) {
            return _findInterfaceMapping2;
        }
        if (rawClass.isInterface()) {
            return null;
        }
        do {
            rawClass = rawClass.getSuperclass();
            if (rawClass == null) {
                return null;
            }
            _findInterfaceMapping = _findInterfaceMapping(rawClass, classKey);
        } while (_findInterfaceMapping == null);
        return _findInterfaceMapping;
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5075l.C5076a, com.fasterxml.jackson.databind.ser.AbstractC5075l
    public AbstractC4926g<?> findArraySerializer(SerializationConfig serializationConfig, ArrayType arrayType, AbstractC4862b bVar, AbstractC5004e eVar, AbstractC4926g<Object> gVar) {
        return findSerializer(serializationConfig, arrayType, bVar);
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5075l.C5076a, com.fasterxml.jackson.databind.ser.AbstractC5075l
    public AbstractC4926g<?> findCollectionSerializer(SerializationConfig serializationConfig, CollectionType collectionType, AbstractC4862b bVar, AbstractC5004e eVar, AbstractC4926g<Object> gVar) {
        return findSerializer(serializationConfig, collectionType, bVar);
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5075l.C5076a, com.fasterxml.jackson.databind.ser.AbstractC5075l
    public AbstractC4926g<?> findCollectionLikeSerializer(SerializationConfig serializationConfig, CollectionLikeType collectionLikeType, AbstractC4862b bVar, AbstractC5004e eVar, AbstractC4926g<Object> gVar) {
        return findSerializer(serializationConfig, collectionLikeType, bVar);
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5075l.C5076a, com.fasterxml.jackson.databind.ser.AbstractC5075l
    public AbstractC4926g<?> findMapSerializer(SerializationConfig serializationConfig, MapType mapType, AbstractC4862b bVar, AbstractC4926g<Object> gVar, AbstractC5004e eVar, AbstractC4926g<Object> gVar2) {
        return findSerializer(serializationConfig, mapType, bVar);
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5075l.C5076a, com.fasterxml.jackson.databind.ser.AbstractC5075l
    public AbstractC4926g<?> findMapLikeSerializer(SerializationConfig serializationConfig, MapLikeType mapLikeType, AbstractC4862b bVar, AbstractC4926g<Object> gVar, AbstractC5004e eVar, AbstractC4926g<Object> gVar2) {
        return findSerializer(serializationConfig, mapLikeType, bVar);
    }

    protected AbstractC4926g<?> _findInterfaceMapping(Class<?> cls, ClassKey classKey) {
        Class<?>[] interfaces;
        for (Class<?> cls2 : cls.getInterfaces()) {
            classKey.reset(cls2);
            AbstractC4926g<?> gVar = this._interfaceMappings.get(classKey);
            if (gVar != null) {
                return gVar;
            }
            AbstractC4926g<?> _findInterfaceMapping = _findInterfaceMapping(cls2, classKey);
            if (_findInterfaceMapping != null) {
                return _findInterfaceMapping;
            }
        }
        return null;
    }

    protected void _addSerializer(Class<?> cls, AbstractC4926g<?> gVar) {
        ClassKey classKey = new ClassKey(cls);
        if (cls.isInterface()) {
            if (this._interfaceMappings == null) {
                this._interfaceMappings = new HashMap<>();
            }
            this._interfaceMappings.put(classKey, gVar);
            return;
        }
        if (this._classMappings == null) {
            this._classMappings = new HashMap<>();
        }
        this._classMappings.put(classKey, gVar);
        if (cls == Enum.class) {
            this._hasEnumSerializer = true;
        }
    }
}
