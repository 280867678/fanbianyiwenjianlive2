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
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import com.fasterxml.jackson.databind.util.AccessPattern;
import com.fasterxml.jackson.databind.util.C5116o;
import java.io.IOException;
import java.lang.reflect.Array;

@AbstractC4850a
/* loaded from: classes3.dex */
public class ObjectArrayDeserializer extends ContainerDeserializerBase<Object[]> implements AbstractC4877c {
    protected static final Object[] NO_OBJECTS = new Object[0];
    private static final long serialVersionUID = 1;
    protected final Class<?> _elementClass;
    protected AbstractC4869d<Object> _elementDeserializer;
    protected final AbstractC5000b _elementTypeDeserializer;
    protected final boolean _untyped;

    public ObjectArrayDeserializer(JavaType javaType, AbstractC4869d<Object> dVar, AbstractC5000b bVar) {
        super(javaType, (AbstractC4905j) null, (Boolean) null);
        this._elementClass = javaType.getContentType().getRawClass();
        this._untyped = this._elementClass == Object.class;
        this._elementDeserializer = dVar;
        this._elementTypeDeserializer = bVar;
    }

    protected ObjectArrayDeserializer(ObjectArrayDeserializer objectArrayDeserializer, AbstractC4869d<Object> dVar, AbstractC5000b bVar, AbstractC4905j jVar, Boolean bool) {
        super(objectArrayDeserializer, jVar, bool);
        this._elementClass = objectArrayDeserializer._elementClass;
        this._untyped = objectArrayDeserializer._untyped;
        this._elementDeserializer = dVar;
        this._elementTypeDeserializer = bVar;
    }

    public ObjectArrayDeserializer withDeserializer(AbstractC5000b bVar, AbstractC4869d<?> dVar) {
        return withResolved(bVar, dVar, this._nullProvider, this._unwrapSingle);
    }

    public ObjectArrayDeserializer withResolved(AbstractC5000b bVar, AbstractC4869d<?> dVar, AbstractC4905j jVar, Boolean bool) {
        return (bool == this._unwrapSingle && jVar == this._nullProvider && dVar == this._elementDeserializer && bVar == this._elementTypeDeserializer) ? this : new ObjectArrayDeserializer(this, dVar, bVar, jVar, bool);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public boolean isCachable() {
        return this._elementDeserializer == null && this._elementTypeDeserializer == null;
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4877c
    public AbstractC4869d<?> createContextual(DeserializationContext deserializationContext, BeanProperty beanProperty) throws JsonMappingException {
        AbstractC4869d<?> dVar;
        AbstractC4869d<?> dVar2 = this._elementDeserializer;
        Boolean findFormatFeature = findFormatFeature(deserializationContext, beanProperty, this._containerType.getRawClass(), JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        AbstractC4869d<?> findConvertingContentDeserializer = findConvertingContentDeserializer(deserializationContext, beanProperty, dVar2);
        JavaType contentType = this._containerType.getContentType();
        if (findConvertingContentDeserializer == null) {
            dVar = deserializationContext.findContextualValueDeserializer(contentType, beanProperty);
        } else {
            dVar = deserializationContext.handleSecondaryContextualization(findConvertingContentDeserializer, beanProperty, contentType);
        }
        AbstractC5000b bVar = this._elementTypeDeserializer;
        if (bVar != null) {
            bVar = bVar.forProperty(beanProperty);
        }
        return withResolved(bVar, dVar, findContentNullProvider(deserializationContext, beanProperty, dVar), findFormatFeature);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase
    public AbstractC4869d<Object> getContentDeserializer() {
        return this._elementDeserializer;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase, com.fasterxml.jackson.databind.AbstractC4869d
    public AccessPattern getEmptyAccessPattern() {
        return AccessPattern.CONSTANT;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase, com.fasterxml.jackson.databind.AbstractC4869d
    public Object getEmptyValue(DeserializationContext deserializationContext) throws JsonMappingException {
        return NO_OBJECTS;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public Object[] deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Exception e;
        Object[] objArr;
        Object deserializeWithType;
        int i;
        if (!jsonParser.mo53937z()) {
            return handleNonArray(jsonParser, deserializationContext);
        }
        C5116o leaseObjectBuffer = deserializationContext.leaseObjectBuffer();
        Object[] a = leaseObjectBuffer.m52713a();
        AbstractC5000b bVar = this._elementTypeDeserializer;
        int i2 = 0;
        while (true) {
            try {
                JsonToken n = jsonParser.mo52548n();
                if (n == JsonToken.END_ARRAY) {
                    break;
                }
                try {
                    if (n == JsonToken.VALUE_NULL) {
                        if (!this._skipNullValues) {
                            deserializeWithType = this._nullProvider.getNullValue(deserializationContext);
                        }
                    } else if (bVar == null) {
                        deserializeWithType = this._elementDeserializer.deserialize(jsonParser, deserializationContext);
                    } else {
                        deserializeWithType = this._elementDeserializer.deserializeWithType(jsonParser, deserializationContext, bVar);
                    }
                    a[i2] = deserializeWithType;
                    i2 = i;
                } catch (Exception e2) {
                    e = e2;
                    i2 = i;
                    throw JsonMappingException.wrapWithPath(e, a, leaseObjectBuffer.m52705c() + i2);
                }
                if (i2 >= a.length) {
                    a = leaseObjectBuffer.m52711a(a);
                    i2 = 0;
                }
                i = i2 + 1;
            } catch (Exception e3) {
                e = e3;
            }
        }
        if (this._untyped) {
            objArr = leaseObjectBuffer.m52706b(a, i2);
        } else {
            objArr = leaseObjectBuffer.m52709a(a, i2, this._elementClass);
        }
        deserializationContext.returnObjectBuffer(leaseObjectBuffer);
        return objArr;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.AbstractC4869d
    public Object[] deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, AbstractC5000b bVar) throws IOException {
        return (Object[]) bVar.deserializeTypedFromArray(jsonParser, deserializationContext);
    }

    public Object[] deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Object[] objArr) throws IOException {
        Exception e;
        Object[] objArr2;
        Object deserializeWithType;
        int i;
        if (!jsonParser.mo53937z()) {
            Object[] handleNonArray = handleNonArray(jsonParser, deserializationContext);
            if (handleNonArray == null) {
                return objArr;
            }
            int length = objArr.length;
            Object[] objArr3 = new Object[handleNonArray.length + length];
            System.arraycopy(objArr, 0, objArr3, 0, length);
            System.arraycopy(handleNonArray, 0, objArr3, length, handleNonArray.length);
            return objArr3;
        }
        C5116o leaseObjectBuffer = deserializationContext.leaseObjectBuffer();
        int length2 = objArr.length;
        Object[] a = leaseObjectBuffer.m52710a(objArr, length2);
        AbstractC5000b bVar = this._elementTypeDeserializer;
        while (true) {
            try {
                JsonToken n = jsonParser.mo52548n();
                if (n == JsonToken.END_ARRAY) {
                    break;
                }
                try {
                    if (n == JsonToken.VALUE_NULL) {
                        if (!this._skipNullValues) {
                            deserializeWithType = this._nullProvider.getNullValue(deserializationContext);
                        }
                    } else if (bVar == null) {
                        deserializeWithType = this._elementDeserializer.deserialize(jsonParser, deserializationContext);
                    } else {
                        deserializeWithType = this._elementDeserializer.deserializeWithType(jsonParser, deserializationContext, bVar);
                    }
                    a[length2] = deserializeWithType;
                    length2 = i;
                } catch (Exception e2) {
                    e = e2;
                    length2 = i;
                    throw JsonMappingException.wrapWithPath(e, a, leaseObjectBuffer.m52705c() + length2);
                }
                if (length2 >= a.length) {
                    a = leaseObjectBuffer.m52711a(a);
                    length2 = 0;
                }
                i = length2 + 1;
            } catch (Exception e3) {
                e = e3;
            }
        }
        if (this._untyped) {
            objArr2 = leaseObjectBuffer.m52706b(a, length2);
        } else {
            objArr2 = leaseObjectBuffer.m52709a(a, length2, this._elementClass);
        }
        deserializationContext.returnObjectBuffer(leaseObjectBuffer);
        return objArr2;
    }

    protected Byte[] deserializeFromBase64(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        byte[] a = jsonParser.mo52569a(deserializationContext.getBase64Variant());
        Byte[] bArr = new Byte[a.length];
        int length = a.length;
        for (int i = 0; i < length; i++) {
            bArr[i] = Byte.valueOf(a[i]);
        }
        return bArr;
    }

    protected Object[] handleNonArray(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object obj;
        Object[] objArr;
        if (jsonParser.mo53965a(JsonToken.VALUE_STRING) && deserializationContext.isEnabled(DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT) && jsonParser.mo52584G().length() == 0) {
            return null;
        }
        if (this._unwrapSingle == Boolean.TRUE || (this._unwrapSingle == null && deserializationContext.isEnabled(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            if (jsonParser.mo53940w() != JsonToken.VALUE_NULL) {
                AbstractC5000b bVar = this._elementTypeDeserializer;
                if (bVar == null) {
                    obj = this._elementDeserializer.deserialize(jsonParser, deserializationContext);
                } else {
                    obj = this._elementDeserializer.deserializeWithType(jsonParser, deserializationContext, bVar);
                }
            } else if (this._skipNullValues) {
                return NO_OBJECTS;
            } else {
                obj = this._nullProvider.getNullValue(deserializationContext);
            }
            if (this._untyped) {
                objArr = new Object[1];
            } else {
                objArr = (Object[]) Array.newInstance(this._elementClass, 1);
            }
            objArr[0] = obj;
            return objArr;
        } else if (jsonParser.mo53940w() == JsonToken.VALUE_STRING && this._elementClass == Byte.class) {
            return deserializeFromBase64(jsonParser, deserializationContext);
        } else {
            return (Object[]) deserializationContext.handleUnexpectedToken(this._containerType.getRawClass(), jsonParser);
        }
    }
}
