package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.AbstractC4862b;
import com.fasterxml.jackson.databind.AbstractC4924f;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig;
import com.fasterxml.jackson.databind.ext.OptionalHandlerFactory;
import com.fasterxml.jackson.databind.introspect.AbstractC4937a;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.C4938b;
import com.fasterxml.jackson.databind.introspect.C4948i;
import com.fasterxml.jackson.databind.jsontype.AbstractC5003d;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.jsontype.NamedType;
import com.fasterxml.jackson.databind.ser.impl.IndexedListSerializer;
import com.fasterxml.jackson.databind.ser.impl.IteratorSerializer;
import com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer;
import com.fasterxml.jackson.databind.ser.impl.StringArraySerializer;
import com.fasterxml.jackson.databind.ser.std.AtomicReferenceSerializer;
import com.fasterxml.jackson.databind.ser.std.BooleanSerializer;
import com.fasterxml.jackson.databind.ser.std.ByteBufferSerializer;
import com.fasterxml.jackson.databind.ser.std.CalendarSerializer;
import com.fasterxml.jackson.databind.ser.std.CollectionSerializer;
import com.fasterxml.jackson.databind.ser.std.DateSerializer;
import com.fasterxml.jackson.databind.ser.std.EnumSerializer;
import com.fasterxml.jackson.databind.ser.std.EnumSetSerializer;
import com.fasterxml.jackson.databind.ser.std.InetAddressSerializer;
import com.fasterxml.jackson.databind.ser.std.InetSocketAddressSerializer;
import com.fasterxml.jackson.databind.ser.std.IterableSerializer;
import com.fasterxml.jackson.databind.ser.std.JsonValueSerializer;
import com.fasterxml.jackson.databind.ser.std.MapSerializer;
import com.fasterxml.jackson.databind.ser.std.NumberSerializer;
import com.fasterxml.jackson.databind.ser.std.NumberSerializers;
import com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer;
import com.fasterxml.jackson.databind.ser.std.SerializableSerializer;
import com.fasterxml.jackson.databind.ser.std.StdArraySerializers;
import com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer;
import com.fasterxml.jackson.databind.ser.std.StdJdkSerializers;
import com.fasterxml.jackson.databind.ser.std.StringSerializer;
import com.fasterxml.jackson.databind.ser.std.TimeZoneSerializer;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.fasterxml.jackson.databind.ser.std.TokenBufferSerializer;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import com.fasterxml.jackson.databind.type.ReferenceType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.AbstractC5109i;
import com.fasterxml.jackson.databind.util.C5092b;
import com.fasterxml.jackson.databind.util.C5102d;
import com.fasterxml.jackson.databind.util.C5105g;
import com.fasterxml.jackson.databind.util.C5122t;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public abstract class BasicSerializerFactory extends AbstractC5074k implements Serializable {
    protected static final HashMap<String, AbstractC4926g<?>> _concrete;
    protected static final HashMap<String, Class<? extends AbstractC4926g<?>>> _concreteLazy;
    protected final SerializerFactoryConfig _factoryConfig;

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5074k
    public abstract AbstractC4926g<Object> createSerializer(AbstractC5020l lVar, JavaType javaType) throws JsonMappingException;

    protected abstract Iterable<AbstractC5075l> customSerializers();

    public abstract AbstractC5074k withConfig(SerializerFactoryConfig serializerFactoryConfig);

    static {
        HashMap<String, Class<? extends AbstractC4926g<?>>> hashMap = new HashMap<>();
        HashMap<String, AbstractC4926g<?>> hashMap2 = new HashMap<>();
        hashMap2.put(String.class.getName(), new StringSerializer());
        ToStringSerializer toStringSerializer = ToStringSerializer.instance;
        hashMap2.put(StringBuffer.class.getName(), toStringSerializer);
        hashMap2.put(StringBuilder.class.getName(), toStringSerializer);
        hashMap2.put(Character.class.getName(), toStringSerializer);
        hashMap2.put(Character.TYPE.getName(), toStringSerializer);
        NumberSerializers.m52881a(hashMap2);
        hashMap2.put(Boolean.TYPE.getName(), new BooleanSerializer(true));
        hashMap2.put(Boolean.class.getName(), new BooleanSerializer(false));
        hashMap2.put(BigInteger.class.getName(), new NumberSerializer(BigInteger.class));
        hashMap2.put(BigDecimal.class.getName(), new NumberSerializer(BigDecimal.class));
        hashMap2.put(Calendar.class.getName(), CalendarSerializer.instance);
        hashMap2.put(Date.class.getName(), DateSerializer.instance);
        for (Map.Entry<Class<?>, Object> entry : StdJdkSerializers.m52876a()) {
            Object value = entry.getValue();
            if (value instanceof AbstractC4926g) {
                hashMap2.put(entry.getKey().getName(), (AbstractC4926g) value);
            } else {
                hashMap.put(entry.getKey().getName(), (Class) value);
            }
        }
        hashMap.put(C5122t.class.getName(), TokenBufferSerializer.class);
        _concrete = hashMap2;
        _concreteLazy = hashMap;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BasicSerializerFactory(SerializerFactoryConfig serializerFactoryConfig) {
        this._factoryConfig = serializerFactoryConfig == null ? new SerializerFactoryConfig() : serializerFactoryConfig;
    }

    public SerializerFactoryConfig getFactoryConfig() {
        return this._factoryConfig;
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5074k
    public final AbstractC5074k withAdditionalSerializers(AbstractC5075l lVar) {
        return withConfig(this._factoryConfig.withAdditionalSerializers(lVar));
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5074k
    public final AbstractC5074k withAdditionalKeySerializers(AbstractC5075l lVar) {
        return withConfig(this._factoryConfig.withAdditionalKeySerializers(lVar));
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5074k
    public final AbstractC5074k withSerializerModifier(AbstractC5051d dVar) {
        return withConfig(this._factoryConfig.withSerializerModifier(dVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007a  */
    @Override // com.fasterxml.jackson.databind.ser.AbstractC5074k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.fasterxml.jackson.databind.AbstractC4926g<java.lang.Object> createKeySerializer(com.fasterxml.jackson.databind.SerializationConfig r5, com.fasterxml.jackson.databind.JavaType r6, com.fasterxml.jackson.databind.AbstractC4926g<java.lang.Object> r7) {
        /*
            r4 = this;
            java.lang.Class r0 = r6.getRawClass()
            com.fasterxml.jackson.databind.b r0 = r5.introspectClassAnnotations(r0)
            com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig r1 = r4._factoryConfig
            boolean r1 = r1.hasKeySerializers()
            r2 = 0
            if (r1 == 0) goto L2d
            com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig r1 = r4._factoryConfig
            java.lang.Iterable r1 = r1.keySerializers()
            java.util.Iterator r1 = r1.iterator()
        L1b:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L2d
            java.lang.Object r2 = r1.next()
            com.fasterxml.jackson.databind.ser.l r2 = (com.fasterxml.jackson.databind.ser.AbstractC5075l) r2
            com.fasterxml.jackson.databind.g r2 = r2.findSerializer(r5, r6, r0)
            if (r2 == 0) goto L1b
        L2d:
            if (r2 != 0) goto L71
            if (r7 != 0) goto L72
            java.lang.Class r7 = r6.getRawClass()
            r1 = 0
            com.fasterxml.jackson.databind.g r7 = com.fasterxml.jackson.databind.ser.std.StdKeySerializers.m52873a(r5, r7, r1)
            if (r7 != 0) goto L72
            com.fasterxml.jackson.databind.b r0 = r5.introspect(r6)
            com.fasterxml.jackson.databind.introspect.AnnotatedMember r7 = r0.mo53437p()
            if (r7 == 0) goto L68
            java.lang.Class r1 = r7.getRawType()
            r2 = 1
            com.fasterxml.jackson.databind.g r1 = com.fasterxml.jackson.databind.ser.std.StdKeySerializers.m52873a(r5, r1, r2)
            boolean r2 = r5.canOverrideAccessModifiers()
            if (r2 == 0) goto L62
            java.lang.reflect.Member r2 = r7.getMember()
            com.fasterxml.jackson.databind.MapperFeature r3 = com.fasterxml.jackson.databind.MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS
            boolean r3 = r5.isEnabled(r3)
            com.fasterxml.jackson.databind.util.C5105g.m52788a(r2, r3)
        L62:
            com.fasterxml.jackson.databind.ser.std.JsonValueSerializer r2 = new com.fasterxml.jackson.databind.ser.std.JsonValueSerializer
            r2.<init>(r7, r1)
            goto L71
        L68:
            java.lang.Class r7 = r6.getRawClass()
            com.fasterxml.jackson.databind.g r7 = com.fasterxml.jackson.databind.ser.std.StdKeySerializers.m52874a(r5, r7)
            goto L72
        L71:
            r7 = r2
        L72:
            com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig r1 = r4._factoryConfig
            boolean r1 = r1.hasSerializerModifiers()
            if (r1 == 0) goto L95
            com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig r1 = r4._factoryConfig
            java.lang.Iterable r1 = r1.serializerModifiers()
            java.util.Iterator r1 = r1.iterator()
        L84:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L95
            java.lang.Object r2 = r1.next()
            com.fasterxml.jackson.databind.ser.d r2 = (com.fasterxml.jackson.databind.ser.AbstractC5051d) r2
            com.fasterxml.jackson.databind.g r7 = r2.m52969b(r5, r6, r0, r7)
            goto L84
        L95:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.BasicSerializerFactory.createKeySerializer(com.fasterxml.jackson.databind.SerializationConfig, com.fasterxml.jackson.databind.JavaType, com.fasterxml.jackson.databind.g):com.fasterxml.jackson.databind.g");
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5074k
    public AbstractC5004e createTypeSerializer(SerializationConfig serializationConfig, JavaType javaType) {
        Collection<NamedType> collection;
        C4938b d = serializationConfig.introspectClassAnnotations(javaType.getRawClass()).mo53449d();
        AbstractC5003d<?> findTypeResolver = serializationConfig.getAnnotationIntrospector().findTypeResolver(serializationConfig, d, javaType);
        if (findTypeResolver == null) {
            findTypeResolver = serializationConfig.getDefaultTyper(javaType);
            collection = null;
        } else {
            collection = serializationConfig.getSubtypeResolver().collectAndResolveSubtypesByClass(serializationConfig, d);
        }
        if (findTypeResolver == null) {
            return null;
        }
        return findTypeResolver.buildTypeSerializer(serializationConfig, javaType, collection);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final AbstractC4926g<?> findSerializerByLookup(JavaType javaType, SerializationConfig serializationConfig, AbstractC4862b bVar, boolean z) {
        Class<? extends AbstractC4926g<?>> cls;
        String name = javaType.getRawClass().getName();
        AbstractC4926g<?> gVar = _concrete.get(name);
        return (gVar != null || (cls = _concreteLazy.get(name)) == null) ? gVar : (AbstractC4926g) C5105g.m52781b((Class<Object>) cls, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final AbstractC4926g<?> findSerializerByAnnotations(AbstractC5020l lVar, JavaType javaType, AbstractC4862b bVar) throws JsonMappingException {
        if (AbstractC4924f.class.isAssignableFrom(javaType.getRawClass())) {
            return SerializableSerializer.instance;
        }
        AnnotatedMember p = bVar.mo53437p();
        if (p == null) {
            return null;
        }
        if (lVar.canOverrideAccessModifiers()) {
            C5105g.m52788a(p.getMember(), lVar.isEnabled(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        return new JsonValueSerializer(p, findSerializerFromAnnotation(lVar, p));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final AbstractC4926g<?> findSerializerByPrimaryType(AbstractC5020l lVar, JavaType javaType, AbstractC4862b bVar, boolean z) throws JsonMappingException {
        Class<?> rawClass = javaType.getRawClass();
        AbstractC4926g<?> findOptionalStdSerializer = findOptionalStdSerializer(lVar, javaType, bVar, z);
        if (findOptionalStdSerializer != null) {
            return findOptionalStdSerializer;
        }
        if (Calendar.class.isAssignableFrom(rawClass)) {
            return CalendarSerializer.instance;
        }
        if (Date.class.isAssignableFrom(rawClass)) {
            return DateSerializer.instance;
        }
        if (Map.Entry.class.isAssignableFrom(rawClass)) {
            JavaType findSuperType = javaType.findSuperType(Map.Entry.class);
            return buildMapEntrySerializer(lVar, javaType, bVar, z, findSuperType.containedTypeOrUnknown(0), findSuperType.containedTypeOrUnknown(1));
        } else if (ByteBuffer.class.isAssignableFrom(rawClass)) {
            return new ByteBufferSerializer();
        } else {
            if (InetAddress.class.isAssignableFrom(rawClass)) {
                return new InetAddressSerializer();
            }
            if (InetSocketAddress.class.isAssignableFrom(rawClass)) {
                return new InetSocketAddressSerializer();
            }
            if (TimeZone.class.isAssignableFrom(rawClass)) {
                return new TimeZoneSerializer();
            }
            if (Charset.class.isAssignableFrom(rawClass)) {
                return ToStringSerializer.instance;
            }
            if (Number.class.isAssignableFrom(rawClass)) {
                JsonFormat.Value a = bVar.mo53467a((JsonFormat.Value) null);
                if (a != null) {
                    int i = C50471.f14922a[a.getShape().ordinal()];
                    if (i == 1) {
                        return ToStringSerializer.instance;
                    }
                    if (i == 2 || i == 3) {
                        return null;
                    }
                }
                return NumberSerializer.instance;
            } else if (Enum.class.isAssignableFrom(rawClass)) {
                return buildEnumSerializer(lVar.getConfig(), javaType, bVar);
            } else {
                return null;
            }
        }
    }

    protected AbstractC4926g<?> findOptionalStdSerializer(AbstractC5020l lVar, JavaType javaType, AbstractC4862b bVar, boolean z) throws JsonMappingException {
        return OptionalHandlerFactory.instance.findSerializer(lVar.getConfig(), javaType, bVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final AbstractC4926g<?> findSerializerByAddonType(SerializationConfig serializationConfig, JavaType javaType, AbstractC4862b bVar, boolean z) throws JsonMappingException {
        Class<?> rawClass = javaType.getRawClass();
        if (Iterator.class.isAssignableFrom(rawClass)) {
            JavaType[] findTypeParameters = serializationConfig.getTypeFactory().findTypeParameters(javaType, Iterator.class);
            return buildIteratorSerializer(serializationConfig, javaType, bVar, z, (findTypeParameters == null || findTypeParameters.length != 1) ? TypeFactory.unknownType() : findTypeParameters[0]);
        } else if (Iterable.class.isAssignableFrom(rawClass)) {
            JavaType[] findTypeParameters2 = serializationConfig.getTypeFactory().findTypeParameters(javaType, Iterable.class);
            return buildIterableSerializer(serializationConfig, javaType, bVar, z, (findTypeParameters2 == null || findTypeParameters2.length != 1) ? TypeFactory.unknownType() : findTypeParameters2[0]);
        } else if (CharSequence.class.isAssignableFrom(rawClass)) {
            return ToStringSerializer.instance;
        } else {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4926g<Object> findSerializerFromAnnotation(AbstractC5020l lVar, AbstractC4937a aVar) throws JsonMappingException {
        Object findSerializer = lVar.getAnnotationIntrospector().findSerializer(aVar);
        if (findSerializer == null) {
            return null;
        }
        return findConvertingSerializer(lVar, aVar, lVar.serializerInstance(aVar, findSerializer));
    }

    protected AbstractC4926g<?> findConvertingSerializer(AbstractC5020l lVar, AbstractC4937a aVar, AbstractC4926g<?> gVar) throws JsonMappingException {
        AbstractC5109i<Object, Object> findConverter = findConverter(lVar, aVar);
        return findConverter == null ? gVar : new StdDelegatingSerializer(findConverter, findConverter.mo52660b(lVar.getTypeFactory()), gVar);
    }

    protected AbstractC5109i<Object, Object> findConverter(AbstractC5020l lVar, AbstractC4937a aVar) throws JsonMappingException {
        Object findSerializationConverter = lVar.getAnnotationIntrospector().findSerializationConverter(aVar);
        if (findSerializationConverter == null) {
            return null;
        }
        return lVar.converterInstance(aVar, findSerializationConverter);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4926g<?> buildContainerSerializer(AbstractC5020l lVar, JavaType javaType, AbstractC4862b bVar, boolean z) throws JsonMappingException {
        AbstractC4862b bVar2;
        AbstractC4862b bVar3 = bVar;
        SerializationConfig config = lVar.getConfig();
        boolean z2 = (z || !javaType.useStaticType() || (javaType.isContainerType() && javaType.getContentType().isJavaLangObject())) ? z : true;
        AbstractC5004e createTypeSerializer = createTypeSerializer(config, javaType.getContentType());
        boolean z3 = createTypeSerializer != null ? false : z2;
        AbstractC4926g<Object> _findContentSerializer = _findContentSerializer(lVar, bVar.mo53449d());
        AbstractC4926g<?> gVar = null;
        if (javaType.isMapLikeType()) {
            MapLikeType mapLikeType = (MapLikeType) javaType;
            AbstractC4926g<Object> _findKeySerializer = _findKeySerializer(lVar, bVar.mo53449d());
            if (mapLikeType.isTrueMapType()) {
                return buildMapSerializer(lVar, (MapType) mapLikeType, bVar, z3, _findKeySerializer, createTypeSerializer, _findContentSerializer);
            }
            Iterator<AbstractC5075l> it2 = customSerializers().iterator();
            while (it2.hasNext() && (gVar = it2.next().findMapLikeSerializer(config, mapLikeType, bVar, _findKeySerializer, createTypeSerializer, _findContentSerializer)) == null) {
            }
            if (gVar == null) {
                gVar = findSerializerByAnnotations(lVar, javaType, bVar);
            }
            if (gVar != null && this._factoryConfig.hasSerializerModifiers()) {
                for (AbstractC5051d dVar : this._factoryConfig.serializerModifiers()) {
                    gVar = dVar.m52971a(config, mapLikeType, bVar3, gVar);
                }
            }
            return gVar;
        } else if (javaType.isCollectionLikeType()) {
            CollectionLikeType collectionLikeType = (CollectionLikeType) javaType;
            if (collectionLikeType.isTrueCollectionType()) {
                return buildCollectionSerializer(lVar, (CollectionType) collectionLikeType, bVar, z3, createTypeSerializer, _findContentSerializer);
            }
            Iterator<AbstractC5075l> it3 = customSerializers().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    bVar2 = bVar3;
                    break;
                }
                bVar2 = bVar3;
                gVar = it3.next().findCollectionLikeSerializer(config, collectionLikeType, bVar, createTypeSerializer, _findContentSerializer);
                if (gVar != null) {
                    break;
                }
                bVar3 = bVar2;
            }
            if (gVar == null) {
                gVar = findSerializerByAnnotations(lVar, javaType, bVar);
            }
            if (gVar != null && this._factoryConfig.hasSerializerModifiers()) {
                for (AbstractC5051d dVar2 : this._factoryConfig.serializerModifiers()) {
                    gVar = dVar2.m52973a(config, collectionLikeType, bVar2, gVar);
                }
            }
            return gVar;
        } else if (javaType.isArrayType()) {
            return buildArraySerializer(lVar, (ArrayType) javaType, bVar, z3, createTypeSerializer, _findContentSerializer);
        } else {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.fasterxml.jackson.databind.AbstractC4926g<?> buildCollectionSerializer(com.fasterxml.jackson.databind.AbstractC5020l r10, com.fasterxml.jackson.databind.type.CollectionType r11, com.fasterxml.jackson.databind.AbstractC4862b r12, boolean r13, com.fasterxml.jackson.databind.jsontype.AbstractC5004e r14, com.fasterxml.jackson.databind.AbstractC4926g<java.lang.Object> r15) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r9 = this;
            com.fasterxml.jackson.databind.SerializationConfig r6 = r10.getConfig()
            java.lang.Iterable r0 = r9.customSerializers()
            java.util.Iterator r7 = r0.iterator()
            r8 = 0
            r0 = r8
        Le:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L25
            java.lang.Object r0 = r7.next()
            com.fasterxml.jackson.databind.ser.l r0 = (com.fasterxml.jackson.databind.ser.AbstractC5075l) r0
            r1 = r6
            r2 = r11
            r3 = r12
            r4 = r14
            r5 = r15
            com.fasterxml.jackson.databind.g r0 = r0.findCollectionSerializer(r1, r2, r3, r4, r5)
            if (r0 == 0) goto Le
        L25:
            if (r0 != 0) goto L94
            com.fasterxml.jackson.databind.g r0 = r9.findSerializerByAnnotations(r10, r11, r12)
            if (r0 != 0) goto L94
            com.fasterxml.jackson.annotation.JsonFormat$Value r10 = r12.mo53467a(r8)
            if (r10 == 0) goto L3c
            com.fasterxml.jackson.annotation.JsonFormat$Shape r10 = r10.getShape()
            com.fasterxml.jackson.annotation.JsonFormat$Shape r1 = com.fasterxml.jackson.annotation.JsonFormat.Shape.OBJECT
            if (r10 != r1) goto L3c
            return r8
        L3c:
            java.lang.Class r10 = r11.getRawClass()
            java.lang.Class<java.util.EnumSet> r1 = java.util.EnumSet.class
            boolean r1 = r1.isAssignableFrom(r10)
            if (r1 == 0) goto L58
            com.fasterxml.jackson.databind.JavaType r10 = r11.getContentType()
            boolean r13 = r10.isEnumType()
            if (r13 != 0) goto L53
            r10 = r8
        L53:
            com.fasterxml.jackson.databind.g r0 = r9.buildEnumSetSerializer(r10)
            goto L94
        L58:
            com.fasterxml.jackson.databind.JavaType r1 = r11.getContentType()
            java.lang.Class r1 = r1.getRawClass()
            boolean r10 = r9.isIndexedList(r10)
            if (r10 == 0) goto L7d
            java.lang.Class<java.lang.String> r10 = java.lang.String.class
            if (r1 != r10) goto L73
            boolean r10 = com.fasterxml.jackson.databind.util.C5105g.m52767e(r15)
            if (r10 == 0) goto L8a
            com.fasterxml.jackson.databind.ser.impl.IndexedStringListSerializer r10 = com.fasterxml.jackson.databind.ser.impl.IndexedStringListSerializer.instance
            goto L7b
        L73:
            com.fasterxml.jackson.databind.JavaType r10 = r11.getContentType()
            com.fasterxml.jackson.databind.ser.ContainerSerializer r10 = r9.buildIndexedListSerializer(r10, r13, r14, r15)
        L7b:
            r0 = r10
            goto L8a
        L7d:
            java.lang.Class<java.lang.String> r10 = java.lang.String.class
            if (r1 != r10) goto L8a
            boolean r10 = com.fasterxml.jackson.databind.util.C5105g.m52767e(r15)
            if (r10 == 0) goto L8a
            com.fasterxml.jackson.databind.ser.impl.StringCollectionSerializer r10 = com.fasterxml.jackson.databind.ser.impl.StringCollectionSerializer.instance
            goto L7b
        L8a:
            if (r0 != 0) goto L94
            com.fasterxml.jackson.databind.JavaType r10 = r11.getContentType()
            com.fasterxml.jackson.databind.ser.ContainerSerializer r0 = r9.buildCollectionSerializer(r10, r13, r14, r15)
        L94:
            com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig r10 = r9._factoryConfig
            boolean r10 = r10.hasSerializerModifiers()
            if (r10 == 0) goto Lb7
            com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig r10 = r9._factoryConfig
            java.lang.Iterable r10 = r10.serializerModifiers()
            java.util.Iterator r10 = r10.iterator()
        La6:
            boolean r13 = r10.hasNext()
            if (r13 == 0) goto Lb7
            java.lang.Object r13 = r10.next()
            com.fasterxml.jackson.databind.ser.d r13 = (com.fasterxml.jackson.databind.ser.AbstractC5051d) r13
            com.fasterxml.jackson.databind.g r0 = r13.m52972a(r6, r11, r12, r0)
            goto La6
        Lb7:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.BasicSerializerFactory.buildCollectionSerializer(com.fasterxml.jackson.databind.l, com.fasterxml.jackson.databind.type.CollectionType, com.fasterxml.jackson.databind.b, boolean, com.fasterxml.jackson.databind.jsontype.e, com.fasterxml.jackson.databind.g):com.fasterxml.jackson.databind.g");
    }

    protected boolean isIndexedList(Class<?> cls) {
        return RandomAccess.class.isAssignableFrom(cls);
    }

    public ContainerSerializer<?> buildIndexedListSerializer(JavaType javaType, boolean z, AbstractC5004e eVar, AbstractC4926g<Object> gVar) {
        return new IndexedListSerializer(javaType, z, eVar, gVar);
    }

    public ContainerSerializer<?> buildCollectionSerializer(JavaType javaType, boolean z, AbstractC5004e eVar, AbstractC4926g<Object> gVar) {
        return new CollectionSerializer(javaType, z, eVar, gVar);
    }

    public AbstractC4926g<?> buildEnumSetSerializer(JavaType javaType) {
        return new EnumSetSerializer(javaType);
    }

    protected AbstractC4926g<?> buildMapSerializer(AbstractC5020l lVar, MapType mapType, AbstractC4862b bVar, boolean z, AbstractC4926g<Object> gVar, AbstractC5004e eVar, AbstractC4926g<Object> gVar2) throws JsonMappingException {
        Set<String> set = null;
        JsonFormat.Value a = bVar.mo53467a((JsonFormat.Value) null);
        if (a != null && a.getShape() == JsonFormat.Shape.OBJECT) {
            return null;
        }
        SerializationConfig config = lVar.getConfig();
        Iterator<AbstractC5075l> it2 = customSerializers().iterator();
        AbstractC4926g<?> gVar3 = null;
        while (it2.hasNext() && (gVar3 = it2.next().findMapSerializer(config, mapType, bVar, gVar, eVar, gVar2)) == null) {
        }
        if (gVar3 == null && (gVar3 = findSerializerByAnnotations(lVar, mapType, bVar)) == null) {
            Object findFilterId = findFilterId(config, bVar);
            JsonIgnoreProperties.Value defaultPropertyIgnorals = config.getDefaultPropertyIgnorals(Map.class, bVar.mo53449d());
            if (defaultPropertyIgnorals != null) {
                set = defaultPropertyIgnorals.findIgnoredForSerialization();
            }
            gVar3 = _checkMapContentInclusion(lVar, bVar, MapSerializer.construct(set, mapType, z, eVar, gVar, gVar2, findFilterId));
        }
        if (this._factoryConfig.hasSerializerModifiers()) {
            for (AbstractC5051d dVar : this._factoryConfig.serializerModifiers()) {
                gVar3 = dVar.m52970a(config, mapType, bVar, gVar3);
            }
        }
        return gVar3;
    }

    protected MapSerializer _checkMapContentInclusion(AbstractC5020l lVar, AbstractC4862b bVar, MapSerializer mapSerializer) throws JsonMappingException {
        JavaType contentType = mapSerializer.getContentType();
        JsonInclude.Value _findInclusionWithContent = _findInclusionWithContent(lVar, bVar, contentType, Map.class);
        JsonInclude.Include contentInclusion = _findInclusionWithContent == null ? JsonInclude.Include.USE_DEFAULTS : _findInclusionWithContent.getContentInclusion();
        boolean z = true;
        Object obj = null;
        if (contentInclusion == JsonInclude.Include.USE_DEFAULTS || contentInclusion == JsonInclude.Include.ALWAYS) {
            return !lVar.isEnabled(SerializationFeature.WRITE_NULL_MAP_VALUES) ? mapSerializer.withContentInclusion(null, true) : mapSerializer;
        }
        int i = C50471.f14923b[contentInclusion.ordinal()];
        if (i == 1) {
            obj = C5102d.m52823a(contentType);
            if (obj != null && obj.getClass().isArray()) {
                obj = C5092b.m52839a(obj);
            }
        } else if (i != 2) {
            if (i == 3) {
                obj = MapSerializer.MARKER_FOR_EMPTY;
            } else if (i == 4 && (obj = lVar.includeFilterInstance(null, _findInclusionWithContent.getContentFilter())) != null) {
                z = lVar.includeFilterSuppressNulls(obj);
            }
        } else if (contentType.isReferenceType()) {
            obj = MapSerializer.MARKER_FOR_EMPTY;
        }
        return mapSerializer.withContentInclusion(obj, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.fasterxml.jackson.databind.ser.BasicSerializerFactory$1 */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class C50471 {

        /* renamed from: a */
        static final /* synthetic */ int[] f14922a;

        /* renamed from: b */
        static final /* synthetic */ int[] f14923b = new int[JsonInclude.Include.values().length];

        static {
            try {
                f14923b[JsonInclude.Include.NON_DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14923b[JsonInclude.Include.NON_ABSENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14923b[JsonInclude.Include.NON_EMPTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14923b[JsonInclude.Include.CUSTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14923b[JsonInclude.Include.NON_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14923b[JsonInclude.Include.USE_DEFAULTS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f14922a = new int[JsonFormat.Shape.values().length];
            try {
                f14922a[JsonFormat.Shape.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14922a[JsonFormat.Shape.OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14922a[JsonFormat.Shape.ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    protected AbstractC4926g<?> buildMapEntrySerializer(AbstractC5020l lVar, JavaType javaType, AbstractC4862b bVar, boolean z, JavaType javaType2, JavaType javaType3) throws JsonMappingException {
        Object obj = null;
        if (JsonFormat.Value.merge(bVar.mo53467a((JsonFormat.Value) null), lVar.getDefaultPropertyFormat(Map.Entry.class)).getShape() == JsonFormat.Shape.OBJECT) {
            return null;
        }
        MapEntrySerializer mapEntrySerializer = new MapEntrySerializer(javaType3, javaType2, javaType3, z, createTypeSerializer(lVar.getConfig(), javaType3), null);
        JavaType contentType = mapEntrySerializer.getContentType();
        JsonInclude.Value _findInclusionWithContent = _findInclusionWithContent(lVar, bVar, contentType, Map.Entry.class);
        JsonInclude.Include contentInclusion = _findInclusionWithContent == null ? JsonInclude.Include.USE_DEFAULTS : _findInclusionWithContent.getContentInclusion();
        if (contentInclusion == JsonInclude.Include.USE_DEFAULTS || contentInclusion == JsonInclude.Include.ALWAYS) {
            return mapEntrySerializer;
        }
        int i = C50471.f14923b[contentInclusion.ordinal()];
        boolean z2 = true;
        if (i == 1) {
            obj = C5102d.m52823a(contentType);
            if (obj != null && obj.getClass().isArray()) {
                obj = C5092b.m52839a(obj);
            }
        } else if (i != 2) {
            if (i == 3) {
                obj = MapSerializer.MARKER_FOR_EMPTY;
            } else if (i == 4 && (obj = lVar.includeFilterInstance(null, _findInclusionWithContent.getContentFilter())) != null) {
                z2 = lVar.includeFilterSuppressNulls(obj);
            }
        } else if (contentType.isReferenceType()) {
            obj = MapSerializer.MARKER_FOR_EMPTY;
        }
        return mapEntrySerializer.withContentInclusion(obj, z2);
    }

    protected JsonInclude.Value _findInclusionWithContent(AbstractC5020l lVar, AbstractC4862b bVar, JavaType javaType, Class<?> cls) throws JsonMappingException {
        SerializationConfig config = lVar.getConfig();
        JsonInclude.Value defaultPropertyInclusion = config.getDefaultPropertyInclusion(cls, bVar.mo53466a(config.getDefaultPropertyInclusion()));
        JsonInclude.Value defaultPropertyInclusion2 = config.getDefaultPropertyInclusion(javaType.getRawClass(), null);
        if (defaultPropertyInclusion2 == null) {
            return defaultPropertyInclusion;
        }
        int i = C50471.f14923b[defaultPropertyInclusion2.getValueInclusion().ordinal()];
        if (i != 4) {
            return i != 6 ? defaultPropertyInclusion.withContentInclusion(defaultPropertyInclusion2.getValueInclusion()) : defaultPropertyInclusion;
        }
        return defaultPropertyInclusion.withContentFilter(defaultPropertyInclusion2.getContentFilter());
    }

    protected AbstractC4926g<?> buildArraySerializer(AbstractC5020l lVar, ArrayType arrayType, AbstractC4862b bVar, boolean z, AbstractC5004e eVar, AbstractC4926g<Object> gVar) throws JsonMappingException {
        SerializationConfig config = lVar.getConfig();
        Iterator<AbstractC5075l> it2 = customSerializers().iterator();
        AbstractC4926g<?> gVar2 = null;
        while (it2.hasNext() && (gVar2 = it2.next().findArraySerializer(config, arrayType, bVar, eVar, gVar)) == null) {
        }
        if (gVar2 == null) {
            Class<?> rawClass = arrayType.getRawClass();
            if (gVar == null || C5105g.m52767e(gVar)) {
                if (String[].class == rawClass) {
                    gVar2 = StringArraySerializer.instance;
                } else {
                    gVar2 = StdArraySerializers.m52878a(rawClass);
                }
            }
            if (gVar2 == null) {
                gVar2 = new ObjectArraySerializer(arrayType.getContentType(), z, eVar, gVar);
            }
        }
        if (this._factoryConfig.hasSerializerModifiers()) {
            for (AbstractC5051d dVar : this._factoryConfig.serializerModifiers()) {
                gVar2 = dVar.m52974a(config, arrayType, bVar, gVar2);
            }
        }
        return gVar2;
    }

    public AbstractC4926g<?> findReferenceSerializer(AbstractC5020l lVar, ReferenceType referenceType, AbstractC4862b bVar, boolean z) throws JsonMappingException {
        JavaType contentType = referenceType.getContentType();
        AbstractC5004e eVar = (AbstractC5004e) contentType.getTypeHandler();
        SerializationConfig config = lVar.getConfig();
        if (eVar == null) {
            eVar = createTypeSerializer(config, contentType);
        }
        AbstractC5004e eVar2 = eVar;
        AbstractC4926g<Object> gVar = (AbstractC4926g) contentType.getValueHandler();
        for (AbstractC5075l lVar2 : customSerializers()) {
            AbstractC4926g<?> findReferenceSerializer = lVar2.findReferenceSerializer(config, referenceType, bVar, eVar2, gVar);
            if (findReferenceSerializer != null) {
                return findReferenceSerializer;
            }
        }
        if (referenceType.isTypeOrSubTypeOf(AtomicReference.class)) {
            return buildAtomicReferenceSerializer(lVar, referenceType, bVar, z, eVar2, gVar);
        }
        return null;
    }

    protected AbstractC4926g<?> buildAtomicReferenceSerializer(AbstractC5020l lVar, ReferenceType referenceType, AbstractC4862b bVar, boolean z, AbstractC5004e eVar, AbstractC4926g<Object> gVar) throws JsonMappingException {
        JavaType referencedType = referenceType.getReferencedType();
        JsonInclude.Value _findInclusionWithContent = _findInclusionWithContent(lVar, bVar, referencedType, AtomicReference.class);
        JsonInclude.Include contentInclusion = _findInclusionWithContent == null ? JsonInclude.Include.USE_DEFAULTS : _findInclusionWithContent.getContentInclusion();
        boolean z2 = true;
        Object obj = null;
        if (contentInclusion == JsonInclude.Include.USE_DEFAULTS || contentInclusion == JsonInclude.Include.ALWAYS) {
            z2 = false;
        } else {
            int i = C50471.f14923b[contentInclusion.ordinal()];
            if (i == 1) {
                obj = C5102d.m52823a(referencedType);
                if (obj != null && obj.getClass().isArray()) {
                    obj = C5092b.m52839a(obj);
                }
            } else if (i != 2) {
                if (i == 3) {
                    obj = MapSerializer.MARKER_FOR_EMPTY;
                } else if (i == 4 && (obj = lVar.includeFilterInstance(null, _findInclusionWithContent.getContentFilter())) != null) {
                    z2 = lVar.includeFilterSuppressNulls(obj);
                }
            } else if (referencedType.isReferenceType()) {
                obj = MapSerializer.MARKER_FOR_EMPTY;
            }
        }
        return new AtomicReferenceSerializer(referenceType, z, eVar, gVar).withContentInclusion(obj, z2);
    }

    protected AbstractC4926g<?> buildIteratorSerializer(SerializationConfig serializationConfig, JavaType javaType, AbstractC4862b bVar, boolean z, JavaType javaType2) throws JsonMappingException {
        return new IteratorSerializer(javaType2, z, createTypeSerializer(serializationConfig, javaType2));
    }

    protected AbstractC4926g<?> buildIterableSerializer(SerializationConfig serializationConfig, JavaType javaType, AbstractC4862b bVar, boolean z, JavaType javaType2) throws JsonMappingException {
        return new IterableSerializer(javaType2, z, createTypeSerializer(serializationConfig, javaType2));
    }

    protected AbstractC4926g<?> buildEnumSerializer(SerializationConfig serializationConfig, JavaType javaType, AbstractC4862b bVar) throws JsonMappingException {
        JsonFormat.Value a = bVar.mo53467a((JsonFormat.Value) null);
        if (a == null || a.getShape() != JsonFormat.Shape.OBJECT) {
            AbstractC4926g<?> construct = EnumSerializer.construct(javaType.getRawClass(), serializationConfig, bVar, a);
            if (this._factoryConfig.hasSerializerModifiers()) {
                for (AbstractC5051d dVar : this._factoryConfig.serializerModifiers()) {
                    construct = dVar.m52978a(serializationConfig, javaType, bVar, construct);
                }
            }
            return construct;
        }
        ((C4948i) bVar).m53458a("declaringClass");
        return null;
    }

    protected AbstractC4926g<Object> _findKeySerializer(AbstractC5020l lVar, AbstractC4937a aVar) throws JsonMappingException {
        Object findKeySerializer = lVar.getAnnotationIntrospector().findKeySerializer(aVar);
        if (findKeySerializer != null) {
            return lVar.serializerInstance(aVar, findKeySerializer);
        }
        return null;
    }

    protected AbstractC4926g<Object> _findContentSerializer(AbstractC5020l lVar, AbstractC4937a aVar) throws JsonMappingException {
        Object findContentSerializer = lVar.getAnnotationIntrospector().findContentSerializer(aVar);
        if (findContentSerializer != null) {
            return lVar.serializerInstance(aVar, findContentSerializer);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Object findFilterId(SerializationConfig serializationConfig, AbstractC4862b bVar) {
        return serializationConfig.getAnnotationIntrospector().findFilterId(bVar.mo53449d());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean usesStaticTyping(SerializationConfig serializationConfig, AbstractC4862b bVar, AbstractC5004e eVar) {
        if (eVar != null) {
            return false;
        }
        JsonSerialize.Typing findSerializationTyping = serializationConfig.getAnnotationIntrospector().findSerializationTyping(bVar.mo53449d());
        if (findSerializationTyping == null || findSerializationTyping == JsonSerialize.Typing.DEFAULT_TYPING) {
            return serializationConfig.isEnabled(MapperFeature.USE_STATIC_TYPING);
        }
        return findSerializationTyping == JsonSerialize.Typing.STATIC;
    }
}
