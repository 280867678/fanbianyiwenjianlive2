package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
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
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.annotation.AbstractC4850a;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4983f;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4987h;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.ser.AbstractC5052e;
import com.fasterxml.jackson.databind.ser.AbstractC5056h;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.impl.AbstractC5062b;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.C5092b;
import com.fasterxml.jackson.databind.util.C5102d;
import com.fasterxml.jackson.databind.util.C5105g;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

@AbstractC4850a
/* loaded from: classes3.dex */
public class MapSerializer extends ContainerSerializer<Map<?, ?>> implements AbstractC5052e {
    private static final long serialVersionUID = 1;
    protected AbstractC5062b _dynamicValueSerializers;
    protected final Object _filterId;
    protected final Set<String> _ignoredEntries;
    protected AbstractC4926g<Object> _keySerializer;
    protected final JavaType _keyType;
    protected final BeanProperty _property;
    protected final boolean _sortKeys;
    protected final boolean _suppressNulls;
    protected final Object _suppressableValue;
    protected AbstractC4926g<Object> _valueSerializer;
    protected final JavaType _valueType;
    protected final boolean _valueTypeIsStatic;
    protected final AbstractC5004e _valueTypeSerializer;
    protected static final JavaType UNSPECIFIED_TYPE = TypeFactory.unknownType();
    public static final Object MARKER_FOR_EMPTY = JsonInclude.Include.NON_EMPTY;

    protected MapSerializer(Set<String> set, JavaType javaType, JavaType javaType2, boolean z, AbstractC5004e eVar, AbstractC4926g<?> gVar, AbstractC4926g<?> gVar2) {
        super(Map.class, false);
        this._ignoredEntries = (set == null || set.isEmpty()) ? null : set;
        this._keyType = javaType;
        this._valueType = javaType2;
        this._valueTypeIsStatic = z;
        this._valueTypeSerializer = eVar;
        this._keySerializer = gVar;
        this._valueSerializer = gVar2;
        this._dynamicValueSerializers = AbstractC5062b.m52941b();
        this._property = null;
        this._filterId = null;
        this._sortKeys = false;
        this._suppressableValue = null;
        this._suppressNulls = false;
    }

    protected MapSerializer(MapSerializer mapSerializer, BeanProperty beanProperty, AbstractC4926g<?> gVar, AbstractC4926g<?> gVar2, Set<String> set) {
        super(Map.class, false);
        this._ignoredEntries = (set == null || set.isEmpty()) ? null : set;
        this._keyType = mapSerializer._keyType;
        this._valueType = mapSerializer._valueType;
        this._valueTypeIsStatic = mapSerializer._valueTypeIsStatic;
        this._valueTypeSerializer = mapSerializer._valueTypeSerializer;
        this._keySerializer = gVar;
        this._valueSerializer = gVar2;
        this._dynamicValueSerializers = AbstractC5062b.m52941b();
        this._property = beanProperty;
        this._filterId = mapSerializer._filterId;
        this._sortKeys = mapSerializer._sortKeys;
        this._suppressableValue = mapSerializer._suppressableValue;
        this._suppressNulls = mapSerializer._suppressNulls;
    }

    protected MapSerializer(MapSerializer mapSerializer, AbstractC5004e eVar, Object obj, boolean z) {
        super(Map.class, false);
        this._ignoredEntries = mapSerializer._ignoredEntries;
        this._keyType = mapSerializer._keyType;
        this._valueType = mapSerializer._valueType;
        this._valueTypeIsStatic = mapSerializer._valueTypeIsStatic;
        this._valueTypeSerializer = eVar;
        this._keySerializer = mapSerializer._keySerializer;
        this._valueSerializer = mapSerializer._valueSerializer;
        this._dynamicValueSerializers = mapSerializer._dynamicValueSerializers;
        this._property = mapSerializer._property;
        this._filterId = mapSerializer._filterId;
        this._sortKeys = mapSerializer._sortKeys;
        this._suppressableValue = obj;
        this._suppressNulls = z;
    }

    protected MapSerializer(MapSerializer mapSerializer, Object obj, boolean z) {
        super(Map.class, false);
        this._ignoredEntries = mapSerializer._ignoredEntries;
        this._keyType = mapSerializer._keyType;
        this._valueType = mapSerializer._valueType;
        this._valueTypeIsStatic = mapSerializer._valueTypeIsStatic;
        this._valueTypeSerializer = mapSerializer._valueTypeSerializer;
        this._keySerializer = mapSerializer._keySerializer;
        this._valueSerializer = mapSerializer._valueSerializer;
        this._dynamicValueSerializers = AbstractC5062b.m52941b();
        this._property = mapSerializer._property;
        this._filterId = obj;
        this._sortKeys = z;
        this._suppressableValue = mapSerializer._suppressableValue;
        this._suppressNulls = mapSerializer._suppressNulls;
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    public MapSerializer _withValueTypeSerializer(AbstractC5004e eVar) {
        if (this._valueTypeSerializer == eVar) {
            return this;
        }
        _ensureOverride("_withValueTypeSerializer");
        return new MapSerializer(this, eVar, this._suppressableValue, this._suppressNulls);
    }

    public MapSerializer withResolved(BeanProperty beanProperty, AbstractC4926g<?> gVar, AbstractC4926g<?> gVar2, Set<String> set, boolean z) {
        _ensureOverride("withResolved");
        MapSerializer mapSerializer = new MapSerializer(this, beanProperty, gVar, gVar2, set);
        return z != mapSerializer._sortKeys ? new MapSerializer(mapSerializer, this._filterId, z) : mapSerializer;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4926g
    public MapSerializer withFilterId(Object obj) {
        if (this._filterId == obj) {
            return this;
        }
        _ensureOverride("withFilterId");
        return new MapSerializer(this, obj, this._sortKeys);
    }

    public MapSerializer withContentInclusion(Object obj, boolean z) {
        if (obj == this._suppressableValue && z == this._suppressNulls) {
            return this;
        }
        _ensureOverride("withContentInclusion");
        return new MapSerializer(this, this._valueTypeSerializer, obj, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.fasterxml.jackson.databind.ser.std.MapSerializer construct(java.util.Set<java.lang.String> r9, com.fasterxml.jackson.databind.JavaType r10, boolean r11, com.fasterxml.jackson.databind.jsontype.AbstractC5004e r12, com.fasterxml.jackson.databind.AbstractC4926g<java.lang.Object> r13, com.fasterxml.jackson.databind.AbstractC4926g<java.lang.Object> r14, java.lang.Object r15) {
        /*
            if (r10 != 0) goto L7
            com.fasterxml.jackson.databind.JavaType r10 = com.fasterxml.jackson.databind.ser.std.MapSerializer.UNSPECIFIED_TYPE
            r3 = r10
            r4 = r3
            goto L11
        L7:
            com.fasterxml.jackson.databind.JavaType r0 = r10.getKeyType()
            com.fasterxml.jackson.databind.JavaType r10 = r10.getContentType()
            r4 = r10
            r3 = r0
        L11:
            r10 = 0
            if (r11 != 0) goto L21
            if (r4 == 0) goto L1f
            boolean r11 = r4.isFinal()
            if (r11 == 0) goto L1f
            r10 = 1
            r11 = 1
            goto L2b
        L1f:
            r11 = 0
            goto L2b
        L21:
            java.lang.Class r0 = r4.getRawClass()
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            if (r0 != r1) goto L2b
            r5 = 0
            goto L2c
        L2b:
            r5 = r11
        L2c:
            com.fasterxml.jackson.databind.ser.std.MapSerializer r10 = new com.fasterxml.jackson.databind.ser.std.MapSerializer
            r1 = r10
            r2 = r9
            r6 = r12
            r7 = r13
            r8 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            if (r15 == 0) goto L3c
            com.fasterxml.jackson.databind.ser.std.MapSerializer r10 = r10.withFilterId(r15)
        L3c:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.std.MapSerializer.construct(java.util.Set, com.fasterxml.jackson.databind.JavaType, boolean, com.fasterxml.jackson.databind.jsontype.e, com.fasterxml.jackson.databind.g, com.fasterxml.jackson.databind.g, java.lang.Object):com.fasterxml.jackson.databind.ser.std.MapSerializer");
    }

    protected void _ensureOverride(String str) {
        C5105g.m52799a(MapSerializer.class, this, str);
    }

    @Deprecated
    protected void _ensureOverride() {
        _ensureOverride("N/A");
    }

    @Deprecated
    protected MapSerializer(MapSerializer mapSerializer, AbstractC5004e eVar, Object obj) {
        this(mapSerializer, eVar, obj, false);
    }

    @Deprecated
    public MapSerializer withContentInclusion(Object obj) {
        return new MapSerializer(this, this._valueTypeSerializer, obj, this._suppressNulls);
    }

    @Deprecated
    public static MapSerializer construct(String[] strArr, JavaType javaType, boolean z, AbstractC5004e eVar, AbstractC4926g<Object> gVar, AbstractC4926g<Object> gVar2, Object obj) {
        return construct(C5092b.m52838a((Object[]) strArr), javaType, z, eVar, gVar, gVar2, obj);
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5052e
    public AbstractC4926g<?> createContextual(AbstractC5020l lVar, BeanProperty beanProperty) throws JsonMappingException {
        AbstractC4926g<Object> gVar;
        AbstractC4926g<?> gVar2;
        AbstractC4926g<?> gVar3;
        Set<String> set;
        boolean z;
        JsonInclude.Include contentInclusion;
        Object findFilterId;
        Boolean feature;
        AnnotationIntrospector annotationIntrospector = lVar.getAnnotationIntrospector();
        Object obj = null;
        AnnotatedMember member = beanProperty == null ? null : beanProperty.getMember();
        if (_neitherNull(member, annotationIntrospector)) {
            Object findKeySerializer = annotationIntrospector.findKeySerializer(member);
            gVar2 = findKeySerializer != null ? lVar.serializerInstance(member, findKeySerializer) : null;
            Object findContentSerializer = annotationIntrospector.findContentSerializer(member);
            gVar = findContentSerializer != null ? lVar.serializerInstance(member, findContentSerializer) : null;
        } else {
            gVar2 = null;
            gVar = null;
        }
        if (gVar == null) {
            gVar = this._valueSerializer;
        }
        AbstractC4926g<?> findContextualConvertingSerializer = findContextualConvertingSerializer(lVar, beanProperty, gVar);
        if (findContextualConvertingSerializer == null && this._valueTypeIsStatic && !this._valueType.isJavaLangObject()) {
            findContextualConvertingSerializer = lVar.findValueSerializer(this._valueType, beanProperty);
        }
        AbstractC4926g<?> gVar4 = findContextualConvertingSerializer;
        if (gVar2 == null) {
            gVar2 = this._keySerializer;
        }
        if (gVar2 == null) {
            gVar3 = lVar.findKeySerializer(this._keyType, beanProperty);
        } else {
            gVar3 = lVar.handleSecondaryContextualization(gVar2, beanProperty);
        }
        AbstractC4926g<?> gVar5 = gVar3;
        Set<String> set2 = this._ignoredEntries;
        if (_neitherNull(member, annotationIntrospector)) {
            JsonIgnoreProperties.Value findPropertyIgnorals = annotationIntrospector.findPropertyIgnorals(member);
            if (findPropertyIgnorals != null) {
                Set<String> findIgnoredForSerialization = findPropertyIgnorals.findIgnoredForSerialization();
                if (_nonEmpty(findIgnoredForSerialization)) {
                    set2 = set2 == null ? new HashSet<>() : new HashSet<>(set2);
                    for (String str : findIgnoredForSerialization) {
                        set2.add(str);
                    }
                }
            }
            z = Boolean.TRUE.equals(annotationIntrospector.findSerializationSortAlphabetically(member));
            set = set2;
        } else {
            set = set2;
            z = false;
        }
        JsonFormat.Value findFormatOverrides = findFormatOverrides(lVar, beanProperty, Map.class);
        if (!(findFormatOverrides == null || (feature = findFormatOverrides.getFeature(JsonFormat.Feature.WRITE_SORTED_MAP_ENTRIES)) == null)) {
            z = feature.booleanValue();
        }
        MapSerializer withResolved = withResolved(beanProperty, gVar5, gVar4, set, z);
        if (beanProperty == null) {
            return withResolved;
        }
        AnnotatedMember member2 = beanProperty.getMember();
        if (!(member2 == null || (findFilterId = annotationIntrospector.findFilterId(member2)) == null)) {
            withResolved = withResolved.withFilterId(findFilterId);
        }
        JsonInclude.Value findPropertyInclusion = beanProperty.findPropertyInclusion(lVar.getConfig(), null);
        if (findPropertyInclusion == null || (contentInclusion = findPropertyInclusion.getContentInclusion()) == JsonInclude.Include.USE_DEFAULTS) {
            return withResolved;
        }
        int i = C50791.f14989a[contentInclusion.ordinal()];
        boolean z2 = true;
        if (i == 1) {
            obj = C5102d.m52823a(this._valueType);
            if (obj != null && obj.getClass().isArray()) {
                obj = C5092b.m52839a(obj);
            }
        } else if (i != 2) {
            if (i == 3) {
                obj = MARKER_FOR_EMPTY;
            } else if (i == 4) {
                obj = lVar.includeFilterInstance(null, findPropertyInclusion.getContentFilter());
                if (obj != null) {
                    z2 = lVar.includeFilterSuppressNulls(obj);
                }
            } else if (i != 5) {
                z2 = false;
            }
        } else if (this._valueType.isReferenceType()) {
            obj = MARKER_FOR_EMPTY;
        }
        return withResolved.withContentInclusion(obj, z2);
    }

    /* renamed from: com.fasterxml.jackson.databind.ser.std.MapSerializer$1 */
    /* loaded from: classes4.dex */
    static /* synthetic */ class C50791 {

        /* renamed from: a */
        static final /* synthetic */ int[] f14989a = new int[JsonInclude.Include.values().length];

        static {
            try {
                f14989a[JsonInclude.Include.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14989a[JsonInclude.Include.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14989a[JsonInclude.Include.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14989a[JsonInclude.Include.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14989a[JsonInclude.Include.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14989a[JsonInclude.Include.ALWAYS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    public JavaType getContentType() {
        return this._valueType;
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    public AbstractC4926g<?> getContentSerializer() {
        return this._valueSerializer;
    }

    public boolean isEmpty(AbstractC5020l lVar, Map<?, ?> map) {
        AbstractC4926g<Object> a;
        if (map.isEmpty()) {
            return true;
        }
        Object obj = this._suppressableValue;
        if (obj == null && !this._suppressNulls) {
            return false;
        }
        AbstractC4926g<Object> gVar = this._valueSerializer;
        boolean z = MARKER_FOR_EMPTY == obj;
        if (gVar != null) {
            for (Object obj2 : map.values()) {
                if (obj2 == null) {
                    if (!this._suppressNulls) {
                        return false;
                    }
                } else if (z) {
                    if (!gVar.isEmpty(lVar, obj2)) {
                        return false;
                    }
                } else if (obj == null || !obj.equals(map)) {
                    return false;
                }
            }
            return true;
        }
        for (Object obj3 : map.values()) {
            if (obj3 != null) {
                try {
                    a = m52882a(lVar, obj3);
                } catch (JsonMappingException unused) {
                }
                if (!z) {
                    if (obj != null && obj.equals(map)) {
                    }
                    return false;
                } else if (!a.isEmpty(lVar, obj3)) {
                    return false;
                }
            } else if (!this._suppressNulls) {
                return false;
            }
        }
        return true;
    }

    public boolean hasSingleElement(Map<?, ?> map) {
        return map.size() == 1;
    }

    public AbstractC4926g<?> getKeySerializer() {
        return this._keySerializer;
    }

    public void serialize(Map<?, ?> map, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        AbstractC5056h findPropertyFilter;
        jsonGenerator.mo52620b(map);
        if (!map.isEmpty()) {
            if (this._sortKeys || lVar.isEnabled(SerializationFeature.ORDER_MAP_ENTRIES_BY_KEYS)) {
                map = _orderEntries(map, jsonGenerator, lVar);
            }
            Map<?, ?> map2 = map;
            Object obj = this._filterId;
            if (obj != null && (findPropertyFilter = findPropertyFilter(lVar, obj, map2)) != null) {
                serializeFilteredFields(map2, jsonGenerator, lVar, findPropertyFilter, this._suppressableValue);
            } else if (this._suppressableValue != null || this._suppressNulls) {
                serializeOptionalFields(map2, jsonGenerator, lVar, this._suppressableValue);
            } else {
                AbstractC4926g<Object> gVar = this._valueSerializer;
                if (gVar != null) {
                    serializeFieldsUsing(map2, jsonGenerator, lVar, gVar);
                } else {
                    serializeFields(map2, jsonGenerator, lVar);
                }
            }
        }
        jsonGenerator.mo52592t();
    }

    public void serializeWithType(Map<?, ?> map, JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException {
        AbstractC5056h findPropertyFilter;
        jsonGenerator.mo53995a(map);
        WritableTypeId a = eVar.mo52902a(jsonGenerator, eVar.m53253a(map, JsonToken.START_OBJECT));
        if (!map.isEmpty()) {
            if (this._sortKeys || lVar.isEnabled(SerializationFeature.ORDER_MAP_ENTRIES_BY_KEYS)) {
                map = _orderEntries(map, jsonGenerator, lVar);
            }
            Map<?, ?> map2 = map;
            Object obj = this._filterId;
            if (obj != null && (findPropertyFilter = findPropertyFilter(lVar, obj, map2)) != null) {
                serializeFilteredFields(map2, jsonGenerator, lVar, findPropertyFilter, this._suppressableValue);
            } else if (this._suppressableValue != null || this._suppressNulls) {
                serializeOptionalFields(map2, jsonGenerator, lVar, this._suppressableValue);
            } else {
                AbstractC4926g<Object> gVar = this._valueSerializer;
                if (gVar != null) {
                    serializeFieldsUsing(map2, jsonGenerator, lVar, gVar);
                } else {
                    serializeFields(map2, jsonGenerator, lVar);
                }
            }
        }
        eVar.mo52896b(jsonGenerator, a);
    }

    public void serializeFields(Map<?, ?> map, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        Exception e;
        Object obj;
        if (this._valueTypeSerializer != null) {
            serializeTypedFields(map, jsonGenerator, lVar, null);
            return;
        }
        AbstractC4926g<Object> gVar = this._keySerializer;
        Set<String> set = this._ignoredEntries;
        try {
            obj = null;
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                try {
                    Object value = entry.getValue();
                    obj = entry.getKey();
                    if (obj == null) {
                        lVar.findNullKeySerializer(this._keyType, this._property).serialize(null, jsonGenerator, lVar);
                    } else if (set == null || !set.contains(obj)) {
                        gVar.serialize(obj, jsonGenerator, lVar);
                    }
                    if (value == null) {
                        lVar.defaultSerializeNull(jsonGenerator);
                    } else {
                        AbstractC4926g<Object> gVar2 = this._valueSerializer;
                        if (gVar2 == null) {
                            gVar2 = m52882a(lVar, value);
                        }
                        gVar2.serialize(value, jsonGenerator, lVar);
                    }
                } catch (Exception e2) {
                    e = e2;
                    wrapAndThrow(lVar, e, map, String.valueOf(obj));
                    return;
                }
            }
        } catch (Exception e3) {
            e = e3;
            obj = null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:13|(2:41|15)(1:(1:19)(2:50|49))|20|(3:46|22|(2:51|49)(2:45|24))(4:44|25|(1:27)|(3:48|29|(2:52|49))(2:47|(2:53|49)))|38|34|54|49|11) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0070, code lost:
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0071, code lost:
        wrapAndThrow(r11, r3, r9, java.lang.String.valueOf(r4));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void serializeOptionalFields(java.util.Map<?, ?> r9, com.fasterxml.jackson.core.JsonGenerator r10, com.fasterxml.jackson.databind.AbstractC5020l r11, java.lang.Object r12) throws java.io.IOException {
        /*
            r8 = this;
            com.fasterxml.jackson.databind.jsontype.e r0 = r8._valueTypeSerializer
            if (r0 == 0) goto L8
            r8.serializeTypedFields(r9, r10, r11, r12)
            return
        L8:
            java.util.Set<java.lang.String> r0 = r8._ignoredEntries
            java.lang.Object r1 = com.fasterxml.jackson.databind.ser.std.MapSerializer.MARKER_FOR_EMPTY
            if (r1 != r12) goto L10
            r1 = 1
            goto L11
        L10:
            r1 = 0
        L11:
            java.util.Set r2 = r9.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L19:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L79
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            if (r4 != 0) goto L34
            com.fasterxml.jackson.databind.JavaType r5 = r8._keyType
            com.fasterxml.jackson.databind.BeanProperty r6 = r8._property
            com.fasterxml.jackson.databind.g r5 = r11.findNullKeySerializer(r5, r6)
            goto L3f
        L34:
            if (r0 == 0) goto L3d
            boolean r5 = r0.contains(r4)
            if (r5 == 0) goto L3d
            goto L19
        L3d:
            com.fasterxml.jackson.databind.g<java.lang.Object> r5 = r8._keySerializer
        L3f:
            java.lang.Object r3 = r3.getValue()
            if (r3 != 0) goto L4f
            boolean r6 = r8._suppressNulls
            if (r6 == 0) goto L4a
            goto L19
        L4a:
            com.fasterxml.jackson.databind.g r6 = r11.getDefaultNullValueSerializer()
            goto L69
        L4f:
            com.fasterxml.jackson.databind.g<java.lang.Object> r6 = r8._valueSerializer
            if (r6 != 0) goto L57
            com.fasterxml.jackson.databind.g r6 = r8.m52882a(r11, r3)
        L57:
            if (r1 == 0) goto L60
            boolean r7 = r6.isEmpty(r11, r3)
            if (r7 == 0) goto L69
            goto L19
        L60:
            if (r12 == 0) goto L69
            boolean r7 = r12.equals(r3)
            if (r7 == 0) goto L69
            goto L19
        L69:
            r5.serialize(r4, r10, r11)     // Catch: java.lang.Exception -> L70
            r6.serialize(r3, r10, r11)     // Catch: java.lang.Exception -> L70
            goto L19
        L70:
            r3 = move-exception
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r8.wrapAndThrow(r11, r3, r9, r4)
            goto L19
        L79:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.std.MapSerializer.serializeOptionalFields(java.util.Map, com.fasterxml.jackson.core.JsonGenerator, com.fasterxml.jackson.databind.l, java.lang.Object):void");
    }

    public void serializeFieldsUsing(Map<?, ?> map, JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC4926g<Object> gVar) throws IOException {
        AbstractC4926g<Object> gVar2 = this._keySerializer;
        Set<String> set = this._ignoredEntries;
        AbstractC5004e eVar = this._valueTypeSerializer;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            if (set == null || !set.contains(key)) {
                if (key == null) {
                    lVar.findNullKeySerializer(this._keyType, this._property).serialize(null, jsonGenerator, lVar);
                } else {
                    gVar2.serialize(key, jsonGenerator, lVar);
                }
                Object value = entry.getValue();
                if (value == null) {
                    lVar.defaultSerializeNull(jsonGenerator);
                } else if (eVar == null) {
                    try {
                        gVar.serialize(value, jsonGenerator, lVar);
                    } catch (Exception e) {
                        wrapAndThrow(lVar, e, map, String.valueOf(key));
                    }
                } else {
                    gVar.serializeWithType(value, jsonGenerator, lVar, eVar);
                }
            }
        }
    }

    public void serializeFilteredFields(Map<?, ?> map, JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5056h hVar, Object obj) throws IOException {
        AbstractC4926g<Object> gVar;
        AbstractC4926g<Object> defaultNullValueSerializer;
        Set<String> set = this._ignoredEntries;
        MapProperty mapProperty = new MapProperty(this._valueTypeSerializer, this._property);
        boolean z = MARKER_FOR_EMPTY == obj;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            if (set == null || !set.contains(key)) {
                if (key == null) {
                    gVar = lVar.findNullKeySerializer(this._keyType, this._property);
                } else {
                    gVar = this._keySerializer;
                }
                Object value = entry.getValue();
                if (value != null) {
                    defaultNullValueSerializer = this._valueSerializer;
                    if (defaultNullValueSerializer == null) {
                        defaultNullValueSerializer = m52882a(lVar, value);
                    }
                    if (z) {
                        if (defaultNullValueSerializer.isEmpty(lVar, value)) {
                        }
                    } else if (obj != null && obj.equals(value)) {
                    }
                } else if (!this._suppressNulls) {
                    defaultNullValueSerializer = lVar.getDefaultNullValueSerializer();
                }
                mapProperty.reset(key, value, gVar, defaultNullValueSerializer);
                try {
                    hVar.serializeAsField(map, jsonGenerator, lVar, mapProperty);
                } catch (Exception e) {
                    wrapAndThrow(lVar, e, map, String.valueOf(key));
                }
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:9|(2:37|11)(1:(1:15)(2:50|49))|16|(3:45|18|(2:51|49)(2:42|20))(4:41|21|(1:23)|(3:46|25|(2:52|49)(1:44))(2:43|(2:53|49)))|30|35|31|54|49|7) */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006a, code lost:
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006b, code lost:
        wrapAndThrow(r11, r3, r9, java.lang.String.valueOf(r4));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void serializeTypedFields(java.util.Map<?, ?> r9, com.fasterxml.jackson.core.JsonGenerator r10, com.fasterxml.jackson.databind.AbstractC5020l r11, java.lang.Object r12) throws java.io.IOException {
        /*
            r8 = this;
            java.util.Set<java.lang.String> r0 = r8._ignoredEntries
            java.lang.Object r1 = com.fasterxml.jackson.databind.ser.std.MapSerializer.MARKER_FOR_EMPTY
            if (r1 != r12) goto L8
            r1 = 1
            goto L9
        L8:
            r1 = 0
        L9:
            java.util.Set r2 = r9.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L11:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L73
            java.lang.Object r3 = r2.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            if (r4 != 0) goto L2c
            com.fasterxml.jackson.databind.JavaType r5 = r8._keyType
            com.fasterxml.jackson.databind.BeanProperty r6 = r8._property
            com.fasterxml.jackson.databind.g r5 = r11.findNullKeySerializer(r5, r6)
            goto L37
        L2c:
            if (r0 == 0) goto L35
            boolean r5 = r0.contains(r4)
            if (r5 == 0) goto L35
            goto L11
        L35:
            com.fasterxml.jackson.databind.g<java.lang.Object> r5 = r8._keySerializer
        L37:
            java.lang.Object r3 = r3.getValue()
            if (r3 != 0) goto L47
            boolean r6 = r8._suppressNulls
            if (r6 == 0) goto L42
            goto L11
        L42:
            com.fasterxml.jackson.databind.g r6 = r11.getDefaultNullValueSerializer()
            goto L61
        L47:
            com.fasterxml.jackson.databind.g<java.lang.Object> r6 = r8._valueSerializer
            if (r6 != 0) goto L4f
            com.fasterxml.jackson.databind.g r6 = r8.m52882a(r11, r3)
        L4f:
            if (r1 == 0) goto L58
            boolean r7 = r6.isEmpty(r11, r3)
            if (r7 == 0) goto L61
            goto L11
        L58:
            if (r12 == 0) goto L61
            boolean r7 = r12.equals(r3)
            if (r7 == 0) goto L61
            goto L11
        L61:
            r5.serialize(r4, r10, r11)
            com.fasterxml.jackson.databind.jsontype.e r5 = r8._valueTypeSerializer     // Catch: java.lang.Exception -> L6a
            r6.serializeWithType(r3, r10, r11, r5)     // Catch: java.lang.Exception -> L6a
            goto L11
        L6a:
            r3 = move-exception
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r8.wrapAndThrow(r11, r3, r9, r4)
            goto L11
        L73:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.std.MapSerializer.serializeTypedFields(java.util.Map, com.fasterxml.jackson.core.JsonGenerator, com.fasterxml.jackson.databind.l, java.lang.Object):void");
    }

    public void serializeFilteredAnyProperties(AbstractC5020l lVar, JsonGenerator jsonGenerator, Object obj, Map<?, ?> map, AbstractC5056h hVar, Object obj2) throws IOException {
        AbstractC4926g<Object> gVar;
        AbstractC4926g<Object> defaultNullValueSerializer;
        Set<String> set = this._ignoredEntries;
        MapProperty mapProperty = new MapProperty(this._valueTypeSerializer, this._property);
        boolean z = MARKER_FOR_EMPTY == obj2;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            if (set == null || !set.contains(key)) {
                if (key == null) {
                    gVar = lVar.findNullKeySerializer(this._keyType, this._property);
                } else {
                    gVar = this._keySerializer;
                }
                Object value = entry.getValue();
                if (value != null) {
                    defaultNullValueSerializer = this._valueSerializer;
                    if (defaultNullValueSerializer == null) {
                        defaultNullValueSerializer = m52882a(lVar, value);
                    }
                    if (z) {
                        if (defaultNullValueSerializer.isEmpty(lVar, value)) {
                        }
                    } else if (obj2 != null && obj2.equals(value)) {
                    }
                } else if (!this._suppressNulls) {
                    defaultNullValueSerializer = lVar.getDefaultNullValueSerializer();
                }
                mapProperty.reset(key, value, gVar, defaultNullValueSerializer);
                try {
                    hVar.serializeAsField(obj, jsonGenerator, lVar, mapProperty);
                } catch (Exception e) {
                    wrapAndThrow(lVar, e, map, String.valueOf(key));
                }
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.p169a.AbstractC4849c
    public AbstractC4920e getSchema(AbstractC5020l lVar, Type type) {
        return createSchemaNode("object", true);
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdSerializer, com.fasterxml.jackson.databind.AbstractC4926g, com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4981d
    public void acceptJsonFormatVisitor(AbstractC4983f fVar, JavaType javaType) throws JsonMappingException {
        AbstractC4987h i = fVar.mo53266i(javaType);
        if (i != null) {
            i.mo53264a(this._keySerializer, this._keyType);
            AbstractC4926g<Object> gVar = this._valueSerializer;
            if (gVar == null) {
                gVar = _findAndAddDynamic(this._dynamicValueSerializers, this._valueType, fVar.mo53261a());
            }
            i.mo53263b(gVar, this._valueType);
        }
    }

    protected final AbstractC4926g<Object> _findAndAddDynamic(AbstractC5062b bVar, Class<?> cls, AbstractC5020l lVar) throws JsonMappingException {
        AbstractC5062b.C5066d b = bVar.m52939b(cls, lVar, this._property);
        if (bVar != b.f14965b) {
            this._dynamicValueSerializers = b.f14965b;
        }
        return b.f14964a;
    }

    protected final AbstractC4926g<Object> _findAndAddDynamic(AbstractC5062b bVar, JavaType javaType, AbstractC5020l lVar) throws JsonMappingException {
        AbstractC5062b.C5066d b = bVar.m52940b(javaType, lVar, this._property);
        if (bVar != b.f14965b) {
            this._dynamicValueSerializers = b.f14965b;
        }
        return b.f14964a;
    }

    protected Map<?, ?> _orderEntries(Map<?, ?> map, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        if (map instanceof SortedMap) {
            return map;
        }
        if (!_hasNullKey(map)) {
            return new TreeMap(map);
        }
        TreeMap treeMap = new TreeMap();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            if (key == null) {
                _writeNullKeyedEntry(jsonGenerator, lVar, entry.getValue());
            } else {
                treeMap.put(key, entry.getValue());
            }
        }
        return treeMap;
    }

    protected boolean _hasNullKey(Map<?, ?> map) {
        return (map instanceof HashMap) && map.containsKey(null);
    }

    protected void _writeNullKeyedEntry(JsonGenerator jsonGenerator, AbstractC5020l lVar, Object obj) throws IOException {
        AbstractC4926g<Object> gVar;
        AbstractC4926g<Object> findNullKeySerializer = lVar.findNullKeySerializer(this._keyType, this._property);
        if (obj != null) {
            gVar = this._valueSerializer;
            if (gVar == null) {
                gVar = m52882a(lVar, obj);
            }
            Object obj2 = this._suppressableValue;
            if (obj2 == MARKER_FOR_EMPTY) {
                if (gVar.isEmpty(lVar, obj)) {
                    return;
                }
            } else if (obj2 != null && obj2.equals(obj)) {
                return;
            }
        } else if (!this._suppressNulls) {
            gVar = lVar.getDefaultNullValueSerializer();
        } else {
            return;
        }
        try {
            findNullKeySerializer.serialize(null, jsonGenerator, lVar);
            gVar.serialize(obj, jsonGenerator, lVar);
        } catch (Exception e) {
            wrapAndThrow(lVar, e, obj, "");
        }
    }

    /* renamed from: a */
    private final AbstractC4926g<Object> m52882a(AbstractC5020l lVar, Object obj) throws JsonMappingException {
        Class<?> cls = obj.getClass();
        AbstractC4926g<Object> a = this._dynamicValueSerializers.mo52936a(cls);
        if (a != null) {
            return a;
        }
        if (this._valueType.hasGenericTypes()) {
            return _findAndAddDynamic(this._dynamicValueSerializers, lVar.constructSpecializedType(this._valueType, cls), lVar);
        }
        return _findAndAddDynamic(this._dynamicValueSerializers, cls, lVar);
    }
}
