package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.annotation.AbstractC4850a;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4983f;
import com.fasterxml.jackson.databind.ser.AbstractC5052e;
import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;

@AbstractC4850a
/* loaded from: classes3.dex */
public class NumberSerializer extends StdScalarSerializer<Number> implements AbstractC5052e {
    public static final NumberSerializer instance = new NumberSerializer(Number.class);
    protected final boolean _isInt;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NumberSerializer(Class<? extends Number> cls) {
        super(cls, false);
        boolean z = false;
        this._isInt = cls == BigInteger.class ? true : z;
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5052e
    public AbstractC4926g<?> createContextual(AbstractC5020l lVar, BeanProperty beanProperty) throws JsonMappingException {
        JsonFormat.Value findFormatOverrides = findFormatOverrides(lVar, beanProperty, handledType());
        return (findFormatOverrides == null || C50801.f14990a[findFormatOverrides.getShape().ordinal()] != 1) ? this : ToStringSerializer.instance;
    }

    /* renamed from: com.fasterxml.jackson.databind.ser.std.NumberSerializer$1 */
    /* loaded from: classes3.dex */
    static /* synthetic */ class C50801 {

        /* renamed from: a */
        static final /* synthetic */ int[] f14990a = new int[JsonFormat.Shape.values().length];

        static {
            try {
                f14990a[JsonFormat.Shape.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public void serialize(Number number, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        if (number instanceof BigDecimal) {
            jsonGenerator.mo52634a((BigDecimal) number);
        } else if (number instanceof BigInteger) {
            jsonGenerator.mo52633a((BigInteger) number);
        } else if (number instanceof Long) {
            jsonGenerator.mo52627b(number.longValue());
        } else if (number instanceof Double) {
            jsonGenerator.mo52653a(number.doubleValue());
        } else if (number instanceof Float) {
            jsonGenerator.mo52652a(number.floatValue());
        } else if ((number instanceof Integer) || (number instanceof Byte) || (number instanceof Short)) {
            jsonGenerator.mo52608d(number.intValue());
        } else {
            jsonGenerator.mo52602e(number.toString());
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.p169a.AbstractC4849c
    public AbstractC4920e getSchema(AbstractC5020l lVar, Type type) {
        return createSchemaNode(this._isInt ? "integer" : "number", true);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
    public void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
        if (this._isInt) {
            visitIntFormat(fVar, javaType, JsonParser.NumberType.BIG_INTEGER);
        } else if (handledType() == BigDecimal.class) {
            visitFloatFormat(fVar, javaType, JsonParser.NumberType.BIG_DECIMAL);
        } else {
            fVar.mo53271d(javaType);
        }
    }
}
