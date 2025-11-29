package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.cfg.ContextAttributes;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.exc.InvalidTypeIdException;
import com.fasterxml.jackson.databind.introspect.AbstractC4937a;
import com.fasterxml.jackson.databind.introspect.AbstractC4949j;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.ser.AbstractC5052e;
import com.fasterxml.jackson.databind.ser.AbstractC5053f;
import com.fasterxml.jackson.databind.ser.AbstractC5057i;
import com.fasterxml.jackson.databind.ser.AbstractC5074k;
import com.fasterxml.jackson.databind.ser.C5073j;
import com.fasterxml.jackson.databind.ser.impl.C5069c;
import com.fasterxml.jackson.databind.ser.impl.C5071d;
import com.fasterxml.jackson.databind.ser.impl.C5072e;
import com.fasterxml.jackson.databind.ser.impl.FailingSerializer;
import com.fasterxml.jackson.databind.ser.impl.UnknownSerializer;
import com.fasterxml.jackson.databind.ser.std.NullSerializer;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.C5105g;
import java.io.IOException;
import java.text.DateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: com.fasterxml.jackson.databind.l */
/* loaded from: classes3.dex */
public abstract class AbstractC5020l extends AbstractC4863c {
    protected static final boolean CACHE_UNKNOWN_MAPPINGS = false;
    public static final AbstractC4926g<Object> DEFAULT_NULL_KEY_SERIALIZER = new FailingSerializer("Null key for a Map not allowed in JSON (use a converting NullKeySerializer?)");
    protected static final AbstractC4926g<Object> DEFAULT_UNKNOWN_SERIALIZER = new UnknownSerializer();
    protected transient ContextAttributes _attributes;
    protected final SerializationConfig _config;
    protected DateFormat _dateFormat;
    protected AbstractC4926g<Object> _keySerializer;
    protected final C5069c _knownSerializers;
    protected AbstractC4926g<Object> _nullKeySerializer;
    protected AbstractC4926g<Object> _nullValueSerializer;
    protected final Class<?> _serializationView;
    protected final C5073j _serializerCache;
    protected final AbstractC5074k _serializerFactory;
    protected final boolean _stdNullValueSerializer;
    protected AbstractC4926g<Object> _unknownTypeSerializer;

    public abstract C5072e findObjectId(Object obj, ObjectIdGenerator<?> objectIdGenerator);

    public JsonGenerator getGenerator() {
        return null;
    }

    public abstract Object includeFilterInstance(AbstractC4949j jVar, Class<?> cls) throws JsonMappingException;

    public abstract boolean includeFilterSuppressNulls(Object obj) throws JsonMappingException;

    public abstract AbstractC4926g<Object> serializerInstance(AbstractC4937a aVar, Object obj) throws JsonMappingException;

    public AbstractC5020l() {
        this._unknownTypeSerializer = DEFAULT_UNKNOWN_SERIALIZER;
        this._nullValueSerializer = NullSerializer.instance;
        this._nullKeySerializer = DEFAULT_NULL_KEY_SERIALIZER;
        this._config = null;
        this._serializerFactory = null;
        this._serializerCache = new C5073j();
        this._knownSerializers = null;
        this._serializationView = null;
        this._attributes = null;
        this._stdNullValueSerializer = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC5020l(AbstractC5020l lVar, SerializationConfig serializationConfig, AbstractC5074k kVar) {
        this._unknownTypeSerializer = DEFAULT_UNKNOWN_SERIALIZER;
        this._nullValueSerializer = NullSerializer.instance;
        AbstractC4926g<Object> gVar = DEFAULT_NULL_KEY_SERIALIZER;
        this._nullKeySerializer = gVar;
        this._serializerFactory = kVar;
        this._config = serializationConfig;
        this._serializerCache = lVar._serializerCache;
        this._unknownTypeSerializer = lVar._unknownTypeSerializer;
        this._keySerializer = lVar._keySerializer;
        this._nullValueSerializer = lVar._nullValueSerializer;
        this._nullKeySerializer = lVar._nullKeySerializer;
        this._stdNullValueSerializer = this._nullValueSerializer == gVar;
        this._serializationView = serializationConfig.getActiveView();
        this._attributes = serializationConfig.getAttributes();
        this._knownSerializers = this._serializerCache.m52918a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC5020l(AbstractC5020l lVar) {
        this._unknownTypeSerializer = DEFAULT_UNKNOWN_SERIALIZER;
        this._nullValueSerializer = NullSerializer.instance;
        this._nullKeySerializer = DEFAULT_NULL_KEY_SERIALIZER;
        this._config = null;
        this._serializationView = null;
        this._serializerFactory = null;
        this._knownSerializers = null;
        this._serializerCache = new C5073j();
        this._unknownTypeSerializer = lVar._unknownTypeSerializer;
        this._keySerializer = lVar._keySerializer;
        this._nullValueSerializer = lVar._nullValueSerializer;
        this._nullKeySerializer = lVar._nullKeySerializer;
        this._stdNullValueSerializer = lVar._stdNullValueSerializer;
    }

    public void setDefaultKeySerializer(AbstractC4926g<Object> gVar) {
        if (gVar != null) {
            this._keySerializer = gVar;
            return;
        }
        throw new IllegalArgumentException("Cannot pass null JsonSerializer");
    }

    public void setNullValueSerializer(AbstractC4926g<Object> gVar) {
        if (gVar != null) {
            this._nullValueSerializer = gVar;
            return;
        }
        throw new IllegalArgumentException("Cannot pass null JsonSerializer");
    }

    public void setNullKeySerializer(AbstractC4926g<Object> gVar) {
        if (gVar != null) {
            this._nullKeySerializer = gVar;
            return;
        }
        throw new IllegalArgumentException("Cannot pass null JsonSerializer");
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4863c
    public final SerializationConfig getConfig() {
        return this._config;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4863c
    public final AnnotationIntrospector getAnnotationIntrospector() {
        return this._config.getAnnotationIntrospector();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4863c
    public final TypeFactory getTypeFactory() {
        return this._config.getTypeFactory();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4863c
    public final Class<?> getActiveView() {
        return this._serializationView;
    }

    @Deprecated
    public final Class<?> getSerializationView() {
        return this._serializationView;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4863c
    public final boolean canOverrideAccessModifiers() {
        return this._config.canOverrideAccessModifiers();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4863c
    public final boolean isEnabled(MapperFeature mapperFeature) {
        return this._config.isEnabled(mapperFeature);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4863c
    public final JsonFormat.Value getDefaultPropertyFormat(Class<?> cls) {
        return this._config.getDefaultPropertyFormat(cls);
    }

    public final JsonInclude.Value getDefaultPropertyInclusion(Class<?> cls) {
        return this._config.getDefaultPropertyInclusion();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4863c
    public Locale getLocale() {
        return this._config.getLocale();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4863c
    public TimeZone getTimeZone() {
        return this._config.getTimeZone();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4863c
    public Object getAttribute(Object obj) {
        return this._attributes.getAttribute(obj);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4863c
    public AbstractC5020l setAttribute(Object obj, Object obj2) {
        this._attributes = this._attributes.withPerCallAttribute(obj, obj2);
        return this;
    }

    public final boolean isEnabled(SerializationFeature serializationFeature) {
        return this._config.isEnabled(serializationFeature);
    }

    public final boolean hasSerializationFeatures(int i) {
        return this._config.hasSerializationFeatures(i);
    }

    public final AbstractC5053f getFilterProvider() {
        return this._config.getFilterProvider();
    }

    public AbstractC4926g<Object> findValueSerializer(Class<?> cls, BeanProperty beanProperty) throws JsonMappingException {
        AbstractC4926g<Object> b = this._knownSerializers.m52928b(cls);
        if (b == null && (b = this._serializerCache.m52914a(cls)) == null && (b = this._serializerCache.m52917a(this._config.constructType(cls))) == null && (b = _createAndCacheUntypedSerializer(cls)) == null) {
            return getUnknownTypeSerializer(cls);
        }
        return handleSecondaryContextualization(b, beanProperty);
    }

    public AbstractC4926g<Object> findValueSerializer(JavaType javaType, BeanProperty beanProperty) throws JsonMappingException {
        if (javaType == null) {
            reportMappingProblem("Null passed for `valueType` of `findValueSerializer()`", new Object[0]);
        }
        AbstractC4926g<Object> b = this._knownSerializers.m52929b(javaType);
        if (b == null && (b = this._serializerCache.m52917a(javaType)) == null && (b = _createAndCacheUntypedSerializer(javaType)) == null) {
            return getUnknownTypeSerializer(javaType.getRawClass());
        }
        return handleSecondaryContextualization(b, beanProperty);
    }

    public AbstractC4926g<Object> findValueSerializer(Class<?> cls) throws JsonMappingException {
        AbstractC4926g<Object> b = this._knownSerializers.m52928b(cls);
        if (b != null) {
            return b;
        }
        AbstractC4926g<Object> a = this._serializerCache.m52914a(cls);
        if (a != null) {
            return a;
        }
        AbstractC4926g<Object> a2 = this._serializerCache.m52917a(this._config.constructType(cls));
        if (a2 != null) {
            return a2;
        }
        AbstractC4926g<Object> _createAndCacheUntypedSerializer = _createAndCacheUntypedSerializer(cls);
        return _createAndCacheUntypedSerializer == null ? getUnknownTypeSerializer(cls) : _createAndCacheUntypedSerializer;
    }

    public AbstractC4926g<Object> findValueSerializer(JavaType javaType) throws JsonMappingException {
        AbstractC4926g<Object> b = this._knownSerializers.m52929b(javaType);
        if (b != null) {
            return b;
        }
        AbstractC4926g<Object> a = this._serializerCache.m52917a(javaType);
        if (a != null) {
            return a;
        }
        AbstractC4926g<Object> _createAndCacheUntypedSerializer = _createAndCacheUntypedSerializer(javaType);
        return _createAndCacheUntypedSerializer == null ? getUnknownTypeSerializer(javaType.getRawClass()) : _createAndCacheUntypedSerializer;
    }

    public AbstractC4926g<Object> findPrimaryPropertySerializer(JavaType javaType, BeanProperty beanProperty) throws JsonMappingException {
        AbstractC4926g<Object> b = this._knownSerializers.m52929b(javaType);
        if (b == null && (b = this._serializerCache.m52917a(javaType)) == null && (b = _createAndCacheUntypedSerializer(javaType)) == null) {
            return getUnknownTypeSerializer(javaType.getRawClass());
        }
        return handlePrimaryContextualization(b, beanProperty);
    }

    public AbstractC4926g<Object> findPrimaryPropertySerializer(Class<?> cls, BeanProperty beanProperty) throws JsonMappingException {
        AbstractC4926g<Object> b = this._knownSerializers.m52928b(cls);
        if (b == null && (b = this._serializerCache.m52914a(cls)) == null && (b = this._serializerCache.m52917a(this._config.constructType(cls))) == null && (b = _createAndCacheUntypedSerializer(cls)) == null) {
            return getUnknownTypeSerializer(cls);
        }
        return handlePrimaryContextualization(b, beanProperty);
    }

    public AbstractC4926g<Object> findTypedValueSerializer(Class<?> cls, boolean z, BeanProperty beanProperty) throws JsonMappingException {
        AbstractC4926g<Object> a = this._knownSerializers.m52931a(cls);
        if (a != null) {
            return a;
        }
        AbstractC4926g<Object> b = this._serializerCache.m52908b(cls);
        if (b != null) {
            return b;
        }
        AbstractC4926g<Object> findValueSerializer = findValueSerializer(cls, beanProperty);
        AbstractC5074k kVar = this._serializerFactory;
        SerializationConfig serializationConfig = this._config;
        AbstractC5004e createTypeSerializer = kVar.createTypeSerializer(serializationConfig, serializationConfig.constructType(cls));
        if (createTypeSerializer != null) {
            findValueSerializer = new C5071d(createTypeSerializer.mo52901a(beanProperty), findValueSerializer);
        }
        if (z) {
            this._serializerCache.m52912a(cls, findValueSerializer);
        }
        return findValueSerializer;
    }

    public AbstractC4926g<Object> findTypedValueSerializer(JavaType javaType, boolean z, BeanProperty beanProperty) throws JsonMappingException {
        AbstractC4926g<Object> a = this._knownSerializers.m52932a(javaType);
        if (a != null) {
            return a;
        }
        AbstractC4926g<Object> b = this._serializerCache.m52909b(javaType);
        if (b != null) {
            return b;
        }
        AbstractC4926g<Object> findValueSerializer = findValueSerializer(javaType, beanProperty);
        AbstractC5004e createTypeSerializer = this._serializerFactory.createTypeSerializer(this._config, javaType);
        if (createTypeSerializer != null) {
            findValueSerializer = new C5071d(createTypeSerializer.mo52901a(beanProperty), findValueSerializer);
        }
        if (z) {
            this._serializerCache.m52916a(javaType, findValueSerializer);
        }
        return findValueSerializer;
    }

    public AbstractC5004e findTypeSerializer(JavaType javaType) throws JsonMappingException {
        return this._serializerFactory.createTypeSerializer(this._config, javaType);
    }

    public AbstractC4926g<Object> findKeySerializer(JavaType javaType, BeanProperty beanProperty) throws JsonMappingException {
        return _handleContextualResolvable(this._serializerFactory.createKeySerializer(this._config, javaType, this._keySerializer), beanProperty);
    }

    public AbstractC4926g<Object> findKeySerializer(Class<?> cls, BeanProperty beanProperty) throws JsonMappingException {
        return findKeySerializer(this._config.constructType(cls), beanProperty);
    }

    public AbstractC4926g<Object> getDefaultNullKeySerializer() {
        return this._nullKeySerializer;
    }

    public AbstractC4926g<Object> getDefaultNullValueSerializer() {
        return this._nullValueSerializer;
    }

    public AbstractC4926g<Object> findNullKeySerializer(JavaType javaType, BeanProperty beanProperty) throws JsonMappingException {
        return this._nullKeySerializer;
    }

    public AbstractC4926g<Object> findNullValueSerializer(BeanProperty beanProperty) throws JsonMappingException {
        return this._nullValueSerializer;
    }

    public AbstractC4926g<Object> getUnknownTypeSerializer(Class<?> cls) {
        if (cls == Object.class) {
            return this._unknownTypeSerializer;
        }
        return new UnknownSerializer(cls);
    }

    public boolean isUnknownTypeSerializer(AbstractC4926g<?> gVar) {
        if (gVar == this._unknownTypeSerializer || gVar == null) {
            return true;
        }
        return isEnabled(SerializationFeature.FAIL_ON_EMPTY_BEANS) && gVar.getClass() == UnknownSerializer.class;
    }

    public AbstractC4926g<?> handlePrimaryContextualization(AbstractC4926g<?> gVar, BeanProperty beanProperty) throws JsonMappingException {
        return (gVar == null || !(gVar instanceof AbstractC5052e)) ? gVar : ((AbstractC5052e) gVar).createContextual(this, beanProperty);
    }

    public AbstractC4926g<?> handleSecondaryContextualization(AbstractC4926g<?> gVar, BeanProperty beanProperty) throws JsonMappingException {
        return (gVar == null || !(gVar instanceof AbstractC5052e)) ? gVar : ((AbstractC5052e) gVar).createContextual(this, beanProperty);
    }

    public final void defaultSerializeValue(Object obj, JsonGenerator jsonGenerator) throws IOException {
        if (obj != null) {
            findTypedValueSerializer(obj.getClass(), true, (BeanProperty) null).serialize(obj, jsonGenerator, this);
        } else if (this._stdNullValueSerializer) {
            jsonGenerator.mo52591u();
        } else {
            this._nullValueSerializer.serialize(null, jsonGenerator, this);
        }
    }

    public final void defaultSerializeField(String str, Object obj, JsonGenerator jsonGenerator) throws IOException {
        jsonGenerator.mo52637a(str);
        if (obj != null) {
            findTypedValueSerializer(obj.getClass(), true, (BeanProperty) null).serialize(obj, jsonGenerator, this);
        } else if (this._stdNullValueSerializer) {
            jsonGenerator.mo52591u();
        } else {
            this._nullValueSerializer.serialize(null, jsonGenerator, this);
        }
    }

    public final void defaultSerializeDateValue(long j, JsonGenerator jsonGenerator) throws IOException {
        if (isEnabled(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)) {
            jsonGenerator.mo52627b(j);
        } else {
            jsonGenerator.mo52619b(_dateFormat().format(new Date(j)));
        }
    }

    public final void defaultSerializeDateValue(Date date, JsonGenerator jsonGenerator) throws IOException {
        if (isEnabled(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)) {
            jsonGenerator.mo52627b(date.getTime());
        } else {
            jsonGenerator.mo52619b(_dateFormat().format(date));
        }
    }

    public void defaultSerializeDateKey(long j, JsonGenerator jsonGenerator) throws IOException {
        if (isEnabled(SerializationFeature.WRITE_DATE_KEYS_AS_TIMESTAMPS)) {
            jsonGenerator.mo52637a(String.valueOf(j));
        } else {
            jsonGenerator.mo52637a(_dateFormat().format(new Date(j)));
        }
    }

    public void defaultSerializeDateKey(Date date, JsonGenerator jsonGenerator) throws IOException {
        if (isEnabled(SerializationFeature.WRITE_DATE_KEYS_AS_TIMESTAMPS)) {
            jsonGenerator.mo52637a(String.valueOf(date.getTime()));
        } else {
            jsonGenerator.mo52637a(_dateFormat().format(date));
        }
    }

    public final void defaultSerializeNull(JsonGenerator jsonGenerator) throws IOException {
        if (this._stdNullValueSerializer) {
            jsonGenerator.mo52591u();
        } else {
            this._nullValueSerializer.serialize(null, jsonGenerator, this);
        }
    }

    public void reportMappingProblem(String str, Object... objArr) throws JsonMappingException {
        throw mappingException(str, objArr);
    }

    public <T> T reportBadTypeDefinition(AbstractC4862b bVar, String str, Object... objArr) throws JsonMappingException {
        throw InvalidDefinitionException.from(getGenerator(), String.format("Invalid type definition for type %s: %s", bVar != null ? C5105g.m52759i(bVar.m53817b()) : "N/A", _format(str, objArr)), bVar, (AbstractC4949j) null);
    }

    public <T> T reportBadPropertyDefinition(AbstractC4862b bVar, AbstractC4949j jVar, String str, Object... objArr) throws JsonMappingException {
        String _format = _format(str, objArr);
        String str2 = "N/A";
        String _quotedString = jVar != null ? _quotedString(jVar.getName()) : str2;
        if (bVar != null) {
            str2 = C5105g.m52759i(bVar.m53817b());
        }
        throw InvalidDefinitionException.from(getGenerator(), String.format("Invalid definition for property %s (of type %s): %s", _quotedString, str2, _format), bVar, jVar);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4863c
    public <T> T reportBadDefinition(JavaType javaType, String str) throws JsonMappingException {
        throw InvalidDefinitionException.from(getGenerator(), str, javaType);
    }

    public <T> T reportBadDefinition(JavaType javaType, String str, Throwable th) throws JsonMappingException {
        InvalidDefinitionException from = InvalidDefinitionException.from(getGenerator(), str, javaType);
        from.initCause(th);
        throw from;
    }

    public <T> T reportBadDefinition(Class<?> cls, String str, Throwable th) throws JsonMappingException {
        InvalidDefinitionException from = InvalidDefinitionException.from(getGenerator(), str, constructType(cls));
        from.initCause(th);
        throw from;
    }

    public void reportMappingProblem(Throwable th, String str, Object... objArr) throws JsonMappingException {
        throw JsonMappingException.from(getGenerator(), _format(str, objArr), th);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4863c
    public JsonMappingException invalidTypeIdException(JavaType javaType, String str, String str2) {
        return InvalidTypeIdException.from(null, _colonConcat(String.format("Could not resolve type id '%s' as a subtype of %s", str, javaType), str2), javaType, str);
    }

    @Deprecated
    public JsonMappingException mappingException(String str, Object... objArr) {
        return JsonMappingException.from(getGenerator(), _format(str, objArr));
    }

    @Deprecated
    protected JsonMappingException mappingException(Throwable th, String str, Object... objArr) {
        return JsonMappingException.from(getGenerator(), _format(str, objArr), th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void _reportIncompatibleRootType(Object obj, JavaType javaType) throws IOException {
        if (!javaType.isPrimitive() || !C5105g.m52757k(javaType.getRawClass()).isAssignableFrom(obj.getClass())) {
            reportBadDefinition(javaType, String.format("Incompatible types: declared root type (%s) vs %s", javaType, C5105g.m52770d(obj)));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4926g<Object> _findExplicitUntypedSerializer(Class<?> cls) throws JsonMappingException {
        AbstractC4926g<Object> b = this._knownSerializers.m52928b(cls);
        if (b == null && (b = this._serializerCache.m52914a(cls)) == null) {
            b = _createAndCacheUntypedSerializer(cls);
        }
        if (isUnknownTypeSerializer(b)) {
            return null;
        }
        return b;
    }

    protected AbstractC4926g<Object> _createAndCacheUntypedSerializer(Class<?> cls) throws JsonMappingException {
        AbstractC4926g<Object> gVar;
        JavaType constructType = this._config.constructType(cls);
        try {
            gVar = _createUntypedSerializer(constructType);
        } catch (IllegalArgumentException e) {
            gVar = null;
            reportMappingProblem(e, C5105g.m52760h(e), new Object[0]);
        }
        if (gVar != null) {
            this._serializerCache.m52913a(cls, constructType, gVar, this);
        }
        return gVar;
    }

    protected AbstractC4926g<Object> _createAndCacheUntypedSerializer(JavaType javaType) throws JsonMappingException {
        AbstractC4926g<Object> gVar;
        try {
            gVar = _createUntypedSerializer(javaType);
        } catch (IllegalArgumentException e) {
            gVar = null;
            reportMappingProblem(e, C5105g.m52760h(e), new Object[0]);
        }
        if (gVar != null) {
            this._serializerCache.m52915a(javaType, gVar, this);
        }
        return gVar;
    }

    protected AbstractC4926g<Object> _createUntypedSerializer(JavaType javaType) throws JsonMappingException {
        AbstractC4926g<Object> createSerializer;
        synchronized (this._serializerCache) {
            createSerializer = this._serializerFactory.createSerializer(this, javaType);
        }
        return createSerializer;
    }

    protected AbstractC4926g<Object> _handleContextualResolvable(AbstractC4926g<?> gVar, BeanProperty beanProperty) throws JsonMappingException {
        if (gVar instanceof AbstractC5057i) {
            ((AbstractC5057i) gVar).resolve(this);
        }
        return handleSecondaryContextualization(gVar, beanProperty);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4926g<Object> _handleResolvable(AbstractC4926g<?> gVar) throws JsonMappingException {
        if (gVar instanceof AbstractC5057i) {
            ((AbstractC5057i) gVar).resolve(this);
        }
        return gVar;
    }

    protected final DateFormat _dateFormat() {
        DateFormat dateFormat = this._dateFormat;
        if (dateFormat != null) {
            return dateFormat;
        }
        DateFormat dateFormat2 = (DateFormat) this._config.getDateFormat().clone();
        this._dateFormat = dateFormat2;
        return dateFormat2;
    }
}
