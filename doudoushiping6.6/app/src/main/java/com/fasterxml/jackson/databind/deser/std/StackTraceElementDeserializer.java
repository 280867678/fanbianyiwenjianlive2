package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import java.io.IOException;

/* loaded from: classes4.dex */
public class StackTraceElementDeserializer extends StdScalarDeserializer<StackTraceElement> {
    private static final long serialVersionUID = 1;

    public StackTraceElementDeserializer() {
        super(StackTraceElement.class);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public StackTraceElement deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        int i;
        JsonToken w = jsonParser.mo53940w();
        if (w == JsonToken.START_OBJECT) {
            String str = null;
            String str2 = "";
            String str3 = null;
            String str4 = null;
            String str5 = str2;
            String str6 = str5;
            int i2 = -1;
            while (true) {
                JsonToken o = jsonParser.mo53945o();
                if (o == JsonToken.END_OBJECT) {
                    return constructValue(deserializationContext, str2, str5, str6, i2, str, str3, str4);
                }
                String E = jsonParser.mo52585E();
                if ("className".equals(E)) {
                    str2 = jsonParser.mo52584G();
                } else if ("classLoaderName".equals(E)) {
                    str4 = jsonParser.mo52584G();
                } else if ("fileName".equals(E)) {
                    str6 = jsonParser.mo52584G();
                } else if ("lineNumber".equals(E)) {
                    if (o.isNumeric()) {
                        i = jsonParser.mo52577P();
                    } else {
                        i = _parseIntPrimitive(jsonParser, deserializationContext);
                    }
                    i2 = i;
                } else if ("methodName".equals(E)) {
                    str5 = jsonParser.mo52584G();
                } else if (!"nativeMethod".equals(E)) {
                    if ("moduleName".equals(E)) {
                        str = jsonParser.mo52584G();
                    } else if ("moduleVersion".equals(E)) {
                        str3 = jsonParser.mo52584G();
                    } else if (!"declaringClass".equals(E) && !"format".equals(E)) {
                        handleUnknownProperty(jsonParser, deserializationContext, this._valueClass, E);
                    }
                }
                jsonParser.mo53025s();
            }
        } else if (w != JsonToken.START_ARRAY || !deserializationContext.isEnabled(DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS)) {
            return (StackTraceElement) deserializationContext.handleUnexpectedToken(this._valueClass, jsonParser);
        } else {
            jsonParser.mo52548n();
            StackTraceElement deserialize = deserialize(jsonParser, deserializationContext);
            if (jsonParser.mo52548n() != JsonToken.END_ARRAY) {
                handleMissingEndArrayForSingle(jsonParser, deserializationContext);
            }
            return deserialize;
        }
    }

    @Deprecated
    protected StackTraceElement constructValue(DeserializationContext deserializationContext, String str, String str2, String str3, int i, String str4, String str5) {
        return constructValue(deserializationContext, str, str2, str3, i, str4, str5, null);
    }

    protected StackTraceElement constructValue(DeserializationContext deserializationContext, String str, String str2, String str3, int i, String str4, String str5, String str6) {
        return new StackTraceElement(str, str2, str3, i);
    }
}
