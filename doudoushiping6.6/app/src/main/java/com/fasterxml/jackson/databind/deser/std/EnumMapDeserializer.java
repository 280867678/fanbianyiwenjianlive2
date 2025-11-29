package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.AbstractC4928h;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.deser.AbstractC4877c;
import com.fasterxml.jackson.databind.deser.AbstractC4905j;
import com.fasterxml.jackson.databind.deser.AbstractC4906k;
import com.fasterxml.jackson.databind.deser.AbstractC4908m;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.impl.C4901f;
import com.fasterxml.jackson.databind.deser.impl.ObjectIdReader;
import com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator;
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import com.fasterxml.jackson.databind.util.C5105g;
import java.io.IOException;
import java.util.EnumMap;

/* loaded from: classes3.dex */
public class EnumMapDeserializer extends ContainerDeserializerBase<EnumMap<?, ?>> implements AbstractC4877c, AbstractC4906k {
    private static final long serialVersionUID = 1;
    protected AbstractC4869d<Object> _delegateDeserializer;
    protected final Class<?> _enumClass;
    protected AbstractC4928h _keyDeserializer;
    protected PropertyBasedCreator _propertyBasedCreator;
    protected AbstractC4869d<Object> _valueDeserializer;
    protected final AbstractC4908m _valueInstantiator;
    protected final AbstractC5000b _valueTypeDeserializer;

    public EnumMapDeserializer(JavaType javaType, AbstractC4908m mVar, AbstractC4928h hVar, AbstractC4869d<?> dVar, AbstractC5000b bVar, AbstractC4905j jVar) {
        super(javaType, jVar, (Boolean) null);
        this._enumClass = javaType.getKeyType().getRawClass();
        this._keyDeserializer = hVar;
        this._valueDeserializer = dVar;
        this._valueTypeDeserializer = bVar;
        this._valueInstantiator = mVar;
    }

    protected EnumMapDeserializer(EnumMapDeserializer enumMapDeserializer, AbstractC4928h hVar, AbstractC4869d<?> dVar, AbstractC5000b bVar, AbstractC4905j jVar) {
        super(enumMapDeserializer, jVar, enumMapDeserializer._unwrapSingle);
        this._enumClass = enumMapDeserializer._enumClass;
        this._keyDeserializer = hVar;
        this._valueDeserializer = dVar;
        this._valueTypeDeserializer = bVar;
        this._valueInstantiator = enumMapDeserializer._valueInstantiator;
        this._delegateDeserializer = enumMapDeserializer._delegateDeserializer;
        this._propertyBasedCreator = enumMapDeserializer._propertyBasedCreator;
    }

    @Deprecated
    public EnumMapDeserializer(JavaType javaType, AbstractC4928h hVar, AbstractC4869d<?> dVar, AbstractC5000b bVar) {
        this(javaType, null, hVar, dVar, bVar, null);
    }

    public EnumMapDeserializer withResolved(AbstractC4928h hVar, AbstractC4869d<?> dVar, AbstractC5000b bVar, AbstractC4905j jVar) {
        return (hVar == this._keyDeserializer && jVar == this._nullProvider && dVar == this._valueDeserializer && bVar == this._valueTypeDeserializer) ? this : new EnumMapDeserializer(this, hVar, dVar, bVar, jVar);
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4906k
    public void resolve(DeserializationContext deserializationContext) throws JsonMappingException {
        AbstractC4908m mVar = this._valueInstantiator;
        if (mVar == null) {
            return;
        }
        if (mVar.canCreateUsingDelegate()) {
            JavaType delegateType = this._valueInstantiator.getDelegateType(deserializationContext.getConfig());
            if (delegateType == null) {
                deserializationContext.reportBadDefinition(this._containerType, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'", this._containerType, this._valueInstantiator.getClass().getName()));
            }
            this._delegateDeserializer = findDeserializer(deserializationContext, delegateType, null);
        } else if (this._valueInstantiator.canCreateUsingArrayDelegate()) {
            JavaType arrayDelegateType = this._valueInstantiator.getArrayDelegateType(deserializationContext.getConfig());
            if (arrayDelegateType == null) {
                deserializationContext.reportBadDefinition(this._containerType, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'", this._containerType, this._valueInstantiator.getClass().getName()));
            }
            this._delegateDeserializer = findDeserializer(deserializationContext, arrayDelegateType, null);
        } else if (this._valueInstantiator.canCreateFromObjectWith()) {
            this._propertyBasedCreator = PropertyBasedCreator.m53679a(deserializationContext, this._valueInstantiator, this._valueInstantiator.getFromObjectArguments(deserializationContext.getConfig()), deserializationContext.isEnabled(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES));
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4877c
    public AbstractC4869d<?> createContextual(DeserializationContext deserializationContext, BeanProperty beanProperty) throws JsonMappingException {
        AbstractC4869d<?> dVar;
        AbstractC4928h hVar = this._keyDeserializer;
        if (hVar == null) {
            hVar = deserializationContext.findKeyDeserializer(this._containerType.getKeyType(), beanProperty);
        }
        AbstractC4869d<?> dVar2 = this._valueDeserializer;
        JavaType contentType = this._containerType.getContentType();
        if (dVar2 == null) {
            dVar = deserializationContext.findContextualValueDeserializer(contentType, beanProperty);
        } else {
            dVar = deserializationContext.handleSecondaryContextualization(dVar2, beanProperty, contentType);
        }
        AbstractC5000b bVar = this._valueTypeDeserializer;
        if (bVar != null) {
            bVar = bVar.forProperty(beanProperty);
        }
        return withResolved(hVar, dVar, bVar, findContentNullProvider(deserializationContext, beanProperty, dVar));
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public boolean isCachable() {
        return this._valueDeserializer == null && this._keyDeserializer == null && this._valueTypeDeserializer == null;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase
    public AbstractC4869d<Object> getContentDeserializer() {
        return this._valueDeserializer;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase, com.fasterxml.jackson.databind.AbstractC4869d
    public Object getEmptyValue(DeserializationContext deserializationContext) throws JsonMappingException {
        return constructMap(deserializationContext);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public EnumMap<?, ?> deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (this._propertyBasedCreator != null) {
            return _deserializeUsingProperties(jsonParser, deserializationContext);
        }
        AbstractC4869d<Object> dVar = this._delegateDeserializer;
        if (dVar != null) {
            return (EnumMap) this._valueInstantiator.createUsingDelegate(deserializationContext, dVar.deserialize(jsonParser, deserializationContext));
        }
        JsonToken w = jsonParser.mo53940w();
        if (w == JsonToken.START_OBJECT || w == JsonToken.FIELD_NAME || w == JsonToken.END_OBJECT) {
            return deserialize(jsonParser, deserializationContext, (EnumMap) constructMap(deserializationContext));
        }
        if (w == JsonToken.VALUE_STRING) {
            return (EnumMap) this._valueInstantiator.createFromString(deserializationContext, jsonParser.mo52584G());
        }
        return _deserializeFromEmpty(jsonParser, deserializationContext);
    }

    public EnumMap<?, ?> deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, EnumMap enumMap) throws IOException {
        String str;
        Object obj;
        jsonParser.mo53963a(enumMap);
        AbstractC4869d<Object> dVar = this._valueDeserializer;
        AbstractC5000b bVar = this._valueTypeDeserializer;
        if (jsonParser.mo53977A()) {
            str = jsonParser.mo52547p();
        } else {
            JsonToken w = jsonParser.mo53940w();
            if (w != JsonToken.FIELD_NAME) {
                if (w == JsonToken.END_OBJECT) {
                    return enumMap;
                }
                deserializationContext.reportWrongTokenException(this, JsonToken.FIELD_NAME, (String) null, new Object[0]);
            }
            str = jsonParser.mo52585E();
        }
        while (str != null) {
            Enum r4 = (Enum) this._keyDeserializer.deserializeKey(str, deserializationContext);
            JsonToken n = jsonParser.mo52548n();
            if (r4 != null) {
                try {
                    if (n == JsonToken.VALUE_NULL) {
                        if (!this._skipNullValues) {
                            obj = this._nullProvider.getNullValue(deserializationContext);
                        }
                    } else if (bVar == null) {
                        obj = dVar.deserialize(jsonParser, deserializationContext);
                    } else {
                        obj = dVar.deserializeWithType(jsonParser, deserializationContext, bVar);
                    }
                    enumMap.put((EnumMap) r4, (Enum) obj);
                } catch (Exception e) {
                    return (EnumMap) wrapAndThrow(e, enumMap, str);
                }
            } else if (!deserializationContext.isEnabled(DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                return (EnumMap) deserializationContext.handleWeirdStringValue(this._enumClass, str, "value not one of declared Enum instance names for %s", this._containerType.getKeyType());
            } else {
                jsonParser.mo53025s();
            }
            str = jsonParser.mo52547p();
        }
        return enumMap;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.AbstractC4869d
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, AbstractC5000b bVar) throws IOException {
        return bVar.deserializeTypedFromObject(jsonParser, deserializationContext);
    }

    protected EnumMap<?, ?> constructMap(DeserializationContext deserializationContext) throws JsonMappingException {
        AbstractC4908m mVar = this._valueInstantiator;
        if (mVar == null) {
            return new EnumMap<>(this._enumClass);
        }
        try {
            if (!mVar.canCreateUsingDefault()) {
                return (EnumMap) deserializationContext.handleMissingInstantiator(handledType(), getValueInstantiator(), null, "no default constructor found", new Object[0]);
            }
            return (EnumMap) this._valueInstantiator.createUsingDefault(deserializationContext);
        } catch (IOException e) {
            return (EnumMap) C5105g.m52809a(deserializationContext, e);
        }
    }

    public EnumMap<?, ?> _deserializeUsingProperties(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        String str;
        Object obj;
        PropertyBasedCreator propertyBasedCreator = this._propertyBasedCreator;
        C4901f a = propertyBasedCreator.m53683a(jsonParser, deserializationContext, (ObjectIdReader) null);
        if (jsonParser.mo53977A()) {
            str = jsonParser.mo52547p();
        } else {
            str = jsonParser.mo53965a(JsonToken.FIELD_NAME) ? jsonParser.mo52585E() : null;
        }
        while (str != null) {
            JsonToken n = jsonParser.mo52548n();
            SettableBeanProperty a2 = propertyBasedCreator.m53678a(str);
            if (a2 == null) {
                Enum r5 = (Enum) this._keyDeserializer.deserializeKey(str, deserializationContext);
                if (r5 != null) {
                    try {
                        if (n == JsonToken.VALUE_NULL) {
                            if (!this._skipNullValues) {
                                obj = this._nullProvider.getNullValue(deserializationContext);
                            }
                        } else if (this._valueTypeDeserializer == null) {
                            obj = this._valueDeserializer.deserialize(jsonParser, deserializationContext);
                        } else {
                            obj = this._valueDeserializer.deserializeWithType(jsonParser, deserializationContext, this._valueTypeDeserializer);
                        }
                        a.m53636a(r5, obj);
                    } catch (Exception e) {
                        wrapAndThrow(e, this._containerType.getRawClass(), str);
                        return null;
                    }
                } else if (!deserializationContext.isEnabled(DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                    return (EnumMap) deserializationContext.handleWeirdStringValue(this._enumClass, str, "value not one of declared Enum instance names for %s", this._containerType.getKeyType());
                } else {
                    jsonParser.mo52548n();
                    jsonParser.mo53025s();
                }
            } else if (a.m53637a(a2, a2.deserialize(jsonParser, deserializationContext))) {
                jsonParser.mo52548n();
                try {
                    return deserialize(jsonParser, deserializationContext, (EnumMap) propertyBasedCreator.m53682a(deserializationContext, a));
                } catch (Exception e2) {
                    return (EnumMap) wrapAndThrow(e2, this._containerType.getRawClass(), str);
                }
            }
            str = jsonParser.mo52547p();
        }
        try {
            return (EnumMap) propertyBasedCreator.m53682a(deserializationContext, a);
        } catch (Exception e3) {
            wrapAndThrow(e3, this._containerType.getRawClass(), str);
            return null;
        }
    }
}
