package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AbstractC4862b;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.impl.BeanAsArrayDeserializer;
import com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap;
import com.fasterxml.jackson.databind.deser.impl.C4891c;
import com.fasterxml.jackson.databind.deser.impl.C4901f;
import com.fasterxml.jackson.databind.deser.impl.C4902g;
import com.fasterxml.jackson.databind.deser.impl.ObjectIdReader;
import com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator;
import com.fasterxml.jackson.databind.util.C5122t;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public class BeanDeserializer extends BeanDeserializerBase implements Serializable {
    private static final long serialVersionUID = 1;
    protected transient Exception _nullFromCreator;

    /* renamed from: a */
    private volatile transient NameTransformer f14535a;

    public BeanDeserializer(C4875a aVar, AbstractC4862b bVar, BeanPropertyMap beanPropertyMap, Map<String, SettableBeanProperty> map, HashSet<String> hashSet, boolean z, boolean z2) {
        super(aVar, bVar, beanPropertyMap, map, hashSet, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BeanDeserializer(BeanDeserializerBase beanDeserializerBase) {
        super(beanDeserializerBase, beanDeserializerBase._ignoreAllUnknown);
    }

    protected BeanDeserializer(BeanDeserializerBase beanDeserializerBase, boolean z) {
        super(beanDeserializerBase, z);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BeanDeserializer(BeanDeserializerBase beanDeserializerBase, NameTransformer nameTransformer) {
        super(beanDeserializerBase, nameTransformer);
    }

    public BeanDeserializer(BeanDeserializerBase beanDeserializerBase, ObjectIdReader objectIdReader) {
        super(beanDeserializerBase, objectIdReader);
    }

    public BeanDeserializer(BeanDeserializerBase beanDeserializerBase, Set<String> set) {
        super(beanDeserializerBase, set);
    }

    public BeanDeserializer(BeanDeserializerBase beanDeserializerBase, BeanPropertyMap beanPropertyMap) {
        super(beanDeserializerBase, beanPropertyMap);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase, com.fasterxml.jackson.databind.AbstractC4869d
    public AbstractC4869d<Object> unwrappingDeserializer(NameTransformer nameTransformer) {
        if (getClass() != BeanDeserializer.class || this.f14535a == nameTransformer) {
            return this;
        }
        this.f14535a = nameTransformer;
        try {
            return new BeanDeserializer(this, nameTransformer);
        } finally {
            this.f14535a = null;
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    public BeanDeserializer withObjectIdReader(ObjectIdReader objectIdReader) {
        return new BeanDeserializer(this, objectIdReader);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    public BeanDeserializer withIgnorableProperties(Set<String> set) {
        return new BeanDeserializer(this, set);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    public BeanDeserializerBase withBeanProperties(BeanPropertyMap beanPropertyMap) {
        return new BeanDeserializer(this, beanPropertyMap);
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    protected BeanDeserializerBase asArrayDeserializer() {
        return new BeanAsArrayDeserializer(this, this._beanProperties.getPropertiesInInsertionOrder());
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (!jsonParser.mo53977A()) {
            return _deserializeOther(jsonParser, deserializationContext, jsonParser.mo53940w());
        }
        if (this._vanillaProcessing) {
            return m53793a(jsonParser, deserializationContext, jsonParser.mo52548n());
        }
        jsonParser.mo52548n();
        if (this._objectIdReader != null) {
            return deserializeWithObjectId(jsonParser, deserializationContext);
        }
        return deserializeFromObject(jsonParser, deserializationContext);
    }

    protected final Object _deserializeOther(JsonParser jsonParser, DeserializationContext deserializationContext, JsonToken jsonToken) throws IOException {
        if (jsonToken != null) {
            switch (jsonToken) {
                case VALUE_STRING:
                    return deserializeFromString(jsonParser, deserializationContext);
                case VALUE_NUMBER_INT:
                    return deserializeFromNumber(jsonParser, deserializationContext);
                case VALUE_NUMBER_FLOAT:
                    return deserializeFromDouble(jsonParser, deserializationContext);
                case VALUE_EMBEDDED_OBJECT:
                    return deserializeFromEmbedded(jsonParser, deserializationContext);
                case VALUE_TRUE:
                case VALUE_FALSE:
                    return deserializeFromBoolean(jsonParser, deserializationContext);
                case VALUE_NULL:
                    return deserializeFromNull(jsonParser, deserializationContext);
                case START_ARRAY:
                    return deserializeFromArray(jsonParser, deserializationContext);
                case FIELD_NAME:
                case END_OBJECT:
                    if (this._vanillaProcessing) {
                        return m53793a(jsonParser, deserializationContext, jsonToken);
                    }
                    if (this._objectIdReader != null) {
                        return deserializeWithObjectId(jsonParser, deserializationContext);
                    }
                    return deserializeFromObject(jsonParser, deserializationContext);
            }
        }
        return deserializationContext.handleUnexpectedToken(handledType(), jsonParser);
    }

    @Deprecated
    protected Object _missingToken(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        throw deserializationContext.endOfInputException(handledType());
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        String str;
        Class<?> activeView;
        jsonParser.mo53963a(obj);
        if (this._injectables != null) {
            injectValues(deserializationContext, obj);
        }
        if (this._unwrappedPropertyHandler != null) {
            return deserializeWithUnwrapped(jsonParser, deserializationContext, obj);
        }
        if (this._externalTypeIdHandler != null) {
            return deserializeWithExternalTypeId(jsonParser, deserializationContext, obj);
        }
        if (jsonParser.mo53977A()) {
            str = jsonParser.mo52547p();
            if (str == null) {
                return obj;
            }
        } else if (!jsonParser.mo53952c(5)) {
            return obj;
        } else {
            str = jsonParser.mo52585E();
        }
        if (this._needViewProcesing && (activeView = deserializationContext.getActiveView()) != null) {
            return deserializeWithView(jsonParser, deserializationContext, obj, activeView);
        }
        do {
            jsonParser.mo52548n();
            SettableBeanProperty find = this._beanProperties.find(str);
            if (find != null) {
                try {
                    find.deserializeAndSet(jsonParser, deserializationContext, obj);
                } catch (Exception e) {
                    wrapAndThrow(e, obj, str, deserializationContext);
                }
            } else {
                handleUnknownVanilla(jsonParser, deserializationContext, obj, str);
            }
            str = jsonParser.mo52547p();
        } while (str != null);
        return obj;
    }

    /* renamed from: a */
    private final Object m53793a(JsonParser jsonParser, DeserializationContext deserializationContext, JsonToken jsonToken) throws IOException {
        Object createUsingDefault = this._valueInstantiator.createUsingDefault(deserializationContext);
        jsonParser.mo53963a(createUsingDefault);
        if (!jsonParser.mo53952c(5)) {
            return createUsingDefault;
        }
        String E = jsonParser.mo52585E();
        do {
            jsonParser.mo52548n();
            SettableBeanProperty find = this._beanProperties.find(E);
            if (find != null) {
                try {
                    find.deserializeAndSet(jsonParser, deserializationContext, createUsingDefault);
                } catch (Exception e) {
                    wrapAndThrow(e, createUsingDefault, E, deserializationContext);
                }
            } else {
                handleUnknownVanilla(jsonParser, deserializationContext, createUsingDefault, E);
            }
            E = jsonParser.mo52547p();
        } while (E != null);
        return createUsingDefault;
    }

    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    public Object deserializeFromObject(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Class<?> activeView;
        Object af;
        if (this._objectIdReader != null && this._objectIdReader.maySerializeAsObject() && jsonParser.mo53952c(5) && this._objectIdReader.isValidReferencePropertyName(jsonParser.mo52585E(), jsonParser)) {
            return deserializeFromObjectId(jsonParser, deserializationContext);
        }
        if (!this._nonStandardCreation) {
            Object createUsingDefault = this._valueInstantiator.createUsingDefault(deserializationContext);
            jsonParser.mo53963a(createUsingDefault);
            if (jsonParser.mo52564ad() && (af = jsonParser.mo52562af()) != null) {
                _handleTypedObjectId(jsonParser, deserializationContext, createUsingDefault, af);
            }
            if (this._injectables != null) {
                injectValues(deserializationContext, createUsingDefault);
            }
            if (this._needViewProcesing && (activeView = deserializationContext.getActiveView()) != null) {
                return deserializeWithView(jsonParser, deserializationContext, createUsingDefault, activeView);
            }
            if (!jsonParser.mo53952c(5)) {
                return createUsingDefault;
            }
            String E = jsonParser.mo52585E();
            do {
                jsonParser.mo52548n();
                SettableBeanProperty find = this._beanProperties.find(E);
                if (find != null) {
                    try {
                        find.deserializeAndSet(jsonParser, deserializationContext, createUsingDefault);
                    } catch (Exception e) {
                        wrapAndThrow(e, createUsingDefault, E, deserializationContext);
                    }
                } else {
                    handleUnknownVanilla(jsonParser, deserializationContext, createUsingDefault, E);
                }
                E = jsonParser.mo52547p();
            } while (E != null);
            return createUsingDefault;
        } else if (this._unwrappedPropertyHandler != null) {
            return deserializeWithUnwrapped(jsonParser, deserializationContext);
        } else {
            if (this._externalTypeIdHandler != null) {
                return deserializeWithExternalTypeId(jsonParser, deserializationContext);
            }
            Object deserializeFromObjectUsingNonDefault = deserializeFromObjectUsingNonDefault(jsonParser, deserializationContext);
            if (this._injectables != null) {
                injectValues(deserializationContext, deserializeFromObjectUsingNonDefault);
            }
            return deserializeFromObjectUsingNonDefault;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fasterxml.jackson.databind.deser.BeanDeserializerBase
    public Object _deserializeUsingPropertyBased(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object obj;
        Object obj2;
        PropertyBasedCreator propertyBasedCreator = this._propertyBasedCreator;
        C4901f a = propertyBasedCreator.m53683a(jsonParser, deserializationContext, this._objectIdReader);
        Class<?> activeView = this._needViewProcesing ? deserializationContext.getActiveView() : null;
        JsonToken w = jsonParser.mo53940w();
        ArrayList<C4873a> arrayList = null;
        C5122t tVar = null;
        while (w == JsonToken.FIELD_NAME) {
            String E = jsonParser.mo52585E();
            jsonParser.mo52548n();
            if (!a.m53635a(E)) {
                SettableBeanProperty a2 = propertyBasedCreator.m53678a(E);
                if (a2 == null) {
                    SettableBeanProperty find = this._beanProperties.find(E);
                    if (find != null) {
                        try {
                            a.m53631b(find, _deserializeWithErrorWrapping(jsonParser, deserializationContext, find));
                        } catch (UnresolvedForwardReference e) {
                            C4873a a3 = m53792a(deserializationContext, find, a, e);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(a3);
                        }
                    } else if (this._ignorableProps != null && this._ignorableProps.contains(E)) {
                        handleIgnoredProperty(jsonParser, deserializationContext, handledType(), E);
                    } else if (this._anySetter != null) {
                        try {
                            a.m53639a(this._anySetter, E, this._anySetter.deserialize(jsonParser, deserializationContext));
                        } catch (Exception e2) {
                            wrapAndThrow(e2, this._beanType.getRawClass(), E, deserializationContext);
                        }
                    } else {
                        if (tVar == null) {
                            tVar = new C5122t(jsonParser, deserializationContext);
                        }
                        tVar.mo52637a(E);
                        tVar.mo52625b(jsonParser);
                    }
                } else if (activeView != null && !a2.visibleInView(activeView)) {
                    jsonParser.mo53025s();
                } else if (a.m53637a(a2, _deserializeWithErrorWrapping(jsonParser, deserializationContext, a2))) {
                    jsonParser.mo52548n();
                    try {
                        obj2 = propertyBasedCreator.m53682a(deserializationContext, a);
                    } catch (Exception e3) {
                        obj2 = wrapInstantiationProblem(e3, deserializationContext);
                    }
                    if (obj2 == null) {
                        return deserializationContext.handleInstantiationProblem(handledType(), null, _creatorReturnedNullException());
                    }
                    jsonParser.mo53963a(obj2);
                    if (obj2.getClass() != this._beanType.getRawClass()) {
                        return handlePolymorphic(jsonParser, deserializationContext, obj2, tVar);
                    }
                    if (tVar != null) {
                        obj2 = handleUnknownProperties(deserializationContext, obj2, tVar);
                    }
                    return deserialize(jsonParser, deserializationContext, obj2);
                }
            }
            w = jsonParser.mo52548n();
        }
        try {
            obj = propertyBasedCreator.m53682a(deserializationContext, a);
        } catch (Exception e4) {
            wrapInstantiationProblem(e4, deserializationContext);
            obj = null;
        }
        if (arrayList != null) {
            for (C4873a aVar : arrayList) {
                aVar.m53791a(obj);
            }
        }
        if (tVar == null) {
            return obj;
        }
        if (obj.getClass() != this._beanType.getRawClass()) {
            return handlePolymorphic(null, deserializationContext, obj, tVar);
        }
        return handleUnknownProperties(deserializationContext, obj, tVar);
    }

    /* renamed from: a */
    private C4873a m53792a(DeserializationContext deserializationContext, SettableBeanProperty settableBeanProperty, C4901f fVar, UnresolvedForwardReference unresolvedForwardReference) throws JsonMappingException {
        C4873a aVar = new C4873a(deserializationContext, unresolvedForwardReference, settableBeanProperty.getType(), fVar, settableBeanProperty);
        unresolvedForwardReference.getRoid().m53626a((C4902g.AbstractC4903a) aVar);
        return aVar;
    }

    protected final Object _deserializeWithErrorWrapping(JsonParser jsonParser, DeserializationContext deserializationContext, SettableBeanProperty settableBeanProperty) throws IOException {
        try {
            return settableBeanProperty.deserialize(jsonParser, deserializationContext);
        } catch (Exception e) {
            wrapAndThrow(e, this._beanType.getRawClass(), settableBeanProperty.getName(), deserializationContext);
            return null;
        }
    }

    protected Object deserializeFromNull(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (!jsonParser.mo53947e()) {
            return deserializationContext.handleUnexpectedToken(handledType(), jsonParser);
        }
        C5122t tVar = new C5122t(jsonParser, deserializationContext);
        tVar.mo52592t();
        JsonParser d = tVar.m52607d(jsonParser);
        d.mo52548n();
        Object a = this._vanillaProcessing ? m53793a(d, deserializationContext, JsonToken.END_OBJECT) : deserializeFromObject(d, deserializationContext);
        d.close();
        return a;
    }

    protected final Object deserializeWithView(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, Class<?> cls) throws IOException {
        if (!jsonParser.mo53952c(5)) {
            return obj;
        }
        String E = jsonParser.mo52585E();
        do {
            jsonParser.mo52548n();
            SettableBeanProperty find = this._beanProperties.find(E);
            if (find == null) {
                handleUnknownVanilla(jsonParser, deserializationContext, obj, E);
            } else if (!find.visibleInView(cls)) {
                jsonParser.mo53025s();
            } else {
                try {
                    find.deserializeAndSet(jsonParser, deserializationContext, obj);
                } catch (Exception e) {
                    wrapAndThrow(e, obj, E, deserializationContext);
                }
            }
            E = jsonParser.mo52547p();
        } while (E != null);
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
        jsonParser.mo53963a(createUsingDefault);
        if (this._injectables != null) {
            injectValues(deserializationContext, createUsingDefault);
        }
        String str = null;
        Class<?> activeView = this._needViewProcesing ? deserializationContext.getActiveView() : null;
        if (jsonParser.mo53952c(5)) {
            str = jsonParser.mo52585E();
        }
        while (str != null) {
            jsonParser.mo52548n();
            SettableBeanProperty find = this._beanProperties.find(str);
            if (find != null) {
                if (activeView == null || find.visibleInView(activeView)) {
                    try {
                        find.deserializeAndSet(jsonParser, deserializationContext, createUsingDefault);
                    } catch (Exception e) {
                        wrapAndThrow(e, createUsingDefault, str, deserializationContext);
                    }
                } else {
                    jsonParser.mo53025s();
                }
            } else if (this._ignorableProps != null && this._ignorableProps.contains(str)) {
                handleIgnoredProperty(jsonParser, deserializationContext, createUsingDefault, str);
            } else if (this._anySetter == null) {
                tVar.mo52637a(str);
                tVar.mo52625b(jsonParser);
            } else {
                C5122t c = C5122t.m52613c(jsonParser);
                tVar.mo52637a(str);
                tVar.m52638a(c);
                try {
                    this._anySetter.deserializeAndSet(c.m52658A(), deserializationContext, createUsingDefault, str);
                } catch (Exception e2) {
                    wrapAndThrow(e2, createUsingDefault, str, deserializationContext);
                }
            }
            str = jsonParser.mo52547p();
        }
        tVar.mo52592t();
        this._unwrappedPropertyHandler.m53617a(jsonParser, deserializationContext, createUsingDefault, tVar);
        return createUsingDefault;
    }

    protected Object deserializeWithUnwrapped(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        JsonToken w = jsonParser.mo53940w();
        if (w == JsonToken.START_OBJECT) {
            w = jsonParser.mo52548n();
        }
        C5122t tVar = new C5122t(jsonParser, deserializationContext);
        tVar.mo52593s();
        Class<?> activeView = this._needViewProcesing ? deserializationContext.getActiveView() : null;
        while (w == JsonToken.FIELD_NAME) {
            String E = jsonParser.mo52585E();
            SettableBeanProperty find = this._beanProperties.find(E);
            jsonParser.mo52548n();
            if (find != null) {
                if (activeView == null || find.visibleInView(activeView)) {
                    try {
                        find.deserializeAndSet(jsonParser, deserializationContext, obj);
                    } catch (Exception e) {
                        wrapAndThrow(e, obj, E, deserializationContext);
                    }
                } else {
                    jsonParser.mo53025s();
                }
            } else if (this._ignorableProps != null && this._ignorableProps.contains(E)) {
                handleIgnoredProperty(jsonParser, deserializationContext, obj, E);
            } else if (this._anySetter == null) {
                tVar.mo52637a(E);
                tVar.mo52625b(jsonParser);
            } else {
                C5122t c = C5122t.m52613c(jsonParser);
                tVar.mo52637a(E);
                tVar.m52638a(c);
                try {
                    this._anySetter.deserializeAndSet(c.m52658A(), deserializationContext, obj, E);
                } catch (Exception e2) {
                    wrapAndThrow(e2, obj, E, deserializationContext);
                }
            }
            w = jsonParser.mo52548n();
        }
        tVar.mo52592t();
        this._unwrappedPropertyHandler.m53617a(jsonParser, deserializationContext, obj, tVar);
        return obj;
    }

    protected Object deserializeUsingPropertyBasedWithUnwrapped(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object obj;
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
                if (a.m53637a(a2, _deserializeWithErrorWrapping(jsonParser, deserializationContext, a2))) {
                    JsonToken n = jsonParser.mo52548n();
                    try {
                        obj = propertyBasedCreator.m53682a(deserializationContext, a);
                    } catch (Exception e) {
                        obj = wrapInstantiationProblem(e, deserializationContext);
                    }
                    jsonParser.mo53963a(obj);
                    while (n == JsonToken.FIELD_NAME) {
                        tVar.mo52625b(jsonParser);
                        n = jsonParser.mo52548n();
                    }
                    if (n != JsonToken.END_OBJECT) {
                        deserializationContext.reportWrongTokenException(this, JsonToken.END_OBJECT, "Attempted to unwrap '%s' value", handledType().getName());
                    }
                    tVar.mo52592t();
                    if (obj.getClass() == this._beanType.getRawClass()) {
                        return this._unwrappedPropertyHandler.m53617a(jsonParser, deserializationContext, obj, tVar);
                    }
                    deserializationContext.reportInputMismatch(a2, "Cannot create polymorphic instances with unwrapped values", new Object[0]);
                    return null;
                }
            } else if (!a.m53635a(E)) {
                SettableBeanProperty find = this._beanProperties.find(E);
                if (find != null) {
                    a.m53631b(find, _deserializeWithErrorWrapping(jsonParser, deserializationContext, find));
                } else if (this._ignorableProps != null && this._ignorableProps.contains(E)) {
                    handleIgnoredProperty(jsonParser, deserializationContext, handledType(), E);
                } else if (this._anySetter == null) {
                    tVar.mo52637a(E);
                    tVar.mo52625b(jsonParser);
                } else {
                    C5122t c = C5122t.m52613c(jsonParser);
                    tVar.mo52637a(E);
                    tVar.m52638a(c);
                    try {
                        a.m53639a(this._anySetter, E, this._anySetter.deserialize(c.m52658A(), deserializationContext));
                    } catch (Exception e2) {
                        wrapAndThrow(e2, this._beanType.getRawClass(), E, deserializationContext);
                    }
                }
            }
            w = jsonParser.mo52548n();
        }
        try {
            return this._unwrappedPropertyHandler.m53617a(jsonParser, deserializationContext, propertyBasedCreator.m53682a(deserializationContext, a), tVar);
        } catch (Exception e3) {
            wrapInstantiationProblem(e3, deserializationContext);
            return null;
        }
    }

    protected Object deserializeWithExternalTypeId(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (this._propertyBasedCreator != null) {
            return deserializeUsingPropertyBasedWithExternalTypeId(jsonParser, deserializationContext);
        }
        if (this._delegateDeserializer != null) {
            return this._valueInstantiator.createUsingDelegate(deserializationContext, this._delegateDeserializer.deserialize(jsonParser, deserializationContext));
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
                        find.deserializeAndSet(jsonParser, deserializationContext, obj);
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

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0048, code lost:
        if (r5 != com.fasterxml.jackson.core.JsonToken.FIELD_NAME) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004a, code lost:
        r8.mo52548n();
        r3.mo52625b(r8);
        r5 = r8.mo52548n();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005f, code lost:
        if (r1.getClass() == r7._beanType.getRawClass()) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007c, code lost:
        return r9.reportBadDefinition(r7._beanType, java.lang.String.format("Cannot create polymorphic instances with external type ids (%s -> %s)", r7._beanType, r1.getClass()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0081, code lost:
        return r0.m53662a(r8, r9, r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected java.lang.Object deserializeUsingPropertyBasedWithExternalTypeId(com.fasterxml.jackson.core.JsonParser r8, com.fasterxml.jackson.databind.DeserializationContext r9) throws java.io.IOException {
        /*
            r7 = this;
            com.fasterxml.jackson.databind.deser.impl.c r0 = r7._externalTypeIdHandler
            com.fasterxml.jackson.databind.deser.impl.c r0 = r0.m53665a()
            com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator r1 = r7._propertyBasedCreator
            com.fasterxml.jackson.databind.deser.impl.ObjectIdReader r2 = r7._objectIdReader
            com.fasterxml.jackson.databind.deser.impl.f r2 = r1.m53683a(r8, r9, r2)
            com.fasterxml.jackson.databind.util.t r3 = new com.fasterxml.jackson.databind.util.t
            r3.<init>(r8, r9)
            r3.mo52593s()
            com.fasterxml.jackson.core.JsonToken r4 = r8.mo53940w()
        L1a:
            com.fasterxml.jackson.core.JsonToken r5 = com.fasterxml.jackson.core.JsonToken.FIELD_NAME
            if (r4 != r5) goto Ld4
            java.lang.String r4 = r8.mo52585E()
            r8.mo52548n()
            com.fasterxml.jackson.databind.deser.SettableBeanProperty r5 = r1.m53678a(r4)
            r6 = 0
            if (r5 == 0) goto L8d
            boolean r6 = r0.m53657b(r8, r9, r4, r6)
            if (r6 == 0) goto L34
            goto Lce
        L34:
            java.lang.Object r6 = r7._deserializeWithErrorWrapping(r8, r9, r5)
            boolean r5 = r2.m53637a(r5, r6)
            if (r5 == 0) goto Lce
            com.fasterxml.jackson.core.JsonToken r5 = r8.mo52548n()
            java.lang.Object r1 = r1.m53682a(r9, r2)     // Catch: java.lang.Exception -> L82
        L46:
            com.fasterxml.jackson.core.JsonToken r2 = com.fasterxml.jackson.core.JsonToken.FIELD_NAME
            if (r5 != r2) goto L55
            r8.mo52548n()
            r3.mo52625b(r8)
            com.fasterxml.jackson.core.JsonToken r5 = r8.mo52548n()
            goto L46
        L55:
            java.lang.Class r2 = r1.getClass()
            com.fasterxml.jackson.databind.JavaType r3 = r7._beanType
            java.lang.Class r3 = r3.getRawClass()
            if (r2 == r3) goto L7d
            com.fasterxml.jackson.databind.JavaType r8 = r7._beanType
            r0 = 2
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r2 = 0
            com.fasterxml.jackson.databind.JavaType r3 = r7._beanType
            r0[r2] = r3
            r2 = 1
            java.lang.Class r1 = r1.getClass()
            r0[r2] = r1
            java.lang.String r1 = "Cannot create polymorphic instances with external type ids (%s -> %s)"
            java.lang.String r0 = java.lang.String.format(r1, r0)
            java.lang.Object r8 = r9.reportBadDefinition(r8, r0)
            return r8
        L7d:
            java.lang.Object r8 = r0.m53662a(r8, r9, r1)
            return r8
        L82:
            r5 = move-exception
            com.fasterxml.jackson.databind.JavaType r6 = r7._beanType
            java.lang.Class r6 = r6.getRawClass()
            r7.wrapAndThrow(r5, r6, r4, r9)
            goto Lce
        L8d:
            boolean r5 = r2.m53635a(r4)
            if (r5 == 0) goto L94
            goto Lce
        L94:
            com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap r5 = r7._beanProperties
            com.fasterxml.jackson.databind.deser.SettableBeanProperty r5 = r5.find(r4)
            if (r5 == 0) goto La4
            java.lang.Object r4 = r5.deserialize(r8, r9)
            r2.m53631b(r5, r4)
            goto Lce
        La4:
            boolean r5 = r0.m53657b(r8, r9, r4, r6)
            if (r5 == 0) goto Lab
            goto Lce
        Lab:
            java.util.Set<java.lang.String> r5 = r7._ignorableProps
            if (r5 == 0) goto Lbf
            java.util.Set<java.lang.String> r5 = r7._ignorableProps
            boolean r5 = r5.contains(r4)
            if (r5 == 0) goto Lbf
            java.lang.Class r5 = r7.handledType()
            r7.handleIgnoredProperty(r8, r9, r5, r4)
            goto Lce
        Lbf:
            com.fasterxml.jackson.databind.deser.SettableAnyProperty r5 = r7._anySetter
            if (r5 == 0) goto Lce
            com.fasterxml.jackson.databind.deser.SettableAnyProperty r5 = r7._anySetter
            com.fasterxml.jackson.databind.deser.SettableAnyProperty r6 = r7._anySetter
            java.lang.Object r6 = r6.deserialize(r8, r9)
            r2.m53639a(r5, r4, r6)
        Lce:
            com.fasterxml.jackson.core.JsonToken r4 = r8.mo52548n()
            goto L1a
        Ld4:
            r3.mo52592t()
            java.lang.Object r8 = r0.m53663a(r8, r9, r2, r1)     // Catch: java.lang.Exception -> Ldc
            return r8
        Ldc:
            r8 = move-exception
            java.lang.Object r8 = r7.wrapInstantiationProblem(r8, r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.BeanDeserializer.deserializeUsingPropertyBasedWithExternalTypeId(com.fasterxml.jackson.core.JsonParser, com.fasterxml.jackson.databind.DeserializationContext):java.lang.Object");
    }

    protected Exception _creatorReturnedNullException() {
        if (this._nullFromCreator == null) {
            this._nullFromCreator = new NullPointerException("JSON Creator returned null");
        }
        return this._nullFromCreator;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.fasterxml.jackson.databind.deser.BeanDeserializer$a */
    /* loaded from: classes4.dex */
    public static class C4873a extends C4902g.AbstractC4903a {

        /* renamed from: a */
        private final DeserializationContext f14537a;

        /* renamed from: b */
        private final SettableBeanProperty f14538b;

        /* renamed from: c */
        private Object f14539c;

        C4873a(DeserializationContext deserializationContext, UnresolvedForwardReference unresolvedForwardReference, JavaType javaType, C4901f fVar, SettableBeanProperty settableBeanProperty) {
            super(unresolvedForwardReference, javaType);
            this.f14537a = deserializationContext;
            this.f14538b = settableBeanProperty;
        }

        /* renamed from: a */
        public void m53791a(Object obj) {
            this.f14539c = obj;
        }

        @Override // com.fasterxml.jackson.databind.deser.impl.C4902g.AbstractC4903a
        /* renamed from: a */
        public void mo53603a(Object obj, Object obj2) throws IOException {
            if (this.f14539c == null) {
                DeserializationContext deserializationContext = this.f14537a;
                SettableBeanProperty settableBeanProperty = this.f14538b;
                deserializationContext.reportInputMismatch(settableBeanProperty, "Cannot resolve ObjectId forward reference using property '%s' (of type %s): Bean not yet resolved", settableBeanProperty.getName(), this.f14538b.getDeclaringClass().getName());
            }
            this.f14538b.set(this.f14539c, obj2);
        }
    }
}
