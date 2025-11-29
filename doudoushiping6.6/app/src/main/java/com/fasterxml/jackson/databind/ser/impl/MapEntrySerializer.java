package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.annotation.AbstractC4850a;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.ser.AbstractC5052e;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.impl.AbstractC5062b;
import com.fasterxml.jackson.databind.util.C5092b;
import com.fasterxml.jackson.databind.util.C5102d;
import java.io.IOException;
import java.util.Map;

@AbstractC4850a
/* loaded from: classes3.dex */
public class MapEntrySerializer extends ContainerSerializer<Map.Entry<?, ?>> implements AbstractC5052e {
    public static final Object MARKER_FOR_EMPTY = JsonInclude.Include.NON_EMPTY;
    protected AbstractC5062b _dynamicValueSerializers;
    protected final JavaType _entryType;
    protected AbstractC4926g<Object> _keySerializer;
    protected final JavaType _keyType;
    protected final BeanProperty _property;
    protected final boolean _suppressNulls;
    protected final Object _suppressableValue;
    protected AbstractC4926g<Object> _valueSerializer;
    protected final JavaType _valueType;
    protected final boolean _valueTypeIsStatic;
    protected final AbstractC5004e _valueTypeSerializer;

    public boolean hasSingleElement(Map.Entry<?, ?> entry) {
        return true;
    }

    public MapEntrySerializer(JavaType javaType, JavaType javaType2, JavaType javaType3, boolean z, AbstractC5004e eVar, BeanProperty beanProperty) {
        super(javaType);
        this._entryType = javaType;
        this._keyType = javaType2;
        this._valueType = javaType3;
        this._valueTypeIsStatic = z;
        this._valueTypeSerializer = eVar;
        this._property = beanProperty;
        this._dynamicValueSerializers = AbstractC5062b.m52941b();
        this._suppressableValue = null;
        this._suppressNulls = false;
    }

    @Deprecated
    protected MapEntrySerializer(MapEntrySerializer mapEntrySerializer, BeanProperty beanProperty, AbstractC5004e eVar, AbstractC4926g<?> gVar, AbstractC4926g<?> gVar2) {
        this(mapEntrySerializer, beanProperty, eVar, gVar, gVar2, mapEntrySerializer._suppressableValue, mapEntrySerializer._suppressNulls);
    }

    protected MapEntrySerializer(MapEntrySerializer mapEntrySerializer, BeanProperty beanProperty, AbstractC5004e eVar, AbstractC4926g<?> gVar, AbstractC4926g<?> gVar2, Object obj, boolean z) {
        super(Map.class, false);
        this._entryType = mapEntrySerializer._entryType;
        this._keyType = mapEntrySerializer._keyType;
        this._valueType = mapEntrySerializer._valueType;
        this._valueTypeIsStatic = mapEntrySerializer._valueTypeIsStatic;
        this._valueTypeSerializer = mapEntrySerializer._valueTypeSerializer;
        this._keySerializer = gVar;
        this._valueSerializer = gVar2;
        this._dynamicValueSerializers = AbstractC5062b.m52941b();
        this._property = mapEntrySerializer._property;
        this._suppressableValue = obj;
        this._suppressNulls = z;
    }

    @Override // com.fasterxml.jackson.databind.ser.ContainerSerializer
    public ContainerSerializer<?> _withValueTypeSerializer(AbstractC5004e eVar) {
        return new MapEntrySerializer(this, this._property, eVar, this._keySerializer, this._valueSerializer, this._suppressableValue, this._suppressNulls);
    }

    public MapEntrySerializer withResolved(BeanProperty beanProperty, AbstractC4926g<?> gVar, AbstractC4926g<?> gVar2, Object obj, boolean z) {
        return new MapEntrySerializer(this, beanProperty, this._valueTypeSerializer, gVar, gVar2, obj, z);
    }

    public MapEntrySerializer withContentInclusion(Object obj, boolean z) {
        return (this._suppressableValue == obj && this._suppressNulls == z) ? this : new MapEntrySerializer(this, this._property, this._valueTypeSerializer, this._keySerializer, this._valueSerializer, obj, z);
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5052e
    public AbstractC4926g<?> createContextual(AbstractC5020l lVar, BeanProperty beanProperty) throws JsonMappingException {
        AbstractC4926g<?> gVar;
        AbstractC4926g<Object> gVar2;
        AbstractC4926g<?> gVar3;
        boolean z;
        Object obj;
        JsonInclude.Value findPropertyInclusion;
        JsonInclude.Include contentInclusion;
        AnnotationIntrospector annotationIntrospector = lVar.getAnnotationIntrospector();
        Object obj2 = null;
        AnnotatedMember member = beanProperty == null ? null : beanProperty.getMember();
        if (member == null || annotationIntrospector == null) {
            gVar2 = null;
            gVar = null;
        } else {
            Object findKeySerializer = annotationIntrospector.findKeySerializer(member);
            gVar = findKeySerializer != null ? lVar.serializerInstance(member, findKeySerializer) : null;
            Object findContentSerializer = annotationIntrospector.findContentSerializer(member);
            gVar2 = findContentSerializer != null ? lVar.serializerInstance(member, findContentSerializer) : null;
        }
        if (gVar2 == null) {
            gVar2 = this._valueSerializer;
        }
        AbstractC4926g<?> findContextualConvertingSerializer = findContextualConvertingSerializer(lVar, beanProperty, gVar2);
        if (findContextualConvertingSerializer == null && this._valueTypeIsStatic && !this._valueType.isJavaLangObject()) {
            findContextualConvertingSerializer = lVar.findValueSerializer(this._valueType, beanProperty);
        }
        AbstractC4926g<?> gVar4 = findContextualConvertingSerializer;
        if (gVar == null) {
            gVar = this._keySerializer;
        }
        if (gVar == null) {
            gVar3 = lVar.findKeySerializer(this._keyType, beanProperty);
        } else {
            gVar3 = lVar.handleSecondaryContextualization(gVar, beanProperty);
        }
        AbstractC4926g<?> gVar5 = gVar3;
        Object obj3 = this._suppressableValue;
        boolean z2 = this._suppressNulls;
        if (beanProperty == null || (findPropertyInclusion = beanProperty.findPropertyInclusion(lVar.getConfig(), null)) == null || (contentInclusion = findPropertyInclusion.getContentInclusion()) == JsonInclude.Include.USE_DEFAULTS) {
            obj = obj3;
            z = z2;
        } else {
            int i = C50581.f14945a[contentInclusion.ordinal()];
            if (i == 1) {
                obj2 = C5102d.m52823a(this._valueType);
                if (obj2 != null && obj2.getClass().isArray()) {
                    obj2 = C5092b.m52839a(obj2);
                }
            } else if (i != 2) {
                if (i == 3) {
                    obj2 = MARKER_FOR_EMPTY;
                } else if (i == 4) {
                    obj2 = lVar.includeFilterInstance(null, findPropertyInclusion.getContentFilter());
                    if (obj2 != null) {
                        z = lVar.includeFilterSuppressNulls(obj2);
                        obj = obj2;
                    }
                } else if (i != 5) {
                    obj = null;
                    z = false;
                }
            } else if (this._valueType.isReferenceType()) {
                obj2 = MARKER_FOR_EMPTY;
            }
            obj = obj2;
            z = true;
        }
        return withResolved(beanProperty, gVar5, gVar4, obj, z);
    }

    /* renamed from: com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer$1 */
    /* loaded from: classes4.dex */
    static /* synthetic */ class C50581 {

        /* renamed from: a */
        static final /* synthetic */ int[] f14945a = new int[JsonInclude.Include.values().length];

        static {
            try {
                f14945a[JsonInclude.Include.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14945a[JsonInclude.Include.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14945a[JsonInclude.Include.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14945a[JsonInclude.Include.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14945a[JsonInclude.Include.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14945a[JsonInclude.Include.ALWAYS.ordinal()] = 6;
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

    public boolean isEmpty(AbstractC5020l lVar, Map.Entry<?, ?> entry) {
        Object value = entry.getValue();
        if (value == null) {
            return this._suppressNulls;
        }
        if (this._suppressableValue == null) {
            return false;
        }
        AbstractC4926g<Object> gVar = this._valueSerializer;
        if (gVar == null) {
            Class<?> cls = value.getClass();
            AbstractC4926g<Object> a = this._dynamicValueSerializers.mo52936a(cls);
            if (a == null) {
                try {
                    gVar = _findAndAddDynamic(this._dynamicValueSerializers, cls, lVar);
                } catch (JsonMappingException unused) {
                    return false;
                }
            } else {
                gVar = a;
            }
        }
        Object obj = this._suppressableValue;
        if (obj == MARKER_FOR_EMPTY) {
            return gVar.isEmpty(lVar, value);
        }
        return obj.equals(value);
    }

    public void serialize(Map.Entry<?, ?> entry, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        jsonGenerator.mo52620b(entry);
        serializeDynamic(entry, jsonGenerator, lVar);
        jsonGenerator.mo52592t();
    }

    public void serializeWithType(Map.Entry<?, ?> entry, JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException {
        jsonGenerator.mo53995a(entry);
        WritableTypeId a = eVar.mo52902a(jsonGenerator, eVar.m53253a(entry, JsonToken.START_OBJECT));
        serializeDynamic(entry, jsonGenerator, lVar);
        eVar.mo52896b(jsonGenerator, a);
    }

    protected void serializeDynamic(Map.Entry<?, ?> entry, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        AbstractC4926g<Object> gVar;
        AbstractC4926g<Object> gVar2;
        AbstractC5004e eVar = this._valueTypeSerializer;
        Object key = entry.getKey();
        if (key == null) {
            gVar = lVar.findNullKeySerializer(this._keyType, this._property);
        } else {
            gVar = this._keySerializer;
        }
        Object value = entry.getValue();
        if (value != null) {
            gVar2 = this._valueSerializer;
            if (gVar2 == null) {
                Class<?> cls = value.getClass();
                AbstractC4926g<Object> a = this._dynamicValueSerializers.mo52936a(cls);
                if (a != null) {
                    gVar2 = a;
                } else if (this._valueType.hasGenericTypes()) {
                    gVar2 = _findAndAddDynamic(this._dynamicValueSerializers, lVar.constructSpecializedType(this._valueType, cls), lVar);
                } else {
                    gVar2 = _findAndAddDynamic(this._dynamicValueSerializers, cls, lVar);
                }
            }
            Object obj = this._suppressableValue;
            if (obj != null && ((obj == MARKER_FOR_EMPTY && gVar2.isEmpty(lVar, value)) || this._suppressableValue.equals(value))) {
                return;
            }
        } else if (!this._suppressNulls) {
            gVar2 = lVar.getDefaultNullValueSerializer();
        } else {
            return;
        }
        gVar.serialize(key, jsonGenerator, lVar);
        try {
            if (eVar == null) {
                gVar2.serialize(value, jsonGenerator, lVar);
            } else {
                gVar2.serializeWithType(value, jsonGenerator, lVar, eVar);
            }
        } catch (Exception e) {
            wrapAndThrow(lVar, e, entry, "" + key);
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
}
