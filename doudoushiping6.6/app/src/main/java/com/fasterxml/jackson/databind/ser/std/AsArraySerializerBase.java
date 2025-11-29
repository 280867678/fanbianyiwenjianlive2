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
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4983f;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.node.C5040q;
import com.fasterxml.jackson.databind.p169a.AbstractC4849c;
import com.fasterxml.jackson.databind.p169a.C4847a;
import com.fasterxml.jackson.databind.ser.AbstractC5052e;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.impl.AbstractC5062b;
import com.one.cucumber.p292ui.main.ChannelActivity;
import java.io.IOException;
import java.lang.reflect.Type;

/* loaded from: classes3.dex */
public abstract class AsArraySerializerBase<T> extends ContainerSerializer<T> implements AbstractC5052e {
    protected AbstractC5062b _dynamicSerializers;
    protected final AbstractC4926g<Object> _elementSerializer;
    protected final JavaType _elementType;
    protected final BeanProperty _property;
    protected final boolean _staticTyping;
    protected final Boolean _unwrapSingle;
    protected final AbstractC5004e _valueTypeSerializer;

    protected abstract void serializeContents(T t, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException;

    public abstract AsArraySerializerBase<T> withResolved(BeanProperty beanProperty, AbstractC5004e eVar, AbstractC4926g<?> gVar, Boolean bool);

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsArraySerializerBase(Class<?> cls, JavaType javaType, boolean z, AbstractC5004e eVar, AbstractC4926g<Object> gVar) {
        super(cls, false);
        boolean z2 = false;
        this._elementType = javaType;
        if (z || (javaType != null && javaType.isFinal())) {
            z2 = true;
        }
        this._staticTyping = z2;
        this._valueTypeSerializer = eVar;
        this._property = null;
        this._elementSerializer = gVar;
        this._dynamicSerializers = AbstractC5062b.m52941b();
        this._unwrapSingle = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Deprecated
    protected AsArraySerializerBase(Class<?> cls, JavaType javaType, boolean z, AbstractC5004e eVar, BeanProperty beanProperty, AbstractC4926g<Object> gVar) {
        super(cls, false);
        boolean z2 = false;
        this._elementType = javaType;
        if (z || (javaType != null && javaType.isFinal())) {
            z2 = true;
        }
        this._staticTyping = z2;
        this._valueTypeSerializer = eVar;
        this._property = beanProperty;
        this._elementSerializer = gVar;
        this._dynamicSerializers = AbstractC5062b.m52941b();
        this._unwrapSingle = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AsArraySerializerBase(AsArraySerializerBase<?> asArraySerializerBase, BeanProperty beanProperty, AbstractC5004e eVar, AbstractC4926g<?> gVar, Boolean bool) {
        super(asArraySerializerBase);
        this._elementType = asArraySerializerBase._elementType;
        this._staticTyping = asArraySerializerBase._staticTyping;
        this._valueTypeSerializer = eVar;
        this._property = beanProperty;
        this._elementSerializer = gVar;
        this._dynamicSerializers = AbstractC5062b.m52941b();
        this._unwrapSingle = bool;
    }

    @Deprecated
    protected AsArraySerializerBase(AsArraySerializerBase<?> asArraySerializerBase, BeanProperty beanProperty, AbstractC5004e eVar, AbstractC4926g<?> gVar) {
        this(asArraySerializerBase, beanProperty, eVar, gVar, asArraySerializerBase._unwrapSingle);
    }

    @Deprecated
    public final AsArraySerializerBase<T> withResolved(BeanProperty beanProperty, AbstractC5004e eVar, AbstractC4926g<?> gVar) {
        return withResolved(beanProperty, eVar, gVar, this._unwrapSingle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    @Override // com.fasterxml.jackson.databind.ser.AbstractC5052e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.fasterxml.jackson.databind.AbstractC4926g<?> createContextual(com.fasterxml.jackson.databind.AbstractC5020l r6, com.fasterxml.jackson.databind.BeanProperty r7) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r5 = this;
            com.fasterxml.jackson.databind.jsontype.e r0 = r5._valueTypeSerializer
            if (r0 == 0) goto L8
            com.fasterxml.jackson.databind.jsontype.e r0 = r0.mo52901a(r7)
        L8:
            r1 = 0
            if (r7 == 0) goto L20
            com.fasterxml.jackson.databind.AnnotationIntrospector r2 = r6.getAnnotationIntrospector()
            com.fasterxml.jackson.databind.introspect.AnnotatedMember r3 = r7.getMember()
            if (r3 == 0) goto L20
            java.lang.Object r2 = r2.findContentSerializer(r3)
            if (r2 == 0) goto L20
            com.fasterxml.jackson.databind.g r2 = r6.serializerInstance(r3, r2)
            goto L21
        L20:
            r2 = r1
        L21:
            java.lang.Class r3 = r5.handledType()
            com.fasterxml.jackson.annotation.JsonFormat$Value r3 = r5.findFormatOverrides(r6, r7, r3)
            if (r3 == 0) goto L31
            com.fasterxml.jackson.annotation.JsonFormat$Feature r1 = com.fasterxml.jackson.annotation.JsonFormat.Feature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            java.lang.Boolean r1 = r3.getFeature(r1)
        L31:
            if (r2 != 0) goto L35
            com.fasterxml.jackson.databind.g<java.lang.Object> r2 = r5._elementSerializer
        L35:
            com.fasterxml.jackson.databind.g r2 = r5.findContextualConvertingSerializer(r6, r7, r2)
            if (r2 != 0) goto L4f
            com.fasterxml.jackson.databind.JavaType r3 = r5._elementType
            if (r3 == 0) goto L4f
            boolean r4 = r5._staticTyping
            if (r4 == 0) goto L4f
            boolean r3 = r3.isJavaLangObject()
            if (r3 != 0) goto L4f
            com.fasterxml.jackson.databind.JavaType r2 = r5._elementType
            com.fasterxml.jackson.databind.g r2 = r6.findValueSerializer(r2, r7)
        L4f:
            com.fasterxml.jackson.databind.g<java.lang.Object> r6 = r5._elementSerializer
            if (r2 != r6) goto L61
            com.fasterxml.jackson.databind.BeanProperty r6 = r5._property
            if (r7 != r6) goto L61
            com.fasterxml.jackson.databind.jsontype.e r6 = r5._valueTypeSerializer
            if (r6 != r0) goto L61
            java.lang.Boolean r6 = r5._unwrapSingle
            if (r6 == r1) goto L60
            goto L61
        L60:
            return r5
        L61:
            com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase r6 = r5.withResolved(r7, r0, r2, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase.createContextual(com.fasterxml.jackson.databind.l, com.fasterxml.jackson.databind.BeanProperty):com.fasterxml.jackson.databind.g");
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    public JavaType getContentType() {
        return this._elementType;
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    public AbstractC4926g<?> getContentSerializer() {
        return this._elementSerializer;
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g
    public void serialize(T t, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        if (!lVar.isEnabled(SerializationFeature.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED) || !hasSingleElement(t)) {
            jsonGenerator.mo52595q();
            jsonGenerator.mo53995a(t);
            serializeContents(t, jsonGenerator, lVar);
            jsonGenerator.mo52594r();
            return;
        }
        serializeContents(t, jsonGenerator, lVar);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4926g
    public void serializeWithType(T t, JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException {
        jsonGenerator.mo53995a(t);
        WritableTypeId a = eVar.mo52902a(jsonGenerator, eVar.m53253a(t, JsonToken.START_ARRAY));
        serializeContents(t, jsonGenerator, lVar);
        eVar.mo52896b(jsonGenerator, a);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.p169a.AbstractC4849c
    public AbstractC4920e getSchema(AbstractC5020l lVar, Type type) throws JsonMappingException {
        C5040q createSchemaNode = createSchemaNode("array", true);
        AbstractC4926g<Object> gVar = this._elementSerializer;
        if (gVar != null) {
            AbstractC4920e eVar = null;
            if (gVar instanceof AbstractC4849c) {
                eVar = ((AbstractC4849c) gVar).getSchema(lVar, null);
            }
            if (eVar == null) {
                eVar = C4847a.m53863b();
            }
            createSchemaNode.m53096a(ChannelActivity.f32218b, eVar);
        }
        return createSchemaNode;
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
    public void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
        AbstractC4926g<Object> gVar = this._elementSerializer;
        if (gVar == null && this._elementType != null) {
            gVar = fVar.mo53261a().findValueSerializer(this._elementType, this._property);
        }
        visitArrayFormat(fVar, javaType, gVar, this._elementType);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final AbstractC4926g<Object> _findAndAddDynamic(AbstractC5062b bVar, Class<?> cls, AbstractC5020l lVar) throws JsonMappingException {
        AbstractC5062b.C5066d b = bVar.m52939b(cls, lVar, this._property);
        if (bVar != b.f14965b) {
            this._dynamicSerializers = b.f14965b;
        }
        return b.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final AbstractC4926g<Object> _findAndAddDynamic(AbstractC5062b bVar, JavaType javaType, AbstractC5020l lVar) throws JsonMappingException {
        AbstractC5062b.C5066d b = bVar.m52940b(javaType, lVar, this._property);
        if (bVar != b.f14965b) {
            this._dynamicSerializers = b.f14965b;
        }
        return b.f14964a;
    }
}
