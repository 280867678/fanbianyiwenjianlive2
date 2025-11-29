package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.annotation.AbstractC4850a;
import com.fasterxml.jackson.databind.deser.AbstractC4877c;
import com.fasterxml.jackson.databind.deser.AbstractC4905j;
import com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider;
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import com.fasterxml.jackson.databind.util.AccessPattern;
import com.fasterxml.jackson.databind.util.C5116o;
import java.io.IOException;

@AbstractC4850a
/* loaded from: classes3.dex */
public final class StringArrayDeserializer extends StdDeserializer<String[]> implements AbstractC4877c {

    /* renamed from: a */
    private static final String[] f14678a = new String[0];
    public static final StringArrayDeserializer instance = new StringArrayDeserializer();
    private static final long serialVersionUID = 2;
    protected AbstractC4869d<String> _elementDeserializer;
    protected final AbstractC4905j _nullProvider;
    protected final boolean _skipNullValues;
    protected final Boolean _unwrapSingle;

    public StringArrayDeserializer() {
        this(null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected StringArrayDeserializer(AbstractC4869d<?> dVar, AbstractC4905j jVar, Boolean bool) {
        super(String[].class);
        this._elementDeserializer = dVar;
        this._nullProvider = jVar;
        this._unwrapSingle = bool;
        this._skipNullValues = NullsConstantProvider.isSkipper(jVar);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public Boolean supportsUpdate(DeserializationConfig deserializationConfig) {
        return Boolean.TRUE;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public AccessPattern getEmptyAccessPattern() {
        return AccessPattern.CONSTANT;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public Object getEmptyValue(DeserializationContext deserializationContext) throws JsonMappingException {
        return f14678a;
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4877c
    public AbstractC4869d<?> createContextual(DeserializationContext deserializationContext, BeanProperty beanProperty) throws JsonMappingException {
        AbstractC4869d<?> dVar;
        AbstractC4869d<?> findConvertingContentDeserializer = findConvertingContentDeserializer(deserializationContext, beanProperty, this._elementDeserializer);
        JavaType constructType = deserializationContext.constructType(String.class);
        if (findConvertingContentDeserializer == null) {
            dVar = deserializationContext.findContextualValueDeserializer(constructType, beanProperty);
        } else {
            dVar = deserializationContext.handleSecondaryContextualization(findConvertingContentDeserializer, beanProperty, constructType);
        }
        Boolean findFormatFeature = findFormatFeature(deserializationContext, beanProperty, String[].class, JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        AbstractC4905j findContentNullProvider = findContentNullProvider(deserializationContext, beanProperty, dVar);
        if (dVar != null && isDefaultDeserializer(dVar)) {
            dVar = null;
        }
        return (this._elementDeserializer == dVar && this._unwrapSingle == findFormatFeature && this._nullProvider == findContentNullProvider) ? this : new StringArrayDeserializer(dVar, findContentNullProvider, findFormatFeature);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public String[] deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Exception e;
        String q;
        int i;
        if (!jsonParser.mo53937z()) {
            return m53596a(jsonParser, deserializationContext);
        }
        if (this._elementDeserializer != null) {
            return _deserializeCustom(jsonParser, deserializationContext, null);
        }
        C5116o leaseObjectBuffer = deserializationContext.leaseObjectBuffer();
        Object[] a = leaseObjectBuffer.m52713a();
        int i2 = 0;
        while (true) {
            try {
                q = jsonParser.mo54291q();
            } catch (Exception e2) {
                e = e2;
            }
            try {
                if (q == null) {
                    JsonToken w = jsonParser.mo53940w();
                    if (w == JsonToken.END_ARRAY) {
                        String[] strArr = (String[]) leaseObjectBuffer.m52709a(a, i2, String.class);
                        deserializationContext.returnObjectBuffer(leaseObjectBuffer);
                        return strArr;
                    } else if (w != JsonToken.VALUE_NULL) {
                        q = _parseString(jsonParser, deserializationContext);
                    } else if (!this._skipNullValues) {
                        q = (String) this._nullProvider.getNullValue(deserializationContext);
                    }
                }
                a[i2] = q;
                i2 = i;
            } catch (Exception e3) {
                e = e3;
                i2 = i;
                throw JsonMappingException.wrapWithPath(e, a, leaseObjectBuffer.m52705c() + i2);
            }
            if (i2 >= a.length) {
                a = leaseObjectBuffer.m52711a(a);
                i2 = 0;
            }
            i = i2 + 1;
        }
    }

    protected final String[] _deserializeCustom(JsonParser jsonParser, DeserializationContext deserializationContext, String[] strArr) throws IOException {
        Object[] objArr;
        int i;
        Exception e;
        String deserialize;
        int i2;
        C5116o leaseObjectBuffer = deserializationContext.leaseObjectBuffer();
        if (strArr == null) {
            objArr = leaseObjectBuffer.m52713a();
            i = 0;
        } else {
            i = strArr.length;
            objArr = leaseObjectBuffer.m52710a(strArr, i);
        }
        AbstractC4869d<String> dVar = this._elementDeserializer;
        while (true) {
            try {
            } catch (Exception e2) {
                e = e2;
            }
            try {
                if (jsonParser.mo54291q() == null) {
                    JsonToken w = jsonParser.mo53940w();
                    if (w == JsonToken.END_ARRAY) {
                        String[] strArr2 = (String[]) leaseObjectBuffer.m52709a(objArr, i, String.class);
                        deserializationContext.returnObjectBuffer(leaseObjectBuffer);
                        return strArr2;
                    } else if (w != JsonToken.VALUE_NULL) {
                        deserialize = dVar.deserialize(jsonParser, deserializationContext);
                    } else if (!this._skipNullValues) {
                        deserialize = (String) this._nullProvider.getNullValue(deserializationContext);
                    }
                } else {
                    deserialize = dVar.deserialize(jsonParser, deserializationContext);
                }
                objArr[i] = deserialize;
                i = i2;
            } catch (Exception e3) {
                e = e3;
                i = i2;
                throw JsonMappingException.wrapWithPath(e, String.class, i);
            }
            if (i >= objArr.length) {
                objArr = leaseObjectBuffer.m52711a(objArr);
                i = 0;
            }
            i2 = i + 1;
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.AbstractC4869d
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, AbstractC5000b bVar) throws IOException {
        return bVar.deserializeTypedFromArray(jsonParser, deserializationContext);
    }

    public String[] deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, String[] strArr) throws IOException {
        Exception e;
        String q;
        int i;
        if (!jsonParser.mo53937z()) {
            String[] a = m53596a(jsonParser, deserializationContext);
            if (a == null) {
                return strArr;
            }
            int length = strArr.length;
            String[] strArr2 = new String[a.length + length];
            System.arraycopy(strArr, 0, strArr2, 0, length);
            System.arraycopy(a, 0, strArr2, length, a.length);
            return strArr2;
        } else if (this._elementDeserializer != null) {
            return _deserializeCustom(jsonParser, deserializationContext, strArr);
        } else {
            C5116o leaseObjectBuffer = deserializationContext.leaseObjectBuffer();
            int length2 = strArr.length;
            Object[] a2 = leaseObjectBuffer.m52710a(strArr, length2);
            while (true) {
                try {
                    q = jsonParser.mo54291q();
                    if (q == null) {
                        JsonToken w = jsonParser.mo53940w();
                        if (w == JsonToken.END_ARRAY) {
                            String[] strArr3 = (String[]) leaseObjectBuffer.m52709a(a2, length2, String.class);
                            deserializationContext.returnObjectBuffer(leaseObjectBuffer);
                            return strArr3;
                        } else if (w != JsonToken.VALUE_NULL) {
                            q = _parseString(jsonParser, deserializationContext);
                        } else if (this._skipNullValues) {
                            return f14678a;
                        } else {
                            q = (String) this._nullProvider.getNullValue(deserializationContext);
                        }
                    }
                    if (length2 >= a2.length) {
                        a2 = leaseObjectBuffer.m52711a(a2);
                        length2 = 0;
                    }
                    i = length2 + 1;
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    a2[length2] = q;
                    length2 = i;
                } catch (Exception e3) {
                    e = e3;
                    length2 = i;
                    throw JsonMappingException.wrapWithPath(e, a2, leaseObjectBuffer.m52705c() + length2);
                }
            }
        }
    }

    /* renamed from: a */
    private final String[] m53596a(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        String str;
        if (this._unwrapSingle == Boolean.TRUE || (this._unwrapSingle == null && deserializationContext.isEnabled(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY))) {
            if (jsonParser.mo53965a(JsonToken.VALUE_NULL)) {
                str = (String) this._nullProvider.getNullValue(deserializationContext);
            } else {
                str = _parseString(jsonParser, deserializationContext);
            }
            return new String[]{str};
        } else if (!jsonParser.mo53965a(JsonToken.VALUE_STRING) || !deserializationContext.isEnabled(DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT) || jsonParser.mo52584G().length() != 0) {
            return (String[]) deserializationContext.handleUnexpectedToken(this._valueClass, jsonParser);
        } else {
            return null;
        }
    }
}
