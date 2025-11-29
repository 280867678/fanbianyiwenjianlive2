package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.deser.AbstractC4877c;
import com.fasterxml.jackson.databind.deser.AbstractC4908m;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.impl.C4901f;
import com.fasterxml.jackson.databind.deser.impl.ObjectIdReader;
import com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import com.fasterxml.jackson.databind.util.C5105g;
import java.io.IOException;

/* loaded from: classes4.dex */
class FactoryBasedEnumDeserializer extends StdDeserializer<Object> implements AbstractC4877c {
    private static final long serialVersionUID = 1;
    protected final SettableBeanProperty[] _creatorProps;
    protected final AbstractC4869d<?> _deser;
    protected final AnnotatedMethod _factory;
    protected final boolean _hasArgs;
    protected final JavaType _inputType;
    protected final AbstractC4908m _valueInstantiator;

    /* renamed from: a */
    private transient PropertyBasedCreator f14665a;

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public boolean isCachable() {
        return true;
    }

    public FactoryBasedEnumDeserializer(Class<?> cls, AnnotatedMethod annotatedMethod, JavaType javaType, AbstractC4908m mVar, SettableBeanProperty[] settableBeanPropertyArr) {
        super(cls);
        this._factory = annotatedMethod;
        this._hasArgs = true;
        this._inputType = javaType.hasRawClass(String.class) ? null : javaType;
        this._deser = null;
        this._valueInstantiator = mVar;
        this._creatorProps = settableBeanPropertyArr;
    }

    public FactoryBasedEnumDeserializer(Class<?> cls, AnnotatedMethod annotatedMethod) {
        super(cls);
        this._factory = annotatedMethod;
        this._hasArgs = false;
        this._inputType = null;
        this._deser = null;
        this._valueInstantiator = null;
        this._creatorProps = null;
    }

    protected FactoryBasedEnumDeserializer(FactoryBasedEnumDeserializer factoryBasedEnumDeserializer, AbstractC4869d<?> dVar) {
        super(factoryBasedEnumDeserializer._valueClass);
        this._inputType = factoryBasedEnumDeserializer._inputType;
        this._factory = factoryBasedEnumDeserializer._factory;
        this._hasArgs = factoryBasedEnumDeserializer._hasArgs;
        this._valueInstantiator = factoryBasedEnumDeserializer._valueInstantiator;
        this._creatorProps = factoryBasedEnumDeserializer._creatorProps;
        this._deser = dVar;
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4877c
    public AbstractC4869d<?> createContextual(DeserializationContext deserializationContext, BeanProperty beanProperty) throws JsonMappingException {
        JavaType javaType;
        return (this._deser == null && (javaType = this._inputType) != null && this._creatorProps == null) ? new FactoryBasedEnumDeserializer(this, deserializationContext.findContextualValueDeserializer(javaType, beanProperty)) : this;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public Boolean supportsUpdate(DeserializationConfig deserializationConfig) {
        return Boolean.FALSE;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object obj;
        AbstractC4869d<?> dVar = this._deser;
        if (dVar != null) {
            obj = dVar.deserialize(jsonParser, deserializationContext);
        } else if (this._hasArgs) {
            JsonToken w = jsonParser.mo53940w();
            if (w == JsonToken.VALUE_STRING || w == JsonToken.FIELD_NAME) {
                obj = jsonParser.mo52584G();
            } else if (this._creatorProps == null || !jsonParser.mo53977A()) {
                obj = jsonParser.mo53959ac();
            } else {
                if (this.f14665a == null) {
                    this.f14665a = PropertyBasedCreator.m53679a(deserializationContext, this._valueInstantiator, this._creatorProps, deserializationContext.isEnabled(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES));
                }
                jsonParser.mo52548n();
                return deserializeEnumUsingPropertyBased(jsonParser, deserializationContext, this.f14665a);
            }
        } else {
            jsonParser.mo53025s();
            try {
                return this._factory.call();
            } catch (Exception e) {
                return deserializationContext.handleInstantiationProblem(this._valueClass, null, C5105g.m52766e((Throwable) e));
            }
        }
        try {
            return this._factory.callOnWith(this._valueClass, obj);
        } catch (Exception e2) {
            Throwable e3 = C5105g.m52766e((Throwable) e2);
            if (!deserializationContext.isEnabled(DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_AS_NULL) || !(e3 instanceof IllegalArgumentException)) {
                return deserializationContext.handleInstantiationProblem(this._valueClass, obj, e3);
            }
            return null;
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.AbstractC4869d
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, AbstractC5000b bVar) throws IOException {
        if (this._deser == null) {
            return deserialize(jsonParser, deserializationContext);
        }
        return bVar.deserializeTypedFromAny(jsonParser, deserializationContext);
    }

    protected Object deserializeEnumUsingPropertyBased(JsonParser jsonParser, DeserializationContext deserializationContext, PropertyBasedCreator propertyBasedCreator) throws IOException {
        C4901f a = propertyBasedCreator.m53683a(jsonParser, deserializationContext, (ObjectIdReader) null);
        JsonToken w = jsonParser.mo53940w();
        while (w == JsonToken.FIELD_NAME) {
            String E = jsonParser.mo52585E();
            jsonParser.mo52548n();
            SettableBeanProperty a2 = propertyBasedCreator.m53678a(E);
            if (a2 != null) {
                a.m53637a(a2, _deserializeWithErrorWrapping(jsonParser, deserializationContext, a2));
            } else {
                a.m53635a(E);
            }
            w = jsonParser.mo52548n();
        }
        return propertyBasedCreator.m53682a(deserializationContext, a);
    }

    protected final Object _deserializeWithErrorWrapping(JsonParser jsonParser, DeserializationContext deserializationContext, SettableBeanProperty settableBeanProperty) throws IOException {
        try {
            return settableBeanProperty.deserialize(jsonParser, deserializationContext);
        } catch (Exception e) {
            return wrapAndThrow(e, handledType(), settableBeanProperty.getName(), deserializationContext);
        }
    }

    protected Object wrapAndThrow(Throwable th, Object obj, String str, DeserializationContext deserializationContext) throws IOException {
        throw JsonMappingException.wrapWithPath(m53605a(th, deserializationContext), obj, str);
    }

    /* renamed from: a */
    private Throwable m53605a(Throwable th, DeserializationContext deserializationContext) throws IOException {
        Throwable d = C5105g.m52769d(th);
        C5105g.m52791a(d);
        boolean z = deserializationContext == null || deserializationContext.isEnabled(DeserializationFeature.WRAP_EXCEPTIONS);
        if (d instanceof IOException) {
            if (!z || !(d instanceof JsonProcessingException)) {
                throw ((IOException) d);
            }
        } else if (!z) {
            C5105g.m52778b(d);
        }
        return d;
    }
}
