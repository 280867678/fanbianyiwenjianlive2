package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.C4954n;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4983f;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4993k;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.node.C5040q;
import com.fasterxml.jackson.databind.p169a.AbstractC4848b;
import com.fasterxml.jackson.databind.p169a.AbstractC4849c;
import com.fasterxml.jackson.databind.ser.AbstractC5052e;
import com.fasterxml.jackson.databind.ser.AbstractC5056h;
import com.fasterxml.jackson.databind.ser.AbstractC5057i;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.C5048a;
import com.fasterxml.jackson.databind.ser.C5050c;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.PropertyWriter;
import com.fasterxml.jackson.databind.ser.impl.C5061a;
import com.fasterxml.jackson.databind.ser.impl.C5072e;
import com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer;
import com.fasterxml.jackson.databind.ser.impl.PropertyBasedObjectIdGenerator;
import com.fasterxml.jackson.databind.util.AbstractC5109i;
import com.fasterxml.jackson.databind.util.C5092b;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public abstract class BeanSerializerBase extends StdSerializer<Object> implements AbstractC4849c, AbstractC4981d, AbstractC5052e, AbstractC5057i {
    protected static final PropertyName NAME_FOR_OBJECT_REF = new PropertyName("#object-ref");
    protected static final BeanPropertyWriter[] NO_PROPS = new BeanPropertyWriter[0];
    protected final C5048a _anyGetterWriter;
    protected final JavaType _beanType;
    protected final BeanPropertyWriter[] _filteredProps;
    protected final C5061a _objectIdWriter;
    protected final Object _propertyFilterId;
    protected final BeanPropertyWriter[] _props;
    protected final JsonFormat.Shape _serializationShape;
    protected final AnnotatedMember _typeId;

    protected abstract BeanSerializerBase asArraySerializer();

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g
    public abstract void serialize(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException;

    @Override // com.fasterxml.jackson.databind.AbstractC4926g
    public abstract BeanSerializerBase withFilterId(Object obj);

    protected abstract BeanSerializerBase withIgnorals(Set<String> set);

    public abstract BeanSerializerBase withObjectIdWriter(C5061a aVar);

    /* JADX INFO: Access modifiers changed from: protected */
    public BeanSerializerBase(JavaType javaType, C5050c cVar, BeanPropertyWriter[] beanPropertyWriterArr, BeanPropertyWriter[] beanPropertyWriterArr2) {
        super(javaType);
        this._beanType = javaType;
        this._props = beanPropertyWriterArr;
        this._filteredProps = beanPropertyWriterArr2;
        JsonFormat.Shape shape = null;
        if (cVar == null) {
            this._typeId = null;
            this._anyGetterWriter = null;
            this._propertyFilterId = null;
            this._objectIdWriter = null;
            this._serializationShape = null;
            return;
        }
        this._typeId = cVar.m52982h();
        this._anyGetterWriter = cVar.m52984f();
        this._propertyFilterId = cVar.m52983g();
        this._objectIdWriter = cVar.m52981i();
        JsonFormat.Value a = cVar.m52988b().mo53467a((JsonFormat.Value) null);
        this._serializationShape = a != null ? a.getShape() : shape;
    }

    public BeanSerializerBase(BeanSerializerBase beanSerializerBase, BeanPropertyWriter[] beanPropertyWriterArr, BeanPropertyWriter[] beanPropertyWriterArr2) {
        super(beanSerializerBase._handledType);
        this._beanType = beanSerializerBase._beanType;
        this._props = beanPropertyWriterArr;
        this._filteredProps = beanPropertyWriterArr2;
        this._typeId = beanSerializerBase._typeId;
        this._anyGetterWriter = beanSerializerBase._anyGetterWriter;
        this._objectIdWriter = beanSerializerBase._objectIdWriter;
        this._propertyFilterId = beanSerializerBase._propertyFilterId;
        this._serializationShape = beanSerializerBase._serializationShape;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BeanSerializerBase(BeanSerializerBase beanSerializerBase, C5061a aVar) {
        this(beanSerializerBase, aVar, beanSerializerBase._propertyFilterId);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BeanSerializerBase(BeanSerializerBase beanSerializerBase, C5061a aVar, Object obj) {
        super(beanSerializerBase._handledType);
        this._beanType = beanSerializerBase._beanType;
        this._props = beanSerializerBase._props;
        this._filteredProps = beanSerializerBase._filteredProps;
        this._typeId = beanSerializerBase._typeId;
        this._anyGetterWriter = beanSerializerBase._anyGetterWriter;
        this._objectIdWriter = aVar;
        this._propertyFilterId = obj;
        this._serializationShape = beanSerializerBase._serializationShape;
    }

    @Deprecated
    protected BeanSerializerBase(BeanSerializerBase beanSerializerBase, String[] strArr) {
        this(beanSerializerBase, C5092b.m52838a((Object[]) strArr));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BeanSerializerBase(BeanSerializerBase beanSerializerBase, Set<String> set) {
        super(beanSerializerBase._handledType);
        this._beanType = beanSerializerBase._beanType;
        BeanPropertyWriter[] beanPropertyWriterArr = beanSerializerBase._props;
        BeanPropertyWriter[] beanPropertyWriterArr2 = beanSerializerBase._filteredProps;
        int length = beanPropertyWriterArr.length;
        ArrayList arrayList = new ArrayList(length);
        BeanPropertyWriter[] beanPropertyWriterArr3 = null;
        ArrayList arrayList2 = beanPropertyWriterArr2 == null ? null : new ArrayList(length);
        for (int i = 0; i < length; i++) {
            BeanPropertyWriter beanPropertyWriter = beanPropertyWriterArr[i];
            if (set == null || !set.contains(beanPropertyWriter.getName())) {
                arrayList.add(beanPropertyWriter);
                if (beanPropertyWriterArr2 != null) {
                    arrayList2.add(beanPropertyWriterArr2[i]);
                }
            }
        }
        this._props = (BeanPropertyWriter[]) arrayList.toArray(new BeanPropertyWriter[arrayList.size()]);
        this._filteredProps = arrayList2 != null ? (BeanPropertyWriter[]) arrayList2.toArray(new BeanPropertyWriter[arrayList2.size()]) : beanPropertyWriterArr3;
        this._typeId = beanSerializerBase._typeId;
        this._anyGetterWriter = beanSerializerBase._anyGetterWriter;
        this._objectIdWriter = beanSerializerBase._objectIdWriter;
        this._propertyFilterId = beanSerializerBase._propertyFilterId;
        this._serializationShape = beanSerializerBase._serializationShape;
    }

    @Deprecated
    protected BeanSerializerBase withIgnorals(String[] strArr) {
        return withIgnorals(C5092b.m52838a((Object[]) strArr));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BeanSerializerBase(BeanSerializerBase beanSerializerBase) {
        this(beanSerializerBase, beanSerializerBase._props, beanSerializerBase._filteredProps);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BeanSerializerBase(BeanSerializerBase beanSerializerBase, NameTransformer nameTransformer) {
        this(beanSerializerBase, m52905a(beanSerializerBase._props, nameTransformer), m52905a(beanSerializerBase._filteredProps, nameTransformer));
    }

    /* renamed from: a */
    private static final BeanPropertyWriter[] m52905a(BeanPropertyWriter[] beanPropertyWriterArr, NameTransformer nameTransformer) {
        if (beanPropertyWriterArr == null || beanPropertyWriterArr.length == 0 || nameTransformer == null || nameTransformer == NameTransformer.NOP) {
            return beanPropertyWriterArr;
        }
        int length = beanPropertyWriterArr.length;
        BeanPropertyWriter[] beanPropertyWriterArr2 = new BeanPropertyWriter[length];
        for (int i = 0; i < length; i++) {
            BeanPropertyWriter beanPropertyWriter = beanPropertyWriterArr[i];
            if (beanPropertyWriter != null) {
                beanPropertyWriterArr2[i] = beanPropertyWriter.rename(nameTransformer);
            }
        }
        return beanPropertyWriterArr2;
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5057i
    public void resolve(AbstractC5020l lVar) throws JsonMappingException {
        BeanPropertyWriter beanPropertyWriter;
        AbstractC5004e eVar;
        AbstractC4926g<Object> findNullValueSerializer;
        BeanPropertyWriter beanPropertyWriter2;
        BeanPropertyWriter[] beanPropertyWriterArr = this._filteredProps;
        int length = beanPropertyWriterArr == null ? 0 : beanPropertyWriterArr.length;
        int length2 = this._props.length;
        for (int i = 0; i < length2; i++) {
            BeanPropertyWriter beanPropertyWriter3 = this._props[i];
            if (!beanPropertyWriter3.willSuppressNulls() && !beanPropertyWriter3.hasNullSerializer() && (findNullValueSerializer = lVar.findNullValueSerializer(beanPropertyWriter3)) != null) {
                beanPropertyWriter3.assignNullSerializer(findNullValueSerializer);
                if (i < length && (beanPropertyWriter2 = this._filteredProps[i]) != null) {
                    beanPropertyWriter2.assignNullSerializer(findNullValueSerializer);
                }
            }
            if (!beanPropertyWriter3.hasSerializer()) {
                AbstractC4926g<Object> findConvertingSerializer = findConvertingSerializer(lVar, beanPropertyWriter3);
                if (findConvertingSerializer == null) {
                    JavaType serializationType = beanPropertyWriter3.getSerializationType();
                    if (serializationType == null) {
                        serializationType = beanPropertyWriter3.getType();
                        if (!serializationType.isFinal()) {
                            if (serializationType.isContainerType() || serializationType.containedTypeCount() > 0) {
                                beanPropertyWriter3.setNonTrivialBaseType(serializationType);
                            }
                        }
                    }
                    AbstractC4926g<Object> findValueSerializer = lVar.findValueSerializer(serializationType, beanPropertyWriter3);
                    findConvertingSerializer = (!serializationType.isContainerType() || (eVar = (AbstractC5004e) serializationType.getContentType().getTypeHandler()) == null || !(findValueSerializer instanceof ContainerSerializer)) ? findValueSerializer : ((ContainerSerializer) findValueSerializer).withValueTypeSerializer(eVar);
                }
                if (i >= length || (beanPropertyWriter = this._filteredProps[i]) == null) {
                    beanPropertyWriter3.assignSerializer(findConvertingSerializer);
                } else {
                    beanPropertyWriter.assignSerializer(findConvertingSerializer);
                }
            }
        }
        C5048a aVar = this._anyGetterWriter;
        if (aVar != null) {
            aVar.m52999a(lVar);
        }
    }

    protected AbstractC4926g<Object> findConvertingSerializer(AbstractC5020l lVar, BeanPropertyWriter beanPropertyWriter) throws JsonMappingException {
        AnnotatedMember member;
        Object findSerializationConverter;
        AnnotationIntrospector annotationIntrospector = lVar.getAnnotationIntrospector();
        AbstractC4926g<Object> gVar = null;
        if (annotationIntrospector == null || (member = beanPropertyWriter.getMember()) == null || (findSerializationConverter = annotationIntrospector.findSerializationConverter(member)) == null) {
            return null;
        }
        AbstractC5109i<Object, Object> converterInstance = lVar.converterInstance(beanPropertyWriter.getMember(), findSerializationConverter);
        JavaType b = converterInstance.mo52660b(lVar.getTypeFactory());
        if (!b.isJavaLangObject()) {
            gVar = lVar.findValueSerializer(b, beanPropertyWriter);
        }
        return new StdDelegatingSerializer(converterInstance, b, gVar);
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5052e
    public AbstractC4926g<?> createContextual(AbstractC5020l lVar, BeanProperty beanProperty) throws JsonMappingException {
        JsonFormat.Shape shape;
        Set<String> set;
        BeanSerializerBase beanSerializerBase;
        C5061a a;
        Object obj;
        BeanPropertyWriter beanPropertyWriter;
        C4954n findObjectReferenceInfo;
        AnnotationIntrospector annotationIntrospector = lVar.getAnnotationIntrospector();
        Object obj2 = null;
        AnnotatedMember member = (beanProperty == null || annotationIntrospector == null) ? null : beanProperty.getMember();
        SerializationConfig config = lVar.getConfig();
        JsonFormat.Value findFormatOverrides = findFormatOverrides(lVar, beanProperty, handledType());
        int i = 2;
        if (findFormatOverrides == null || !findFormatOverrides.hasShape()) {
            shape = null;
        } else {
            shape = findFormatOverrides.getShape();
            if (!(shape == JsonFormat.Shape.ANY || shape == this._serializationShape)) {
                if (this._handledType.isEnum()) {
                    int i2 = C50771.f14985a[shape.ordinal()];
                    if (i2 == 1 || i2 == 2 || i2 == 3) {
                        return lVar.handlePrimaryContextualization(EnumSerializer.construct(this._beanType.getRawClass(), lVar.getConfig(), config.introspectClassAnnotations(this._beanType), findFormatOverrides), beanProperty);
                    }
                } else if (shape == JsonFormat.Shape.NATURAL && ((!this._beanType.isMapLikeType() || !Map.class.isAssignableFrom(this._handledType)) && Map.Entry.class.isAssignableFrom(this._handledType))) {
                    JavaType findSuperType = this._beanType.findSuperType(Map.Entry.class);
                    return lVar.handlePrimaryContextualization(new MapEntrySerializer(this._beanType, findSuperType.containedTypeOrUnknown(0), findSuperType.containedTypeOrUnknown(1), false, null, beanProperty), beanProperty);
                }
            }
        }
        C5061a aVar = this._objectIdWriter;
        if (member != null) {
            JsonIgnoreProperties.Value findPropertyIgnorals = annotationIntrospector.findPropertyIgnorals(member);
            set = findPropertyIgnorals != null ? findPropertyIgnorals.findIgnoredForSerialization() : null;
            C4954n findObjectIdInfo = annotationIntrospector.findObjectIdInfo(member);
            if (findObjectIdInfo != null) {
                C4954n findObjectReferenceInfo2 = annotationIntrospector.findObjectReferenceInfo(member, findObjectIdInfo);
                Class<? extends ObjectIdGenerator<?>> d = findObjectReferenceInfo2.m53409d();
                JavaType javaType = lVar.getTypeFactory().findTypeParameters(lVar.constructType(d), ObjectIdGenerator.class)[0];
                if (d == ObjectIdGenerators.PropertyGenerator.class) {
                    String simpleName = findObjectReferenceInfo2.m53411b().getSimpleName();
                    int length = this._props.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 == length) {
                            JavaType javaType2 = this._beanType;
                            Object[] objArr = new Object[i];
                            objArr[0] = handledType().getName();
                            objArr[1] = simpleName;
                            lVar.reportBadDefinition(javaType2, String.format("Invalid Object Id definition for %s: cannot find property with name '%s'", objArr));
                        }
                        beanPropertyWriter = this._props[i3];
                        if (simpleName.equals(beanPropertyWriter.getName())) {
                            break;
                        }
                        i3++;
                        i = 2;
                    }
                    if (i3 > 0) {
                        BeanPropertyWriter[] beanPropertyWriterArr = this._props;
                        System.arraycopy(beanPropertyWriterArr, 0, beanPropertyWriterArr, 1, i3);
                        this._props[0] = beanPropertyWriter;
                        BeanPropertyWriter[] beanPropertyWriterArr2 = this._filteredProps;
                        if (beanPropertyWriterArr2 != null) {
                            BeanPropertyWriter beanPropertyWriter2 = beanPropertyWriterArr2[i3];
                            System.arraycopy(beanPropertyWriterArr2, 0, beanPropertyWriterArr2, 1, i3);
                            this._filteredProps[0] = beanPropertyWriter2;
                        }
                    }
                    JavaType type = beanPropertyWriter.getType();
                    PropertyBasedObjectIdGenerator propertyBasedObjectIdGenerator = new PropertyBasedObjectIdGenerator(findObjectReferenceInfo2, beanPropertyWriter);
                    obj2 = null;
                    aVar = C5061a.m52951a(type, null, propertyBasedObjectIdGenerator, findObjectReferenceInfo2.m53407f());
                } else {
                    aVar = C5061a.m52951a(javaType, findObjectReferenceInfo2.m53411b(), lVar.objectIdGeneratorInstance(member, findObjectReferenceInfo2), findObjectReferenceInfo2.m53407f());
                }
            } else if (!(aVar == null || (findObjectReferenceInfo = annotationIntrospector.findObjectReferenceInfo(member, null)) == null)) {
                aVar = this._objectIdWriter.m52949a(findObjectReferenceInfo.m53407f());
            }
            Object findFilterId = annotationIntrospector.findFilterId(member);
            if (findFilterId != null && ((obj = this._propertyFilterId) == null || !findFilterId.equals(obj))) {
                obj2 = findFilterId;
            }
        } else {
            set = null;
        }
        if (aVar == null || (a = aVar.m52950a(lVar.findValueSerializer(aVar.f14950a, beanProperty))) == this._objectIdWriter) {
            beanSerializerBase = this;
        } else {
            beanSerializerBase = withObjectIdWriter(a);
        }
        if (set != null && !set.isEmpty()) {
            beanSerializerBase = beanSerializerBase.withIgnorals(set);
        }
        if (obj2 != null) {
            beanSerializerBase = beanSerializerBase.withFilterId(obj2);
        }
        if (shape == null) {
            shape = this._serializationShape;
        }
        return shape == JsonFormat.Shape.ARRAY ? beanSerializerBase.asArraySerializer() : beanSerializerBase;
    }

    /* renamed from: com.fasterxml.jackson.databind.ser.std.BeanSerializerBase$1 */
    /* loaded from: classes4.dex */
    static /* synthetic */ class C50771 {

        /* renamed from: a */
        static final /* synthetic */ int[] f14985a = new int[JsonFormat.Shape.values().length];

        static {
            try {
                f14985a[JsonFormat.Shape.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14985a[JsonFormat.Shape.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14985a[JsonFormat.Shape.NUMBER_INT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4926g
    public Iterator<PropertyWriter> properties() {
        return Arrays.asList(this._props).iterator();
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4926g
    public boolean usesObjectId() {
        return this._objectIdWriter != null;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4926g
    public void serializeWithType(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException {
        if (this._objectIdWriter != null) {
            jsonGenerator.mo53995a(obj);
            _serializeWithObjectId(obj, jsonGenerator, lVar, eVar);
            return;
        }
        jsonGenerator.mo53995a(obj);
        WritableTypeId _typeIdDef = _typeIdDef(eVar, obj, JsonToken.START_OBJECT);
        eVar.mo52902a(jsonGenerator, _typeIdDef);
        if (this._propertyFilterId != null) {
            serializeFieldsFiltered(obj, jsonGenerator, lVar);
        } else {
            serializeFields(obj, jsonGenerator, lVar);
        }
        eVar.mo52896b(jsonGenerator, _typeIdDef);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void _serializeWithObjectId(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar, boolean z) throws IOException {
        C5061a aVar = this._objectIdWriter;
        C5072e findObjectId = lVar.findObjectId(obj, aVar.f14952c);
        if (!findObjectId.m52921a(jsonGenerator, lVar, aVar)) {
            Object a = findObjectId.m52920a(obj);
            if (aVar.f14954e) {
                aVar.f14953d.serialize(a, jsonGenerator, lVar);
                return;
            }
            if (z) {
                jsonGenerator.mo52620b(obj);
            }
            findObjectId.m52919b(jsonGenerator, lVar, aVar);
            if (this._propertyFilterId != null) {
                serializeFieldsFiltered(obj, jsonGenerator, lVar);
            } else {
                serializeFields(obj, jsonGenerator, lVar);
            }
            if (z) {
                jsonGenerator.mo52592t();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void _serializeWithObjectId(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException {
        C5061a aVar = this._objectIdWriter;
        C5072e findObjectId = lVar.findObjectId(obj, aVar.f14952c);
        if (!findObjectId.m52921a(jsonGenerator, lVar, aVar)) {
            Object a = findObjectId.m52920a(obj);
            if (aVar.f14954e) {
                aVar.f14953d.serialize(a, jsonGenerator, lVar);
            } else {
                _serializeObjectId(obj, jsonGenerator, lVar, eVar, findObjectId);
            }
        }
    }

    protected void _serializeObjectId(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar, C5072e eVar2) throws IOException {
        C5061a aVar = this._objectIdWriter;
        WritableTypeId _typeIdDef = _typeIdDef(eVar, obj, JsonToken.START_OBJECT);
        eVar.mo52902a(jsonGenerator, _typeIdDef);
        eVar2.m52919b(jsonGenerator, lVar, aVar);
        if (this._propertyFilterId != null) {
            serializeFieldsFiltered(obj, jsonGenerator, lVar);
        } else {
            serializeFields(obj, jsonGenerator, lVar);
        }
        eVar.mo52896b(jsonGenerator, _typeIdDef);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final WritableTypeId _typeIdDef(AbstractC5004e eVar, Object obj, JsonToken jsonToken) {
        AnnotatedMember annotatedMember = this._typeId;
        if (annotatedMember == null) {
            return eVar.m53253a(obj, jsonToken);
        }
        Object value = annotatedMember.getValue(obj);
        if (value == null) {
            value = "";
        }
        return eVar.m53252a(obj, jsonToken, value);
    }

    @Deprecated
    protected final String _customTypeId(Object obj) {
        Object value = this._typeId.getValue(obj);
        return value == null ? "" : value instanceof String ? (String) value : value.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void serializeFields(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        BeanPropertyWriter[] beanPropertyWriterArr;
        String str = "[anySetter]";
        if (this._filteredProps == null || lVar.getActiveView() == null) {
            beanPropertyWriterArr = this._props;
        } else {
            beanPropertyWriterArr = this._filteredProps;
        }
        int i = 0;
        try {
            int length = beanPropertyWriterArr.length;
            while (i < length) {
                BeanPropertyWriter beanPropertyWriter = beanPropertyWriterArr[i];
                if (beanPropertyWriter != null) {
                    beanPropertyWriter.serializeAsField(obj, jsonGenerator, lVar);
                }
                i++;
            }
            if (this._anyGetterWriter != null) {
                this._anyGetterWriter.m52998a(obj, jsonGenerator, lVar);
            }
        } catch (Exception e) {
            if (i != beanPropertyWriterArr.length) {
                str = beanPropertyWriterArr[i].getName();
            }
            wrapAndThrow(lVar, e, obj, str);
        } catch (StackOverflowError e2) {
            JsonMappingException jsonMappingException = new JsonMappingException(jsonGenerator, "Infinite recursion (StackOverflowError)", e2);
            if (i != beanPropertyWriterArr.length) {
                str = beanPropertyWriterArr[i].getName();
            }
            jsonMappingException.prependPath(new JsonMappingException.Reference(obj, str));
            throw jsonMappingException;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void serializeFieldsFiltered(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException, JsonGenerationException {
        BeanPropertyWriter[] beanPropertyWriterArr;
        String str = "[anySetter]";
        if (this._filteredProps == null || lVar.getActiveView() == null) {
            beanPropertyWriterArr = this._props;
        } else {
            beanPropertyWriterArr = this._filteredProps;
        }
        AbstractC5056h findPropertyFilter = findPropertyFilter(lVar, this._propertyFilterId, obj);
        if (findPropertyFilter == null) {
            serializeFields(obj, jsonGenerator, lVar);
            return;
        }
        int i = 0;
        try {
            int length = beanPropertyWriterArr.length;
            while (i < length) {
                BeanPropertyWriter beanPropertyWriter = beanPropertyWriterArr[i];
                if (beanPropertyWriter != null) {
                    findPropertyFilter.serializeAsField(obj, jsonGenerator, lVar, beanPropertyWriter);
                }
                i++;
            }
            if (this._anyGetterWriter != null) {
                this._anyGetterWriter.m52997a(obj, jsonGenerator, lVar, findPropertyFilter);
            }
        } catch (Exception e) {
            if (i != beanPropertyWriterArr.length) {
                str = beanPropertyWriterArr[i].getName();
            }
            wrapAndThrow(lVar, e, obj, str);
        } catch (StackOverflowError e2) {
            JsonMappingException jsonMappingException = new JsonMappingException(jsonGenerator, "Infinite recursion (StackOverflowError)", e2);
            if (i != beanPropertyWriterArr.length) {
                str = beanPropertyWriterArr[i].getName();
            }
            jsonMappingException.prependPath(new JsonMappingException.Reference(obj, str));
            throw jsonMappingException;
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.p169a.AbstractC4849c
    @Deprecated
    public AbstractC4920e getSchema(AbstractC5020l lVar, Type type) throws JsonMappingException {
        String a;
        C5040q createSchemaNode = createSchemaNode("object", true);
        AbstractC4848b bVar = (AbstractC4848b) this._handledType.getAnnotation(AbstractC4848b.class);
        if (!(bVar == null || (a = bVar.m53862a()) == null || a.length() <= 0)) {
            createSchemaNode.m53087a("id", a);
        }
        C5040q objectNode = createSchemaNode.objectNode();
        Object obj = this._propertyFilterId;
        AbstractC5056h hVar = null;
        if (obj != null) {
            hVar = findPropertyFilter(lVar, obj, null);
        }
        int i = 0;
        while (true) {
            BeanPropertyWriter[] beanPropertyWriterArr = this._props;
            if (i < beanPropertyWriterArr.length) {
                BeanPropertyWriter beanPropertyWriter = beanPropertyWriterArr[i];
                if (hVar == null) {
                    beanPropertyWriter.depositSchemaProperty(objectNode, lVar);
                } else {
                    hVar.depositSchemaProperty(beanPropertyWriter, objectNode, lVar);
                }
                i++;
            } else {
                createSchemaNode.m53096a("properties", (AbstractC4920e) objectNode);
                return createSchemaNode;
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
    public void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
        AbstractC4993k a;
        BeanPropertyWriter[] beanPropertyWriterArr;
        if (fVar != null && (a = fVar.mo52952a(javaType)) != null) {
            AbstractC5020l a2 = fVar.mo53261a();
            int i = 0;
            Class<?> cls = null;
            if (this._propertyFilterId != null) {
                AbstractC5056h findPropertyFilter = findPropertyFilter(fVar.mo53261a(), this._propertyFilterId, null);
                int length = this._props.length;
                while (i < length) {
                    findPropertyFilter.depositSchemaProperty(this._props[i], a, a2);
                    i++;
                }
                return;
            }
            if (!(this._filteredProps == null || a2 == null)) {
                cls = a2.getActiveView();
            }
            if (cls != null) {
                beanPropertyWriterArr = this._filteredProps;
            } else {
                beanPropertyWriterArr = this._props;
            }
            int length2 = beanPropertyWriterArr.length;
            while (i < length2) {
                BeanPropertyWriter beanPropertyWriter = beanPropertyWriterArr[i];
                if (beanPropertyWriter != null) {
                    beanPropertyWriter.depositSchemaProperty(a, a2);
                }
                i++;
            }
        }
    }
}
