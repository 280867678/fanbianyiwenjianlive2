package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.annotation.AbstractC4850a;
import com.fasterxml.jackson.databind.deser.AbstractC4877c;
import com.fasterxml.jackson.databind.deser.AbstractC4905j;
import com.fasterxml.jackson.databind.deser.AbstractC4908m;
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import java.io.IOException;
import java.util.Collection;

@AbstractC4850a
/* loaded from: classes3.dex */
public final class StringCollectionDeserializer extends ContainerDeserializerBase<Collection<String>> implements AbstractC4877c {
    private static final long serialVersionUID = 1;
    protected final AbstractC4869d<Object> _delegateDeserializer;
    protected final AbstractC4869d<String> _valueDeserializer;
    protected final AbstractC4908m _valueInstantiator;

    public StringCollectionDeserializer(JavaType javaType, AbstractC4869d<?> dVar, AbstractC4908m mVar) {
        this(javaType, mVar, null, dVar, dVar, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected StringCollectionDeserializer(JavaType javaType, AbstractC4908m mVar, AbstractC4869d<?> dVar, AbstractC4869d<?> dVar2, AbstractC4905j jVar, Boolean bool) {
        super(javaType, jVar, bool);
        this._valueDeserializer = dVar2;
        this._valueInstantiator = mVar;
        this._delegateDeserializer = dVar;
    }

    protected StringCollectionDeserializer withResolved(AbstractC4869d<?> dVar, AbstractC4869d<?> dVar2, AbstractC4905j jVar, Boolean bool) {
        return (this._unwrapSingle == bool && this._nullProvider == jVar && this._valueDeserializer == dVar2 && this._delegateDeserializer == dVar) ? this : new StringCollectionDeserializer(this._containerType, this._valueInstantiator, dVar, dVar2, jVar, bool);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public boolean isCachable() {
        return this._valueDeserializer == null && this._delegateDeserializer == null;
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4877c
    public AbstractC4869d<?> createContextual(DeserializationContext deserializationContext, BeanProperty beanProperty) throws JsonMappingException {
        AbstractC4869d<?> dVar;
        AbstractC4908m mVar = this._valueInstantiator;
        AbstractC4869d<?> dVar2 = null;
        AbstractC4869d<?> findDeserializer = (mVar == null || mVar.getDelegateCreator() == null) ? null : findDeserializer(deserializationContext, this._valueInstantiator.getDelegateType(deserializationContext.getConfig()), beanProperty);
        AbstractC4869d<String> dVar3 = this._valueDeserializer;
        JavaType contentType = this._containerType.getContentType();
        if (dVar3 == null) {
            dVar = findConvertingContentDeserializer(deserializationContext, beanProperty, dVar3);
            if (dVar == null) {
                dVar = deserializationContext.findContextualValueDeserializer(contentType, beanProperty);
            }
        } else {
            dVar = deserializationContext.handleSecondaryContextualization(dVar3, beanProperty, contentType);
        }
        Boolean findFormatFeature = findFormatFeature(deserializationContext, beanProperty, Collection.class, JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        AbstractC4905j findContentNullProvider = findContentNullProvider(deserializationContext, beanProperty, dVar);
        if (!isDefaultDeserializer(dVar)) {
            dVar2 = dVar;
        }
        return withResolved(findDeserializer, dVar2, findContentNullProvider, findFormatFeature);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase
    public AbstractC4869d<Object> getContentDeserializer() {
        return this._valueDeserializer;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase, com.fasterxml.jackson.databind.deser.AbstractC4908m.AbstractC4910b
    public AbstractC4908m getValueInstantiator() {
        return this._valueInstantiator;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public Collection<String> deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        AbstractC4869d<Object> dVar = this._delegateDeserializer;
        if (dVar != null) {
            return (Collection) this._valueInstantiator.createUsingDelegate(deserializationContext, dVar.deserialize(jsonParser, deserializationContext));
        }
        return deserialize(jsonParser, deserializationContext, (Collection) this._valueInstantiator.createUsingDefault(deserializationContext));
    }

    public Collection<String> deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Collection<String> collection) throws IOException {
        String _parseString;
        if (!jsonParser.mo53937z()) {
            return m53595a(jsonParser, deserializationContext, collection);
        }
        AbstractC4869d<String> dVar = this._valueDeserializer;
        if (dVar != null) {
            return m53594a(jsonParser, deserializationContext, collection, dVar);
        }
        while (true) {
            try {
                String q = jsonParser.mo54291q();
                if (q != null) {
                    collection.add(q);
                } else {
                    JsonToken w = jsonParser.mo53940w();
                    if (w == JsonToken.END_ARRAY) {
                        return collection;
                    }
                    if (w != JsonToken.VALUE_NULL) {
                        _parseString = _parseString(jsonParser, deserializationContext);
                    } else if (!this._skipNullValues) {
                        _parseString = (String) this._nullProvider.getNullValue(deserializationContext);
                    }
                    collection.add(_parseString);
                }
            } catch (Exception e) {
                throw JsonMappingException.wrapWithPath(e, collection, collection.size());
            }
        }
    }

    /* renamed from: a */
    private Collection<String> m53594a(JsonParser jsonParser, DeserializationContext deserializationContext, Collection<String> collection, AbstractC4869d<String> dVar) throws IOException {
        Object deserialize;
        while (true) {
            if (jsonParser.mo54291q() == null) {
                JsonToken w = jsonParser.mo53940w();
                if (w == JsonToken.END_ARRAY) {
                    return collection;
                }
                if (w != JsonToken.VALUE_NULL) {
                    deserialize = dVar.deserialize(jsonParser, deserializationContext);
                } else if (!this._skipNullValues) {
                    deserialize = this._nullProvider.getNullValue(deserializationContext);
                }
            } else {
                deserialize = dVar.deserialize(jsonParser, deserializationContext);
            }
            collection.add((String) deserialize);
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.AbstractC4869d
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, AbstractC5000b bVar) throws IOException {
        return bVar.deserializeTypedFromArray(jsonParser, deserializationContext);
    }

    /* renamed from: a */
    private final Collection<String> m53595a(JsonParser jsonParser, DeserializationContext deserializationContext, Collection<String> collection) throws IOException {
        String str;
        if (!(this._unwrapSingle == Boolean.TRUE || (this._unwrapSingle == null && deserializationContext.isEnabled(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY)))) {
            return (Collection) deserializationContext.handleUnexpectedToken(this._containerType.getRawClass(), jsonParser);
        }
        AbstractC4869d<String> dVar = this._valueDeserializer;
        if (jsonParser.mo53940w() != JsonToken.VALUE_NULL) {
            str = dVar == null ? _parseString(jsonParser, deserializationContext) : dVar.deserialize(jsonParser, deserializationContext);
        } else if (this._skipNullValues) {
            return collection;
        } else {
            str = (String) this._nullProvider.getNullValue(deserializationContext);
        }
        collection.add(str);
        return collection;
    }
}
