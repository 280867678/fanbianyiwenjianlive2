package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.AbstractC4862b;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.AbstractC4928h;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer;
import com.fasterxml.jackson.databind.introspect.AbstractC4937a;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import com.fasterxml.jackson.databind.type.ReferenceType;
import com.fasterxml.jackson.databind.util.AbstractC5109i;
import com.fasterxml.jackson.databind.util.C5105g;
import java.io.Serializable;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public final class DeserializerCache implements Serializable {
    private static final long serialVersionUID = 1;
    protected final ConcurrentHashMap<JavaType, AbstractC4869d<Object>> _cachedDeserializers = new ConcurrentHashMap<>(64, 0.75f, 4);
    protected final HashMap<JavaType, AbstractC4869d<Object>> _incompleteDeserializers = new HashMap<>(8);

    Object writeReplace() {
        this._incompleteDeserializers.clear();
        return this;
    }

    public int cachedDeserializersCount() {
        return this._cachedDeserializers.size();
    }

    public void flushCachedDeserializers() {
        this._cachedDeserializers.clear();
    }

    public AbstractC4869d<Object> findValueDeserializer(DeserializationContext deserializationContext, AbstractC4883g gVar, JavaType javaType) throws JsonMappingException {
        AbstractC4869d<Object> _findCachedDeserializer = _findCachedDeserializer(javaType);
        if (_findCachedDeserializer != null) {
            return _findCachedDeserializer;
        }
        AbstractC4869d<Object> _createAndCacheValueDeserializer = _createAndCacheValueDeserializer(deserializationContext, gVar, javaType);
        return _createAndCacheValueDeserializer == null ? _handleUnknownValueDeserializer(deserializationContext, javaType) : _createAndCacheValueDeserializer;
    }

    public AbstractC4928h findKeyDeserializer(DeserializationContext deserializationContext, AbstractC4883g gVar, JavaType javaType) throws JsonMappingException {
        AbstractC4928h createKeyDeserializer = gVar.createKeyDeserializer(deserializationContext, javaType);
        if (createKeyDeserializer == null) {
            return _handleUnknownKeyDeserializer(deserializationContext, javaType);
        }
        if (createKeyDeserializer instanceof AbstractC4906k) {
            ((AbstractC4906k) createKeyDeserializer).resolve(deserializationContext);
        }
        return createKeyDeserializer;
    }

    public boolean hasValueDeserializerFor(DeserializationContext deserializationContext, AbstractC4883g gVar, JavaType javaType) throws JsonMappingException {
        AbstractC4869d<Object> _findCachedDeserializer = _findCachedDeserializer(javaType);
        if (_findCachedDeserializer == null) {
            _findCachedDeserializer = _createAndCacheValueDeserializer(deserializationContext, gVar, javaType);
        }
        return _findCachedDeserializer != null;
    }

    protected AbstractC4869d<Object> _findCachedDeserializer(JavaType javaType) {
        if (javaType == null) {
            throw new IllegalArgumentException("Null JavaType passed");
        } else if (m53782a(javaType)) {
            return null;
        } else {
            return this._cachedDeserializers.get(javaType);
        }
    }

    protected AbstractC4869d<Object> _createAndCacheValueDeserializer(DeserializationContext deserializationContext, AbstractC4883g gVar, JavaType javaType) throws JsonMappingException {
        AbstractC4869d<Object> dVar;
        synchronized (this._incompleteDeserializers) {
            AbstractC4869d<Object> _findCachedDeserializer = _findCachedDeserializer(javaType);
            if (_findCachedDeserializer != null) {
                return _findCachedDeserializer;
            }
            int size = this._incompleteDeserializers.size();
            if (size > 0 && (dVar = this._incompleteDeserializers.get(javaType)) != null) {
                return dVar;
            }
            AbstractC4869d<Object> _createAndCache2 = _createAndCache2(deserializationContext, gVar, javaType);
            if (size == 0 && this._incompleteDeserializers.size() > 0) {
                this._incompleteDeserializers.clear();
            }
            return _createAndCache2;
        }
    }

    protected AbstractC4869d<Object> _createAndCache2(DeserializationContext deserializationContext, AbstractC4883g gVar, JavaType javaType) throws JsonMappingException {
        try {
            AbstractC4869d<Object> _createDeserializer = _createDeserializer(deserializationContext, gVar, javaType);
            if (_createDeserializer == null) {
                return null;
            }
            boolean z = !m53782a(javaType) && _createDeserializer.isCachable();
            if (_createDeserializer instanceof AbstractC4906k) {
                this._incompleteDeserializers.put(javaType, _createDeserializer);
                ((AbstractC4906k) _createDeserializer).resolve(deserializationContext);
                this._incompleteDeserializers.remove(javaType);
            }
            if (z) {
                this._cachedDeserializers.put(javaType, _createDeserializer);
            }
            return _createDeserializer;
        } catch (IllegalArgumentException e) {
            throw JsonMappingException.from(deserializationContext, C5105g.m52760h(e), e);
        }
    }

    protected AbstractC4869d<Object> _createDeserializer(DeserializationContext deserializationContext, AbstractC4883g gVar, JavaType javaType) throws JsonMappingException {
        DeserializationConfig config = deserializationContext.getConfig();
        if (javaType.isAbstract() || javaType.isMapLikeType() || javaType.isCollectionLikeType()) {
            javaType = gVar.mapAbstractType(config, javaType);
        }
        AbstractC4862b introspect = config.introspect(javaType);
        AbstractC4869d<Object> findDeserializerFromAnnotation = findDeserializerFromAnnotation(deserializationContext, introspect.mo53449d());
        if (findDeserializerFromAnnotation != null) {
            return findDeserializerFromAnnotation;
        }
        JavaType a = m53783a(deserializationContext, introspect.mo53449d(), javaType);
        if (a != javaType) {
            introspect = config.introspect(a);
            javaType = a;
        }
        Class<?> z = introspect.mo53429z();
        if (z != null) {
            return gVar.createBuilderBasedDeserializer(deserializationContext, javaType, introspect, z);
        }
        AbstractC5109i<Object, Object> w = introspect.mo53432w();
        if (w == null) {
            return _createDeserializer2(deserializationContext, gVar, javaType, introspect);
        }
        JavaType a2 = w.mo52662a(deserializationContext.getTypeFactory());
        if (!a2.hasRawClass(javaType.getRawClass())) {
            introspect = config.introspect(a2);
        }
        return new StdDelegatingDeserializer(w, a2, _createDeserializer2(deserializationContext, gVar, a2, introspect));
    }

    protected AbstractC4869d<?> _createDeserializer2(DeserializationContext deserializationContext, AbstractC4883g gVar, JavaType javaType, AbstractC4862b bVar) throws JsonMappingException {
        JsonFormat.Value a;
        JsonFormat.Value a2;
        DeserializationConfig config = deserializationContext.getConfig();
        if (javaType.isEnumType()) {
            return gVar.createEnumDeserializer(deserializationContext, javaType, bVar);
        }
        if (javaType.isContainerType()) {
            if (javaType.isArrayType()) {
                return gVar.createArrayDeserializer(deserializationContext, (ArrayType) javaType, bVar);
            }
            if (javaType.isMapLikeType() && ((a2 = bVar.mo53467a((JsonFormat.Value) null)) == null || a2.getShape() != JsonFormat.Shape.OBJECT)) {
                MapLikeType mapLikeType = (MapLikeType) javaType;
                if (mapLikeType.isTrueMapType()) {
                    return gVar.createMapDeserializer(deserializationContext, (MapType) mapLikeType, bVar);
                }
                return gVar.createMapLikeDeserializer(deserializationContext, mapLikeType, bVar);
            } else if (javaType.isCollectionLikeType() && ((a = bVar.mo53467a((JsonFormat.Value) null)) == null || a.getShape() != JsonFormat.Shape.OBJECT)) {
                CollectionLikeType collectionLikeType = (CollectionLikeType) javaType;
                if (collectionLikeType.isTrueCollectionType()) {
                    return gVar.createCollectionDeserializer(deserializationContext, (CollectionType) collectionLikeType, bVar);
                }
                return gVar.createCollectionLikeDeserializer(deserializationContext, collectionLikeType, bVar);
            }
        }
        if (javaType.isReferenceType()) {
            return gVar.createReferenceDeserializer(deserializationContext, (ReferenceType) javaType, bVar);
        }
        if (AbstractC4920e.class.isAssignableFrom(javaType.getRawClass())) {
            return gVar.createTreeDeserializer(config, javaType, bVar);
        }
        return gVar.createBeanDeserializer(deserializationContext, javaType, bVar);
    }

    protected AbstractC4869d<Object> findDeserializerFromAnnotation(DeserializationContext deserializationContext, AbstractC4937a aVar) throws JsonMappingException {
        Object findDeserializer = deserializationContext.getAnnotationIntrospector().findDeserializer(aVar);
        if (findDeserializer == null) {
            return null;
        }
        return findConvertingDeserializer(deserializationContext, aVar, deserializationContext.deserializerInstance(aVar, findDeserializer));
    }

    protected AbstractC4869d<Object> findConvertingDeserializer(DeserializationContext deserializationContext, AbstractC4937a aVar, AbstractC4869d<Object> dVar) throws JsonMappingException {
        AbstractC5109i<Object, Object> findConverter = findConverter(deserializationContext, aVar);
        return findConverter == null ? dVar : new StdDelegatingDeserializer(findConverter, findConverter.mo52662a(deserializationContext.getTypeFactory()), dVar);
    }

    protected AbstractC5109i<Object, Object> findConverter(DeserializationContext deserializationContext, AbstractC4937a aVar) throws JsonMappingException {
        Object findDeserializationConverter = deserializationContext.getAnnotationIntrospector().findDeserializationConverter(aVar);
        if (findDeserializationConverter == null) {
            return null;
        }
        return deserializationContext.converterInstance(aVar, findDeserializationConverter);
    }

    /* renamed from: a */
    private JavaType m53783a(DeserializationContext deserializationContext, AbstractC4937a aVar, JavaType javaType) throws JsonMappingException {
        Object findContentDeserializer;
        JavaType keyType;
        Object findKeyDeserializer;
        AbstractC4928h keyDeserializerInstance;
        AnnotationIntrospector annotationIntrospector = deserializationContext.getAnnotationIntrospector();
        if (annotationIntrospector == null) {
            return javaType;
        }
        if (!(!javaType.isMapLikeType() || (keyType = javaType.getKeyType()) == null || keyType.getValueHandler() != null || (findKeyDeserializer = annotationIntrospector.findKeyDeserializer(aVar)) == null || (keyDeserializerInstance = deserializationContext.keyDeserializerInstance(aVar, findKeyDeserializer)) == null)) {
            javaType = ((MapLikeType) javaType).withKeyValueHandler(keyDeserializerInstance);
            javaType.getKeyType();
        }
        JavaType contentType = javaType.getContentType();
        if (!(contentType == null || contentType.getValueHandler() != null || (findContentDeserializer = annotationIntrospector.findContentDeserializer(aVar)) == null)) {
            AbstractC4869d<Object> dVar = null;
            if (findContentDeserializer instanceof AbstractC4869d) {
                AbstractC4869d dVar2 = (AbstractC4869d) findContentDeserializer;
            } else {
                Class<?> a = m53781a(findContentDeserializer, "findContentDeserializer", AbstractC4869d.AbstractC4870a.class);
                if (a != null) {
                    dVar = deserializationContext.deserializerInstance(aVar, a);
                }
            }
            if (dVar != null) {
                javaType = javaType.withContentValueHandler(dVar);
            }
        }
        return annotationIntrospector.refineDeserializationType(deserializationContext.getConfig(), aVar, javaType);
    }

    /* renamed from: a */
    private boolean m53782a(JavaType javaType) {
        if (!javaType.isContainerType()) {
            return false;
        }
        JavaType contentType = javaType.getContentType();
        if (contentType == null || (contentType.getValueHandler() == null && contentType.getTypeHandler() == null)) {
            return javaType.isMapLikeType() && javaType.getKeyType().getValueHandler() != null;
        }
        return true;
    }

    /* renamed from: a */
    private Class<?> m53781a(Object obj, String str, Class<?> cls) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Class) {
            Class<?> cls2 = (Class) obj;
            if (cls2 == cls || C5105g.m52765f(cls2)) {
                return null;
            }
            return cls2;
        }
        throw new IllegalStateException("AnnotationIntrospector." + str + "() returned value of type " + obj.getClass().getName() + ": expected type JsonSerializer or Class<JsonSerializer> instead");
    }

    protected AbstractC4869d<Object> _handleUnknownValueDeserializer(DeserializationContext deserializationContext, JavaType javaType) throws JsonMappingException {
        if (!C5105g.m52771d(javaType.getRawClass())) {
            return (AbstractC4869d) deserializationContext.reportBadDefinition(javaType, "Cannot find a Value deserializer for abstract type " + javaType);
        }
        return (AbstractC4869d) deserializationContext.reportBadDefinition(javaType, "Cannot find a Value deserializer for type " + javaType);
    }

    protected AbstractC4928h _handleUnknownKeyDeserializer(DeserializationContext deserializationContext, JavaType javaType) throws JsonMappingException {
        return (AbstractC4928h) deserializationContext.reportBadDefinition(javaType, "Cannot find a (Map) Key deserializer for type " + javaType);
    }
}
