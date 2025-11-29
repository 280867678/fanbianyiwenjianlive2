package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.cfg.AbstractC4867c;
import com.fasterxml.jackson.databind.introspect.AbstractC4937a;
import com.fasterxml.jackson.databind.introspect.AbstractC4949j;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4983f;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.node.C5040q;
import com.fasterxml.jackson.databind.p169a.AbstractC4849c;
import com.fasterxml.jackson.databind.p169a.C4847a;
import com.fasterxml.jackson.databind.ser.impl.C5072e;
import com.fasterxml.jackson.databind.util.C5105g;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public abstract class DefaultSerializerProvider extends AbstractC5020l implements Serializable {
    private static final long serialVersionUID = 1;
    protected transient JsonGenerator _generator;
    protected transient ArrayList<ObjectIdGenerator<?>> _objectIdGenerators;
    protected transient Map<Object, C5072e> _seenObjectIds;

    public abstract DefaultSerializerProvider createInstance(SerializationConfig serializationConfig, AbstractC5074k kVar);

    protected DefaultSerializerProvider() {
    }

    protected DefaultSerializerProvider(AbstractC5020l lVar, SerializationConfig serializationConfig, AbstractC5074k kVar) {
        super(lVar, serializationConfig, kVar);
    }

    protected DefaultSerializerProvider(DefaultSerializerProvider defaultSerializerProvider) {
        super(defaultSerializerProvider);
    }

    public DefaultSerializerProvider copy() {
        throw new IllegalStateException("DefaultSerializerProvider sub-class not overriding copy()");
    }

    @Override // com.fasterxml.jackson.databind.AbstractC5020l
    public AbstractC4926g<Object> serializerInstance(AbstractC4937a aVar, Object obj) throws JsonMappingException {
        AbstractC4926g<?> gVar;
        AbstractC4926g<?> gVar2 = null;
        if (obj == null) {
            return null;
        }
        if (obj instanceof AbstractC4926g) {
            gVar = (AbstractC4926g) obj;
        } else {
            if (!(obj instanceof Class)) {
                JavaType type = aVar.getType();
                reportBadDefinition(type, "AnnotationIntrospector returned serializer definition of type " + obj.getClass().getName() + "; expected type JsonSerializer or Class<JsonSerializer> instead");
            }
            Class<?> cls = (Class) obj;
            if (cls == AbstractC4926g.AbstractC4927a.class || C5105g.m52765f(cls)) {
                return null;
            }
            if (!AbstractC4926g.class.isAssignableFrom(cls)) {
                JavaType type2 = aVar.getType();
                reportBadDefinition(type2, "AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<JsonSerializer>");
            }
            AbstractC4867c handlerInstantiator = this._config.getHandlerInstantiator();
            if (handlerInstantiator != null) {
                gVar2 = handlerInstantiator.m53810a(this._config, aVar, cls);
            }
            gVar = gVar2 == null ? (AbstractC4926g) C5105g.m52781b(cls, this._config.canOverrideAccessModifiers()) : gVar2;
        }
        return _handleResolvable(gVar);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC5020l
    public Object includeFilterInstance(AbstractC4949j jVar, Class<?> cls) {
        Object obj = null;
        if (cls == null) {
            return null;
        }
        AbstractC4867c handlerInstantiator = this._config.getHandlerInstantiator();
        if (handlerInstantiator != null) {
            obj = handlerInstantiator.m53809a(this._config, jVar, cls);
        }
        return obj == null ? C5105g.m52781b(cls, this._config.canOverrideAccessModifiers()) : obj;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC5020l
    public boolean includeFilterSuppressNulls(Object obj) throws JsonMappingException {
        if (obj == null) {
            return true;
        }
        try {
            return obj.equals(null);
        } catch (Throwable th) {
            reportBadDefinition(obj.getClass(), String.format("Problem determining whether filter of type '%s' should filter out `null` values: (%s) %s", obj.getClass().getName(), th.getClass().getName(), C5105g.m52760h(th)), th);
            return false;
        }
    }

    @Override // com.fasterxml.jackson.databind.AbstractC5020l
    public C5072e findObjectId(Object obj, ObjectIdGenerator<?> objectIdGenerator) {
        Map<Object, C5072e> map = this._seenObjectIds;
        if (map == null) {
            this._seenObjectIds = _createObjectIdMap();
        } else {
            C5072e eVar = map.get(obj);
            if (eVar != null) {
                return eVar;
            }
        }
        ObjectIdGenerator<?> objectIdGenerator2 = null;
        ArrayList<ObjectIdGenerator<?>> arrayList = this._objectIdGenerators;
        if (arrayList != null) {
            int i = 0;
            int size = arrayList.size();
            while (true) {
                if (i >= size) {
                    break;
                }
                ObjectIdGenerator<?> objectIdGenerator3 = this._objectIdGenerators.get(i);
                if (objectIdGenerator3.canUseFor(objectIdGenerator)) {
                    objectIdGenerator2 = objectIdGenerator3;
                    break;
                }
                i++;
            }
        } else {
            this._objectIdGenerators = new ArrayList<>(8);
        }
        if (objectIdGenerator2 == null) {
            objectIdGenerator2 = objectIdGenerator.newForSerialization(this);
            this._objectIdGenerators.add(objectIdGenerator2);
        }
        C5072e eVar2 = new C5072e(objectIdGenerator2);
        this._seenObjectIds.put(obj, eVar2);
        return eVar2;
    }

    protected Map<Object, C5072e> _createObjectIdMap() {
        if (isEnabled(SerializationFeature.USE_EQUALITY_FOR_OBJECT_ID)) {
            return new HashMap();
        }
        return new IdentityHashMap();
    }

    public boolean hasSerializerFor(Class<?> cls, AtomicReference<Throwable> atomicReference) {
        if (cls == Object.class && !this._config.isEnabled(SerializationFeature.FAIL_ON_EMPTY_BEANS)) {
            return true;
        }
        try {
            return _findExplicitUntypedSerializer(cls) != null;
        } catch (JsonMappingException e) {
            if (atomicReference != null) {
                atomicReference.set(e);
            }
            return false;
        } catch (RuntimeException e2) {
            if (atomicReference != null) {
                atomicReference.set(e2);
                return false;
            }
            throw e2;
        }
    }

    @Override // com.fasterxml.jackson.databind.AbstractC5020l
    public JsonGenerator getGenerator() {
        return this._generator;
    }

    public void serializeValue(JsonGenerator jsonGenerator, Object obj) throws IOException {
        this._generator = jsonGenerator;
        if (obj == null) {
            _serializeNull(jsonGenerator);
            return;
        }
        Class<?> cls = obj.getClass();
        AbstractC4926g<Object> findTypedValueSerializer = findTypedValueSerializer(cls, true, (BeanProperty) null);
        PropertyName fullRootName = this._config.getFullRootName();
        if (fullRootName == null) {
            if (this._config.isEnabled(SerializationFeature.WRAP_ROOT_VALUE)) {
                m53001a(jsonGenerator, obj, findTypedValueSerializer, this._config.findRootName(cls));
                return;
            }
        } else if (!fullRootName.isEmpty()) {
            m53001a(jsonGenerator, obj, findTypedValueSerializer, fullRootName);
            return;
        }
        m53002a(jsonGenerator, obj, findTypedValueSerializer);
    }

    public void serializeValue(JsonGenerator jsonGenerator, Object obj, JavaType javaType) throws IOException {
        this._generator = jsonGenerator;
        if (obj == null) {
            _serializeNull(jsonGenerator);
            return;
        }
        if (!javaType.getRawClass().isAssignableFrom(obj.getClass())) {
            _reportIncompatibleRootType(obj, javaType);
        }
        AbstractC4926g<Object> findTypedValueSerializer = findTypedValueSerializer(javaType, true, (BeanProperty) null);
        PropertyName fullRootName = this._config.getFullRootName();
        if (fullRootName == null) {
            if (this._config.isEnabled(SerializationFeature.WRAP_ROOT_VALUE)) {
                m53001a(jsonGenerator, obj, findTypedValueSerializer, this._config.findRootName(javaType));
                return;
            }
        } else if (!fullRootName.isEmpty()) {
            m53001a(jsonGenerator, obj, findTypedValueSerializer, fullRootName);
            return;
        }
        m53002a(jsonGenerator, obj, findTypedValueSerializer);
    }

    public void serializeValue(JsonGenerator jsonGenerator, Object obj, JavaType javaType, AbstractC4926g<Object> gVar) throws IOException {
        PropertyName propertyName;
        this._generator = jsonGenerator;
        if (obj == null) {
            _serializeNull(jsonGenerator);
            return;
        }
        if (javaType != null && !javaType.getRawClass().isAssignableFrom(obj.getClass())) {
            _reportIncompatibleRootType(obj, javaType);
        }
        if (gVar == null) {
            gVar = findTypedValueSerializer(javaType, true, (BeanProperty) null);
        }
        PropertyName fullRootName = this._config.getFullRootName();
        if (fullRootName == null) {
            if (this._config.isEnabled(SerializationFeature.WRAP_ROOT_VALUE)) {
                if (javaType == null) {
                    propertyName = this._config.findRootName(obj.getClass());
                } else {
                    propertyName = this._config.findRootName(javaType);
                }
                m53001a(jsonGenerator, obj, gVar, propertyName);
                return;
            }
        } else if (!fullRootName.isEmpty()) {
            m53001a(jsonGenerator, obj, gVar, fullRootName);
            return;
        }
        m53002a(jsonGenerator, obj, gVar);
    }

    public void serializePolymorphic(JsonGenerator jsonGenerator, Object obj, JavaType javaType, AbstractC4926g<Object> gVar, AbstractC5004e eVar) throws IOException {
        boolean z;
        this._generator = jsonGenerator;
        if (obj == null) {
            _serializeNull(jsonGenerator);
            return;
        }
        if (javaType != null && !javaType.getRawClass().isAssignableFrom(obj.getClass())) {
            _reportIncompatibleRootType(obj, javaType);
        }
        if (gVar == null) {
            if (javaType == null || !javaType.isContainerType()) {
                gVar = findValueSerializer(obj.getClass(), (BeanProperty) null);
            } else {
                gVar = findValueSerializer(javaType, (BeanProperty) null);
            }
        }
        PropertyName fullRootName = this._config.getFullRootName();
        if (fullRootName == null) {
            z = this._config.isEnabled(SerializationFeature.WRAP_ROOT_VALUE);
            if (z) {
                jsonGenerator.mo52593s();
                jsonGenerator.mo52621b(this._config.findRootName(obj.getClass()).simpleAsEncoded(this._config));
            }
        } else if (fullRootName.isEmpty()) {
            z = false;
        } else {
            jsonGenerator.mo52593s();
            jsonGenerator.mo52637a(fullRootName.getSimpleName());
            z = true;
        }
        try {
            gVar.serializeWithType(obj, jsonGenerator, this, eVar);
            if (z) {
                jsonGenerator.mo52592t();
            }
        } catch (Exception e) {
            throw m53003a(jsonGenerator, e);
        }
    }

    /* renamed from: a */
    private final void m53001a(JsonGenerator jsonGenerator, Object obj, AbstractC4926g<Object> gVar, PropertyName propertyName) throws IOException {
        try {
            jsonGenerator.mo52593s();
            jsonGenerator.mo52621b(propertyName.simpleAsEncoded(this._config));
            gVar.serialize(obj, jsonGenerator, this);
            jsonGenerator.mo52592t();
        } catch (Exception e) {
            throw m53003a(jsonGenerator, e);
        }
    }

    /* renamed from: a */
    private final void m53002a(JsonGenerator jsonGenerator, Object obj, AbstractC4926g<Object> gVar) throws IOException {
        try {
            gVar.serialize(obj, jsonGenerator, this);
        } catch (Exception e) {
            throw m53003a(jsonGenerator, e);
        }
    }

    protected void _serializeNull(JsonGenerator jsonGenerator) throws IOException {
        try {
            getDefaultNullValueSerializer().serialize(null, jsonGenerator, this);
        } catch (Exception e) {
            throw m53003a(jsonGenerator, e);
        }
    }

    /* renamed from: a */
    private IOException m53003a(JsonGenerator jsonGenerator, Exception exc) {
        if (exc instanceof IOException) {
            return (IOException) exc;
        }
        String h = C5105g.m52760h(exc);
        if (h == null) {
            h = "[no message for " + exc.getClass().getName() + "]";
        }
        return new JsonMappingException(jsonGenerator, h, exc);
    }

    public int cachedSerializersCount() {
        return this._serializerCache.m52910b();
    }

    public void flushCachedSerializers() {
        this._serializerCache.m52907c();
    }

    public void acceptJsonFormatVisitor(JavaType javaType, AbstractC4983f fVar) throws JsonMappingException {
        if (javaType != null) {
            fVar.mo53259a(this);
            findValueSerializer(javaType, (BeanProperty) null).acceptJsonFormatVisitor(fVar, javaType);
            return;
        }
        throw new IllegalArgumentException("A class must be provided");
    }

    @Deprecated
    public C4847a generateJsonSchema(Class<?> cls) throws JsonMappingException {
        AbstractC4926g<Object> findValueSerializer = findValueSerializer(cls, (BeanProperty) null);
        AbstractC4920e schema = findValueSerializer instanceof AbstractC4849c ? ((AbstractC4849c) findValueSerializer).getSchema(this, null) : C4847a.m53863b();
        if (schema instanceof C5040q) {
            return new C4847a((C5040q) schema);
        }
        throw new IllegalArgumentException("Class " + cls.getName() + " would not be serialized as a JSON object and therefore has no schema");
    }

    /* loaded from: classes3.dex */
    public static final class Impl extends DefaultSerializerProvider {
        private static final long serialVersionUID = 1;

        public Impl() {
        }

        public Impl(Impl impl) {
            super(impl);
        }

        protected Impl(AbstractC5020l lVar, SerializationConfig serializationConfig, AbstractC5074k kVar) {
            super(lVar, serializationConfig, kVar);
        }

        @Override // com.fasterxml.jackson.databind.ser.DefaultSerializerProvider
        public DefaultSerializerProvider copy() {
            if (getClass() != Impl.class) {
                return DefaultSerializerProvider.super.copy();
            }
            return new Impl(this);
        }

        @Override // com.fasterxml.jackson.databind.ser.DefaultSerializerProvider
        public Impl createInstance(SerializationConfig serializationConfig, AbstractC5074k kVar) {
            return new Impl(this, serializationConfig, kVar);
        }
    }
}
