package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import com.fasterxml.jackson.databind.AbstractC4862b;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig;
import com.fasterxml.jackson.databind.introspect.AbstractC4949j;
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.C4954n;
import com.fasterxml.jackson.databind.jsontype.AbstractC5003d;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.ser.impl.C5061a;
import com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.impl.PropertyBasedObjectIdGenerator;
import com.fasterxml.jackson.databind.ser.std.MapSerializer;
import com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer;
import com.fasterxml.jackson.databind.type.ReferenceType;
import com.fasterxml.jackson.databind.util.AbstractC5109i;
import com.fasterxml.jackson.databind.util.C5105g;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes3.dex */
public class BeanSerializerFactory extends BasicSerializerFactory implements Serializable {
    public static final BeanSerializerFactory instance = new BeanSerializerFactory(null);
    private static final long serialVersionUID = 1;

    protected BeanSerializerFactory(SerializerFactoryConfig serializerFactoryConfig) {
        super(serializerFactoryConfig);
    }

    @Override // com.fasterxml.jackson.databind.ser.BasicSerializerFactory
    public AbstractC5074k withConfig(SerializerFactoryConfig serializerFactoryConfig) {
        if (this._factoryConfig == serializerFactoryConfig) {
            return this;
        }
        if (getClass() == BeanSerializerFactory.class) {
            return new BeanSerializerFactory(serializerFactoryConfig);
        }
        throw new IllegalStateException("Subtype of BeanSerializerFactory (" + getClass().getName() + ") has not properly overridden method 'withAdditionalSerializers': cannot instantiate subtype with additional serializer definitions");
    }

    @Override // com.fasterxml.jackson.databind.ser.BasicSerializerFactory
    protected Iterable<AbstractC5075l> customSerializers() {
        return this._factoryConfig.serializers();
    }

    @Override // com.fasterxml.jackson.databind.ser.BasicSerializerFactory, com.fasterxml.jackson.databind.ser.AbstractC5074k
    public AbstractC4926g<Object> createSerializer(AbstractC5020l lVar, JavaType javaType) throws JsonMappingException {
        JavaType refineSerializationType;
        SerializationConfig config = lVar.getConfig();
        AbstractC4862b introspect = config.introspect(javaType);
        AbstractC4926g<?> findSerializerFromAnnotation = findSerializerFromAnnotation(lVar, introspect.mo53449d());
        if (findSerializerFromAnnotation != null) {
            return findSerializerFromAnnotation;
        }
        AnnotationIntrospector annotationIntrospector = config.getAnnotationIntrospector();
        boolean z = false;
        if (annotationIntrospector == null) {
            refineSerializationType = javaType;
        } else {
            try {
                refineSerializationType = annotationIntrospector.refineSerializationType(config, introspect.mo53449d(), javaType);
            } catch (JsonMappingException e) {
                return (AbstractC4926g) lVar.reportBadTypeDefinition(introspect, e.getMessage(), new Object[0]);
            }
        }
        if (refineSerializationType != javaType) {
            if (!refineSerializationType.hasRawClass(javaType.getRawClass())) {
                introspect = config.introspect(refineSerializationType);
            }
            z = true;
        }
        AbstractC5109i<Object, Object> v = introspect.mo53433v();
        if (v == null) {
            return _createSerializer2(lVar, refineSerializationType, introspect, z);
        }
        JavaType b = v.mo52660b(lVar.getTypeFactory());
        if (!b.hasRawClass(refineSerializationType.getRawClass())) {
            introspect = config.introspect(b);
            findSerializerFromAnnotation = findSerializerFromAnnotation(lVar, introspect.mo53449d());
        }
        if (findSerializerFromAnnotation == null && !b.isJavaLangObject()) {
            findSerializerFromAnnotation = _createSerializer2(lVar, b, introspect, true);
        }
        return new StdDelegatingSerializer(v, b, findSerializerFromAnnotation);
    }

    protected AbstractC4926g<?> _createSerializer2(AbstractC5020l lVar, JavaType javaType, AbstractC4862b bVar, boolean z) throws JsonMappingException {
        AbstractC4926g<?> gVar;
        SerializationConfig config = lVar.getConfig();
        AbstractC4926g<?> gVar2 = null;
        if (javaType.isContainerType()) {
            if (!z) {
                z = usesStaticTyping(config, bVar, null);
            }
            gVar = buildContainerSerializer(lVar, javaType, bVar, z);
            if (gVar != null) {
                return gVar;
            }
        } else {
            if (javaType.isReferenceType()) {
                gVar = findReferenceSerializer(lVar, (ReferenceType) javaType, bVar, z);
            } else {
                Iterator<AbstractC5075l> it2 = customSerializers().iterator();
                while (it2.hasNext() && (gVar2 = it2.next().findSerializer(config, javaType, bVar)) == null) {
                }
                gVar = gVar2;
            }
            if (gVar == null) {
                gVar = findSerializerByAnnotations(lVar, javaType, bVar);
            }
        }
        if (gVar == null && (gVar = findSerializerByLookup(javaType, config, bVar, z)) == null && (gVar = findSerializerByPrimaryType(lVar, javaType, bVar, z)) == null && (gVar = findBeanSerializer(lVar, javaType, bVar)) == null && (gVar = findSerializerByAddonType(config, javaType, bVar, z)) == null) {
            gVar = lVar.getUnknownTypeSerializer(bVar.m53817b());
        }
        if (gVar != null && this._factoryConfig.hasSerializerModifiers()) {
            for (AbstractC5051d dVar : this._factoryConfig.serializerModifiers()) {
                gVar = dVar.m52977a(config, bVar, gVar);
            }
        }
        return gVar;
    }

    public AbstractC4926g<Object> findBeanSerializer(AbstractC5020l lVar, JavaType javaType, AbstractC4862b bVar) throws JsonMappingException {
        if (isPotentialBeanType(javaType.getRawClass()) || javaType.isEnumType()) {
            return constructBeanSerializer(lVar, bVar);
        }
        return null;
    }

    public AbstractC5004e findPropertyTypeSerializer(JavaType javaType, SerializationConfig serializationConfig, AnnotatedMember annotatedMember) throws JsonMappingException {
        AbstractC5003d<?> findPropertyTypeResolver = serializationConfig.getAnnotationIntrospector().findPropertyTypeResolver(serializationConfig, annotatedMember, javaType);
        if (findPropertyTypeResolver == null) {
            return createTypeSerializer(serializationConfig, javaType);
        }
        return findPropertyTypeResolver.buildTypeSerializer(serializationConfig, javaType, serializationConfig.getSubtypeResolver().collectAndResolveSubtypesByClass(serializationConfig, annotatedMember, javaType));
    }

    public AbstractC5004e findPropertyContentTypeSerializer(JavaType javaType, SerializationConfig serializationConfig, AnnotatedMember annotatedMember) throws JsonMappingException {
        JavaType contentType = javaType.getContentType();
        AbstractC5003d<?> findPropertyContentTypeResolver = serializationConfig.getAnnotationIntrospector().findPropertyContentTypeResolver(serializationConfig, annotatedMember, javaType);
        if (findPropertyContentTypeResolver == null) {
            return createTypeSerializer(serializationConfig, contentType);
        }
        return findPropertyContentTypeResolver.buildTypeSerializer(serializationConfig, contentType, serializationConfig.getSubtypeResolver().collectAndResolveSubtypesByClass(serializationConfig, annotatedMember, contentType));
    }

    protected AbstractC4926g<Object> constructBeanSerializer(AbstractC5020l lVar, AbstractC4862b bVar) throws JsonMappingException {
        List<BeanPropertyWriter> list;
        if (bVar.m53817b() == Object.class) {
            return lVar.getUnknownTypeSerializer(Object.class);
        }
        SerializationConfig config = lVar.getConfig();
        C5050c constructBeanSerializerBuilder = constructBeanSerializerBuilder(bVar);
        constructBeanSerializerBuilder.m52995a(config);
        List<BeanPropertyWriter> findBeanProperties = findBeanProperties(lVar, bVar, constructBeanSerializerBuilder);
        if (findBeanProperties == null) {
            list = new ArrayList<>();
        } else {
            list = removeOverlappingTypeIds(lVar, bVar, constructBeanSerializerBuilder, findBeanProperties);
        }
        lVar.getAnnotationIntrospector().findAndAddVirtualProperties(config, bVar.mo53449d(), list);
        if (this._factoryConfig.hasSerializerModifiers()) {
            for (AbstractC5051d dVar : this._factoryConfig.serializerModifiers()) {
                list = dVar.m52975a(config, bVar, list);
            }
        }
        List<BeanPropertyWriter> filterBeanProperties = filterBeanProperties(config, bVar, list);
        if (this._factoryConfig.hasSerializerModifiers()) {
            for (AbstractC5051d dVar2 : this._factoryConfig.serializerModifiers()) {
                filterBeanProperties = dVar2.m52968b(config, bVar, filterBeanProperties);
            }
        }
        constructBeanSerializerBuilder.m52992a(constructObjectIdHandler(lVar, bVar, filterBeanProperties));
        constructBeanSerializerBuilder.m52990a(filterBeanProperties);
        constructBeanSerializerBuilder.m52991a(findFilterId(config, bVar));
        AnnotatedMember q = bVar.mo53436q();
        AbstractC4926g<?> gVar = null;
        if (q != null) {
            JavaType type = q.getType();
            boolean isEnabled = config.isEnabled(MapperFeature.USE_STATIC_TYPING);
            JavaType contentType = type.getContentType();
            AbstractC5004e createTypeSerializer = createTypeSerializer(config, contentType);
            AbstractC4926g<Object> findSerializerFromAnnotation = findSerializerFromAnnotation(lVar, q);
            if (findSerializerFromAnnotation == null) {
                findSerializerFromAnnotation = MapSerializer.construct((Set<String>) null, type, isEnabled, createTypeSerializer, (AbstractC4926g<Object>) null, (AbstractC4926g<Object>) null, (Object) null);
            }
            constructBeanSerializerBuilder.m52993a(new C5048a(new BeanProperty.Std(PropertyName.construct(q.getName()), contentType, null, q, PropertyMetadata.STD_OPTIONAL), q, findSerializerFromAnnotation));
        }
        processViews(config, constructBeanSerializerBuilder);
        if (this._factoryConfig.hasSerializerModifiers()) {
            for (AbstractC5051d dVar3 : this._factoryConfig.serializerModifiers()) {
                constructBeanSerializerBuilder = dVar3.m52976a(config, bVar, constructBeanSerializerBuilder);
            }
        }
        try {
            gVar = constructBeanSerializerBuilder.m52980j();
        } catch (RuntimeException e) {
            lVar.reportBadTypeDefinition(bVar, "Failed to construct BeanSerializer for %s: (%s) %s", bVar.m53818a(), e.getClass().getName(), e.getMessage());
        }
        return (gVar != null || !bVar.mo53447f()) ? gVar : constructBeanSerializerBuilder.m52979k();
    }

    protected C5061a constructObjectIdHandler(AbstractC5020l lVar, AbstractC4862b bVar, List<BeanPropertyWriter> list) throws JsonMappingException {
        C4954n e = bVar.mo53448e();
        if (e == null) {
            return null;
        }
        Class<? extends ObjectIdGenerator<?>> d = e.m53409d();
        if (d == ObjectIdGenerators.PropertyGenerator.class) {
            String simpleName = e.m53411b().getSimpleName();
            int size = list.size();
            for (int i = 0; i != size; i++) {
                BeanPropertyWriter beanPropertyWriter = list.get(i);
                if (simpleName.equals(beanPropertyWriter.getName())) {
                    if (i > 0) {
                        list.remove(i);
                        list.add(0, beanPropertyWriter);
                    }
                    return C5061a.m52951a(beanPropertyWriter.getType(), null, new PropertyBasedObjectIdGenerator(e, beanPropertyWriter), e.m53407f());
                }
            }
            throw new IllegalArgumentException("Invalid Object Id definition for " + bVar.m53817b().getName() + ": cannot find property with name '" + simpleName + "'");
        }
        return C5061a.m52951a(lVar.getTypeFactory().findTypeParameters(lVar.constructType(d), ObjectIdGenerator.class)[0], e.m53411b(), lVar.objectIdGeneratorInstance(bVar.mo53449d(), e), e.m53407f());
    }

    protected BeanPropertyWriter constructFilteredBeanWriter(BeanPropertyWriter beanPropertyWriter, Class<?>[] clsArr) {
        return FilteredBeanPropertyWriter.m52959a(beanPropertyWriter, clsArr);
    }

    protected C5054g constructPropertyBuilder(SerializationConfig serializationConfig, AbstractC4862b bVar) {
        return new C5054g(serializationConfig, bVar);
    }

    protected C5050c constructBeanSerializerBuilder(AbstractC4862b bVar) {
        return new C5050c(bVar);
    }

    protected boolean isPotentialBeanType(Class<?> cls) {
        return C5105g.m52804a(cls) == null && !C5105g.m52775c(cls);
    }

    protected List<BeanPropertyWriter> findBeanProperties(AbstractC5020l lVar, AbstractC4862b bVar, C5050c cVar) throws JsonMappingException {
        List<AbstractC4949j> i = bVar.mo53444i();
        SerializationConfig config = lVar.getConfig();
        removeIgnorableTypes(config, bVar, i);
        if (config.isEnabled(MapperFeature.REQUIRE_SETTERS_FOR_GETTERS)) {
            removeSetterlessGetters(config, bVar, i);
        }
        if (i.isEmpty()) {
            return null;
        }
        boolean usesStaticTyping = usesStaticTyping(config, bVar, null);
        C5054g constructPropertyBuilder = constructPropertyBuilder(config, bVar);
        ArrayList arrayList = new ArrayList(i.size());
        for (AbstractC4949j jVar : i) {
            AnnotatedMember u = jVar.m53426u();
            if (!jVar.mo53369B()) {
                AnnotationIntrospector.ReferenceProperty z = jVar.mo53324z();
                if (z == null || !z.m53876d()) {
                    if (u instanceof AnnotatedMethod) {
                        arrayList.add(_constructWriter(lVar, jVar, constructPropertyBuilder, usesStaticTyping, (AnnotatedMethod) u));
                    } else {
                        arrayList.add(_constructWriter(lVar, jVar, constructPropertyBuilder, usesStaticTyping, (AnnotatedField) u));
                    }
                }
            } else if (u != null) {
                cVar.m52994a(u);
            }
        }
        return arrayList;
    }

    protected List<BeanPropertyWriter> filterBeanProperties(SerializationConfig serializationConfig, AbstractC4862b bVar, List<BeanPropertyWriter> list) {
        JsonIgnoreProperties.Value defaultPropertyIgnorals = serializationConfig.getDefaultPropertyIgnorals(bVar.m53817b(), bVar.mo53449d());
        if (defaultPropertyIgnorals != null) {
            Set<String> findIgnoredForSerialization = defaultPropertyIgnorals.findIgnoredForSerialization();
            if (!findIgnoredForSerialization.isEmpty()) {
                Iterator<BeanPropertyWriter> it2 = list.iterator();
                while (it2.hasNext()) {
                    if (findIgnoredForSerialization.contains(it2.next().getName())) {
                        it2.remove();
                    }
                }
            }
        }
        return list;
    }

    protected void processViews(SerializationConfig serializationConfig, C5050c cVar) {
        List<BeanPropertyWriter> c = cVar.m52987c();
        boolean isEnabled = serializationConfig.isEnabled(MapperFeature.DEFAULT_VIEW_INCLUSION);
        int size = c.size();
        BeanPropertyWriter[] beanPropertyWriterArr = new BeanPropertyWriter[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            BeanPropertyWriter beanPropertyWriter = c.get(i2);
            Class<?>[] views = beanPropertyWriter.getViews();
            if (views != null) {
                i++;
                beanPropertyWriterArr[i2] = constructFilteredBeanWriter(beanPropertyWriter, views);
            } else if (isEnabled) {
                beanPropertyWriterArr[i2] = beanPropertyWriter;
            }
        }
        if (!isEnabled || i != 0) {
            cVar.m52989a(beanPropertyWriterArr);
        }
    }

    protected void removeIgnorableTypes(SerializationConfig serializationConfig, AbstractC4862b bVar, List<AbstractC4949j> list) {
        AnnotationIntrospector annotationIntrospector = serializationConfig.getAnnotationIntrospector();
        HashMap hashMap = new HashMap();
        Iterator<AbstractC4949j> it2 = list.iterator();
        while (it2.hasNext()) {
            AbstractC4949j next = it2.next();
            if (next.m53426u() == null) {
                it2.remove();
            } else {
                Class<?> g = next.mo52674g();
                Boolean bool = (Boolean) hashMap.get(g);
                if (bool == null) {
                    bool = serializationConfig.getConfigOverride(g).getIsIgnoredType();
                    if (bool == null && (bool = annotationIntrospector.isIgnorableType(serializationConfig.introspectClassAnnotations(g).mo53449d())) == null) {
                        bool = Boolean.FALSE;
                    }
                    hashMap.put(g, bool);
                }
                if (bool.booleanValue()) {
                    it2.remove();
                }
            }
        }
    }

    protected void removeSetterlessGetters(SerializationConfig serializationConfig, AbstractC4862b bVar, List<AbstractC4949j> list) {
        Iterator<AbstractC4949j> it2 = list.iterator();
        while (it2.hasNext()) {
            AbstractC4949j next = it2.next();
            if (!next.mo53327j() && !next.mo52677d()) {
                it2.remove();
            }
        }
    }

    protected List<BeanPropertyWriter> removeOverlappingTypeIds(AbstractC5020l lVar, AbstractC4862b bVar, C5050c cVar, List<BeanPropertyWriter> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            BeanPropertyWriter beanPropertyWriter = list.get(i);
            AbstractC5004e typeSerializer = beanPropertyWriter.getTypeSerializer();
            if (typeSerializer != null && typeSerializer.mo52903a() == JsonTypeInfo.EnumC4733As.EXTERNAL_PROPERTY) {
                PropertyName construct = PropertyName.construct(typeSerializer.mo52897b());
                Iterator<BeanPropertyWriter> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    BeanPropertyWriter next = it2.next();
                    if (next != beanPropertyWriter && next.wouldConflictWithName(construct)) {
                        beanPropertyWriter.assignTypeSerializer(null);
                        break;
                    }
                }
            }
        }
        return list;
    }

    protected BeanPropertyWriter _constructWriter(AbstractC5020l lVar, AbstractC4949j jVar, C5054g gVar, boolean z, AnnotatedMember annotatedMember) throws JsonMappingException {
        PropertyName a = jVar.mo52689a();
        JavaType type = annotatedMember.getType();
        BeanProperty.Std std = new BeanProperty.Std(a, type, jVar.mo52678c(), annotatedMember, jVar.mo52673h());
        AbstractC4926g<?> findSerializerFromAnnotation = findSerializerFromAnnotation(lVar, annotatedMember);
        if (findSerializerFromAnnotation instanceof AbstractC5057i) {
            ((AbstractC5057i) findSerializerFromAnnotation).resolve(lVar);
        }
        AbstractC4926g<?> handlePrimaryContextualization = lVar.handlePrimaryContextualization(findSerializerFromAnnotation, std);
        AbstractC5004e eVar = null;
        if (type.isContainerType() || type.isReferenceType()) {
            eVar = findPropertyContentTypeSerializer(type, lVar.getConfig(), annotatedMember);
        }
        return gVar.m52964a(lVar, jVar, type, handlePrimaryContextualization, findPropertyTypeSerializer(type, lVar.getConfig(), annotatedMember), eVar, annotatedMember, z);
    }
}
