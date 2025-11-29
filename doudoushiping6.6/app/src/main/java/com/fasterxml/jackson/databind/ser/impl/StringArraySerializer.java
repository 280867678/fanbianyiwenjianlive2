package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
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
import com.fasterxml.jackson.databind.ser.AbstractC5052e;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.std.ArraySerializerBase;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.one.cucumber.p292ui.main.ChannelActivity;
import java.io.IOException;
import java.lang.reflect.Type;

@AbstractC4850a
/* loaded from: classes3.dex */
public class StringArraySerializer extends ArraySerializerBase<String[]> implements AbstractC5052e {

    /* renamed from: a */
    private static final JavaType f14947a = TypeFactory.defaultInstance().uncheckedSimpleType(String.class);
    public static final StringArraySerializer instance = new StringArraySerializer();
    protected final AbstractC4926g<Object> _elementSerializer;

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    public ContainerSerializer<?> _withValueTypeSerializer(AbstractC5004e eVar) {
        return this;
    }

    protected StringArraySerializer() {
        super(String[].class);
        this._elementSerializer = null;
    }

    public StringArraySerializer(StringArraySerializer stringArraySerializer, BeanProperty beanProperty, AbstractC4926g<?> gVar, Boolean bool) {
        super(stringArraySerializer, beanProperty, bool);
        this._elementSerializer = gVar;
    }

    @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase
    public AbstractC4926g<?> _withResolved(BeanProperty beanProperty, Boolean bool) {
        return new StringArraySerializer(this, beanProperty, this._elementSerializer, bool);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    @Override // com.fasterxml.jackson.databind.ser.std.ArraySerializerBase, com.fasterxml.jackson.databind.ser.AbstractC5052e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.fasterxml.jackson.databind.AbstractC4926g<?> createContextual(com.fasterxml.jackson.databind.AbstractC5020l r5, com.fasterxml.jackson.databind.BeanProperty r6) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r4 = this;
            r0 = 0
            if (r6 == 0) goto L18
            com.fasterxml.jackson.databind.AnnotationIntrospector r1 = r5.getAnnotationIntrospector()
            com.fasterxml.jackson.databind.introspect.AnnotatedMember r2 = r6.getMember()
            if (r2 == 0) goto L18
            java.lang.Object r1 = r1.findContentSerializer(r2)
            if (r1 == 0) goto L18
            com.fasterxml.jackson.databind.g r1 = r5.serializerInstance(r2, r1)
            goto L19
        L18:
            r1 = r0
        L19:
            java.lang.Class<java.lang.String[]> r2 = java.lang.String[].class
            com.fasterxml.jackson.annotation.JsonFormat$Feature r3 = com.fasterxml.jackson.annotation.JsonFormat.Feature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            java.lang.Boolean r2 = r4.findFormatFeature(r5, r6, r2, r3)
            if (r1 != 0) goto L25
            com.fasterxml.jackson.databind.g<java.lang.Object> r1 = r4._elementSerializer
        L25:
            com.fasterxml.jackson.databind.g r1 = r4.findContextualConvertingSerializer(r5, r6, r1)
            if (r1 != 0) goto L32
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            com.fasterxml.jackson.databind.g r5 = r5.findValueSerializer(r1, r6)
            goto L33
        L32:
            r5 = r1
        L33:
            boolean r1 = r4.isDefaultSerializer(r5)
            if (r1 == 0) goto L3a
            r5 = r0
        L3a:
            com.fasterxml.jackson.databind.g<java.lang.Object> r0 = r4._elementSerializer
            if (r5 != r0) goto L43
            java.lang.Boolean r0 = r4._unwrapSingle
            if (r2 != r0) goto L43
            return r4
        L43:
            com.fasterxml.jackson.databind.ser.impl.StringArraySerializer r0 = new com.fasterxml.jackson.databind.ser.impl.StringArraySerializer
            r0.<init>(r4, r6, r5, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.impl.StringArraySerializer.createContextual(com.fasterxml.jackson.databind.l, com.fasterxml.jackson.databind.BeanProperty):com.fasterxml.jackson.databind.g");
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    public JavaType getContentType() {
        return f14947a;
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    public AbstractC4926g<?> getContentSerializer() {
        return this._elementSerializer;
    }

    public boolean isEmpty(AbstractC5020l lVar, String[] strArr) {
        return strArr.length == 0;
    }

    public boolean hasSingleElement(String[] strArr) {
        return strArr.length == 1;
    }

    public final void serialize(String[] strArr, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        int length = strArr.length;
        if (length != 1 || ((this._unwrapSingle != null || !lVar.isEnabled(SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) && this._unwrapSingle != Boolean.TRUE)) {
            jsonGenerator.mo53988c(length);
            serializeContents(strArr, jsonGenerator, lVar);
            jsonGenerator.mo52594r();
            return;
        }
        serializeContents(strArr, jsonGenerator, lVar);
    }

    public void serializeContents(String[] strArr, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        int length = strArr.length;
        if (length != 0) {
            AbstractC4926g<Object> gVar = this._elementSerializer;
            if (gVar != null) {
                m52954a(strArr, jsonGenerator, lVar, gVar);
                return;
            }
            for (int i = 0; i < length; i++) {
                if (strArr[i] == null) {
                    jsonGenerator.mo52591u();
                } else {
                    jsonGenerator.mo52619b(strArr[i]);
                }
            }
        }
    }

    /* renamed from: a */
    private void m52954a(String[] strArr, JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC4926g<Object> gVar) throws IOException {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (strArr[i] == null) {
                lVar.defaultSerializeNull(jsonGenerator);
            } else {
                gVar.serialize(strArr[i], jsonGenerator, lVar);
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.p169a.AbstractC4849c
    public AbstractC4920e getSchema(AbstractC5020l lVar, Type type) {
        return createSchemaNode("array", true).m53096a(ChannelActivity.f32218b, (AbstractC4920e) createSchemaNode("string"));
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
    public void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
        visitArrayFormat(fVar, javaType, JsonFormatTypes.STRING);
    }
}
