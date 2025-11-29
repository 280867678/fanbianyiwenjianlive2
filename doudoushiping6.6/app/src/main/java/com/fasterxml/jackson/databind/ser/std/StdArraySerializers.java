package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.annotation.AbstractC4850a;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4983f;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.node.C5040q;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.one.cucumber.p292ui.main.ChannelActivity;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class StdArraySerializers {

    /* renamed from: a */
    protected static final HashMap<String, AbstractC4926g<?>> f14993a = new HashMap<>();

    static {
        f14993a.put(boolean[].class.getName(), new BooleanArraySerializer());
        f14993a.put(byte[].class.getName(), new ByteArraySerializer());
        f14993a.put(char[].class.getName(), new CharArraySerializer());
        f14993a.put(short[].class.getName(), new ShortArraySerializer());
        f14993a.put(int[].class.getName(), new IntArraySerializer());
        f14993a.put(long[].class.getName(), new LongArraySerializer());
        f14993a.put(float[].class.getName(), new FloatArraySerializer());
        f14993a.put(double[].class.getName(), new DoubleArraySerializer());
    }

    protected StdArraySerializers() {
    }

    /* renamed from: a */
    public static AbstractC4926g<?> m52878a(Class<?> cls) {
        return f14993a.get(cls.getName());
    }

    /* loaded from: classes4.dex */
    protected static abstract class TypedPrimitiveArraySerializer<T> extends ArraySerializerBase<T> {
        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        public final ContainerSerializer<?> _withValueTypeSerializer(AbstractC5004e eVar) {
            return this;
        }

        protected TypedPrimitiveArraySerializer(Class<T> cls) {
            super(cls);
        }

        protected TypedPrimitiveArraySerializer(TypedPrimitiveArraySerializer<T> typedPrimitiveArraySerializer, BeanProperty beanProperty, Boolean bool) {
            super(typedPrimitiveArraySerializer, beanProperty, bool);
        }
    }

    @AbstractC4850a
    /* loaded from: classes4.dex */
    public static class BooleanArraySerializer extends ArraySerializerBase<boolean[]> {

        /* renamed from: a */
        private static final JavaType f14994a = TypeFactory.defaultInstance().uncheckedSimpleType(Boolean.class);

        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        public ContainerSerializer<?> _withValueTypeSerializer(AbstractC5004e eVar) {
            return this;
        }

        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        public AbstractC4926g<?> getContentSerializer() {
            return null;
        }

        public BooleanArraySerializer() {
            super(boolean[].class);
        }

        protected BooleanArraySerializer(BooleanArraySerializer booleanArraySerializer, BeanProperty beanProperty, Boolean bool) {
            super(booleanArraySerializer, beanProperty, bool);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase
        public AbstractC4926g<?> _withResolved(BeanProperty beanProperty, Boolean bool) {
            return new BooleanArraySerializer(this, beanProperty, bool);
        }

        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        public JavaType getContentType() {
            return f14994a;
        }

        public boolean isEmpty(AbstractC5020l lVar, boolean[] zArr) {
            return zArr.length == 0;
        }

        public boolean hasSingleElement(boolean[] zArr) {
            return zArr.length == 1;
        }

        public final void serialize(boolean[] zArr, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
            int length = zArr.length;
            if (length != 1 || !_shouldUnwrapSingle(lVar)) {
                jsonGenerator.mo53988c(length);
                jsonGenerator.mo53995a(zArr);
                serializeContents(zArr, jsonGenerator, lVar);
                jsonGenerator.mo52594r();
                return;
            }
            serializeContents(zArr, jsonGenerator, lVar);
        }

        public void serializeContents(boolean[] zArr, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
            for (boolean z : zArr) {
                jsonGenerator.mo52631a(z);
            }
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.p169a.AbstractC4849c
        public AbstractC4920e getSchema(AbstractC5020l lVar, Type type) {
            C5040q createSchemaNode = createSchemaNode("array", true);
            createSchemaNode.m53096a(ChannelActivity.f32218b, (AbstractC4920e) createSchemaNode("boolean"));
            return createSchemaNode;
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
        public void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
            visitArrayFormat(fVar, javaType, JsonFormatTypes.BOOLEAN);
        }
    }

    @AbstractC4850a
    /* loaded from: classes4.dex */
    public static class ShortArraySerializer extends TypedPrimitiveArraySerializer<short[]> {

        /* renamed from: a */
        private static final JavaType f14999a = TypeFactory.defaultInstance().uncheckedSimpleType(Short.TYPE);

        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        public AbstractC4926g<?> getContentSerializer() {
            return null;
        }

        public ShortArraySerializer() {
            super(short[].class);
        }

        public ShortArraySerializer(ShortArraySerializer shortArraySerializer, BeanProperty beanProperty, Boolean bool) {
            super(shortArraySerializer, beanProperty, bool);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase
        public AbstractC4926g<?> _withResolved(BeanProperty beanProperty, Boolean bool) {
            return new ShortArraySerializer(this, beanProperty, bool);
        }

        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        public JavaType getContentType() {
            return f14999a;
        }

        public boolean isEmpty(AbstractC5020l lVar, short[] sArr) {
            return sArr.length == 0;
        }

        public boolean hasSingleElement(short[] sArr) {
            return sArr.length == 1;
        }

        public final void serialize(short[] sArr, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
            int length = sArr.length;
            if (length != 1 || !_shouldUnwrapSingle(lVar)) {
                jsonGenerator.mo53988c(length);
                jsonGenerator.mo53995a(sArr);
                serializeContents(sArr, jsonGenerator, lVar);
                jsonGenerator.mo52594r();
                return;
            }
            serializeContents(sArr, jsonGenerator, lVar);
        }

        public void serializeContents(short[] sArr, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
            for (short s : sArr) {
                jsonGenerator.mo52608d(s);
            }
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.p169a.AbstractC4849c
        public AbstractC4920e getSchema(AbstractC5020l lVar, Type type) {
            return createSchemaNode("array", true).m53096a(ChannelActivity.f32218b, (AbstractC4920e) createSchemaNode("integer"));
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
        public void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
            visitArrayFormat(fVar, javaType, JsonFormatTypes.INTEGER);
        }
    }

    @AbstractC4850a
    /* loaded from: classes4.dex */
    public static class CharArraySerializer extends StdSerializer<char[]> {
        public CharArraySerializer() {
            super(char[].class);
        }

        public boolean isEmpty(AbstractC5020l lVar, char[] cArr) {
            return cArr.length == 0;
        }

        public void serialize(char[] cArr, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
            if (lVar.isEnabled(SerializationFeature.WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS)) {
                jsonGenerator.mo53988c(cArr.length);
                jsonGenerator.mo53995a(cArr);
                m52877a(jsonGenerator, cArr);
                jsonGenerator.mo52594r();
                return;
            }
            jsonGenerator.mo52629a(cArr, 0, cArr.length);
        }

        public void serializeWithType(char[] cArr, JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException {
            WritableTypeId writableTypeId;
            if (lVar.isEnabled(SerializationFeature.WRITE_CHAR_ARRAYS_AS_JSON_ARRAYS)) {
                writableTypeId = eVar.mo52902a(jsonGenerator, eVar.m53253a(cArr, JsonToken.START_ARRAY));
                m52877a(jsonGenerator, cArr);
            } else {
                writableTypeId = eVar.mo52902a(jsonGenerator, eVar.m53253a(cArr, JsonToken.VALUE_STRING));
                jsonGenerator.mo52629a(cArr, 0, cArr.length);
            }
            eVar.mo52896b(jsonGenerator, writableTypeId);
        }

        /* renamed from: a */
        private final void m52877a(JsonGenerator jsonGenerator, char[] cArr) throws IOException {
            int length = cArr.length;
            for (int i = 0; i < length; i++) {
                jsonGenerator.mo52629a(cArr, i, 1);
            }
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.p169a.AbstractC4849c
        public AbstractC4920e getSchema(AbstractC5020l lVar, Type type) {
            C5040q createSchemaNode = createSchemaNode("array", true);
            C5040q createSchemaNode2 = createSchemaNode("string");
            createSchemaNode2.m53087a("type", "string");
            return createSchemaNode.m53096a(ChannelActivity.f32218b, (AbstractC4920e) createSchemaNode2);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
        public void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
            visitArrayFormat(fVar, javaType, JsonFormatTypes.STRING);
        }
    }

    @AbstractC4850a
    /* loaded from: classes4.dex */
    public static class IntArraySerializer extends ArraySerializerBase<int[]> {

        /* renamed from: a */
        private static final JavaType f14997a = TypeFactory.defaultInstance().uncheckedSimpleType(Integer.TYPE);

        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        public ContainerSerializer<?> _withValueTypeSerializer(AbstractC5004e eVar) {
            return this;
        }

        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        public AbstractC4926g<?> getContentSerializer() {
            return null;
        }

        public IntArraySerializer() {
            super(int[].class);
        }

        protected IntArraySerializer(IntArraySerializer intArraySerializer, BeanProperty beanProperty, Boolean bool) {
            super(intArraySerializer, beanProperty, bool);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase
        public AbstractC4926g<?> _withResolved(BeanProperty beanProperty, Boolean bool) {
            return new IntArraySerializer(this, beanProperty, bool);
        }

        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        public JavaType getContentType() {
            return f14997a;
        }

        public boolean isEmpty(AbstractC5020l lVar, int[] iArr) {
            return iArr.length == 0;
        }

        public boolean hasSingleElement(int[] iArr) {
            return iArr.length == 1;
        }

        public final void serialize(int[] iArr, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
            if (iArr.length != 1 || !_shouldUnwrapSingle(lVar)) {
                jsonGenerator.mo53995a(iArr);
                jsonGenerator.mo53993a(iArr, 0, iArr.length);
                return;
            }
            serializeContents(iArr, jsonGenerator, lVar);
        }

        public void serializeContents(int[] iArr, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
            for (int i : iArr) {
                jsonGenerator.mo52608d(i);
            }
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.p169a.AbstractC4849c
        public AbstractC4920e getSchema(AbstractC5020l lVar, Type type) {
            return createSchemaNode("array", true).m53096a(ChannelActivity.f32218b, (AbstractC4920e) createSchemaNode("integer"));
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
        public void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
            visitArrayFormat(fVar, javaType, JsonFormatTypes.INTEGER);
        }
    }

    @AbstractC4850a
    /* loaded from: classes4.dex */
    public static class LongArraySerializer extends TypedPrimitiveArraySerializer<long[]> {

        /* renamed from: a */
        private static final JavaType f14998a = TypeFactory.defaultInstance().uncheckedSimpleType(Long.TYPE);

        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        public AbstractC4926g<?> getContentSerializer() {
            return null;
        }

        public LongArraySerializer() {
            super(long[].class);
        }

        public LongArraySerializer(LongArraySerializer longArraySerializer, BeanProperty beanProperty, Boolean bool) {
            super(longArraySerializer, beanProperty, bool);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase
        public AbstractC4926g<?> _withResolved(BeanProperty beanProperty, Boolean bool) {
            return new LongArraySerializer(this, beanProperty, bool);
        }

        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        public JavaType getContentType() {
            return f14998a;
        }

        public boolean isEmpty(AbstractC5020l lVar, long[] jArr) {
            return jArr.length == 0;
        }

        public boolean hasSingleElement(long[] jArr) {
            return jArr.length == 1;
        }

        public final void serialize(long[] jArr, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
            if (jArr.length != 1 || !_shouldUnwrapSingle(lVar)) {
                jsonGenerator.mo53995a(jArr);
                jsonGenerator.mo53992a(jArr, 0, jArr.length);
                return;
            }
            serializeContents(jArr, jsonGenerator, lVar);
        }

        public void serializeContents(long[] jArr, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
            for (long j : jArr) {
                jsonGenerator.mo52627b(j);
            }
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.p169a.AbstractC4849c
        public AbstractC4920e getSchema(AbstractC5020l lVar, Type type) {
            return createSchemaNode("array", true).m53096a(ChannelActivity.f32218b, (AbstractC4920e) createSchemaNode("number", true));
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
        public void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
            visitArrayFormat(fVar, javaType, JsonFormatTypes.NUMBER);
        }
    }

    @AbstractC4850a
    /* loaded from: classes4.dex */
    public static class FloatArraySerializer extends TypedPrimitiveArraySerializer<float[]> {

        /* renamed from: a */
        private static final JavaType f14996a = TypeFactory.defaultInstance().uncheckedSimpleType(Float.TYPE);

        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        public AbstractC4926g<?> getContentSerializer() {
            return null;
        }

        public FloatArraySerializer() {
            super(float[].class);
        }

        public FloatArraySerializer(FloatArraySerializer floatArraySerializer, BeanProperty beanProperty, Boolean bool) {
            super(floatArraySerializer, beanProperty, bool);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase
        public AbstractC4926g<?> _withResolved(BeanProperty beanProperty, Boolean bool) {
            return new FloatArraySerializer(this, beanProperty, bool);
        }

        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        public JavaType getContentType() {
            return f14996a;
        }

        public boolean isEmpty(AbstractC5020l lVar, float[] fArr) {
            return fArr.length == 0;
        }

        public boolean hasSingleElement(float[] fArr) {
            return fArr.length == 1;
        }

        public final void serialize(float[] fArr, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
            int length = fArr.length;
            if (length != 1 || !_shouldUnwrapSingle(lVar)) {
                jsonGenerator.mo53988c(length);
                jsonGenerator.mo53995a(fArr);
                serializeContents(fArr, jsonGenerator, lVar);
                jsonGenerator.mo52594r();
                return;
            }
            serializeContents(fArr, jsonGenerator, lVar);
        }

        public void serializeContents(float[] fArr, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
            for (float f : fArr) {
                jsonGenerator.mo52652a(f);
            }
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.p169a.AbstractC4849c
        public AbstractC4920e getSchema(AbstractC5020l lVar, Type type) {
            return createSchemaNode("array", true).m53096a(ChannelActivity.f32218b, (AbstractC4920e) createSchemaNode("number"));
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
        public void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
            visitArrayFormat(fVar, javaType, JsonFormatTypes.NUMBER);
        }
    }

    @AbstractC4850a
    /* loaded from: classes4.dex */
    public static class DoubleArraySerializer extends ArraySerializerBase<double[]> {

        /* renamed from: a */
        private static final JavaType f14995a = TypeFactory.defaultInstance().uncheckedSimpleType(Double.TYPE);

        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        public ContainerSerializer<?> _withValueTypeSerializer(AbstractC5004e eVar) {
            return this;
        }

        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        public AbstractC4926g<?> getContentSerializer() {
            return null;
        }

        public DoubleArraySerializer() {
            super(double[].class);
        }

        protected DoubleArraySerializer(DoubleArraySerializer doubleArraySerializer, BeanProperty beanProperty, Boolean bool) {
            super(doubleArraySerializer, beanProperty, bool);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase
        public AbstractC4926g<?> _withResolved(BeanProperty beanProperty, Boolean bool) {
            return new DoubleArraySerializer(this, beanProperty, bool);
        }

        @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
        public JavaType getContentType() {
            return f14995a;
        }

        public boolean isEmpty(AbstractC5020l lVar, double[] dArr) {
            return dArr.length == 0;
        }

        public boolean hasSingleElement(double[] dArr) {
            return dArr.length == 1;
        }

        public final void serialize(double[] dArr, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
            if (dArr.length != 1 || !_shouldUnwrapSingle(lVar)) {
                jsonGenerator.mo53995a(dArr);
                jsonGenerator.mo53994a(dArr, 0, dArr.length);
                return;
            }
            serializeContents(dArr, jsonGenerator, lVar);
        }

        public void serializeContents(double[] dArr, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
            for (double d : dArr) {
                jsonGenerator.mo52653a(d);
            }
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.p169a.AbstractC4849c
        public AbstractC4920e getSchema(AbstractC5020l lVar, Type type) {
            return createSchemaNode("array", true).m53096a(ChannelActivity.f32218b, (AbstractC4920e) createSchemaNode("number"));
        }

        @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
        public void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
            visitArrayFormat(fVar, javaType, JsonFormatTypes.NUMBER);
        }
    }
}
