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
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.ser.AbstractC5052e;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Map;

/* loaded from: classes3.dex */
public class NumberSerializers {
    protected NumberSerializers() {
    }

    /* renamed from: a */
    public static void m52881a(Map<String, AbstractC4926g<?>> map) {
        map.put(Integer.class.getName(), new IntegerSerializer(Integer.class));
        map.put(Integer.TYPE.getName(), new IntegerSerializer(Integer.TYPE));
        map.put(Long.class.getName(), new LongSerializer(Long.class));
        map.put(Long.TYPE.getName(), new LongSerializer(Long.TYPE));
        map.put(Byte.class.getName(), IntLikeSerializer.instance);
        map.put(Byte.TYPE.getName(), IntLikeSerializer.instance);
        map.put(Short.class.getName(), ShortSerializer.instance);
        map.put(Short.TYPE.getName(), ShortSerializer.instance);
        map.put(Double.class.getName(), new DoubleSerializer(Double.class));
        map.put(Double.TYPE.getName(), new DoubleSerializer(Double.TYPE));
        map.put(Float.class.getName(), FloatSerializer.instance);
        map.put(Float.TYPE.getName(), FloatSerializer.instance);
    }

    /* loaded from: classes3.dex */
    protected static abstract class Base<T> extends StdScalarSerializer<T> implements AbstractC5052e {
        protected final boolean _isInt;
        protected final JsonParser.NumberType _numberType;
        protected final String _schemaType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        protected Base(Class<?> cls, JsonParser.NumberType numberType, String str) {
            super(cls, false);
            boolean z = false;
            this._numberType = numberType;
            this._schemaType = str;
            this._isInt = (numberType == JsonParser.NumberType.INT || numberType == JsonParser.NumberType.LONG || numberType == JsonParser.NumberType.BIG_INTEGER) ? true : z;
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.p169a.AbstractC4849c
        public AbstractC4920e getSchema(AbstractC5020l lVar, Type type) {
            return createSchemaNode(this._schemaType, true);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
        public void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
            if (this._isInt) {
                visitIntFormat(fVar, javaType, this._numberType);
            } else {
                visitFloatFormat(fVar, javaType, this._numberType);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.fasterxml.jackson.databind.ser.AbstractC5052e
        public AbstractC4926g<?> createContextual(AbstractC5020l lVar, BeanProperty beanProperty) throws JsonMappingException {
            JsonFormat.Value findFormatOverrides = findFormatOverrides(lVar, beanProperty, handledType());
            return (findFormatOverrides == null || C50811.f14991a[findFormatOverrides.getShape().ordinal()] != 1) ? this : ToStringSerializer.instance;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.fasterxml.jackson.databind.ser.std.NumberSerializers$1 */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class C50811 {

        /* renamed from: a */
        static final /* synthetic */ int[] f14991a = new int[JsonFormat.Shape.values().length];

        static {
            try {
                f14991a[JsonFormat.Shape.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    @AbstractC4850a
    /* loaded from: classes3.dex */
    public static final class ShortSerializer extends Base<Object> {
        static final ShortSerializer instance = new ShortSerializer();

        @Override // com.fasterxml.jackson.databind.ser.std.NumberSerializers.Base, com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
        public /* bridge */ /* synthetic */ void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
            super.acceptJsonFormatVisitor(fVar, javaType);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.NumberSerializers.Base, com.fasterxml.jackson.databind.ser.AbstractC5052e
        public /* bridge */ /* synthetic */ AbstractC4926g createContextual(AbstractC5020l lVar, BeanProperty beanProperty) throws JsonMappingException {
            return super.createContextual(lVar, beanProperty);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.NumberSerializers.Base, com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.p169a.AbstractC4849c
        public /* bridge */ /* synthetic */ AbstractC4920e getSchema(AbstractC5020l lVar, Type type) {
            return super.getSchema(lVar, type);
        }

        public ShortSerializer() {
            super(Short.class, JsonParser.NumberType.INT, "number");
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g
        public void serialize(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
            jsonGenerator.mo52632a(((Short) obj).shortValue());
        }
    }

    @AbstractC4850a
    /* loaded from: classes3.dex */
    public static final class IntegerSerializer extends Base<Object> {
        @Override // com.fasterxml.jackson.databind.ser.std.NumberSerializers.Base, com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
        public /* bridge */ /* synthetic */ void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
            super.acceptJsonFormatVisitor(fVar, javaType);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.NumberSerializers.Base, com.fasterxml.jackson.databind.ser.AbstractC5052e
        public /* bridge */ /* synthetic */ AbstractC4926g createContextual(AbstractC5020l lVar, BeanProperty beanProperty) throws JsonMappingException {
            return super.createContextual(lVar, beanProperty);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.NumberSerializers.Base, com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.p169a.AbstractC4849c
        public /* bridge */ /* synthetic */ AbstractC4920e getSchema(AbstractC5020l lVar, Type type) {
            return super.getSchema(lVar, type);
        }

        public IntegerSerializer(Class<?> cls) {
            super(cls, JsonParser.NumberType.INT, "integer");
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g
        public void serialize(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
            jsonGenerator.mo52608d(((Integer) obj).intValue());
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.AbstractC4926g
        public void serializeWithType(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException {
            serialize(obj, jsonGenerator, lVar);
        }
    }

    @AbstractC4850a
    /* loaded from: classes3.dex */
    public static final class IntLikeSerializer extends Base<Object> {
        static final IntLikeSerializer instance = new IntLikeSerializer();

        @Override // com.fasterxml.jackson.databind.ser.std.NumberSerializers.Base, com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
        public /* bridge */ /* synthetic */ void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
            super.acceptJsonFormatVisitor(fVar, javaType);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.NumberSerializers.Base, com.fasterxml.jackson.databind.ser.AbstractC5052e
        public /* bridge */ /* synthetic */ AbstractC4926g createContextual(AbstractC5020l lVar, BeanProperty beanProperty) throws JsonMappingException {
            return super.createContextual(lVar, beanProperty);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.NumberSerializers.Base, com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.p169a.AbstractC4849c
        public /* bridge */ /* synthetic */ AbstractC4920e getSchema(AbstractC5020l lVar, Type type) {
            return super.getSchema(lVar, type);
        }

        public IntLikeSerializer() {
            super(Number.class, JsonParser.NumberType.INT, "integer");
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g
        public void serialize(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
            jsonGenerator.mo52608d(((Number) obj).intValue());
        }
    }

    @AbstractC4850a
    /* loaded from: classes3.dex */
    public static final class LongSerializer extends Base<Object> {
        @Override // com.fasterxml.jackson.databind.ser.std.NumberSerializers.Base, com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
        public /* bridge */ /* synthetic */ void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
            super.acceptJsonFormatVisitor(fVar, javaType);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.NumberSerializers.Base, com.fasterxml.jackson.databind.ser.AbstractC5052e
        public /* bridge */ /* synthetic */ AbstractC4926g createContextual(AbstractC5020l lVar, BeanProperty beanProperty) throws JsonMappingException {
            return super.createContextual(lVar, beanProperty);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.NumberSerializers.Base, com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.p169a.AbstractC4849c
        public /* bridge */ /* synthetic */ AbstractC4920e getSchema(AbstractC5020l lVar, Type type) {
            return super.getSchema(lVar, type);
        }

        public LongSerializer(Class<?> cls) {
            super(cls, JsonParser.NumberType.LONG, "number");
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g
        public void serialize(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
            jsonGenerator.mo52627b(((Long) obj).longValue());
        }
    }

    @AbstractC4850a
    /* loaded from: classes3.dex */
    public static final class FloatSerializer extends Base<Object> {
        static final FloatSerializer instance = new FloatSerializer();

        @Override // com.fasterxml.jackson.databind.ser.std.NumberSerializers.Base, com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
        public /* bridge */ /* synthetic */ void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
            super.acceptJsonFormatVisitor(fVar, javaType);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.NumberSerializers.Base, com.fasterxml.jackson.databind.ser.AbstractC5052e
        public /* bridge */ /* synthetic */ AbstractC4926g createContextual(AbstractC5020l lVar, BeanProperty beanProperty) throws JsonMappingException {
            return super.createContextual(lVar, beanProperty);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.NumberSerializers.Base, com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.p169a.AbstractC4849c
        public /* bridge */ /* synthetic */ AbstractC4920e getSchema(AbstractC5020l lVar, Type type) {
            return super.getSchema(lVar, type);
        }

        public FloatSerializer() {
            super(Float.class, JsonParser.NumberType.FLOAT, "number");
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g
        public void serialize(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
            jsonGenerator.mo52652a(((Float) obj).floatValue());
        }
    }

    @AbstractC4850a
    /* loaded from: classes3.dex */
    public static final class DoubleSerializer extends Base<Object> {
        @Override // com.fasterxml.jackson.databind.ser.std.NumberSerializers.Base, com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
        public /* bridge */ /* synthetic */ void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
            super.acceptJsonFormatVisitor(fVar, javaType);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.NumberSerializers.Base, com.fasterxml.jackson.databind.ser.AbstractC5052e
        public /* bridge */ /* synthetic */ AbstractC4926g createContextual(AbstractC5020l lVar, BeanProperty beanProperty) throws JsonMappingException {
            return super.createContextual(lVar, beanProperty);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.NumberSerializers.Base, com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.p169a.AbstractC4849c
        public /* bridge */ /* synthetic */ AbstractC4920e getSchema(AbstractC5020l lVar, Type type) {
            return super.getSchema(lVar, type);
        }

        public DoubleSerializer(Class<?> cls) {
            super(cls, JsonParser.NumberType.DOUBLE, "number");
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g
        public void serialize(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
            jsonGenerator.mo52653a(((Double) obj).doubleValue());
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.AbstractC4926g
        public void serializeWithType(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException {
            serialize(obj, jsonGenerator, lVar);
        }
    }
}
