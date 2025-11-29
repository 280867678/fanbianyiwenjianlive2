package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AbstractC4862b;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer;
import com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap;
import com.fasterxml.jackson.databind.deser.impl.C4891c;
import com.fasterxml.jackson.databind.deser.impl.C4901f;
import com.fasterxml.jackson.databind.deser.impl.ObjectIdReader;
import com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.util.C5122t;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.io.IOException;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public class BuilderBasedDeserializer extends BeanDeserializerBase {
    private static final long serialVersionUID = 1;
    protected final AnnotatedMethod _buildMethod;
    protected final JavaType _targetType;

    public BuilderBasedDeserializer(C4875a aVar, AbstractC4862b bVar, JavaType javaType, BeanPropertyMap beanPropertyMap, Map<String, SettableBeanProperty> map, Set<String> set, boolean z, boolean z2) {
        super(aVar, bVar, beanPropertyMap, map, set, z, z2);
        this._targetType = javaType;
        this._buildMethod = aVar.m53754f();
        if (this._objectIdReader != null) {
            throw new IllegalArgumentException("Cannot use Object Id with Builder-based deserialization (type " + bVar.m53818a() + ")");
        }
    }

    @Deprecated
    public BuilderBasedDeserializer(C4875a aVar, AbstractC4862b bVar, BeanPropertyMap beanPropertyMap, Map<String, SettableBeanProperty> map, Set<String> set, boolean z, boolean z2) {
        this(aVar, bVar, bVar.m53818a(), beanPropertyMap, map, set, z, z2);
    }

    protected BuilderBasedDeserializer(BuilderBasedDeserializer builderBasedDeserializer) {
        this(builderBasedDeserializer, builderBasedDeserializer._ignoreAllUnknown);
    }

    protected BuilderBasedDeserializer(BuilderBasedDeserializer builderBasedDeserializer, boolean z) {
        super(builderBasedDeserializer, z);
        this._buildMethod = builderBasedDeserializer._buildMethod;
        this._targetType = builderBasedDeserializer._targetType;
    }

    protected BuilderBasedDeserializer(BuilderBasedDeserializer builderBasedDeserializer, NameTransformer nameTransformer) {
        super(builderBasedDeserializer, nameTransformer);
        this._buildMethod = builderBasedDeserializer._buildMethod;
        this._targetType = builderBasedDeserializer._targetType;
    }

    public BuilderBasedDeserializer(BuilderBasedDeserializer builderBasedDeserializer, ObjectIdReader objectIdReader) {
        super(builderBasedDeserializer, objectIdReader);
        this._buildMethod = builderBasedDeserializer._buildMethod;
        this._targetType = builderBasedDeserializer._targetType;
    }

    public BuilderBasedDeserializer(BuilderBasedDeserializer builderBasedDeserializer, Set<String> set) {
        super(builderBasedDeserializer, set);
        this._buildMethod = builderBasedDeserializer._buildMethod;
        this._targetType = builderBasedDeserializer._targetType;
    }

    public BuilderBasedDeserializer(BuilderBasedDeserializer builderBasedDeserializer, BeanPropertyMap beanPropertyMap) {
        super(builderBasedDeserializer, beanPropertyMap);
        this._buildMethod = builderBasedDeserializer._buildMethod;
        this._targetType = builderBasedDeserializer._targetType;
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase, com.fasterxml.jackson.databind.AbstractC4869d
    public AbstractC4869d<Object> unwrappingDeserializer(NameTransformer nameTransformer) {
        return new BuilderBasedDeserializer(this, nameTransformer);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    public BeanDeserializerBase withObjectIdReader(ObjectIdReader objectIdReader) {
        return new BuilderBasedDeserializer(this, objectIdReader);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    public BeanDeserializerBase withIgnorableProperties(Set<String> set) {
        return new BuilderBasedDeserializer(this, set);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    public BeanDeserializerBase withBeanProperties(BeanPropertyMap beanPropertyMap) {
        return new BuilderBasedDeserializer(this, beanPropertyMap);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    protected BeanDeserializerBase asArrayDeserializer() {
        return new BeanAsArrayBuilderDeserializer(this, this._targetType, this._beanProperties.getPropertiesInInsertionOrder(), this._buildMethod);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase, com.fasterxml.jackson.databind.AbstractC4869d
    public Boolean supportsUpdate(DeserializationConfig deserializationConfig) {
        return Boolean.FALSE;
    }

    protected Object finishBuild(DeserializationContext deserializationContext, Object obj) throws IOException {
        AnnotatedMethod annotatedMethod = this._buildMethod;
        if (annotatedMethod == null) {
            return obj;
        }
        try {
            return annotatedMethod.getMember().invoke(obj, null);
        } catch (Exception e) {
            return wrapInstantiationProblem(e, deserializationContext);
        }
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (jsonParser.mo53977A()) {
            JsonToken n = jsonParser.mo52548n();
            if (this._vanillaProcessing) {
                return finishBuild(deserializationContext, m53786a(jsonParser, deserializationContext, n));
            }
            return finishBuild(deserializationContext, deserializeFromObject(jsonParser, deserializationContext));
        }
        switch (jsonParser.mo53939x()) {
            case 2:
            case 5:
                return finishBuild(deserializationContext, deserializeFromObject(jsonParser, deserializationContext));
            case 3:
                return finishBuild(deserializationContext, deserializeFromArray(jsonParser, deserializationContext));
            case 4:
            case 11:
            default:
                return deserializationContext.handleUnexpectedToken(handledType(), jsonParser);
            case 6:
                return finishBuild(deserializationContext, deserializeFromString(jsonParser, deserializationContext));
            case 7:
                return finishBuild(deserializationContext, deserializeFromNumber(jsonParser, deserializationContext));
            case 8:
                return finishBuild(deserializationContext, deserializeFromDouble(jsonParser, deserializationContext));
            case 9:
            case 10:
                return finishBuild(deserializationContext, deserializeFromBoolean(jsonParser, deserializationContext));
            case 12:
                return jsonParser.mo52571W();
        }
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        JavaType javaType = this._targetType;
        Class<?> handledType = handledType();
        Class<?> cls = obj.getClass();
        if (handledType.isAssignableFrom(cls)) {
            return deserializationContext.reportBadDefinition(javaType, String.format("Deserialization of %s by passing existing Builder (%s) instance not supported", javaType, handledType.getName()));
        }
        return deserializationContext.reportBadDefinition(javaType, String.format("Deserialization of %s by passing existing instance (of %s) not supported", javaType, cls.getName()));
    }

    /* renamed from: a */
    private final Object m53786a(JsonParser jsonParser, DeserializationContext deserializationContext, JsonToken jsonToken) throws IOException {
        Object createUsingDefault = this._valueInstantiator.createUsingDefault(deserializationContext);
        while (jsonParser.mo53940w() == JsonToken.FIELD_NAME) {
            String E = jsonParser.mo52585E();
            jsonParser.mo52548n();
            SettableBeanProperty find = this._beanProperties.find(E);
            if (find != null) {
                try {
                    createUsingDefault = find.deserializeSetAndReturn(jsonParser, deserializationContext, createUsingDefault);
                } catch (Exception e) {
                    wrapAndThrow(e, createUsingDefault, E, deserializationContext);
                }
            } else {
                handleUnknownVanilla(jsonParser, deserializationContext, createUsingDefault, E);
            }
            jsonParser.mo52548n();
        }
        return createUsingDefault;
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    public Object deserializeFromObject(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Class<?> activeView;
        if (!this._nonStandardCreation) {
            Object createUsingDefault = this._valueInstantiator.createUsingDefault(deserializationContext);
            if (this._injectables != null) {
                injectValues(deserializationContext, createUsingDefault);
            }
            if (this._needViewProcesing && (activeView = deserializationContext.getActiveView()) != null) {
                return deserializeWithView(jsonParser, deserializationContext, createUsingDefault, activeView);
            }
            while (jsonParser.mo53940w() == JsonToken.FIELD_NAME) {
                String E = jsonParser.mo52585E();
                jsonParser.mo52548n();
                SettableBeanProperty find = this._beanProperties.find(E);
                if (find != null) {
                    try {
                        createUsingDefault = find.deserializeSetAndReturn(jsonParser, deserializationContext, createUsingDefault);
                    } catch (Exception e) {
                        wrapAndThrow(e, createUsingDefault, E, deserializationContext);
                    }
                } else {
                    handleUnknownVanilla(jsonParser, deserializationContext, createUsingDefault, E);
                }
                jsonParser.mo52548n();
            }
            return createUsingDefault;
        } else if (this._unwrappedPropertyHandler != null) {
            return deserializeWithUnwrapped(jsonParser, deserializationContext);
        } else {
            if (this._externalTypeIdHandler != null) {
                return deserializeWithExternalTypeId(jsonParser, deserializationContext);
            }
            return deserializeFromObjectUsingNonDefault(jsonParser, deserializationContext);
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    protected Object _deserializeUsingPropertyBased(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object obj;
        PropertyBasedCreator propertyBasedCreator = this._propertyBasedCreator;
        C4901f a = propertyBasedCreator.m53683a(jsonParser, deserializationContext, this._objectIdReader);
        Class<?> activeView = this._needViewProcesing ? deserializationContext.getActiveView() : null;
        JsonToken w = jsonParser.mo53940w();
        C5122t tVar = null;
        while (w == JsonToken.FIELD_NAME) {
            String E = jsonParser.mo52585E();
            jsonParser.mo52548n();
            SettableBeanProperty a2 = propertyBasedCreator.m53678a(E);
            if (a2 != null) {
                if (activeView != null && !a2.visibleInView(activeView)) {
                    jsonParser.mo53025s();
                } else if (a.m53637a(a2, a2.deserialize(jsonParser, deserializationContext))) {
                    jsonParser.mo52548n();
                    try {
                        Object a3 = propertyBasedCreator.m53682a(deserializationContext, a);
                        if (a3.getClass() != this._beanType.getRawClass()) {
                            return handlePolymorphic(jsonParser, deserializationContext, a3, tVar);
                        }
                        if (tVar != null) {
                            a3 = handleUnknownProperties(deserializationContext, a3, tVar);
                        }
                        return _deserialize(jsonParser, deserializationContext, a3);
                    } catch (Exception e) {
                        wrapAndThrow(e, this._beanType.getRawClass(), E, deserializationContext);
                    }
                } else {
                    continue;
                }
            } else if (!a.m53635a(E)) {
                SettableBeanProperty find = this._beanProperties.find(E);
                if (find != null) {
                    a.m53631b(find, find.deserialize(jsonParser, deserializationContext));
                } else if (this._ignorableProps != null && this._ignorableProps.contains(E)) {
                    handleIgnoredProperty(jsonParser, deserializationContext, handledType(), E);
                } else if (this._anySetter != null) {
                    a.m53639a(this._anySetter, E, this._anySetter.deserialize(jsonParser, deserializationContext));
                } else {
                    if (tVar == null) {
                        tVar = new C5122t(jsonParser, deserializationContext);
                    }
                    tVar.mo52637a(E);
                    tVar.mo52625b(jsonParser);
                }
            }
            w = jsonParser.mo52548n();
        }
        try {
            obj = propertyBasedCreator.m53682a(deserializationContext, a);
        } catch (Exception e2) {
            obj = wrapInstantiationProblem(e2, deserializationContext);
        }
        if (tVar == null) {
            return obj;
        }
        if (obj.getClass() != this._beanType.getRawClass()) {
            return handlePolymorphic(null, deserializationContext, obj, tVar);
        }
        return handleUnknownProperties(deserializationContext, obj, tVar);
    }

    protected final Object _deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        Class<?> activeView;
        if (this._injectables != null) {
            injectValues(deserializationContext, obj);
        }
        if (this._unwrappedPropertyHandler != null) {
            if (jsonParser.mo53965a(JsonToken.START_OBJECT)) {
                jsonParser.mo52548n();
            }
            C5122t tVar = new C5122t(jsonParser, deserializationContext);
            tVar.mo52593s();
            return deserializeWithUnwrapped(jsonParser, deserializationContext, obj, tVar);
        } else if (this._externalTypeIdHandler != null) {
            return deserializeWithExternalTypeId(jsonParser, deserializationContext, obj);
        } else {
            if (this._needViewProcesing && (activeView = deserializationContext.getActiveView()) != null) {
                return deserializeWithView(jsonParser, deserializationContext, obj, activeView);
            }
            JsonToken w = jsonParser.mo53940w();
            if (w == JsonToken.START_OBJECT) {
                w = jsonParser.mo52548n();
            }
            while (w == JsonToken.FIELD_NAME) {
                String E = jsonParser.mo52585E();
                jsonParser.mo52548n();
                SettableBeanProperty find = this._beanProperties.find(E);
                if (find != null) {
                    try {
                        obj = find.deserializeSetAndReturn(jsonParser, deserializationContext, obj);
                    } catch (Exception e) {
                        wrapAndThrow(e, obj, E, deserializationContext);
                    }
                } else {
                    handleUnknownVanilla(jsonParser, deserializationContext, handledType(), E);
                }
                w = jsonParser.mo52548n();
            }
            return obj;
        }
    }

    protected final Object deserializeWithView(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, Class<?> cls) throws IOException {
        JsonToken w = jsonParser.mo53940w();
        while (w == JsonToken.FIELD_NAME) {
            String E = jsonParser.mo52585E();
            jsonParser.mo52548n();
            SettableBeanProperty find = this._beanProperties.find(E);
            if (find == null) {
                handleUnknownVanilla(jsonParser, deserializationContext, obj, E);
            } else if (!find.visibleInView(cls)) {
                jsonParser.mo53025s();
            } else {
                try {
                    obj = find.deserializeSetAndReturn(jsonParser, deserializationContext, obj);
                } catch (Exception e) {
                    wrapAndThrow(e, obj, E, deserializationContext);
                }
            }
            w = jsonParser.mo52548n();
        }
        return obj;
    }

    protected Object deserializeWithUnwrapped(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (this._delegateDeserializer != null) {
            return this._valueInstantiator.createUsingDelegate(deserializationContext, this._delegateDeserializer.deserialize(jsonParser, deserializationContext));
        }
        if (this._propertyBasedCreator != null) {
            return deserializeUsingPropertyBasedWithUnwrapped(jsonParser, deserializationContext);
        }
        C5122t tVar = new C5122t(jsonParser, deserializationContext);
        tVar.mo52593s();
        Object createUsingDefault = this._valueInstantiator.createUsingDefault(deserializationContext);
        if (this._injectables != null) {
            injectValues(deserializationContext, createUsingDefault);
        }
        Class<?> activeView = this._needViewProcesing ? deserializationContext.getActiveView() : null;
        while (jsonParser.mo53940w() == JsonToken.FIELD_NAME) {
            String E = jsonParser.mo52585E();
            jsonParser.mo52548n();
            SettableBeanProperty find = this._beanProperties.find(E);
            if (find != null) {
                if (activeView == null || find.visibleInView(activeView)) {
                    try {
                        createUsingDefault = find.deserializeSetAndReturn(jsonParser, deserializationContext, createUsingDefault);
                    } catch (Exception e) {
                        wrapAndThrow(e, createUsingDefault, E, deserializationContext);
                    }
                } else {
                    jsonParser.mo53025s();
                }
            } else if (this._ignorableProps == null || !this._ignorableProps.contains(E)) {
                tVar.mo52637a(E);
                tVar.mo52625b(jsonParser);
                if (this._anySetter != null) {
                    try {
                        this._anySetter.deserializeAndSet(jsonParser, deserializationContext, createUsingDefault, E);
                    } catch (Exception e2) {
                        wrapAndThrow(e2, createUsingDefault, E, deserializationContext);
                    }
                }
            } else {
                handleIgnoredProperty(jsonParser, deserializationContext, createUsingDefault, E);
            }
            jsonParser.mo52548n();
        }
        tVar.mo52592t();
        return this._unwrappedPropertyHandler.m53617a(jsonParser, deserializationContext, createUsingDefault, tVar);
    }

    protected Object deserializeUsingPropertyBasedWithUnwrapped(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        PropertyBasedCreator propertyBasedCreator = this._propertyBasedCreator;
        C4901f a = propertyBasedCreator.m53683a(jsonParser, deserializationContext, this._objectIdReader);
        C5122t tVar = new C5122t(jsonParser, deserializationContext);
        tVar.mo52593s();
        JsonToken w = jsonParser.mo53940w();
        while (w == JsonToken.FIELD_NAME) {
            String E = jsonParser.mo52585E();
            jsonParser.mo52548n();
            SettableBeanProperty a2 = propertyBasedCreator.m53678a(E);
            if (a2 != null) {
                if (a.m53637a(a2, a2.deserialize(jsonParser, deserializationContext))) {
                    jsonParser.mo52548n();
                    try {
                        Object a3 = propertyBasedCreator.m53682a(deserializationContext, a);
                        if (a3.getClass() != this._beanType.getRawClass()) {
                            return handlePolymorphic(jsonParser, deserializationContext, a3, tVar);
                        }
                        return deserializeWithUnwrapped(jsonParser, deserializationContext, a3, tVar);
                    } catch (Exception e) {
                        wrapAndThrow(e, this._beanType.getRawClass(), E, deserializationContext);
                    }
                } else {
                    continue;
                }
            } else if (!a.m53635a(E)) {
                SettableBeanProperty find = this._beanProperties.find(E);
                if (find != null) {
                    a.m53631b(find, find.deserialize(jsonParser, deserializationContext));
                } else if (this._ignorableProps == null || !this._ignorableProps.contains(E)) {
                    tVar.mo52637a(E);
                    tVar.mo52625b(jsonParser);
                    if (this._anySetter != null) {
                        a.m53639a(this._anySetter, E, this._anySetter.deserialize(jsonParser, deserializationContext));
                    }
                } else {
                    handleIgnoredProperty(jsonParser, deserializationContext, handledType(), E);
                }
            }
            w = jsonParser.mo52548n();
        }
        tVar.mo52592t();
        try {
            return this._unwrappedPropertyHandler.m53617a(jsonParser, deserializationContext, propertyBasedCreator.m53682a(deserializationContext, a), tVar);
        } catch (Exception e2) {
            return wrapInstantiationProblem(e2, deserializationContext);
        }
    }

    protected Object deserializeWithUnwrapped(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, C5122t tVar) throws IOException {
        Class<?> activeView = this._needViewProcesing ? deserializationContext.getActiveView() : null;
        JsonToken w = jsonParser.mo53940w();
        while (w == JsonToken.FIELD_NAME) {
            String E = jsonParser.mo52585E();
            SettableBeanProperty find = this._beanProperties.find(E);
            jsonParser.mo52548n();
            if (find != null) {
                if (activeView == null || find.visibleInView(activeView)) {
                    try {
                        obj = find.deserializeSetAndReturn(jsonParser, deserializationContext, obj);
                    } catch (Exception e) {
                        wrapAndThrow(e, obj, E, deserializationContext);
                    }
                } else {
                    jsonParser.mo53025s();
                }
            } else if (this._ignorableProps == null || !this._ignorableProps.contains(E)) {
                tVar.mo52637a(E);
                tVar.mo52625b(jsonParser);
                if (this._anySetter != null) {
                    this._anySetter.deserializeAndSet(jsonParser, deserializationContext, obj, E);
                }
            } else {
                handleIgnoredProperty(jsonParser, deserializationContext, obj, E);
            }
            w = jsonParser.mo52548n();
        }
        tVar.mo52592t();
        return this._unwrappedPropertyHandler.m53617a(jsonParser, deserializationContext, obj, tVar);
    }

    protected Object deserializeWithExternalTypeId(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (this._propertyBasedCreator != null) {
            return deserializeUsingPropertyBasedWithExternalTypeId(jsonParser, deserializationContext);
        }
        return deserializeWithExternalTypeId(jsonParser, deserializationContext, this._valueInstantiator.createUsingDefault(deserializationContext));
    }

    protected Object deserializeWithExternalTypeId(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        Class<?> activeView = this._needViewProcesing ? deserializationContext.getActiveView() : null;
        C4891c a = this._externalTypeIdHandler.m53665a();
        JsonToken w = jsonParser.mo53940w();
        while (w == JsonToken.FIELD_NAME) {
            String E = jsonParser.mo52585E();
            JsonToken n = jsonParser.mo52548n();
            SettableBeanProperty find = this._beanProperties.find(E);
            if (find != null) {
                if (n.isScalarValue()) {
                    a.m53660a(jsonParser, deserializationContext, E, obj);
                }
                if (activeView == null || find.visibleInView(activeView)) {
                    try {
                        obj = find.deserializeSetAndReturn(jsonParser, deserializationContext, obj);
                    } catch (Exception e) {
                        wrapAndThrow(e, obj, E, deserializationContext);
                    }
                } else {
                    jsonParser.mo53025s();
                }
            } else if (this._ignorableProps != null && this._ignorableProps.contains(E)) {
                handleIgnoredProperty(jsonParser, deserializationContext, obj, E);
            } else if (!a.m53657b(jsonParser, deserializationContext, E, obj)) {
                if (this._anySetter != null) {
                    try {
                        this._anySetter.deserializeAndSet(jsonParser, deserializationContext, obj, E);
                    } catch (Exception e2) {
                        wrapAndThrow(e2, obj, E, deserializationContext);
                    }
                } else {
                    handleUnknownProperty(jsonParser, deserializationContext, obj, E);
                }
            }
            w = jsonParser.mo52548n();
        }
        return a.m53662a(jsonParser, deserializationContext, obj);
    }

    protected Object deserializeUsingPropertyBasedWithExternalTypeId(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        JavaType javaType = this._targetType;
        return deserializationContext.reportBadDefinition(javaType, String.format("Deserialization (of %s) with Builder, External type id, @JsonCreator not yet implemented", javaType));
    }
}
