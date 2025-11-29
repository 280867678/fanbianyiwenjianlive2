package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.AbstractC4771b;
import com.fasterxml.jackson.core.AbstractC4775c;
import com.fasterxml.jackson.core.AbstractC4811g;
import com.fasterxml.jackson.core.AbstractC4825k;
import com.fasterxml.jackson.core.AbstractC4826l;
import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.C4781d;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.core.p164c.C4777b;
import com.fasterxml.jackson.core.p164c.C4778c;
import com.fasterxml.jackson.core.p164c.C4779d;
import com.fasterxml.jackson.core.type.AbstractC4827a;
import com.fasterxml.jackson.core.type.AbstractC4828b;
import com.fasterxml.jackson.databind.cfg.C4868d;
import com.fasterxml.jackson.databind.cfg.ContextAttributes;
import com.fasterxml.jackson.databind.deser.AbstractC4882f;
import com.fasterxml.jackson.databind.deser.C4879e;
import com.fasterxml.jackson.databind.deser.DefaultDeserializationContext;
import com.fasterxml.jackson.databind.node.C5044u;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.type.SimpleType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.C5105g;
import java.io.DataInput;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.net.URL;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class ObjectReader extends AbstractC4811g implements AbstractC4826l, Serializable {

    /* renamed from: a */
    private static final JavaType f14508a = SimpleType.constructUnsafe(AbstractC4920e.class);
    private static final long serialVersionUID = 2;
    protected final DeserializationConfig _config;
    protected final DefaultDeserializationContext _context;
    protected final C4879e _dataFormatReaders;
    private final C4779d _filter;
    protected final InjectableValues _injectableValues;
    protected final JsonFactory _parserFactory;
    protected final AbstractC4869d<Object> _rootDeserializer;
    protected final ConcurrentHashMap<JavaType, AbstractC4869d<Object>> _rootDeserializers;
    protected final AbstractC4775c _schema;
    protected final boolean _unwrapRoot;
    protected final Object _valueToUpdate;
    protected final JavaType _valueType;

    /* JADX INFO: Access modifiers changed from: protected */
    public ObjectReader(ObjectMapper objectMapper, DeserializationConfig deserializationConfig) {
        this(objectMapper, deserializationConfig, null, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ObjectReader(ObjectMapper objectMapper, DeserializationConfig deserializationConfig, JavaType javaType, Object obj, AbstractC4775c cVar, InjectableValues injectableValues) {
        this._config = deserializationConfig;
        this._context = objectMapper._deserializationContext;
        this._rootDeserializers = objectMapper._rootDeserializers;
        this._parserFactory = objectMapper._jsonFactory;
        this._valueType = javaType;
        this._valueToUpdate = obj;
        this._schema = cVar;
        this._injectableValues = injectableValues;
        this._unwrapRoot = deserializationConfig.useRootWrapping();
        this._rootDeserializer = _prefetchRootDeserializer(javaType);
        this._dataFormatReaders = null;
        this._filter = null;
    }

    protected ObjectReader(ObjectReader objectReader, DeserializationConfig deserializationConfig, JavaType javaType, AbstractC4869d<Object> dVar, Object obj, AbstractC4775c cVar, InjectableValues injectableValues, C4879e eVar) {
        this._config = deserializationConfig;
        this._context = objectReader._context;
        this._rootDeserializers = objectReader._rootDeserializers;
        this._parserFactory = objectReader._parserFactory;
        this._valueType = javaType;
        this._rootDeserializer = dVar;
        this._valueToUpdate = obj;
        this._schema = cVar;
        this._injectableValues = injectableValues;
        this._unwrapRoot = deserializationConfig.useRootWrapping();
        this._dataFormatReaders = eVar;
        this._filter = objectReader._filter;
    }

    protected ObjectReader(ObjectReader objectReader, DeserializationConfig deserializationConfig) {
        this._config = deserializationConfig;
        this._context = objectReader._context;
        this._rootDeserializers = objectReader._rootDeserializers;
        this._parserFactory = objectReader._parserFactory;
        this._valueType = objectReader._valueType;
        this._rootDeserializer = objectReader._rootDeserializer;
        this._valueToUpdate = objectReader._valueToUpdate;
        this._schema = objectReader._schema;
        this._injectableValues = objectReader._injectableValues;
        this._unwrapRoot = deserializationConfig.useRootWrapping();
        this._dataFormatReaders = objectReader._dataFormatReaders;
        this._filter = objectReader._filter;
    }

    protected ObjectReader(ObjectReader objectReader, JsonFactory jsonFactory) {
        this._config = (DeserializationConfig) objectReader._config.with(MapperFeature.SORT_PROPERTIES_ALPHABETICALLY, jsonFactory.requiresPropertyOrdering());
        this._context = objectReader._context;
        this._rootDeserializers = objectReader._rootDeserializers;
        this._parserFactory = jsonFactory;
        this._valueType = objectReader._valueType;
        this._rootDeserializer = objectReader._rootDeserializer;
        this._valueToUpdate = objectReader._valueToUpdate;
        this._schema = objectReader._schema;
        this._injectableValues = objectReader._injectableValues;
        this._unwrapRoot = objectReader._unwrapRoot;
        this._dataFormatReaders = objectReader._dataFormatReaders;
        this._filter = objectReader._filter;
    }

    protected ObjectReader(ObjectReader objectReader, C4779d dVar) {
        this._config = objectReader._config;
        this._context = objectReader._context;
        this._rootDeserializers = objectReader._rootDeserializers;
        this._parserFactory = objectReader._parserFactory;
        this._valueType = objectReader._valueType;
        this._rootDeserializer = objectReader._rootDeserializer;
        this._valueToUpdate = objectReader._valueToUpdate;
        this._schema = objectReader._schema;
        this._injectableValues = objectReader._injectableValues;
        this._unwrapRoot = objectReader._unwrapRoot;
        this._dataFormatReaders = objectReader._dataFormatReaders;
        this._filter = dVar;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4811g, com.fasterxml.jackson.core.AbstractC4826l
    public Version version() {
        return C4868d.f14528a;
    }

    protected ObjectReader _new(ObjectReader objectReader, JsonFactory jsonFactory) {
        return new ObjectReader(objectReader, jsonFactory);
    }

    protected ObjectReader _new(ObjectReader objectReader, DeserializationConfig deserializationConfig) {
        return new ObjectReader(objectReader, deserializationConfig);
    }

    protected ObjectReader _new(ObjectReader objectReader, DeserializationConfig deserializationConfig, JavaType javaType, AbstractC4869d<Object> dVar, Object obj, AbstractC4775c cVar, InjectableValues injectableValues, C4879e eVar) {
        return new ObjectReader(objectReader, deserializationConfig, javaType, dVar, obj, cVar, injectableValues, eVar);
    }

    protected <T> C4930i<T> _newIterator(JsonParser jsonParser, DeserializationContext deserializationContext, AbstractC4869d<?> dVar, boolean z) {
        return new C4930i<>(this._valueType, jsonParser, deserializationContext, dVar, z, this._valueToUpdate);
    }

    protected JsonToken _initForReading(DeserializationContext deserializationContext, JsonParser jsonParser) throws IOException {
        AbstractC4775c cVar = this._schema;
        if (cVar != null) {
            jsonParser.mo53964a(cVar);
        }
        this._config.initialize(jsonParser);
        JsonToken w = jsonParser.mo53940w();
        if (w == null && (w = jsonParser.mo52548n()) == null) {
            deserializationContext.reportInputMismatch(this._valueType, "No content to map due to end-of-input", new Object[0]);
        }
        return w;
    }

    protected void _initForMultiRead(DeserializationContext deserializationContext, JsonParser jsonParser) throws IOException {
        AbstractC4775c cVar = this._schema;
        if (cVar != null) {
            jsonParser.mo53964a(cVar);
        }
        this._config.initialize(jsonParser);
    }

    public ObjectReader with(DeserializationFeature deserializationFeature) {
        return _with(this._config.with(deserializationFeature));
    }

    public ObjectReader with(DeserializationFeature deserializationFeature, DeserializationFeature... deserializationFeatureArr) {
        return _with(this._config.with(deserializationFeature, deserializationFeatureArr));
    }

    public ObjectReader withFeatures(DeserializationFeature... deserializationFeatureArr) {
        return _with(this._config.withFeatures(deserializationFeatureArr));
    }

    public ObjectReader without(DeserializationFeature deserializationFeature) {
        return _with(this._config.without(deserializationFeature));
    }

    public ObjectReader without(DeserializationFeature deserializationFeature, DeserializationFeature... deserializationFeatureArr) {
        return _with(this._config.without(deserializationFeature, deserializationFeatureArr));
    }

    public ObjectReader withoutFeatures(DeserializationFeature... deserializationFeatureArr) {
        return _with(this._config.withoutFeatures(deserializationFeatureArr));
    }

    public ObjectReader with(JsonParser.Feature feature) {
        return _with(this._config.with(feature));
    }

    public ObjectReader withFeatures(JsonParser.Feature... featureArr) {
        return _with(this._config.withFeatures(featureArr));
    }

    public ObjectReader without(JsonParser.Feature feature) {
        return _with(this._config.without(feature));
    }

    public ObjectReader withoutFeatures(JsonParser.Feature... featureArr) {
        return _with(this._config.withoutFeatures(featureArr));
    }

    public ObjectReader with(AbstractC4771b bVar) {
        return _with(this._config.with(bVar));
    }

    public ObjectReader withFeatures(AbstractC4771b... bVarArr) {
        return _with(this._config.withFeatures(bVarArr));
    }

    public ObjectReader without(AbstractC4771b bVar) {
        return _with(this._config.without(bVar));
    }

    public ObjectReader withoutFeatures(AbstractC4771b... bVarArr) {
        return _with(this._config.withoutFeatures(bVarArr));
    }

    /* renamed from: at */
    public ObjectReader m53870at(String str) {
        return new ObjectReader(this, new C4778c(str));
    }

    /* renamed from: at */
    public ObjectReader m53871at(C4781d dVar) {
        return new ObjectReader(this, new C4778c(dVar));
    }

    public ObjectReader with(DeserializationConfig deserializationConfig) {
        return _with(deserializationConfig);
    }

    public ObjectReader with(InjectableValues injectableValues) {
        return this._injectableValues == injectableValues ? this : _new(this, this._config, this._valueType, this._rootDeserializer, this._valueToUpdate, this._schema, injectableValues, this._dataFormatReaders);
    }

    public ObjectReader with(JsonNodeFactory jsonNodeFactory) {
        return _with(this._config.with(jsonNodeFactory));
    }

    public ObjectReader with(JsonFactory jsonFactory) {
        if (jsonFactory == this._parserFactory) {
            return this;
        }
        ObjectReader _new = _new(this, jsonFactory);
        if (jsonFactory.getCodec() == null) {
            jsonFactory.setCodec(_new);
        }
        return _new;
    }

    public ObjectReader withRootName(String str) {
        return _with(this._config.withRootName(str));
    }

    public ObjectReader withRootName(PropertyName propertyName) {
        return _with(this._config.withRootName(propertyName));
    }

    public ObjectReader withoutRootName() {
        return _with(this._config.withRootName(PropertyName.NO_NAME));
    }

    public ObjectReader with(AbstractC4775c cVar) {
        if (this._schema == cVar) {
            return this;
        }
        _verifySchemaType(cVar);
        return _new(this, this._config, this._valueType, this._rootDeserializer, this._valueToUpdate, cVar, this._injectableValues, this._dataFormatReaders);
    }

    public ObjectReader forType(JavaType javaType) {
        if (javaType != null && javaType.equals(this._valueType)) {
            return this;
        }
        AbstractC4869d<Object> _prefetchRootDeserializer = _prefetchRootDeserializer(javaType);
        C4879e eVar = this._dataFormatReaders;
        if (eVar != null) {
            eVar = eVar.m53735a(javaType);
        }
        return _new(this, this._config, javaType, _prefetchRootDeserializer, this._valueToUpdate, this._schema, this._injectableValues, eVar);
    }

    public ObjectReader forType(Class<?> cls) {
        return forType(this._config.constructType(cls));
    }

    public ObjectReader forType(AbstractC4828b<?> bVar) {
        return forType(this._config.getTypeFactory().constructType(bVar.m54036a()));
    }

    @Deprecated
    public ObjectReader withType(JavaType javaType) {
        return forType(javaType);
    }

    @Deprecated
    public ObjectReader withType(Class<?> cls) {
        return forType(this._config.constructType(cls));
    }

    @Deprecated
    public ObjectReader withType(Type type) {
        return forType(this._config.getTypeFactory().constructType(type));
    }

    @Deprecated
    public ObjectReader withType(AbstractC4828b<?> bVar) {
        return forType(this._config.getTypeFactory().constructType(bVar.m54036a()));
    }

    public ObjectReader withValueToUpdate(Object obj) {
        if (obj == this._valueToUpdate) {
            return this;
        }
        if (obj == null) {
            return _new(this, this._config, this._valueType, this._rootDeserializer, null, this._schema, this._injectableValues, this._dataFormatReaders);
        }
        JavaType javaType = this._valueType;
        if (javaType == null) {
            javaType = this._config.constructType(obj.getClass());
        }
        return _new(this, this._config, javaType, this._rootDeserializer, obj, this._schema, this._injectableValues, this._dataFormatReaders);
    }

    public ObjectReader withView(Class<?> cls) {
        return _with(this._config.withView(cls));
    }

    public ObjectReader with(Locale locale) {
        return _with(this._config.with(locale));
    }

    public ObjectReader with(TimeZone timeZone) {
        return _with(this._config.with(timeZone));
    }

    public ObjectReader withHandler(AbstractC4882f fVar) {
        return _with(this._config.withHandler(fVar));
    }

    public ObjectReader with(Base64Variant base64Variant) {
        return _with(this._config.with(base64Variant));
    }

    public ObjectReader withFormatDetection(ObjectReader... objectReaderArr) {
        return withFormatDetection(new C4879e(objectReaderArr));
    }

    public ObjectReader withFormatDetection(C4879e eVar) {
        return _new(this, this._config, this._valueType, this._rootDeserializer, this._valueToUpdate, this._schema, this._injectableValues, eVar);
    }

    public ObjectReader with(ContextAttributes contextAttributes) {
        return _with(this._config.with(contextAttributes));
    }

    public ObjectReader withAttributes(Map<?, ?> map) {
        return _with(this._config.withAttributes(map));
    }

    public ObjectReader withAttribute(Object obj, Object obj2) {
        return _with(this._config.withAttribute(obj, obj2));
    }

    public ObjectReader withoutAttribute(Object obj) {
        return _with(this._config.withoutAttribute(obj));
    }

    protected ObjectReader _with(DeserializationConfig deserializationConfig) {
        if (deserializationConfig == this._config) {
            return this;
        }
        ObjectReader _new = _new(this, deserializationConfig);
        C4879e eVar = this._dataFormatReaders;
        return eVar != null ? _new.withFormatDetection(eVar.m53736a(deserializationConfig)) : _new;
    }

    public boolean isEnabled(DeserializationFeature deserializationFeature) {
        return this._config.isEnabled(deserializationFeature);
    }

    public boolean isEnabled(MapperFeature mapperFeature) {
        return this._config.isEnabled(mapperFeature);
    }

    public boolean isEnabled(JsonParser.Feature feature) {
        return this._parserFactory.isEnabled(feature);
    }

    public DeserializationConfig getConfig() {
        return this._config;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4811g
    public JsonFactory getFactory() {
        return this._parserFactory;
    }

    public TypeFactory getTypeFactory() {
        return this._config.getTypeFactory();
    }

    public ContextAttributes getAttributes() {
        return this._config.getAttributes();
    }

    public InjectableValues getInjectableValues() {
        return this._injectableValues;
    }

    public <T> T readValue(JsonParser jsonParser) throws IOException {
        return (T) _bind(jsonParser, this._valueToUpdate);
    }

    @Override // com.fasterxml.jackson.core.AbstractC4811g
    public <T> T readValue(JsonParser jsonParser, Class<T> cls) throws IOException {
        return (T) forType((Class<?>) cls).readValue(jsonParser);
    }

    @Override // com.fasterxml.jackson.core.AbstractC4811g
    public <T> T readValue(JsonParser jsonParser, AbstractC4828b<?> bVar) throws IOException {
        return (T) forType(bVar).readValue(jsonParser);
    }

    @Override // com.fasterxml.jackson.core.AbstractC4811g
    public <T> T readValue(JsonParser jsonParser, AbstractC4827a aVar) throws IOException {
        return (T) forType((JavaType) aVar).readValue(jsonParser);
    }

    public <T> T readValue(JsonParser jsonParser, JavaType javaType) throws IOException {
        return (T) forType(javaType).readValue(jsonParser);
    }

    @Override // com.fasterxml.jackson.core.AbstractC4811g
    public <T> Iterator<T> readValues(JsonParser jsonParser, Class<T> cls) throws IOException {
        return forType((Class<?>) cls).readValues(jsonParser);
    }

    @Override // com.fasterxml.jackson.core.AbstractC4811g
    public <T> Iterator<T> readValues(JsonParser jsonParser, AbstractC4828b<?> bVar) throws IOException {
        return forType(bVar).readValues(jsonParser);
    }

    @Override // com.fasterxml.jackson.core.AbstractC4811g
    public <T> Iterator<T> readValues(JsonParser jsonParser, AbstractC4827a aVar) throws IOException {
        return readValues(jsonParser, (JavaType) aVar);
    }

    public <T> Iterator<T> readValues(JsonParser jsonParser, JavaType javaType) throws IOException {
        return forType(javaType).readValues(jsonParser);
    }

    @Override // com.fasterxml.jackson.core.AbstractC4811g, com.fasterxml.jackson.core.AbstractC4824j
    public AbstractC4920e createArrayNode() {
        return this._config.getNodeFactory().arrayNode();
    }

    @Override // com.fasterxml.jackson.core.AbstractC4811g, com.fasterxml.jackson.core.AbstractC4824j
    public AbstractC4920e createObjectNode() {
        return this._config.getNodeFactory().objectNode();
    }

    @Override // com.fasterxml.jackson.core.AbstractC4811g, com.fasterxml.jackson.core.AbstractC4824j
    public JsonParser treeAsTokens(AbstractC4825k kVar) {
        return new C5044u((AbstractC4920e) kVar, withValueToUpdate(null));
    }

    @Override // com.fasterxml.jackson.core.AbstractC4811g, com.fasterxml.jackson.core.AbstractC4824j
    public <T extends AbstractC4825k> T readTree(JsonParser jsonParser) throws IOException {
        return _bindAsTree(jsonParser);
    }

    @Override // com.fasterxml.jackson.core.AbstractC4811g, com.fasterxml.jackson.core.AbstractC4824j
    public void writeTree(JsonGenerator jsonGenerator, AbstractC4825k kVar) {
        throw new UnsupportedOperationException();
    }

    public <T> T readValue(InputStream inputStream) throws IOException {
        C4879e eVar = this._dataFormatReaders;
        if (eVar != null) {
            return (T) _detectBindAndClose(eVar.m53733a(inputStream), false);
        }
        return (T) _bindAndClose(_considerFilter(this._parserFactory.createParser(inputStream), false));
    }

    public <T> T readValue(Reader reader) throws IOException {
        if (this._dataFormatReaders != null) {
            _reportUndetectableSource(reader);
        }
        return (T) _bindAndClose(_considerFilter(this._parserFactory.createParser(reader), false));
    }

    public <T> T readValue(String str) throws IOException {
        if (this._dataFormatReaders != null) {
            _reportUndetectableSource(str);
        }
        return (T) _bindAndClose(_considerFilter(this._parserFactory.createParser(str), false));
    }

    public <T> T readValue(byte[] bArr) throws IOException {
        if (this._dataFormatReaders != null) {
            return (T) _detectBindAndClose(bArr, 0, bArr.length);
        }
        return (T) _bindAndClose(_considerFilter(this._parserFactory.createParser(bArr), false));
    }

    public <T> T readValue(byte[] bArr, int i, int i2) throws IOException {
        if (this._dataFormatReaders != null) {
            return (T) _detectBindAndClose(bArr, i, i2);
        }
        return (T) _bindAndClose(_considerFilter(this._parserFactory.createParser(bArr, i, i2), false));
    }

    public <T> T readValue(File file) throws IOException {
        C4879e eVar = this._dataFormatReaders;
        if (eVar != null) {
            return (T) _detectBindAndClose(eVar.m53733a(_inputStream(file)), true);
        }
        return (T) _bindAndClose(_considerFilter(this._parserFactory.createParser(file), false));
    }

    public <T> T readValue(URL url) throws IOException {
        C4879e eVar = this._dataFormatReaders;
        if (eVar != null) {
            return (T) _detectBindAndClose(eVar.m53733a(_inputStream(url)), true);
        }
        return (T) _bindAndClose(_considerFilter(this._parserFactory.createParser(url), false));
    }

    public <T> T readValue(AbstractC4920e eVar) throws IOException {
        if (this._dataFormatReaders != null) {
            _reportUndetectableSource(eVar);
        }
        return (T) _bindAndClose(_considerFilter(treeAsTokens(eVar), false));
    }

    public <T> T readValue(DataInput dataInput) throws IOException {
        if (this._dataFormatReaders != null) {
            _reportUndetectableSource(dataInput);
        }
        return (T) _bindAndClose(_considerFilter(this._parserFactory.createParser(dataInput), false));
    }

    public AbstractC4920e readTree(InputStream inputStream) throws IOException {
        if (this._dataFormatReaders != null) {
            return _detectBindAndCloseAsTree(inputStream);
        }
        return _bindAndCloseAsTree(_considerFilter(this._parserFactory.createParser(inputStream), false));
    }

    public AbstractC4920e readTree(Reader reader) throws IOException {
        if (this._dataFormatReaders != null) {
            _reportUndetectableSource(reader);
        }
        return _bindAndCloseAsTree(_considerFilter(this._parserFactory.createParser(reader), false));
    }

    public AbstractC4920e readTree(String str) throws IOException {
        if (this._dataFormatReaders != null) {
            _reportUndetectableSource(str);
        }
        return _bindAndCloseAsTree(_considerFilter(this._parserFactory.createParser(str), false));
    }

    public AbstractC4920e readTree(DataInput dataInput) throws IOException {
        if (this._dataFormatReaders != null) {
            _reportUndetectableSource(dataInput);
        }
        return _bindAndCloseAsTree(_considerFilter(this._parserFactory.createParser(dataInput), false));
    }

    public <T> C4930i<T> readValues(JsonParser jsonParser) throws IOException {
        DefaultDeserializationContext createDeserializationContext = createDeserializationContext(jsonParser);
        return _newIterator(jsonParser, createDeserializationContext, _findRootDeserializer(createDeserializationContext), false);
    }

    public <T> C4930i<T> readValues(InputStream inputStream) throws IOException {
        C4879e eVar = this._dataFormatReaders;
        if (eVar != null) {
            return _detectBindAndReadValues(eVar.m53733a(inputStream), false);
        }
        return _bindAndReadValues(_considerFilter(this._parserFactory.createParser(inputStream), true));
    }

    public <T> C4930i<T> readValues(Reader reader) throws IOException {
        if (this._dataFormatReaders != null) {
            _reportUndetectableSource(reader);
        }
        JsonParser _considerFilter = _considerFilter(this._parserFactory.createParser(reader), true);
        DefaultDeserializationContext createDeserializationContext = createDeserializationContext(_considerFilter);
        _initForMultiRead(createDeserializationContext, _considerFilter);
        _considerFilter.mo52548n();
        return _newIterator(_considerFilter, createDeserializationContext, _findRootDeserializer(createDeserializationContext), true);
    }

    public <T> C4930i<T> readValues(String str) throws IOException {
        if (this._dataFormatReaders != null) {
            _reportUndetectableSource(str);
        }
        JsonParser _considerFilter = _considerFilter(this._parserFactory.createParser(str), true);
        DefaultDeserializationContext createDeserializationContext = createDeserializationContext(_considerFilter);
        _initForMultiRead(createDeserializationContext, _considerFilter);
        _considerFilter.mo52548n();
        return _newIterator(_considerFilter, createDeserializationContext, _findRootDeserializer(createDeserializationContext), true);
    }

    public <T> C4930i<T> readValues(byte[] bArr, int i, int i2) throws IOException {
        C4879e eVar = this._dataFormatReaders;
        if (eVar != null) {
            return _detectBindAndReadValues(eVar.m53731a(bArr, i, i2), false);
        }
        return _bindAndReadValues(_considerFilter(this._parserFactory.createParser(bArr, i, i2), true));
    }

    public final <T> C4930i<T> readValues(byte[] bArr) throws IOException {
        return readValues(bArr, 0, bArr.length);
    }

    public <T> C4930i<T> readValues(File file) throws IOException {
        C4879e eVar = this._dataFormatReaders;
        if (eVar != null) {
            return _detectBindAndReadValues(eVar.m53733a(_inputStream(file)), false);
        }
        return _bindAndReadValues(_considerFilter(this._parserFactory.createParser(file), true));
    }

    public <T> C4930i<T> readValues(URL url) throws IOException {
        C4879e eVar = this._dataFormatReaders;
        if (eVar != null) {
            return _detectBindAndReadValues(eVar.m53733a(_inputStream(url)), true);
        }
        return _bindAndReadValues(_considerFilter(this._parserFactory.createParser(url), true));
    }

    public <T> C4930i<T> readValues(DataInput dataInput) throws IOException {
        if (this._dataFormatReaders != null) {
            _reportUndetectableSource(dataInput);
        }
        return _bindAndReadValues(_considerFilter(this._parserFactory.createParser(dataInput), true));
    }

    @Override // com.fasterxml.jackson.core.AbstractC4811g
    public <T> T treeToValue(AbstractC4825k kVar, Class<T> cls) throws JsonProcessingException {
        try {
            return (T) readValue(treeAsTokens(kVar), cls);
        } catch (JsonProcessingException e) {
            throw e;
        } catch (IOException e2) {
            throw JsonMappingException.fromUnexpectedIOE(e2);
        }
    }

    @Override // com.fasterxml.jackson.core.AbstractC4811g
    public void writeValue(JsonGenerator jsonGenerator, Object obj) throws IOException {
        throw new UnsupportedOperationException("Not implemented for ObjectReader");
    }

    protected Object _bind(JsonParser jsonParser, Object obj) throws IOException {
        DefaultDeserializationContext createDeserializationContext = createDeserializationContext(jsonParser);
        JsonToken _initForReading = _initForReading(createDeserializationContext, jsonParser);
        if (_initForReading == JsonToken.VALUE_NULL) {
            if (obj == null) {
                obj = _findRootDeserializer(createDeserializationContext).getNullValue(createDeserializationContext);
            }
        } else if (!(_initForReading == JsonToken.END_ARRAY || _initForReading == JsonToken.END_OBJECT)) {
            AbstractC4869d<Object> _findRootDeserializer = _findRootDeserializer(createDeserializationContext);
            if (this._unwrapRoot) {
                obj = _unwrapAndDeserialize(jsonParser, createDeserializationContext, this._valueType, _findRootDeserializer);
            } else if (obj == null) {
                obj = _findRootDeserializer.deserialize(jsonParser, createDeserializationContext);
            } else {
                obj = _findRootDeserializer.deserialize(jsonParser, createDeserializationContext, obj);
            }
        }
        jsonParser.mo53976C();
        if (this._config.isEnabled(DeserializationFeature.FAIL_ON_TRAILING_TOKENS)) {
            _verifyNoTrailingTokens(jsonParser, createDeserializationContext, this._valueType);
        }
        return obj;
    }

    protected Object _bindAndClose(JsonParser jsonParser) throws IOException {
        Object obj;
        try {
            DefaultDeserializationContext createDeserializationContext = createDeserializationContext(jsonParser);
            JsonToken _initForReading = _initForReading(createDeserializationContext, jsonParser);
            if (_initForReading != JsonToken.VALUE_NULL) {
                if (!(_initForReading == JsonToken.END_ARRAY || _initForReading == JsonToken.END_OBJECT)) {
                    AbstractC4869d<Object> _findRootDeserializer = _findRootDeserializer(createDeserializationContext);
                    if (this._unwrapRoot) {
                        obj = _unwrapAndDeserialize(jsonParser, createDeserializationContext, this._valueType, _findRootDeserializer);
                    } else if (this._valueToUpdate == null) {
                        obj = _findRootDeserializer.deserialize(jsonParser, createDeserializationContext);
                    } else {
                        _findRootDeserializer.deserialize(jsonParser, createDeserializationContext, this._valueToUpdate);
                        obj = this._valueToUpdate;
                    }
                }
                obj = this._valueToUpdate;
            } else if (this._valueToUpdate == null) {
                obj = _findRootDeserializer(createDeserializationContext).getNullValue(createDeserializationContext);
            } else {
                obj = this._valueToUpdate;
            }
            if (this._config.isEnabled(DeserializationFeature.FAIL_ON_TRAILING_TOKENS)) {
                _verifyNoTrailingTokens(jsonParser, createDeserializationContext, this._valueType);
            }
            if (jsonParser != null) {
                jsonParser.close();
            }
            return obj;
        } finally {
            try {
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final AbstractC4920e _bindAndCloseAsTree(JsonParser jsonParser) throws IOException {
        try {
            AbstractC4920e _bindAsTree = _bindAsTree(jsonParser);
            if (jsonParser != null) {
                jsonParser.close();
            }
            return _bindAsTree;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (jsonParser != null) {
                    if (th != null) {
                        try {
                            jsonParser.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                    } else {
                        jsonParser.close();
                    }
                }
                throw th2;
            }
        }
    }

    protected final AbstractC4920e _bindAsTree(JsonParser jsonParser) throws IOException {
        Object obj;
        this._config.initialize(jsonParser);
        AbstractC4775c cVar = this._schema;
        if (cVar != null) {
            jsonParser.mo53964a(cVar);
        }
        JsonToken w = jsonParser.mo53940w();
        if (w == null && (w = jsonParser.mo52548n()) == null) {
            return null;
        }
        DefaultDeserializationContext createDeserializationContext = createDeserializationContext(jsonParser);
        if (w == JsonToken.VALUE_NULL) {
            return createDeserializationContext.getNodeFactory().nullNode();
        }
        AbstractC4869d<Object> _findTreeDeserializer = _findTreeDeserializer(createDeserializationContext);
        if (this._unwrapRoot) {
            obj = _unwrapAndDeserialize(jsonParser, createDeserializationContext, f14508a, _findTreeDeserializer);
        } else {
            Object deserialize = _findTreeDeserializer.deserialize(jsonParser, createDeserializationContext);
            if (this._config.isEnabled(DeserializationFeature.FAIL_ON_TRAILING_TOKENS)) {
                _verifyNoTrailingTokens(jsonParser, createDeserializationContext, f14508a);
            }
            obj = deserialize;
        }
        return (AbstractC4920e) obj;
    }

    protected <T> C4930i<T> _bindAndReadValues(JsonParser jsonParser) throws IOException {
        DefaultDeserializationContext createDeserializationContext = createDeserializationContext(jsonParser);
        _initForMultiRead(createDeserializationContext, jsonParser);
        jsonParser.mo52548n();
        return _newIterator(jsonParser, createDeserializationContext, _findRootDeserializer(createDeserializationContext), true);
    }

    protected Object _unwrapAndDeserialize(JsonParser jsonParser, DeserializationContext deserializationContext, JavaType javaType, AbstractC4869d<Object> dVar) throws IOException {
        Object obj;
        String simpleName = this._config.findRootName(javaType).getSimpleName();
        if (jsonParser.mo53940w() != JsonToken.START_OBJECT) {
            deserializationContext.reportWrongTokenException(javaType, JsonToken.START_OBJECT, "Current token not START_OBJECT (needed to unwrap root name '%s'), but %s", simpleName, jsonParser.mo53940w());
        }
        if (jsonParser.mo52548n() != JsonToken.FIELD_NAME) {
            deserializationContext.reportWrongTokenException(javaType, JsonToken.FIELD_NAME, "Current token not FIELD_NAME (to contain expected root name '%s'), but %s", simpleName, jsonParser.mo53940w());
        }
        Object E = jsonParser.mo52585E();
        if (!simpleName.equals(E)) {
            deserializationContext.reportInputMismatch(javaType, "Root name '%s' does not match expected ('%s') for type %s", E, simpleName, javaType);
        }
        jsonParser.mo52548n();
        Object obj2 = this._valueToUpdate;
        if (obj2 == null) {
            obj = dVar.deserialize(jsonParser, deserializationContext);
        } else {
            dVar.deserialize(jsonParser, deserializationContext, obj2);
            obj = this._valueToUpdate;
        }
        if (jsonParser.mo52548n() != JsonToken.END_OBJECT) {
            deserializationContext.reportWrongTokenException(javaType, JsonToken.END_OBJECT, "Current token not END_OBJECT (to match wrapper object with root name '%s'), but %s", simpleName, jsonParser.mo53940w());
        }
        if (this._config.isEnabled(DeserializationFeature.FAIL_ON_TRAILING_TOKENS)) {
            _verifyNoTrailingTokens(jsonParser, deserializationContext, this._valueType);
        }
        return obj;
    }

    protected JsonParser _considerFilter(JsonParser jsonParser, boolean z) {
        return (this._filter == null || C4777b.class.isInstance(jsonParser)) ? jsonParser : new C4777b(jsonParser, this._filter, false, z);
    }

    protected final void _verifyNoTrailingTokens(JsonParser jsonParser, DeserializationContext deserializationContext, JavaType javaType) throws IOException {
        Object obj;
        JsonToken n = jsonParser.mo52548n();
        if (n != null) {
            Class<?> a = C5105g.m52808a(javaType);
            if (a == null && (obj = this._valueToUpdate) != null) {
                a = obj.getClass();
            }
            deserializationContext.reportTrailingTokens(a, jsonParser, n);
        }
    }

    protected Object _detectBindAndClose(byte[] bArr, int i, int i2) throws IOException {
        C4879e.C4881b a = this._dataFormatReaders.m53731a(bArr, i, i2);
        if (!a.m53727a()) {
            _reportUnkownFormat(this._dataFormatReaders, a);
        }
        return a.m53725c()._bindAndClose(a.m53723e());
    }

    protected Object _detectBindAndClose(C4879e.C4881b bVar, boolean z) throws IOException {
        if (!bVar.m53727a()) {
            _reportUnkownFormat(this._dataFormatReaders, bVar);
        }
        JsonParser e = bVar.m53723e();
        if (z) {
            e.mo53966a(JsonParser.Feature.AUTO_CLOSE_SOURCE);
        }
        return bVar.m53725c()._bindAndClose(e);
    }

    protected <T> C4930i<T> _detectBindAndReadValues(C4879e.C4881b bVar, boolean z) throws IOException {
        if (!bVar.m53727a()) {
            _reportUnkownFormat(this._dataFormatReaders, bVar);
        }
        JsonParser e = bVar.m53723e();
        if (z) {
            e.mo53966a(JsonParser.Feature.AUTO_CLOSE_SOURCE);
        }
        return bVar.m53725c()._bindAndReadValues(e);
    }

    protected AbstractC4920e _detectBindAndCloseAsTree(InputStream inputStream) throws IOException {
        C4879e.C4881b a = this._dataFormatReaders.m53733a(inputStream);
        if (!a.m53727a()) {
            _reportUnkownFormat(this._dataFormatReaders, a);
        }
        JsonParser e = a.m53723e();
        e.mo53966a(JsonParser.Feature.AUTO_CLOSE_SOURCE);
        return a.m53725c()._bindAndCloseAsTree(e);
    }

    protected void _reportUnkownFormat(C4879e eVar, C4879e.C4881b bVar) throws JsonProcessingException {
        throw new JsonParseException((JsonParser) null, "Cannot detect format from input, does not look like any of detectable formats " + eVar.toString());
    }

    protected void _verifySchemaType(AbstractC4775c cVar) {
        if (cVar != null && !this._parserFactory.canUseSchema(cVar)) {
            throw new IllegalArgumentException("Cannot use FormatSchema of type " + cVar.getClass().getName() + " for format " + this._parserFactory.getFormatName());
        }
    }

    protected DefaultDeserializationContext createDeserializationContext(JsonParser jsonParser) {
        return this._context.createInstance(this._config, jsonParser, this._injectableValues);
    }

    protected InputStream _inputStream(URL url) throws IOException {
        return url.openStream();
    }

    protected InputStream _inputStream(File file) throws IOException {
        return new FileInputStream(file);
    }

    protected void _reportUndetectableSource(Object obj) throws JsonProcessingException {
        throw new JsonParseException((JsonParser) null, "Cannot use source of type " + obj.getClass().getName() + " with format auto-detection: must be byte- not char-based");
    }

    protected AbstractC4869d<Object> _findRootDeserializer(DeserializationContext deserializationContext) throws JsonMappingException {
        AbstractC4869d<Object> dVar = this._rootDeserializer;
        if (dVar != null) {
            return dVar;
        }
        JavaType javaType = this._valueType;
        if (javaType == null) {
            deserializationContext.reportBadDefinition((JavaType) null, "No value type configured for ObjectReader");
        }
        AbstractC4869d<Object> dVar2 = this._rootDeserializers.get(javaType);
        if (dVar2 != null) {
            return dVar2;
        }
        AbstractC4869d<Object> findRootValueDeserializer = deserializationContext.findRootValueDeserializer(javaType);
        if (findRootValueDeserializer == null) {
            deserializationContext.reportBadDefinition(javaType, "Cannot find a deserializer for type " + javaType);
        }
        this._rootDeserializers.put(javaType, findRootValueDeserializer);
        return findRootValueDeserializer;
    }

    protected AbstractC4869d<Object> _findTreeDeserializer(DeserializationContext deserializationContext) throws JsonMappingException {
        AbstractC4869d<Object> dVar = this._rootDeserializers.get(f14508a);
        if (dVar == null) {
            dVar = deserializationContext.findRootValueDeserializer(f14508a);
            if (dVar == null) {
                JavaType javaType = f14508a;
                deserializationContext.reportBadDefinition(javaType, "Cannot find a deserializer for type " + f14508a);
            }
            this._rootDeserializers.put(f14508a, dVar);
        }
        return dVar;
    }

    protected AbstractC4869d<Object> _prefetchRootDeserializer(JavaType javaType) {
        if (javaType == null || !this._config.isEnabled(DeserializationFeature.EAGER_DESERIALIZER_FETCH)) {
            return null;
        }
        AbstractC4869d<Object> dVar = this._rootDeserializers.get(javaType);
        if (dVar != null) {
            return dVar;
        }
        try {
            AbstractC4869d<Object> findRootValueDeserializer = createDeserializationContext(null).findRootValueDeserializer(javaType);
            if (findRootValueDeserializer != null) {
                try {
                    this._rootDeserializers.put(javaType, findRootValueDeserializer);
                } catch (JsonProcessingException unused) {
                    return findRootValueDeserializer;
                }
            }
            return findRootValueDeserializer;
        } catch (JsonProcessingException unused2) {
            return dVar;
        }
    }
}
