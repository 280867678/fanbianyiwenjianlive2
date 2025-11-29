package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.annotation.AbstractC4738ab;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import com.fasterxml.jackson.databind.AbstractC4846a;
import com.fasterxml.jackson.databind.AbstractC4862b;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.annotation.AbstractC4856e;
import com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig;
import com.fasterxml.jackson.databind.deser.impl.C4890b;
import com.fasterxml.jackson.databind.deser.impl.FieldProperty;
import com.fasterxml.jackson.databind.deser.impl.MethodProperty;
import com.fasterxml.jackson.databind.deser.impl.ObjectIdReader;
import com.fasterxml.jackson.databind.deser.impl.PropertyBasedObjectIdGenerator;
import com.fasterxml.jackson.databind.deser.impl.SetterlessProperty;
import com.fasterxml.jackson.databind.deser.std.ThrowableDeserializer;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.introspect.AbstractC4949j;
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.C4954n;
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import com.fasterxml.jackson.databind.jsontype.impl.C5015i;
import com.fasterxml.jackson.databind.util.C5105g;
import com.fasterxml.jackson.databind.util.C5120r;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public class BeanDeserializerFactory extends BasicDeserializerFactory implements Serializable {

    /* renamed from: a */
    private static final Class<?>[] f14540a = {Throwable.class};
    public static final BeanDeserializerFactory instance = new BeanDeserializerFactory(new DeserializerFactoryConfig());
    private static final long serialVersionUID = 1;

    public BeanDeserializerFactory(DeserializerFactoryConfig deserializerFactoryConfig) {
        super(deserializerFactoryConfig);
    }

    @Override // com.fasterxml.jackson.databind.deser.BasicDeserializerFactory
    public AbstractC4883g withConfig(DeserializerFactoryConfig deserializerFactoryConfig) {
        if (this._factoryConfig == deserializerFactoryConfig) {
            return this;
        }
        C5105g.m52799a(BeanDeserializerFactory.class, this, "withConfig");
        return new BeanDeserializerFactory(deserializerFactoryConfig);
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4883g
    public AbstractC4869d<Object> createBeanDeserializer(DeserializationContext deserializationContext, JavaType javaType, AbstractC4862b bVar) throws JsonMappingException {
        JavaType materializeAbstractType;
        DeserializationConfig config = deserializationContext.getConfig();
        AbstractC4869d<Object> _findCustomBeanDeserializer = _findCustomBeanDeserializer(javaType, config, bVar);
        if (_findCustomBeanDeserializer != null) {
            return _findCustomBeanDeserializer;
        }
        if (javaType.isThrowable()) {
            return buildThrowableDeserializer(deserializationContext, javaType, bVar);
        }
        if (javaType.isAbstract() && !javaType.isPrimitive() && !javaType.isEnumType() && (materializeAbstractType = materializeAbstractType(deserializationContext, javaType, bVar)) != null) {
            return buildBeanDeserializer(deserializationContext, materializeAbstractType, config.introspect(materializeAbstractType));
        }
        AbstractC4869d<?> findStdDeserializer = findStdDeserializer(deserializationContext, javaType, bVar);
        if (findStdDeserializer != null) {
            return findStdDeserializer;
        }
        if (!isPotentialBeanType(javaType.getRawClass())) {
            return null;
        }
        _validateSubType(deserializationContext, javaType, bVar);
        return buildBeanDeserializer(deserializationContext, javaType, bVar);
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4883g
    public AbstractC4869d<Object> createBuilderBasedDeserializer(DeserializationContext deserializationContext, JavaType javaType, AbstractC4862b bVar, Class<?> cls) throws JsonMappingException {
        return buildBuilderBasedDeserializer(deserializationContext, javaType, deserializationContext.getConfig().introspectForBuilder(deserializationContext.constructType(cls)));
    }

    protected AbstractC4869d<?> findStdDeserializer(DeserializationContext deserializationContext, JavaType javaType, AbstractC4862b bVar) throws JsonMappingException {
        AbstractC4869d<?> findDefaultDeserializer = findDefaultDeserializer(deserializationContext, javaType, bVar);
        if (findDefaultDeserializer != null && this._factoryConfig.hasDeserializerModifiers()) {
            for (AbstractC4876b bVar2 : this._factoryConfig.deserializerModifiers()) {
                findDefaultDeserializer = bVar2.m53748a(deserializationContext.getConfig(), bVar, findDefaultDeserializer);
            }
        }
        return findDefaultDeserializer;
    }

    protected JavaType materializeAbstractType(DeserializationContext deserializationContext, JavaType javaType, AbstractC4862b bVar) throws JsonMappingException {
        for (AbstractC4846a aVar : this._factoryConfig.abstractTypeResolvers()) {
            JavaType resolveAbstractType = aVar.resolveAbstractType(deserializationContext.getConfig(), bVar);
            if (resolveAbstractType != null) {
                return resolveAbstractType;
            }
        }
        return null;
    }

    public AbstractC4869d<Object> buildBeanDeserializer(DeserializationContext deserializationContext, JavaType javaType, AbstractC4862b bVar) throws JsonMappingException {
        AbstractC4869d<?> dVar;
        try {
            AbstractC4908m findValueInstantiator = findValueInstantiator(deserializationContext, bVar);
            C4875a constructBeanDeserializerBuilder = constructBeanDeserializerBuilder(deserializationContext, bVar);
            constructBeanDeserializerBuilder.m53771a(findValueInstantiator);
            addBeanProps(deserializationContext, bVar, constructBeanDeserializerBuilder);
            addObjectIdReader(deserializationContext, bVar, constructBeanDeserializerBuilder);
            addBackReferenceProperties(deserializationContext, bVar, constructBeanDeserializerBuilder);
            addInjectables(deserializationContext, bVar, constructBeanDeserializerBuilder);
            DeserializationConfig config = deserializationContext.getConfig();
            if (this._factoryConfig.hasDeserializerModifiers()) {
                for (AbstractC4876b bVar2 : this._factoryConfig.deserializerModifiers()) {
                    constructBeanDeserializerBuilder = bVar2.m53747a(config, bVar, constructBeanDeserializerBuilder);
                }
            }
            if (!javaType.isAbstract() || findValueInstantiator.canInstantiate()) {
                dVar = constructBeanDeserializerBuilder.m53752h();
            } else {
                dVar = constructBeanDeserializerBuilder.m53751i();
            }
            if (this._factoryConfig.hasDeserializerModifiers()) {
                for (AbstractC4876b bVar3 : this._factoryConfig.deserializerModifiers()) {
                    dVar = bVar3.m53748a(config, bVar, dVar);
                }
            }
            return dVar;
        } catch (IllegalArgumentException e) {
            throw InvalidDefinitionException.from(deserializationContext.getParser(), C5105g.m52760h(e), bVar, (AbstractC4949j) null);
        } catch (NoClassDefFoundError e2) {
            return new C4890b(e2);
        }
    }

    protected AbstractC4869d<Object> buildBuilderBasedDeserializer(DeserializationContext deserializationContext, JavaType javaType, AbstractC4862b bVar) throws JsonMappingException {
        try {
            AbstractC4908m findValueInstantiator = findValueInstantiator(deserializationContext, bVar);
            DeserializationConfig config = deserializationContext.getConfig();
            C4875a constructBeanDeserializerBuilder = constructBeanDeserializerBuilder(deserializationContext, bVar);
            constructBeanDeserializerBuilder.m53771a(findValueInstantiator);
            addBeanProps(deserializationContext, bVar, constructBeanDeserializerBuilder);
            addObjectIdReader(deserializationContext, bVar, constructBeanDeserializerBuilder);
            addBackReferenceProperties(deserializationContext, bVar, constructBeanDeserializerBuilder);
            addInjectables(deserializationContext, bVar, constructBeanDeserializerBuilder);
            AbstractC4856e.C4857a A = bVar.mo53470A();
            String str = A == null ? AbstractC4856e.f14518a : A.f14520a;
            AnnotatedMethod a = bVar.mo53457a(str, null);
            if (a != null && config.canOverrideAccessModifiers()) {
                C5105g.m52788a(a.getMember(), config.isEnabled(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
            }
            constructBeanDeserializerBuilder.m53770a(a, A);
            if (this._factoryConfig.hasDeserializerModifiers()) {
                for (AbstractC4876b bVar2 : this._factoryConfig.deserializerModifiers()) {
                    constructBeanDeserializerBuilder = bVar2.m53747a(config, bVar, constructBeanDeserializerBuilder);
                }
            }
            AbstractC4869d<?> a2 = constructBeanDeserializerBuilder.m53778a(javaType, str);
            if (this._factoryConfig.hasDeserializerModifiers()) {
                for (AbstractC4876b bVar3 : this._factoryConfig.deserializerModifiers()) {
                    a2 = bVar3.m53748a(config, bVar, a2);
                }
            }
            return a2;
        } catch (IllegalArgumentException e) {
            throw InvalidDefinitionException.from(deserializationContext.getParser(), C5105g.m52760h(e), bVar, (AbstractC4949j) null);
        } catch (NoClassDefFoundError e2) {
            return new C4890b(e2);
        }
    }

    protected void addObjectIdReader(DeserializationContext deserializationContext, AbstractC4862b bVar, C4875a aVar) throws JsonMappingException {
        ObjectIdGenerator<?> objectIdGenerator;
        JavaType javaType;
        SettableBeanProperty settableBeanProperty;
        C4954n e = bVar.mo53448e();
        if (e != null) {
            Class<? extends ObjectIdGenerator<?>> d = e.m53409d();
            AbstractC4738ab objectIdResolverInstance = deserializationContext.objectIdResolverInstance(bVar.mo53449d(), e);
            if (d == ObjectIdGenerators.PropertyGenerator.class) {
                PropertyName b = e.m53411b();
                settableBeanProperty = aVar.m53777a(b);
                if (settableBeanProperty != null) {
                    JavaType type = settableBeanProperty.getType();
                    javaType = type;
                    objectIdGenerator = new PropertyBasedObjectIdGenerator(e.m53410c());
                } else {
                    throw new IllegalArgumentException("Invalid Object Id definition for " + bVar.m53817b().getName() + ": cannot find property with name '" + b + "'");
                }
            } else {
                javaType = deserializationContext.getTypeFactory().findTypeParameters(deserializationContext.constructType((Class<?>) d), ObjectIdGenerator.class)[0];
                settableBeanProperty = null;
                objectIdGenerator = deserializationContext.objectIdGeneratorInstance(bVar.mo53449d(), e);
            }
            AbstractC4869d<Object> findRootValueDeserializer = deserializationContext.findRootValueDeserializer(javaType);
            aVar.m53772a(ObjectIdReader.construct(javaType, e.m53411b(), objectIdGenerator, findRootValueDeserializer, settableBeanProperty, objectIdResolverInstance));
        }
    }

    public AbstractC4869d<Object> buildThrowableDeserializer(DeserializationContext deserializationContext, JavaType javaType, AbstractC4862b bVar) throws JsonMappingException {
        SettableBeanProperty constructSettableProperty;
        DeserializationConfig config = deserializationContext.getConfig();
        C4875a constructBeanDeserializerBuilder = constructBeanDeserializerBuilder(deserializationContext, bVar);
        constructBeanDeserializerBuilder.m53771a(findValueInstantiator(deserializationContext, bVar));
        addBeanProps(deserializationContext, bVar, constructBeanDeserializerBuilder);
        AnnotatedMethod a = bVar.mo53457a("initCause", f14540a);
        if (!(a == null || (constructSettableProperty = constructSettableProperty(deserializationContext, bVar, C5120r.m52684a(deserializationContext.getConfig(), a, new PropertyName("cause")), a.getParameterType(0))) == null)) {
            constructBeanDeserializerBuilder.m53773a(constructSettableProperty, true);
        }
        constructBeanDeserializerBuilder.m53769a("localizedMessage");
        constructBeanDeserializerBuilder.m53769a("suppressed");
        if (this._factoryConfig.hasDeserializerModifiers()) {
            for (AbstractC4876b bVar2 : this._factoryConfig.deserializerModifiers()) {
                constructBeanDeserializerBuilder = bVar2.m53747a(config, bVar, constructBeanDeserializerBuilder);
            }
        }
        AbstractC4869d<?> h = constructBeanDeserializerBuilder.m53752h();
        if (h instanceof BeanDeserializer) {
            h = new ThrowableDeserializer((BeanDeserializer) h);
        }
        if (this._factoryConfig.hasDeserializerModifiers()) {
            for (AbstractC4876b bVar3 : this._factoryConfig.deserializerModifiers()) {
                h = bVar3.m53748a(config, bVar, h);
            }
        }
        return h;
    }

    protected C4875a constructBeanDeserializerBuilder(DeserializationContext deserializationContext, AbstractC4862b bVar) {
        return new C4875a(bVar, deserializationContext);
    }

    protected void addBeanProps(DeserializationContext deserializationContext, AbstractC4862b bVar, C4875a aVar) throws JsonMappingException {
        Set<String> set;
        SettableBeanProperty settableBeanProperty;
        CreatorProperty creatorProperty;
        SettableBeanProperty[] fromObjectArguments = bVar.m53818a().isAbstract() ^ true ? aVar.m53758c().getFromObjectArguments(deserializationContext.getConfig()) : null;
        boolean z = fromObjectArguments != null;
        JsonIgnoreProperties.Value defaultPropertyIgnorals = deserializationContext.getConfig().getDefaultPropertyIgnorals(bVar.m53817b(), bVar.mo53449d());
        if (defaultPropertyIgnorals != null) {
            aVar.m53764a(defaultPropertyIgnorals.getIgnoreUnknown());
            set = defaultPropertyIgnorals.findIgnoredForDeserialization();
            for (String str : set) {
                aVar.m53769a(str);
            }
        } else {
            set = Collections.emptySet();
        }
        Set<String> set2 = set;
        AnnotatedMember r = bVar.mo53435r();
        if (r != null) {
            aVar.m53775a(constructAnySetter(deserializationContext, bVar, r));
        } else {
            Set<String> j = bVar.mo53443j();
            if (j != null) {
                for (String str2 : j) {
                    aVar.m53769a(str2);
                }
            }
        }
        boolean z2 = deserializationContext.isEnabled(MapperFeature.USE_GETTERS_AS_SETTERS) && deserializationContext.isEnabled(MapperFeature.AUTO_DETECT_GETTERS);
        List<AbstractC4949j> filterBeanProps = filterBeanProps(deserializationContext, bVar, aVar, bVar.mo53444i(), set2);
        if (this._factoryConfig.hasDeserializerModifiers()) {
            for (AbstractC4876b bVar2 : this._factoryConfig.deserializerModifiers()) {
                filterBeanProps = bVar2.m53746a(deserializationContext.getConfig(), bVar, filterBeanProps);
            }
        }
        for (AbstractC4949j jVar : filterBeanProps) {
            if (jVar.mo52671m()) {
                settableBeanProperty = constructSettableProperty(deserializationContext, bVar, jVar, jVar.mo52667q().getParameterType(0));
            } else if (jVar.mo52670n()) {
                settableBeanProperty = constructSettableProperty(deserializationContext, bVar, jVar, jVar.mo52666r().getType());
            } else {
                AnnotatedMethod p = jVar.mo52668p();
                if (p != null) {
                    if (!z2 || !m53787a(p.getRawType())) {
                        if (!jVar.mo52669o() && jVar.mo52673h().getMergeInfo() != null) {
                            settableBeanProperty = constructSetterlessProperty(deserializationContext, bVar, jVar);
                        }
                    } else if (!aVar.m53760b(jVar.getName())) {
                        settableBeanProperty = constructSetterlessProperty(deserializationContext, bVar, jVar);
                    }
                }
                settableBeanProperty = null;
            }
            if (z && jVar.mo52669o()) {
                String name = jVar.getName();
                if (fromObjectArguments != null) {
                    for (SettableBeanProperty settableBeanProperty2 : fromObjectArguments) {
                        if (name.equals(settableBeanProperty2.getName()) && (settableBeanProperty2 instanceof CreatorProperty)) {
                            creatorProperty = (CreatorProperty) settableBeanProperty2;
                            break;
                        }
                    }
                }
                creatorProperty = null;
                if (creatorProperty == null) {
                    ArrayList arrayList = new ArrayList();
                    for (SettableBeanProperty settableBeanProperty3 : fromObjectArguments) {
                        arrayList.add(settableBeanProperty3.getName());
                    }
                    deserializationContext.reportBadPropertyDefinition(bVar, jVar, "Could not find creator property with name '%s' (known Creator properties: %s)", name, arrayList);
                } else {
                    if (settableBeanProperty != null) {
                        creatorProperty.setFallbackSetter(settableBeanProperty);
                    }
                    Class<?>[] y = jVar.mo53325y();
                    if (y == null) {
                        y = bVar.mo53469B();
                    }
                    creatorProperty.setViews(y);
                    aVar.m53761b(creatorProperty);
                }
            } else if (settableBeanProperty != null) {
                Class<?>[] y2 = jVar.mo53325y();
                if (y2 == null) {
                    y2 = bVar.mo53469B();
                }
                settableBeanProperty.setViews(y2);
                aVar.m53774a(settableBeanProperty);
            }
        }
    }

    /* renamed from: a */
    private boolean m53787a(Class<?> cls) {
        return Collection.class.isAssignableFrom(cls) || Map.class.isAssignableFrom(cls);
    }

    protected List<AbstractC4949j> filterBeanProps(DeserializationContext deserializationContext, AbstractC4862b bVar, C4875a aVar, List<AbstractC4949j> list, Set<String> set) throws JsonMappingException {
        Class<?> g;
        ArrayList arrayList = new ArrayList(Math.max(4, list.size()));
        HashMap hashMap = new HashMap();
        for (AbstractC4949j jVar : list) {
            String name = jVar.getName();
            if (!set.contains(name)) {
                if (jVar.mo52669o() || (g = jVar.mo52674g()) == null || !isIgnorableType(deserializationContext.getConfig(), jVar, g, hashMap)) {
                    arrayList.add(jVar);
                } else {
                    aVar.m53769a(name);
                }
            }
        }
        return arrayList;
    }

    protected void addBackReferenceProperties(DeserializationContext deserializationContext, AbstractC4862b bVar, C4875a aVar) throws JsonMappingException {
        List<AbstractC4949j> k = bVar.mo53442k();
        if (k != null) {
            for (AbstractC4949j jVar : k) {
                aVar.m53768a(jVar.m53428A(), constructSettableProperty(deserializationContext, bVar, jVar, jVar.mo52675f()));
            }
        }
    }

    @Deprecated
    protected void addReferenceProperties(DeserializationContext deserializationContext, AbstractC4862b bVar, C4875a aVar) throws JsonMappingException {
        addBackReferenceProperties(deserializationContext, bVar, aVar);
    }

    protected void addInjectables(DeserializationContext deserializationContext, AbstractC4862b bVar, C4875a aVar) throws JsonMappingException {
        Map<Object, AnnotatedMember> y = bVar.mo53430y();
        if (y != null) {
            for (Map.Entry<Object, AnnotatedMember> entry : y.entrySet()) {
                AnnotatedMember value = entry.getValue();
                aVar.m53776a(PropertyName.construct(value.getName()), value.getType(), bVar.mo53445h(), value, entry.getKey());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected com.fasterxml.jackson.databind.deser.SettableAnyProperty constructAnySetter(com.fasterxml.jackson.databind.DeserializationContext r9, com.fasterxml.jackson.databind.AbstractC4862b r10, com.fasterxml.jackson.databind.introspect.AnnotatedMember r11) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.fasterxml.jackson.databind.introspect.AnnotatedMethod
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L2a
            r10 = r11
            com.fasterxml.jackson.databind.introspect.AnnotatedMethod r10 = (com.fasterxml.jackson.databind.introspect.AnnotatedMethod) r10
            com.fasterxml.jackson.databind.JavaType r0 = r10.getParameterType(r2)
            com.fasterxml.jackson.databind.JavaType r10 = r10.getParameterType(r1)
            com.fasterxml.jackson.databind.JavaType r10 = r8.resolveMemberAndTypeAnnotations(r9, r11, r10)
            com.fasterxml.jackson.databind.BeanProperty$Std r7 = new com.fasterxml.jackson.databind.BeanProperty$Std
            java.lang.String r1 = r11.getName()
            com.fasterxml.jackson.databind.PropertyName r2 = com.fasterxml.jackson.databind.PropertyName.construct(r1)
            r4 = 0
            com.fasterxml.jackson.databind.PropertyMetadata r6 = com.fasterxml.jackson.databind.PropertyMetadata.STD_OPTIONAL
            r1 = r7
            r3 = r10
            r5 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            r10 = r0
            goto L55
        L2a:
            boolean r0 = r11 instanceof com.fasterxml.jackson.databind.introspect.AnnotatedField
            if (r0 == 0) goto L99
            r10 = r11
            com.fasterxml.jackson.databind.introspect.AnnotatedField r10 = (com.fasterxml.jackson.databind.introspect.AnnotatedField) r10
            com.fasterxml.jackson.databind.JavaType r10 = r10.getType()
            com.fasterxml.jackson.databind.JavaType r2 = r8.resolveMemberAndTypeAnnotations(r9, r11, r10)
            com.fasterxml.jackson.databind.JavaType r10 = r2.getKeyType()
            com.fasterxml.jackson.databind.JavaType r6 = r2.getContentType()
            com.fasterxml.jackson.databind.BeanProperty$Std r7 = new com.fasterxml.jackson.databind.BeanProperty$Std
            java.lang.String r0 = r11.getName()
            com.fasterxml.jackson.databind.PropertyName r1 = com.fasterxml.jackson.databind.PropertyName.construct(r0)
            r3 = 0
            com.fasterxml.jackson.databind.PropertyMetadata r5 = com.fasterxml.jackson.databind.PropertyMetadata.STD_OPTIONAL
            r0 = r7
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r3 = r6
            r1 = r7
        L55:
            com.fasterxml.jackson.databind.h r0 = r8.findKeyDeserializerFromAnnotation(r9, r11)
            if (r0 != 0) goto L61
            java.lang.Object r0 = r10.getValueHandler()
            com.fasterxml.jackson.databind.h r0 = (com.fasterxml.jackson.databind.AbstractC4928h) r0
        L61:
            if (r0 != 0) goto L69
            com.fasterxml.jackson.databind.h r10 = r9.findKeyDeserializer(r10, r1)
        L67:
            r4 = r10
            goto L75
        L69:
            boolean r10 = r0 instanceof com.fasterxml.jackson.databind.deser.AbstractC4878d
            if (r10 == 0) goto L74
            com.fasterxml.jackson.databind.deser.d r0 = (com.fasterxml.jackson.databind.deser.AbstractC4878d) r0
            com.fasterxml.jackson.databind.h r10 = r0.m53739a(r9, r1)
            goto L67
        L74:
            r4 = r0
        L75:
            com.fasterxml.jackson.databind.d r10 = r8.findContentDeserializerFromAnnotation(r9, r11)
            if (r10 != 0) goto L81
            java.lang.Object r10 = r3.getValueHandler()
            com.fasterxml.jackson.databind.d r10 = (com.fasterxml.jackson.databind.AbstractC4869d) r10
        L81:
            if (r10 == 0) goto L89
            com.fasterxml.jackson.databind.d r9 = r9.handlePrimaryContextualization(r10, r1, r3)
            r5 = r9
            goto L8a
        L89:
            r5 = r10
        L8a:
            java.lang.Object r9 = r3.getTypeHandler()
            r6 = r9
            com.fasterxml.jackson.databind.jsontype.b r6 = (com.fasterxml.jackson.databind.jsontype.AbstractC5000b) r6
            com.fasterxml.jackson.databind.deser.SettableAnyProperty r9 = new com.fasterxml.jackson.databind.deser.SettableAnyProperty
            r0 = r9
            r2 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r9
        L99:
            com.fasterxml.jackson.databind.JavaType r10 = r10.m53818a()
            java.lang.Object[] r0 = new java.lang.Object[r1]
            java.lang.Class r11 = r11.getClass()
            r0[r2] = r11
            java.lang.String r11 = "Unrecognized mutator type for any setter: %s"
            java.lang.String r11 = java.lang.String.format(r11, r0)
            java.lang.Object r9 = r9.reportBadDefinition(r10, r11)
            com.fasterxml.jackson.databind.deser.SettableAnyProperty r9 = (com.fasterxml.jackson.databind.deser.SettableAnyProperty) r9
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.BeanDeserializerFactory.constructAnySetter(com.fasterxml.jackson.databind.DeserializationContext, com.fasterxml.jackson.databind.b, com.fasterxml.jackson.databind.introspect.AnnotatedMember):com.fasterxml.jackson.databind.deser.SettableAnyProperty");
    }

    protected SettableBeanProperty constructSettableProperty(DeserializationContext deserializationContext, AbstractC4862b bVar, AbstractC4949j jVar, JavaType javaType) throws JsonMappingException {
        SettableBeanProperty settableBeanProperty;
        AnnotatedMember w = jVar.m53424w();
        if (w == null) {
            deserializationContext.reportBadPropertyDefinition(bVar, jVar, "No non-constructor mutator available", new Object[0]);
        }
        JavaType resolveMemberAndTypeAnnotations = resolveMemberAndTypeAnnotations(deserializationContext, w, javaType);
        AbstractC5000b bVar2 = (AbstractC5000b) resolveMemberAndTypeAnnotations.getTypeHandler();
        if (w instanceof AnnotatedMethod) {
            settableBeanProperty = new MethodProperty(jVar, resolveMemberAndTypeAnnotations, bVar2, bVar.mo53445h(), (AnnotatedMethod) w);
        } else {
            settableBeanProperty = new FieldProperty(jVar, resolveMemberAndTypeAnnotations, bVar2, bVar.mo53445h(), (AnnotatedField) w);
        }
        AbstractC4869d<?> findDeserializerFromAnnotation = findDeserializerFromAnnotation(deserializationContext, w);
        if (findDeserializerFromAnnotation == null) {
            findDeserializerFromAnnotation = (AbstractC4869d) resolveMemberAndTypeAnnotations.getValueHandler();
        }
        if (findDeserializerFromAnnotation != null) {
            settableBeanProperty = settableBeanProperty.withValueDeserializer(deserializationContext.handlePrimaryContextualization(findDeserializerFromAnnotation, settableBeanProperty, resolveMemberAndTypeAnnotations));
        }
        AnnotationIntrospector.ReferenceProperty z = jVar.mo53324z();
        if (z != null && z.m53877c()) {
            settableBeanProperty.setManagedReferenceName(z.m53879b());
        }
        C4954n C = jVar.mo53368C();
        if (C != null) {
            settableBeanProperty.setObjectIdInfo(C);
        }
        return settableBeanProperty;
    }

    protected SettableBeanProperty constructSetterlessProperty(DeserializationContext deserializationContext, AbstractC4862b bVar, AbstractC4949j jVar) throws JsonMappingException {
        AnnotatedMethod p = jVar.mo52668p();
        JavaType resolveMemberAndTypeAnnotations = resolveMemberAndTypeAnnotations(deserializationContext, p, p.getType());
        SetterlessProperty setterlessProperty = new SetterlessProperty(jVar, resolveMemberAndTypeAnnotations, (AbstractC5000b) resolveMemberAndTypeAnnotations.getTypeHandler(), bVar.mo53445h(), p);
        AbstractC4869d<?> findDeserializerFromAnnotation = findDeserializerFromAnnotation(deserializationContext, p);
        if (findDeserializerFromAnnotation == null) {
            findDeserializerFromAnnotation = (AbstractC4869d) resolveMemberAndTypeAnnotations.getValueHandler();
        }
        return findDeserializerFromAnnotation != null ? setterlessProperty.withValueDeserializer(deserializationContext.handlePrimaryContextualization(findDeserializerFromAnnotation, setterlessProperty, resolveMemberAndTypeAnnotations)) : setterlessProperty;
    }

    protected boolean isPotentialBeanType(Class<?> cls) {
        String a = C5105g.m52804a(cls);
        if (a != null) {
            throw new IllegalArgumentException("Cannot deserialize Class " + cls.getName() + " (of type " + a + ") as a Bean");
        } else if (!C5105g.m52775c(cls)) {
            String a2 = C5105g.m52798a(cls, true);
            if (a2 == null) {
                return true;
            }
            throw new IllegalArgumentException("Cannot deserialize Class " + cls.getName() + " (of type " + a2 + ") as a Bean");
        } else {
            throw new IllegalArgumentException("Cannot deserialize Proxy class " + cls.getName() + " as a Bean");
        }
    }

    protected boolean isIgnorableType(DeserializationConfig deserializationConfig, AbstractC4949j jVar, Class<?> cls, Map<Class<?>, Boolean> map) {
        Boolean bool;
        Boolean bool2 = map.get(cls);
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        if (cls == String.class || cls.isPrimitive()) {
            bool = Boolean.FALSE;
        } else {
            bool = deserializationConfig.getConfigOverride(cls).getIsIgnoredType();
            if (bool == null) {
                bool = deserializationConfig.getAnnotationIntrospector().isIgnorableType(deserializationConfig.introspectClassAnnotations(cls).mo53449d());
                if (bool == null) {
                    bool = Boolean.FALSE;
                }
            }
        }
        map.put(cls, bool);
        return bool.booleanValue();
    }

    protected void _validateSubType(DeserializationContext deserializationContext, JavaType javaType, AbstractC4862b bVar) throws JsonMappingException {
        C5015i.m53233a().m53232a(deserializationContext, javaType, bVar);
    }
}
