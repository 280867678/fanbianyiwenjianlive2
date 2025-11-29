package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.annotation.AbstractC4856e;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.AbstractC4950k;
import com.fasterxml.jackson.databind.type.SimpleType;
import com.fasterxml.jackson.databind.util.C5105g;
import com.fasterxml.jackson.databind.util.LRUMap;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;

/* loaded from: classes3.dex */
public class BasicClassIntrospector extends AbstractC4950k implements Serializable {
    private static final long serialVersionUID = 1;
    protected final LRUMap<JavaType, C4948i> _cachedFCA = new LRUMap<>(16, 64);
    protected static final C4948i STRING_DESC = C4948i.m53464a(null, SimpleType.constructUnsafe(String.class), C4940c.m53508a(String.class));
    protected static final C4948i BOOLEAN_DESC = C4948i.m53464a(null, SimpleType.constructUnsafe(Boolean.TYPE), C4940c.m53508a(Boolean.TYPE));
    protected static final C4948i INT_DESC = C4948i.m53464a(null, SimpleType.constructUnsafe(Integer.TYPE), C4940c.m53508a(Integer.TYPE));
    protected static final C4948i LONG_DESC = C4948i.m53464a(null, SimpleType.constructUnsafe(Long.TYPE), C4940c.m53508a(Long.TYPE));

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4950k
    public AbstractC4950k copy() {
        return new BasicClassIntrospector();
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4950k
    public C4948i forSerialization(SerializationConfig serializationConfig, JavaType javaType, AbstractC4950k.AbstractC4951a aVar) {
        C4948i _findStdTypeDesc = _findStdTypeDesc(javaType);
        if (_findStdTypeDesc == null) {
            _findStdTypeDesc = _findStdJdkCollectionDesc(serializationConfig, javaType);
            if (_findStdTypeDesc == null) {
                _findStdTypeDesc = C4948i.m53451b(collectProperties(serializationConfig, javaType, aVar, true, "set"));
            }
            this._cachedFCA.putIfAbsent(javaType, _findStdTypeDesc);
        }
        return _findStdTypeDesc;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4950k
    public C4948i forDeserialization(DeserializationConfig deserializationConfig, JavaType javaType, AbstractC4950k.AbstractC4951a aVar) {
        C4948i _findStdTypeDesc = _findStdTypeDesc(javaType);
        if (_findStdTypeDesc == null) {
            _findStdTypeDesc = _findStdJdkCollectionDesc(deserializationConfig, javaType);
            if (_findStdTypeDesc == null) {
                _findStdTypeDesc = C4948i.m53460a(collectProperties(deserializationConfig, javaType, aVar, false, "set"));
            }
            this._cachedFCA.putIfAbsent(javaType, _findStdTypeDesc);
        }
        return _findStdTypeDesc;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4950k
    public C4948i forDeserializationWithBuilder(DeserializationConfig deserializationConfig, JavaType javaType, AbstractC4950k.AbstractC4951a aVar) {
        C4948i a = C4948i.m53460a(collectPropertiesWithBuilder(deserializationConfig, javaType, aVar, false));
        this._cachedFCA.putIfAbsent(javaType, a);
        return a;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4950k
    public C4948i forCreation(DeserializationConfig deserializationConfig, JavaType javaType, AbstractC4950k.AbstractC4951a aVar) {
        C4948i _findStdTypeDesc = _findStdTypeDesc(javaType);
        if (_findStdTypeDesc != null) {
            return _findStdTypeDesc;
        }
        C4948i _findStdJdkCollectionDesc = _findStdJdkCollectionDesc(deserializationConfig, javaType);
        return _findStdJdkCollectionDesc == null ? C4948i.m53460a(collectProperties(deserializationConfig, javaType, aVar, false, "set")) : _findStdJdkCollectionDesc;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4950k
    public C4948i forClassAnnotations(MapperConfig<?> mapperConfig, JavaType javaType, AbstractC4950k.AbstractC4951a aVar) {
        C4948i _findStdTypeDesc = _findStdTypeDesc(javaType);
        if (_findStdTypeDesc != null) {
            return _findStdTypeDesc;
        }
        C4948i iVar = this._cachedFCA.get(javaType);
        if (iVar != null) {
            return iVar;
        }
        C4948i a = C4948i.m53464a(mapperConfig, javaType, _resolveAnnotatedClass(mapperConfig, javaType, aVar));
        this._cachedFCA.put(javaType, a);
        return a;
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4950k
    public C4948i forDirectClassAnnotations(MapperConfig<?> mapperConfig, JavaType javaType, AbstractC4950k.AbstractC4951a aVar) {
        C4948i _findStdTypeDesc = _findStdTypeDesc(javaType);
        return _findStdTypeDesc == null ? C4948i.m53464a(mapperConfig, javaType, _resolveAnnotatedWithoutSuperTypes(mapperConfig, javaType, aVar)) : _findStdTypeDesc;
    }

    protected C4955o collectProperties(MapperConfig<?> mapperConfig, JavaType javaType, AbstractC4950k.AbstractC4951a aVar, boolean z, String str) {
        return constructPropertyCollector(mapperConfig, _resolveAnnotatedClass(mapperConfig, javaType, aVar), javaType, z, str);
    }

    protected C4955o collectPropertiesWithBuilder(MapperConfig<?> mapperConfig, JavaType javaType, AbstractC4950k.AbstractC4951a aVar, boolean z) {
        C4938b _resolveAnnotatedClass = _resolveAnnotatedClass(mapperConfig, javaType, aVar);
        AbstractC4856e.C4857a aVar2 = null;
        AnnotationIntrospector annotationIntrospector = mapperConfig.isAnnotationProcessingEnabled() ? mapperConfig.getAnnotationIntrospector() : null;
        if (annotationIntrospector != null) {
            aVar2 = annotationIntrospector.findPOJOBuilderConfig(_resolveAnnotatedClass);
        }
        return constructPropertyCollector(mapperConfig, _resolveAnnotatedClass, javaType, z, aVar2 == null ? AbstractC4856e.f14519b : aVar2.f14521b);
    }

    protected C4955o constructPropertyCollector(MapperConfig<?> mapperConfig, C4938b bVar, JavaType javaType, boolean z, String str) {
        return new C4955o(mapperConfig, z, javaType, bVar, str);
    }

    protected C4948i _findStdTypeDesc(JavaType javaType) {
        Class<?> rawClass = javaType.getRawClass();
        if (rawClass.isPrimitive()) {
            if (rawClass == Boolean.TYPE) {
                return BOOLEAN_DESC;
            }
            if (rawClass == Integer.TYPE) {
                return INT_DESC;
            }
            if (rawClass == Long.TYPE) {
                return LONG_DESC;
            }
            return null;
        } else if (rawClass == String.class) {
            return STRING_DESC;
        } else {
            return null;
        }
    }

    protected boolean _isStdJDKCollection(JavaType javaType) {
        Class<?> rawClass;
        String o;
        return javaType.isContainerType() && !javaType.isArrayType() && (o = C5105g.m52753o((rawClass = javaType.getRawClass()))) != null && (o.startsWith("java.lang") || o.startsWith("java.util")) && (Collection.class.isAssignableFrom(rawClass) || Map.class.isAssignableFrom(rawClass));
    }

    protected C4948i _findStdJdkCollectionDesc(MapperConfig<?> mapperConfig, JavaType javaType) {
        if (_isStdJDKCollection(javaType)) {
            return C4948i.m53464a(mapperConfig, javaType, _resolveAnnotatedClass(mapperConfig, javaType, mapperConfig));
        }
        return null;
    }

    protected C4938b _resolveAnnotatedClass(MapperConfig<?> mapperConfig, JavaType javaType, AbstractC4950k.AbstractC4951a aVar) {
        return C4940c.m53514a(mapperConfig, javaType, aVar);
    }

    protected C4938b _resolveAnnotatedWithoutSuperTypes(MapperConfig<?> mapperConfig, JavaType javaType, AbstractC4950k.AbstractC4951a aVar) {
        return C4940c.m53505b(mapperConfig, javaType, aVar);
    }
}
