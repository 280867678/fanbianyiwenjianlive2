package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.AbstractC4846a;
import com.fasterxml.jackson.databind.AbstractC4862b;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.AbstractC4920e;
import com.fasterxml.jackson.databind.AbstractC4928h;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.cfg.AbstractC4867c;
import com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig;
import com.fasterxml.jackson.databind.deser.impl.AbstractC4894d;
import com.fasterxml.jackson.databind.deser.impl.C4888a;
import com.fasterxml.jackson.databind.deser.impl.CreatorCollector;
import com.fasterxml.jackson.databind.deser.std.AtomicReferenceDeserializer;
import com.fasterxml.jackson.databind.deser.std.C4918a;
import com.fasterxml.jackson.databind.deser.std.C4919b;
import com.fasterxml.jackson.databind.deser.std.DateDeserializers;
import com.fasterxml.jackson.databind.deser.std.EnumDeserializer;
import com.fasterxml.jackson.databind.deser.std.EnumMapDeserializer;
import com.fasterxml.jackson.databind.deser.std.JsonNodeDeserializer;
import com.fasterxml.jackson.databind.deser.std.MapDeserializer;
import com.fasterxml.jackson.databind.deser.std.MapEntryDeserializer;
import com.fasterxml.jackson.databind.deser.std.NumberDeserializers;
import com.fasterxml.jackson.databind.deser.std.ObjectArrayDeserializer;
import com.fasterxml.jackson.databind.deser.std.PrimitiveArrayDeserializers;
import com.fasterxml.jackson.databind.deser.std.StdKeyDeserializers;
import com.fasterxml.jackson.databind.deser.std.StringArrayDeserializer;
import com.fasterxml.jackson.databind.deser.std.StringDeserializer;
import com.fasterxml.jackson.databind.deser.std.TokenBufferDeserializer;
import com.fasterxml.jackson.databind.deser.std.UntypedObjectDeserializer;
import com.fasterxml.jackson.databind.exc.InvalidDefinitionException;
import com.fasterxml.jackson.databind.ext.OptionalHandlerFactory;
import com.fasterxml.jackson.databind.introspect.AbstractC4937a;
import com.fasterxml.jackson.databind.introspect.AbstractC4949j;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import com.fasterxml.jackson.databind.introspect.AnnotatedWithParams;
import com.fasterxml.jackson.databind.introspect.C4938b;
import com.fasterxml.jackson.databind.introspect.C4948i;
import com.fasterxml.jackson.databind.introspect.C4956p;
import com.fasterxml.jackson.databind.introspect.VisibilityChecker;
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import com.fasterxml.jackson.databind.jsontype.AbstractC5003d;
import com.fasterxml.jackson.databind.jsontype.NamedType;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import com.fasterxml.jackson.databind.type.ReferenceType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.C5105g;
import com.fasterxml.jackson.databind.util.C5108h;
import com.fasterxml.jackson.databind.util.C5120r;
import com.fasterxml.jackson.databind.util.C5122t;
import com.fasterxml.jackson.databind.util.EnumResolver;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public abstract class BasicDeserializerFactory extends AbstractC4883g implements Serializable {
    protected final DeserializerFactoryConfig _factoryConfig;

    /* renamed from: a */
    private static final Class<?> f14529a = Object.class;

    /* renamed from: b */
    private static final Class<?> f14530b = String.class;

    /* renamed from: c */
    private static final Class<?> f14531c = CharSequence.class;

    /* renamed from: d */
    private static final Class<?> f14532d = Iterable.class;

    /* renamed from: e */
    private static final Class<?> f14533e = Map.Entry.class;
    protected static final PropertyName UNWRAPPED_CREATOR_PARAM_NAME = new PropertyName("@JsonUnwrapped");
    static final HashMap<String, Class<? extends Map>> _mapFallbacks = new HashMap<>();
    static final HashMap<String, Class<? extends Collection>> _collectionFallbacks = new HashMap<>();

    protected abstract AbstractC4883g withConfig(DeserializerFactoryConfig deserializerFactoryConfig);

    static {
        _mapFallbacks.put(Map.class.getName(), LinkedHashMap.class);
        _mapFallbacks.put(ConcurrentMap.class.getName(), ConcurrentHashMap.class);
        _mapFallbacks.put(SortedMap.class.getName(), TreeMap.class);
        _mapFallbacks.put(NavigableMap.class.getName(), TreeMap.class);
        _mapFallbacks.put(ConcurrentNavigableMap.class.getName(), ConcurrentSkipListMap.class);
        _collectionFallbacks.put(Collection.class.getName(), ArrayList.class);
        _collectionFallbacks.put(List.class.getName(), ArrayList.class);
        _collectionFallbacks.put(Set.class.getName(), HashSet.class);
        _collectionFallbacks.put(SortedSet.class.getName(), TreeSet.class);
        _collectionFallbacks.put(Queue.class.getName(), LinkedList.class);
        _collectionFallbacks.put("java.util.Deque", LinkedList.class);
        _collectionFallbacks.put("java.util.NavigableSet", TreeSet.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public BasicDeserializerFactory(DeserializerFactoryConfig deserializerFactoryConfig) {
        this._factoryConfig = deserializerFactoryConfig;
    }

    public DeserializerFactoryConfig getFactoryConfig() {
        return this._factoryConfig;
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4883g
    public final AbstractC4883g withAdditionalDeserializers(AbstractC4884h hVar) {
        return withConfig(this._factoryConfig.withAdditionalDeserializers(hVar));
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4883g
    public final AbstractC4883g withAdditionalKeyDeserializers(AbstractC4886i iVar) {
        return withConfig(this._factoryConfig.withAdditionalKeyDeserializers(iVar));
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4883g
    public final AbstractC4883g withDeserializerModifier(AbstractC4876b bVar) {
        return withConfig(this._factoryConfig.withDeserializerModifier(bVar));
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4883g
    public final AbstractC4883g withAbstractTypeResolver(AbstractC4846a aVar) {
        return withConfig(this._factoryConfig.withAbstractTypeResolver(aVar));
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4883g
    public final AbstractC4883g withValueInstantiators(AbstractC4911n nVar) {
        return withConfig(this._factoryConfig.withValueInstantiators(nVar));
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4883g
    public JavaType mapAbstractType(DeserializationConfig deserializationConfig, JavaType javaType) throws JsonMappingException {
        JavaType a;
        while (true) {
            a = m53798a(deserializationConfig, javaType);
            if (a == null) {
                return javaType;
            }
            Class<?> rawClass = javaType.getRawClass();
            Class<?> rawClass2 = a.getRawClass();
            if (rawClass == rawClass2 || !rawClass.isAssignableFrom(rawClass2)) {
                break;
            }
            javaType = a;
        }
        throw new IllegalArgumentException("Invalid abstract type resolution from " + javaType + " to " + a + ": latter is not a subtype of former");
    }

    /* renamed from: a */
    private JavaType m53798a(DeserializationConfig deserializationConfig, JavaType javaType) throws JsonMappingException {
        Class<?> rawClass = javaType.getRawClass();
        if (!this._factoryConfig.hasAbstractTypeResolvers()) {
            return null;
        }
        for (AbstractC4846a aVar : this._factoryConfig.abstractTypeResolvers()) {
            JavaType findTypeMapping = aVar.findTypeMapping(deserializationConfig, javaType);
            if (!(findTypeMapping == null || findTypeMapping.hasRawClass(rawClass))) {
                return findTypeMapping;
            }
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4883g
    public AbstractC4908m findValueInstantiator(DeserializationContext deserializationContext, AbstractC4862b bVar) throws JsonMappingException {
        DeserializationConfig config = deserializationContext.getConfig();
        C4938b d = bVar.mo53449d();
        Object findValueInstantiator = deserializationContext.getAnnotationIntrospector().findValueInstantiator(d);
        AbstractC4908m _valueInstantiatorInstance = findValueInstantiator != null ? _valueInstantiatorInstance(config, d, findValueInstantiator) : null;
        if (_valueInstantiatorInstance == null && (_valueInstantiatorInstance = m53797a(config, bVar)) == null) {
            _valueInstantiatorInstance = _constructDefaultValueInstantiator(deserializationContext, bVar);
        }
        if (this._factoryConfig.hasValueInstantiators()) {
            for (AbstractC4911n nVar : this._factoryConfig.valueInstantiators()) {
                _valueInstantiatorInstance = nVar.findValueInstantiator(config, bVar, _valueInstantiatorInstance);
                if (_valueInstantiatorInstance == null) {
                    deserializationContext.reportBadTypeDefinition(bVar, "Broken registered ValueInstantiators (of type %s): returned null ValueInstantiator", nVar.getClass().getName());
                }
            }
        }
        if (_valueInstantiatorInstance.getIncompleteParameter() == null) {
            return _valueInstantiatorInstance;
        }
        AnnotatedParameter incompleteParameter = _valueInstantiatorInstance.getIncompleteParameter();
        AnnotatedWithParams owner = incompleteParameter.getOwner();
        throw new IllegalArgumentException("Argument #" + incompleteParameter.getIndex() + " of constructor " + owner + " has no property name annotation; must have name when multiple-parameter constructor annotated as Creator");
    }

    /* renamed from: a */
    private AbstractC4908m m53797a(DeserializationConfig deserializationConfig, AbstractC4862b bVar) throws JsonMappingException {
        Class<?> b = bVar.m53817b();
        if (b == JsonLocation.class) {
            return new C4919b();
        }
        if (Collection.class.isAssignableFrom(b)) {
            if (Collections.EMPTY_SET.getClass() == b) {
                return new C5108h(Collections.EMPTY_SET);
            }
            if (Collections.EMPTY_LIST.getClass() == b) {
                return new C5108h(Collections.EMPTY_LIST);
            }
            return null;
        } else if (!Map.class.isAssignableFrom(b) || Collections.EMPTY_MAP.getClass() != b) {
            return null;
        } else {
            return new C5108h(Collections.EMPTY_MAP);
        }
    }

    protected AbstractC4908m _constructDefaultValueInstantiator(DeserializationContext deserializationContext, AbstractC4862b bVar) throws JsonMappingException {
        CreatorCollector creatorCollector = new CreatorCollector(bVar, deserializationContext.getConfig());
        AnnotationIntrospector annotationIntrospector = deserializationContext.getAnnotationIntrospector();
        VisibilityChecker<?> defaultVisibilityChecker = deserializationContext.getConfig().getDefaultVisibilityChecker(bVar.m53817b(), bVar.mo53449d());
        Map<AnnotatedWithParams, AbstractC4949j[]> _findCreatorsFromProperties = _findCreatorsFromProperties(deserializationContext, bVar);
        _addDeserializerFactoryMethods(deserializationContext, bVar, defaultVisibilityChecker, annotationIntrospector, creatorCollector, _findCreatorsFromProperties);
        if (bVar.m53818a().isConcrete()) {
            _addDeserializerConstructors(deserializationContext, bVar, defaultVisibilityChecker, annotationIntrospector, creatorCollector, _findCreatorsFromProperties);
        }
        return creatorCollector.m53700a(deserializationContext);
    }

    protected Map<AnnotatedWithParams, AbstractC4949j[]> _findCreatorsFromProperties(DeserializationContext deserializationContext, AbstractC4862b bVar) throws JsonMappingException {
        Map<AnnotatedWithParams, AbstractC4949j[]> emptyMap = Collections.emptyMap();
        for (AbstractC4949j jVar : bVar.mo53444i()) {
            Iterator<AnnotatedParameter> t = jVar.mo52664t();
            while (t.hasNext()) {
                AnnotatedParameter next = t.next();
                AnnotatedWithParams owner = next.getOwner();
                AbstractC4949j[] jVarArr = emptyMap.get(owner);
                int index = next.getIndex();
                if (jVarArr == null) {
                    if (emptyMap.isEmpty()) {
                        emptyMap = new LinkedHashMap<>();
                    }
                    jVarArr = new AbstractC4949j[owner.getParameterCount()];
                    emptyMap.put(owner, jVarArr);
                } else if (jVarArr[index] != null) {
                    deserializationContext.reportBadTypeDefinition(bVar, "Conflict: parameter #%d of %s bound to more than one property; %s vs %s", Integer.valueOf(index), owner, jVarArr[index], jVar);
                }
                jVarArr[index] = jVar;
            }
        }
        return emptyMap;
    }

    public AbstractC4908m _valueInstantiatorInstance(DeserializationConfig deserializationConfig, AbstractC4937a aVar, Object obj) throws JsonMappingException {
        AbstractC4908m c;
        if (obj == null) {
            return null;
        }
        if (obj instanceof AbstractC4908m) {
            return (AbstractC4908m) obj;
        }
        if (obj instanceof Class) {
            Class<?> cls = (Class) obj;
            if (C5105g.m52765f(cls)) {
                return null;
            }
            if (AbstractC4908m.class.isAssignableFrom(cls)) {
                AbstractC4867c handlerInstantiator = deserializationConfig.getHandlerInstantiator();
                return (handlerInstantiator == null || (c = handlerInstantiator.m53804c(deserializationConfig, aVar, cls)) == null) ? (AbstractC4908m) C5105g.m52781b(cls, deserializationConfig.canOverrideAccessModifiers()) : c;
            }
            throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<ValueInstantiator>");
        }
        throw new IllegalStateException("AnnotationIntrospector returned key deserializer definition of type " + obj.getClass().getName() + "; expected type KeyDeserializer or Class<KeyDeserializer> instead");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01b9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void _addDeserializerConstructors(com.fasterxml.jackson.databind.DeserializationContext r27, com.fasterxml.jackson.databind.AbstractC4862b r28, com.fasterxml.jackson.databind.introspect.VisibilityChecker<?> r29, com.fasterxml.jackson.databind.AnnotationIntrospector r30, com.fasterxml.jackson.databind.deser.impl.CreatorCollector r31, java.util.Map<com.fasterxml.jackson.databind.introspect.AnnotatedWithParams, com.fasterxml.jackson.databind.introspect.AbstractC4949j[]> r32) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            Method dump skipped, instructions count: 535
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.BasicDeserializerFactory._addDeserializerConstructors(com.fasterxml.jackson.databind.DeserializationContext, com.fasterxml.jackson.databind.b, com.fasterxml.jackson.databind.introspect.VisibilityChecker, com.fasterxml.jackson.databind.AnnotationIntrospector, com.fasterxml.jackson.databind.deser.impl.CreatorCollector, java.util.Map):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.fasterxml.jackson.databind.deser.BasicDeserializerFactory$1 */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class C48711 {

        /* renamed from: a */
        static final /* synthetic */ int[] f14534a = new int[JsonCreator.Mode.values().length];

        static {
            try {
                f14534a[JsonCreator.Mode.DELEGATING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14534a[JsonCreator.Mode.PROPERTIES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14534a[JsonCreator.Mode.DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    protected void _addExplicitDelegatingCreator(DeserializationContext deserializationContext, AbstractC4862b bVar, CreatorCollector creatorCollector, C4888a aVar) throws JsonMappingException {
        int b = aVar.m53674b();
        SettableBeanProperty[] settableBeanPropertyArr = new SettableBeanProperty[b];
        int i = -1;
        for (int i2 = 0; i2 < b; i2++) {
            AnnotatedParameter b2 = aVar.m53673b(i2);
            JacksonInject.Value a = aVar.m53676a(i2);
            if (a != null) {
                settableBeanPropertyArr[i2] = constructCreatorProperty(deserializationContext, bVar, null, i2, b2, a);
            } else if (i < 0) {
                i = i2;
            } else {
                deserializationContext.reportBadTypeDefinition(bVar, "More than one argument (#%d and #%d) left as delegating for Creator %s: only one allowed", Integer.valueOf(i), Integer.valueOf(i2), aVar);
            }
        }
        if (i < 0) {
            deserializationContext.reportBadTypeDefinition(bVar, "No argument left as delegating for Creator %s: exactly one required", aVar);
        }
        if (b == 1) {
            _handleSingleArgumentCreator(creatorCollector, aVar.m53677a(), true, true);
            AbstractC4949j c = aVar.m53671c(0);
            if (c != null) {
                ((C4956p) c).m53361K();
                return;
            }
            return;
        }
        creatorCollector.m53693a(aVar.m53677a(), true, settableBeanPropertyArr, i);
    }

    protected void _addExplicitPropertyCreator(DeserializationContext deserializationContext, AbstractC4862b bVar, CreatorCollector creatorCollector, C4888a aVar) throws JsonMappingException {
        int b = aVar.m53674b();
        SettableBeanProperty[] settableBeanPropertyArr = new SettableBeanProperty[b];
        for (int i = 0; i < b; i++) {
            JacksonInject.Value a = aVar.m53676a(i);
            AnnotatedParameter b2 = aVar.m53673b(i);
            PropertyName d = aVar.m53670d(i);
            if (d == null) {
                if (deserializationContext.getAnnotationIntrospector().findUnwrappingNameTransformer(b2) != null) {
                    _reportUnwrappedCreatorProperty(deserializationContext, bVar, b2);
                }
                d = aVar.m53668f(i);
                if (d == null && a == null) {
                    deserializationContext.reportBadTypeDefinition(bVar, "Argument #%d has no property name, is not Injectable: can not use as Creator %s", Integer.valueOf(i), aVar);
                }
            }
            settableBeanPropertyArr[i] = constructCreatorProperty(deserializationContext, bVar, d, i, b2, a);
        }
        creatorCollector.m53694a(aVar.m53677a(), true, settableBeanPropertyArr);
    }

    protected void _addExplicitAnyCreator(DeserializationContext deserializationContext, AbstractC4862b bVar, CreatorCollector creatorCollector, C4888a aVar) throws JsonMappingException {
        if (1 != aVar.m53674b()) {
            int c = aVar.m53672c();
            if (c < 0 || aVar.m53670d(c) != null) {
                _addExplicitPropertyCreator(deserializationContext, bVar, creatorCollector, aVar);
            } else {
                _addExplicitDelegatingCreator(deserializationContext, bVar, creatorCollector, aVar);
            }
        } else {
            AnnotatedParameter b = aVar.m53673b(0);
            JacksonInject.Value a = aVar.m53676a(0);
            PropertyName e = aVar.m53669e(0);
            AbstractC4949j c2 = aVar.m53671c(0);
            boolean z = (e == null && a == null) ? false : true;
            if (!z && c2 != null) {
                e = aVar.m53670d(0);
                z = e != null && c2.mo53326k();
            }
            PropertyName propertyName = e;
            if (z) {
                creatorCollector.m53694a(aVar.m53677a(), true, new SettableBeanProperty[]{constructCreatorProperty(deserializationContext, bVar, propertyName, 0, b, a)});
                return;
            }
            _handleSingleArgumentCreator(creatorCollector, aVar.m53677a(), true, true);
            if (c2 != null) {
                ((C4956p) c2).m53361K();
            }
        }
    }

    /* renamed from: a */
    private boolean m53799a(AnnotationIntrospector annotationIntrospector, AnnotatedWithParams annotatedWithParams, AbstractC4949j jVar) {
        String name;
        if ((jVar == null || !jVar.mo52676e()) && annotationIntrospector.findInjectableValue(annotatedWithParams.getParameter(0)) == null) {
            return jVar != null && (name = jVar.getName()) != null && !name.isEmpty() && jVar.mo53326k();
        }
        return true;
    }

    /* renamed from: a */
    private void m53795a(DeserializationContext deserializationContext, AbstractC4862b bVar, VisibilityChecker<?> visibilityChecker, AnnotationIntrospector annotationIntrospector, CreatorCollector creatorCollector, List<AnnotatedWithParams> list) throws JsonMappingException {
        int i;
        Iterator<AnnotatedWithParams> it2 = list.iterator();
        AnnotatedWithParams annotatedWithParams = null;
        AnnotatedWithParams annotatedWithParams2 = null;
        SettableBeanProperty[] settableBeanPropertyArr = null;
        while (true) {
            if (!it2.hasNext()) {
                annotatedWithParams = annotatedWithParams2;
                break;
            }
            AnnotatedWithParams next = it2.next();
            if (visibilityChecker.isCreatorVisible(next)) {
                int parameterCount = next.getParameterCount();
                SettableBeanProperty[] settableBeanPropertyArr2 = new SettableBeanProperty[parameterCount];
                int i2 = 0;
                while (true) {
                    if (i2 < parameterCount) {
                        AnnotatedParameter parameter = next.getParameter(i2);
                        PropertyName a = m53794a(parameter, annotationIntrospector);
                        if (a != null && !a.isEmpty()) {
                            settableBeanPropertyArr2[i2] = constructCreatorProperty(deserializationContext, bVar, a, parameter.getIndex(), parameter, null);
                            i2++;
                        }
                    } else if (annotatedWithParams2 != null) {
                        break;
                    } else {
                        annotatedWithParams2 = next;
                        settableBeanPropertyArr = settableBeanPropertyArr2;
                    }
                }
            }
        }
        if (annotatedWithParams != null) {
            creatorCollector.m53694a(annotatedWithParams, false, settableBeanPropertyArr);
            C4948i iVar = (C4948i) bVar;
            for (SettableBeanProperty settableBeanProperty : settableBeanPropertyArr) {
                PropertyName fullName = settableBeanProperty.getFullName();
                if (!iVar.m53465a(fullName)) {
                    iVar.m53461a((AbstractC4949j) C5120r.m52684a(deserializationContext.getConfig(), settableBeanProperty.getMember(), fullName));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0, types: [com.fasterxml.jackson.databind.introspect.j] */
    /* JADX WARN: Type inference failed for: r20v5 */
    protected void _addDeserializerFactoryMethods(DeserializationContext deserializationContext, AbstractC4862b bVar, VisibilityChecker<?> visibilityChecker, AnnotationIntrospector annotationIntrospector, CreatorCollector creatorCollector, Map<AnnotatedWithParams, AbstractC4949j[]> map) throws JsonMappingException {
        AnnotatedParameter annotatedParameter;
        int i;
        AnnotatedParameter annotatedParameter2;
        int i2;
        SettableBeanProperty[] settableBeanPropertyArr;
        int i3;
        AnnotatedWithParams annotatedWithParams;
        VisibilityChecker<?> visibilityChecker2 = visibilityChecker;
        Map<AnnotatedWithParams, AbstractC4949j[]> map2 = map;
        LinkedList<C4888a> linkedList = new LinkedList();
        Iterator<AnnotatedMethod> it2 = bVar.mo53439n().iterator();
        int i4 = 0;
        while (true) {
            annotatedParameter = null;
            i = 1;
            if (!it2.hasNext()) {
                break;
            }
            AnnotatedMethod next = it2.next();
            JsonCreator.Mode findCreatorAnnotation = annotationIntrospector.findCreatorAnnotation(deserializationContext.getConfig(), next);
            int parameterCount = next.getParameterCount();
            if (findCreatorAnnotation == null) {
                if (parameterCount == 1 && visibilityChecker2.isCreatorVisible(next)) {
                    linkedList.add(C4888a.m53675a(annotationIntrospector, next, null));
                }
            } else if (findCreatorAnnotation != JsonCreator.Mode.DISABLED) {
                if (parameterCount == 0) {
                    creatorCollector.m53697a((AnnotatedWithParams) next);
                } else {
                    int i5 = C48711.f14534a[findCreatorAnnotation.ordinal()];
                    if (i5 == 1) {
                        _addExplicitDelegatingCreator(deserializationContext, bVar, creatorCollector, C4888a.m53675a(annotationIntrospector, next, null));
                    } else if (i5 != 2) {
                        _addExplicitAnyCreator(deserializationContext, bVar, creatorCollector, C4888a.m53675a(annotationIntrospector, next, map2.get(next)));
                    } else {
                        _addExplicitPropertyCreator(deserializationContext, bVar, creatorCollector, C4888a.m53675a(annotationIntrospector, next, map2.get(next)));
                    }
                    i4++;
                }
            }
        }
        if (i4 <= 0) {
            for (C4888a aVar : linkedList) {
                int b = aVar.m53674b();
                AnnotatedWithParams a = aVar.m53677a();
                AbstractC4949j[] jVarArr = map2.get(a);
                if (b == i) {
                    AbstractC4949j c = aVar.m53671c(0);
                    if (!m53799a(annotationIntrospector, a, c)) {
                        _handleSingleArgumentCreator(creatorCollector, a, false, visibilityChecker2.isCreatorVisible(a));
                        if (c != null) {
                            ((C4956p) c).m53361K();
                        }
                    } else {
                        SettableBeanProperty[] settableBeanPropertyArr2 = new SettableBeanProperty[b];
                        AnnotatedParameter annotatedParameter3 = annotatedParameter;
                        int i6 = 0;
                        int i7 = 0;
                        int i8 = 0;
                        while (i6 < b) {
                            AnnotatedParameter parameter = a.getParameter(i6);
                            AbstractC4949j jVar = jVarArr == null ? annotatedParameter : jVarArr[i6];
                            JacksonInject.Value findInjectableValue = annotationIntrospector.findInjectableValue(parameter);
                            PropertyName a2 = jVar == 0 ? annotatedParameter : jVar.mo52689a();
                            if (jVar == 0 || !jVar.mo52676e()) {
                                i2 = i6;
                                settableBeanPropertyArr = settableBeanPropertyArr2;
                                annotatedWithParams = a;
                                i3 = b;
                                annotatedParameter2 = annotatedParameter;
                                if (findInjectableValue != null) {
                                    i8++;
                                    settableBeanPropertyArr[i2] = constructCreatorProperty(deserializationContext, bVar, a2, i2, parameter, findInjectableValue);
                                } else if (annotationIntrospector.findUnwrappingNameTransformer(parameter) != null) {
                                    _reportUnwrappedCreatorProperty(deserializationContext, bVar, parameter);
                                } else if (annotatedParameter3 == null) {
                                    annotatedParameter3 = parameter;
                                }
                            } else {
                                i7++;
                                i2 = i6;
                                settableBeanPropertyArr = settableBeanPropertyArr2;
                                annotatedWithParams = a;
                                i3 = b;
                                annotatedParameter2 = annotatedParameter;
                                settableBeanPropertyArr[i2] = constructCreatorProperty(deserializationContext, bVar, a2, i2, parameter, findInjectableValue);
                            }
                            i6 = i2 + 1;
                            a = annotatedWithParams;
                            b = i3;
                            settableBeanPropertyArr2 = settableBeanPropertyArr;
                            annotatedParameter = annotatedParameter2;
                        }
                        SettableBeanProperty[] settableBeanPropertyArr3 = settableBeanPropertyArr2;
                        AnnotatedWithParams annotatedWithParams2 = a;
                        int i9 = b;
                        annotatedParameter = annotatedParameter;
                        int i10 = i7 + 0;
                        if (i7 > 0 || i8 > 0) {
                            if (i10 + i8 == i9) {
                                creatorCollector.m53694a(annotatedWithParams2, false, settableBeanPropertyArr3);
                            } else if (i7 == 0 && i8 + 1 == i9) {
                                creatorCollector.m53693a(annotatedWithParams2, false, settableBeanPropertyArr3, 0);
                            } else {
                                deserializationContext.reportBadTypeDefinition(bVar, "Argument #%d of factory method %s has no property name annotation; must have name when multiple-parameter constructor annotated as Creator", Integer.valueOf(annotatedParameter3.getIndex()), annotatedWithParams2);
                                visibilityChecker2 = visibilityChecker;
                                map2 = map;
                                i = 1;
                            }
                        }
                        visibilityChecker2 = visibilityChecker;
                        map2 = map;
                        i = 1;
                    }
                }
            }
        }
    }

    protected boolean _handleSingleArgumentCreator(CreatorCollector creatorCollector, AnnotatedWithParams annotatedWithParams, boolean z, boolean z2) {
        Class<?> rawParameterType = annotatedWithParams.getRawParameterType(0);
        if (rawParameterType == String.class || rawParameterType == f14531c) {
            if (z || z2) {
                creatorCollector.m53695a(annotatedWithParams, z);
            }
            return true;
        } else if (rawParameterType == Integer.TYPE || rawParameterType == Integer.class) {
            if (z || z2) {
                creatorCollector.m53690b(annotatedWithParams, z);
            }
            return true;
        } else if (rawParameterType == Long.TYPE || rawParameterType == Long.class) {
            if (z || z2) {
                creatorCollector.m53688c(annotatedWithParams, z);
            }
            return true;
        } else if (rawParameterType == Double.TYPE || rawParameterType == Double.class) {
            if (z || z2) {
                creatorCollector.m53687d(annotatedWithParams, z);
            }
            return true;
        } else if (rawParameterType == Boolean.TYPE || rawParameterType == Boolean.class) {
            if (z || z2) {
                creatorCollector.m53686e(annotatedWithParams, z);
            }
            return true;
        } else if (!z) {
            return false;
        } else {
            creatorCollector.m53693a(annotatedWithParams, z, null, 0);
            return true;
        }
    }

    protected void _reportUnwrappedCreatorProperty(DeserializationContext deserializationContext, AbstractC4862b bVar, AnnotatedParameter annotatedParameter) throws JsonMappingException {
        deserializationContext.reportBadDefinition(bVar.m53818a(), String.format("Cannot define Creator parameter %d as `@JsonUnwrapped`: combination not yet supported", Integer.valueOf(annotatedParameter.getIndex())));
    }

    protected SettableBeanProperty constructCreatorProperty(DeserializationContext deserializationContext, AbstractC4862b bVar, PropertyName propertyName, int i, AnnotatedParameter annotatedParameter, JacksonInject.Value value) throws JsonMappingException {
        PropertyMetadata propertyMetadata;
        DeserializationConfig config = deserializationContext.getConfig();
        AnnotationIntrospector annotationIntrospector = deserializationContext.getAnnotationIntrospector();
        if (annotationIntrospector == null) {
            propertyMetadata = PropertyMetadata.STD_REQUIRED_OR_OPTIONAL;
        } else {
            propertyMetadata = PropertyMetadata.construct(annotationIntrospector.hasRequiredMarker(annotatedParameter), annotationIntrospector.findPropertyDescription(annotatedParameter), annotationIntrospector.findPropertyIndex(annotatedParameter), annotationIntrospector.findPropertyDefaultValue(annotatedParameter));
        }
        PropertyMetadata propertyMetadata2 = propertyMetadata;
        JavaType resolveMemberAndTypeAnnotations = resolveMemberAndTypeAnnotations(deserializationContext, annotatedParameter, annotatedParameter.getType());
        BeanProperty.Std std = new BeanProperty.Std(propertyName, resolveMemberAndTypeAnnotations, annotationIntrospector.findWrapperName(annotatedParameter), annotatedParameter, propertyMetadata2);
        AbstractC5000b bVar2 = (AbstractC5000b) resolveMemberAndTypeAnnotations.getTypeHandler();
        if (bVar2 == null) {
            bVar2 = findTypeDeserializer(config, resolveMemberAndTypeAnnotations);
        }
        CreatorProperty creatorProperty = new CreatorProperty(propertyName, resolveMemberAndTypeAnnotations, std.getWrapperName(), bVar2, bVar.mo53445h(), annotatedParameter, i, value == null ? null : value.getId(), propertyMetadata2);
        AbstractC4869d<?> findDeserializerFromAnnotation = findDeserializerFromAnnotation(deserializationContext, annotatedParameter);
        if (findDeserializerFromAnnotation == null) {
            findDeserializerFromAnnotation = (AbstractC4869d) resolveMemberAndTypeAnnotations.getValueHandler();
        }
        return findDeserializerFromAnnotation != null ? creatorProperty.withValueDeserializer(deserializationContext.handlePrimaryContextualization(findDeserializerFromAnnotation, creatorProperty, resolveMemberAndTypeAnnotations)) : creatorProperty;
    }

    /* renamed from: a */
    private PropertyName m53794a(AnnotatedParameter annotatedParameter, AnnotationIntrospector annotationIntrospector) {
        if (annotatedParameter == null || annotationIntrospector == null) {
            return null;
        }
        PropertyName findNameForDeserialization = annotationIntrospector.findNameForDeserialization(annotatedParameter);
        if (findNameForDeserialization != null) {
            return findNameForDeserialization;
        }
        String findImplicitPropertyName = annotationIntrospector.findImplicitPropertyName(annotatedParameter);
        if (findImplicitPropertyName == null || findImplicitPropertyName.isEmpty()) {
            return null;
        }
        return PropertyName.construct(findImplicitPropertyName);
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4883g
    public AbstractC4869d<?> createArrayDeserializer(DeserializationContext deserializationContext, ArrayType arrayType, AbstractC4862b bVar) throws JsonMappingException {
        DeserializationConfig config = deserializationContext.getConfig();
        JavaType contentType = arrayType.getContentType();
        AbstractC4869d<?> dVar = (AbstractC4869d) contentType.getValueHandler();
        AbstractC5000b bVar2 = (AbstractC5000b) contentType.getTypeHandler();
        if (bVar2 == null) {
            bVar2 = findTypeDeserializer(config, contentType);
        }
        AbstractC5000b bVar3 = bVar2;
        AbstractC4869d<?> _findCustomArrayDeserializer = _findCustomArrayDeserializer(arrayType, config, bVar, bVar3, dVar);
        if (_findCustomArrayDeserializer == null) {
            if (dVar == null) {
                Class<?> rawClass = contentType.getRawClass();
                if (contentType.isPrimitive()) {
                    return PrimitiveArrayDeserializers.forType(rawClass);
                }
                if (rawClass == String.class) {
                    return StringArrayDeserializer.instance;
                }
            }
            _findCustomArrayDeserializer = new ObjectArrayDeserializer(arrayType, dVar, bVar3);
        }
        if (this._factoryConfig.hasDeserializerModifiers()) {
            for (AbstractC4876b bVar4 : this._factoryConfig.deserializerModifiers()) {
                _findCustomArrayDeserializer = bVar4.m53745a(config, arrayType, bVar, _findCustomArrayDeserializer);
            }
        }
        return _findCustomArrayDeserializer;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00b4  */
    @Override // com.fasterxml.jackson.databind.deser.AbstractC4883g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.fasterxml.jackson.databind.AbstractC4869d<?> createCollectionDeserializer(com.fasterxml.jackson.databind.DeserializationContext r11, com.fasterxml.jackson.databind.type.CollectionType r12, com.fasterxml.jackson.databind.AbstractC4862b r13) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r10 = this;
            com.fasterxml.jackson.databind.JavaType r0 = r12.getContentType()
            java.lang.Object r1 = r0.getValueHandler()
            com.fasterxml.jackson.databind.d r1 = (com.fasterxml.jackson.databind.AbstractC4869d) r1
            com.fasterxml.jackson.databind.DeserializationConfig r8 = r11.getConfig()
            java.lang.Object r2 = r0.getTypeHandler()
            com.fasterxml.jackson.databind.jsontype.b r2 = (com.fasterxml.jackson.databind.jsontype.AbstractC5000b) r2
            if (r2 != 0) goto L1a
            com.fasterxml.jackson.databind.jsontype.b r2 = r10.findTypeDeserializer(r8, r0)
        L1a:
            r9 = r2
            r2 = r10
            r3 = r12
            r4 = r8
            r5 = r13
            r6 = r9
            r7 = r1
            com.fasterxml.jackson.databind.d r2 = r2._findCustomCollectionDeserializer(r3, r4, r5, r6, r7)
            if (r2 != 0) goto L3b
            java.lang.Class r3 = r12.getRawClass()
            if (r1 != 0) goto L3b
            java.lang.Class<java.util.EnumSet> r4 = java.util.EnumSet.class
            boolean r3 = r4.isAssignableFrom(r3)
            if (r3 == 0) goto L3b
            com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer r2 = new com.fasterxml.jackson.databind.deser.std.EnumSetDeserializer
            r3 = 0
            r2.<init>(r0, r3)
        L3b:
            if (r2 != 0) goto Lab
            boolean r3 = r12.isInterface()
            if (r3 != 0) goto L49
            boolean r3 = r12.isAbstract()
            if (r3 == 0) goto L76
        L49:
            com.fasterxml.jackson.databind.type.CollectionType r3 = r10._mapAbstractCollectionType(r12, r8)
            if (r3 != 0) goto L71
            java.lang.Object r2 = r12.getTypeHandler()
            if (r2 == 0) goto L5a
            com.fasterxml.jackson.databind.deser.AbstractDeserializer r2 = com.fasterxml.jackson.databind.deser.AbstractDeserializer.constructForNonPOJO(r13)
            goto L76
        L5a:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r0 = "Cannot find a deserializer for non-concrete Collection type "
            r13.append(r0)
            r13.append(r12)
            java.lang.String r12 = r13.toString()
            r11.<init>(r12)
            throw r11
        L71:
            com.fasterxml.jackson.databind.b r13 = r8.introspectForCreation(r3)
            r12 = r3
        L76:
            if (r2 != 0) goto Lab
            com.fasterxml.jackson.databind.deser.m r2 = r10.findValueInstantiator(r11, r13)
            boolean r3 = r2.canCreateUsingDefault()
            if (r3 != 0) goto L97
            java.lang.Class<java.util.concurrent.ArrayBlockingQueue> r3 = java.util.concurrent.ArrayBlockingQueue.class
            boolean r3 = r12.hasRawClass(r3)
            if (r3 == 0) goto L90
            com.fasterxml.jackson.databind.deser.std.ArrayBlockingQueueDeserializer r11 = new com.fasterxml.jackson.databind.deser.std.ArrayBlockingQueueDeserializer
            r11.<init>(r12, r1, r9, r2)
            return r11
        L90:
            com.fasterxml.jackson.databind.d r11 = com.fasterxml.jackson.databind.deser.impl.AbstractC4894d.m53645a(r11, r12)
            if (r11 == 0) goto L97
            return r11
        L97:
            java.lang.Class<java.lang.String> r11 = java.lang.String.class
            boolean r11 = r0.hasRawClass(r11)
            if (r11 == 0) goto La5
            com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer r11 = new com.fasterxml.jackson.databind.deser.std.StringCollectionDeserializer
            r11.<init>(r12, r1, r2)
            goto Lac
        La5:
            com.fasterxml.jackson.databind.deser.std.CollectionDeserializer r11 = new com.fasterxml.jackson.databind.deser.std.CollectionDeserializer
            r11.<init>(r12, r1, r9, r2)
            goto Lac
        Lab:
            r11 = r2
        Lac:
            com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig r0 = r10._factoryConfig
            boolean r0 = r0.hasDeserializerModifiers()
            if (r0 == 0) goto Lcf
            com.fasterxml.jackson.databind.cfg.DeserializerFactoryConfig r0 = r10._factoryConfig
            java.lang.Iterable r0 = r0.deserializerModifiers()
            java.util.Iterator r0 = r0.iterator()
        Lbe:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lcf
            java.lang.Object r1 = r0.next()
            com.fasterxml.jackson.databind.deser.b r1 = (com.fasterxml.jackson.databind.deser.AbstractC4876b) r1
            com.fasterxml.jackson.databind.d r11 = r1.m53743a(r8, r12, r13, r11)
            goto Lbe
        Lcf:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.BasicDeserializerFactory.createCollectionDeserializer(com.fasterxml.jackson.databind.DeserializationContext, com.fasterxml.jackson.databind.type.CollectionType, com.fasterxml.jackson.databind.b):com.fasterxml.jackson.databind.d");
    }

    protected CollectionType _mapAbstractCollectionType(JavaType javaType, DeserializationConfig deserializationConfig) {
        Class<? extends Collection> cls = _collectionFallbacks.get(javaType.getRawClass().getName());
        if (cls == null) {
            return null;
        }
        return (CollectionType) deserializationConfig.constructSpecializedType(javaType, cls);
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4883g
    public AbstractC4869d<?> createCollectionLikeDeserializer(DeserializationContext deserializationContext, CollectionLikeType collectionLikeType, AbstractC4862b bVar) throws JsonMappingException {
        JavaType contentType = collectionLikeType.getContentType();
        AbstractC4869d<?> dVar = (AbstractC4869d) contentType.getValueHandler();
        DeserializationConfig config = deserializationContext.getConfig();
        AbstractC5000b bVar2 = (AbstractC5000b) contentType.getTypeHandler();
        AbstractC4869d<?> _findCustomCollectionLikeDeserializer = _findCustomCollectionLikeDeserializer(collectionLikeType, config, bVar, bVar2 == null ? findTypeDeserializer(config, contentType) : bVar2, dVar);
        if (_findCustomCollectionLikeDeserializer != null && this._factoryConfig.hasDeserializerModifiers()) {
            for (AbstractC4876b bVar3 : this._factoryConfig.deserializerModifiers()) {
                _findCustomCollectionLikeDeserializer = bVar3.m53744a(config, collectionLikeType, bVar, _findCustomCollectionLikeDeserializer);
            }
        }
        return _findCustomCollectionLikeDeserializer;
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4883g
    public AbstractC4869d<?> createMapDeserializer(DeserializationContext deserializationContext, MapType mapType, AbstractC4862b bVar) throws JsonMappingException {
        AbstractC4862b bVar2;
        MapType mapType2;
        AbstractC4869d<?> dVar;
        AbstractC4908m mVar;
        MapType mapType3 = mapType;
        DeserializationConfig config = deserializationContext.getConfig();
        JavaType keyType = mapType.getKeyType();
        JavaType contentType = mapType.getContentType();
        AbstractC4869d dVar2 = (AbstractC4869d) contentType.getValueHandler();
        AbstractC4928h hVar = (AbstractC4928h) keyType.getValueHandler();
        AbstractC5000b bVar3 = (AbstractC5000b) contentType.getTypeHandler();
        AbstractC5000b findTypeDeserializer = bVar3 == null ? findTypeDeserializer(config, contentType) : bVar3;
        AbstractC4869d<?> _findCustomMapDeserializer = _findCustomMapDeserializer(mapType, config, bVar, hVar, findTypeDeserializer, dVar2);
        if (_findCustomMapDeserializer == null) {
            Class<?> rawClass = mapType.getRawClass();
            Set<String> set = null;
            if (EnumMap.class.isAssignableFrom(rawClass)) {
                if (rawClass == EnumMap.class) {
                    bVar2 = bVar;
                    mVar = null;
                } else {
                    bVar2 = bVar;
                    mVar = findValueInstantiator(deserializationContext, bVar2);
                }
                Class<?> rawClass2 = keyType.getRawClass();
                if (rawClass2 == null || !rawClass2.isEnum()) {
                    throw new IllegalArgumentException("Cannot construct EnumMap; generic (key) type not available");
                }
                _findCustomMapDeserializer = new EnumMapDeserializer(mapType, mVar, null, dVar2, findTypeDeserializer, null);
            } else {
                bVar2 = bVar;
            }
            if (_findCustomMapDeserializer == null) {
                if (mapType.isInterface() || mapType.isAbstract()) {
                    Class<? extends Map> cls = _mapFallbacks.get(rawClass.getName());
                    if (cls != null) {
                        mapType2 = (MapType) config.constructSpecializedType(mapType3, cls);
                        bVar2 = config.introspectForCreation(mapType2);
                    } else if (mapType.getTypeHandler() != null) {
                        _findCustomMapDeserializer = AbstractDeserializer.constructForNonPOJO(bVar);
                        mapType2 = mapType3;
                    } else {
                        throw new IllegalArgumentException("Cannot find a deserializer for non-concrete Map type " + mapType3);
                    }
                    mapType3 = mapType2;
                    dVar = _findCustomMapDeserializer;
                } else {
                    AbstractC4869d<?> b = AbstractC4894d.m53644b(deserializationContext, mapType);
                    dVar = b;
                    if (b != null) {
                        return b;
                    }
                }
                AbstractC4862b bVar4 = bVar2;
                _findCustomMapDeserializer = dVar;
                if (dVar == null) {
                    MapDeserializer mapDeserializer = new MapDeserializer(mapType3, findValueInstantiator(deserializationContext, bVar4), hVar, dVar2, findTypeDeserializer);
                    JsonIgnoreProperties.Value defaultPropertyIgnorals = config.getDefaultPropertyIgnorals(Map.class, bVar4.mo53449d());
                    if (defaultPropertyIgnorals != null) {
                        set = defaultPropertyIgnorals.findIgnoredForDeserialization();
                    }
                    mapDeserializer.setIgnorableProperties(set);
                    _findCustomMapDeserializer = mapDeserializer;
                }
                bVar2 = bVar4;
            }
        } else {
            bVar2 = bVar;
        }
        if (this._factoryConfig.hasDeserializerModifiers()) {
            for (AbstractC4876b bVar5 : this._factoryConfig.deserializerModifiers()) {
                _findCustomMapDeserializer = bVar5.m53741a(config, mapType3, bVar2, _findCustomMapDeserializer);
            }
        }
        return _findCustomMapDeserializer;
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4883g
    public AbstractC4869d<?> createMapLikeDeserializer(DeserializationContext deserializationContext, MapLikeType mapLikeType, AbstractC4862b bVar) throws JsonMappingException {
        JavaType keyType = mapLikeType.getKeyType();
        JavaType contentType = mapLikeType.getContentType();
        DeserializationConfig config = deserializationContext.getConfig();
        AbstractC4869d<?> dVar = (AbstractC4869d) contentType.getValueHandler();
        AbstractC4928h hVar = (AbstractC4928h) keyType.getValueHandler();
        AbstractC5000b bVar2 = (AbstractC5000b) contentType.getTypeHandler();
        if (bVar2 == null) {
            bVar2 = findTypeDeserializer(config, contentType);
        }
        AbstractC4869d<?> _findCustomMapLikeDeserializer = _findCustomMapLikeDeserializer(mapLikeType, config, bVar, hVar, bVar2, dVar);
        if (_findCustomMapLikeDeserializer != null && this._factoryConfig.hasDeserializerModifiers()) {
            for (AbstractC4876b bVar3 : this._factoryConfig.deserializerModifiers()) {
                _findCustomMapLikeDeserializer = bVar3.m53742a(config, mapLikeType, bVar, _findCustomMapLikeDeserializer);
            }
        }
        return _findCustomMapLikeDeserializer;
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4883g
    public AbstractC4869d<?> createEnumDeserializer(DeserializationContext deserializationContext, JavaType javaType, AbstractC4862b bVar) throws JsonMappingException {
        AbstractC4869d<?> deserializerForNoArgsCreator;
        DeserializationConfig config = deserializationContext.getConfig();
        Class<?> rawClass = javaType.getRawClass();
        AbstractC4869d<?> _findCustomEnumDeserializer = _findCustomEnumDeserializer(rawClass, config, bVar);
        if (_findCustomEnumDeserializer == null) {
            AbstractC4908m _constructDefaultValueInstantiator = _constructDefaultValueInstantiator(deserializationContext, bVar);
            SettableBeanProperty[] fromObjectArguments = _constructDefaultValueInstantiator == null ? null : _constructDefaultValueInstantiator.getFromObjectArguments(deserializationContext.getConfig());
            for (AnnotatedMethod annotatedMethod : bVar.mo53439n()) {
                if (_hasCreatorAnnotation(deserializationContext, annotatedMethod)) {
                    if (annotatedMethod.getParameterCount() == 0) {
                        deserializerForNoArgsCreator = EnumDeserializer.deserializerForNoArgsCreator(config, rawClass, annotatedMethod);
                    } else if (annotatedMethod.getRawReturnType().isAssignableFrom(rawClass)) {
                        deserializerForNoArgsCreator = EnumDeserializer.deserializerForCreator(config, rawClass, annotatedMethod, _constructDefaultValueInstantiator, fromObjectArguments);
                    }
                    _findCustomEnumDeserializer = deserializerForNoArgsCreator;
                    break;
                }
            }
            if (_findCustomEnumDeserializer == null) {
                _findCustomEnumDeserializer = new EnumDeserializer(constructEnumResolver(rawClass, config, bVar.mo53437p()), Boolean.valueOf(config.isEnabled(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS)));
            }
        }
        if (this._factoryConfig.hasDeserializerModifiers()) {
            for (AbstractC4876b bVar2 : this._factoryConfig.deserializerModifiers()) {
                _findCustomEnumDeserializer = bVar2.m53750a(config, javaType, bVar, _findCustomEnumDeserializer);
            }
        }
        return _findCustomEnumDeserializer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fasterxml.jackson.databind.deser.AbstractC4883g
    public AbstractC4869d<?> createTreeDeserializer(DeserializationConfig deserializationConfig, JavaType javaType, AbstractC4862b bVar) throws JsonMappingException {
        Class<?> rawClass = javaType.getRawClass();
        AbstractC4869d<?> _findCustomTreeNodeDeserializer = _findCustomTreeNodeDeserializer(rawClass, deserializationConfig, bVar);
        return _findCustomTreeNodeDeserializer != null ? _findCustomTreeNodeDeserializer : JsonNodeDeserializer.getDeserializer(rawClass);
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4883g
    public AbstractC4869d<?> createReferenceDeserializer(DeserializationContext deserializationContext, ReferenceType referenceType, AbstractC4862b bVar) throws JsonMappingException {
        JavaType contentType = referenceType.getContentType();
        AbstractC4869d<?> dVar = (AbstractC4869d) contentType.getValueHandler();
        DeserializationConfig config = deserializationContext.getConfig();
        AbstractC5000b bVar2 = (AbstractC5000b) contentType.getTypeHandler();
        AbstractC5000b findTypeDeserializer = bVar2 == null ? findTypeDeserializer(config, contentType) : bVar2;
        AbstractC4869d<?> _findCustomReferenceDeserializer = _findCustomReferenceDeserializer(referenceType, config, bVar, findTypeDeserializer, dVar);
        if (_findCustomReferenceDeserializer != null || !referenceType.isTypeOrSubTypeOf(AtomicReference.class)) {
            if (_findCustomReferenceDeserializer != null && this._factoryConfig.hasDeserializerModifiers()) {
                for (AbstractC4876b bVar3 : this._factoryConfig.deserializerModifiers()) {
                    _findCustomReferenceDeserializer = bVar3.m53740a(config, referenceType, bVar, _findCustomReferenceDeserializer);
                }
            }
            return _findCustomReferenceDeserializer;
        }
        return new AtomicReferenceDeserializer(referenceType, referenceType.getRawClass() == AtomicReference.class ? null : findValueInstantiator(deserializationContext, bVar), findTypeDeserializer, dVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fasterxml.jackson.databind.deser.AbstractC4883g
    public AbstractC5000b findTypeDeserializer(DeserializationConfig deserializationConfig, JavaType javaType) throws JsonMappingException {
        Collection<NamedType> collection;
        C4938b d = deserializationConfig.introspectClassAnnotations(javaType.getRawClass()).mo53449d();
        AbstractC5003d<?> findTypeResolver = deserializationConfig.getAnnotationIntrospector().findTypeResolver(deserializationConfig, d, javaType);
        if (findTypeResolver == null) {
            findTypeResolver = deserializationConfig.getDefaultTyper(javaType);
            if (findTypeResolver == null) {
                return null;
            }
            collection = null;
        } else {
            collection = deserializationConfig.getSubtypeResolver().collectAndResolveSubtypesByTypeId(deserializationConfig, d);
        }
        Class<?> defaultImpl = findTypeResolver.getDefaultImpl();
        AbstractC5003d<?> dVar = findTypeResolver;
        if (defaultImpl == null) {
            dVar = findTypeResolver;
            if (javaType.isAbstract()) {
                JavaType mapAbstractType = mapAbstractType(deserializationConfig, javaType);
                dVar = findTypeResolver;
                if (mapAbstractType != null) {
                    dVar = findTypeResolver;
                    if (!mapAbstractType.hasRawClass(javaType.getRawClass())) {
                        dVar = findTypeResolver.defaultImpl(mapAbstractType.getRawClass());
                    }
                }
            }
        }
        try {
            return dVar.buildTypeDeserializer(deserializationConfig, javaType, collection);
        } catch (IllegalArgumentException e) {
            InvalidDefinitionException from = InvalidDefinitionException.from((JsonParser) null, C5105g.m52760h(e), javaType);
            from.initCause(e);
            throw from;
        }
    }

    protected AbstractC4869d<?> findOptionalStdDeserializer(DeserializationContext deserializationContext, JavaType javaType, AbstractC4862b bVar) throws JsonMappingException {
        return OptionalHandlerFactory.instance.findDeserializer(javaType, deserializationContext.getConfig(), bVar);
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4883g
    public AbstractC4928h createKeyDeserializer(DeserializationContext deserializationContext, JavaType javaType) throws JsonMappingException {
        DeserializationConfig config = deserializationContext.getConfig();
        AbstractC4928h hVar = null;
        if (this._factoryConfig.hasKeyDeserializers()) {
            AbstractC4862b introspectClassAnnotations = config.introspectClassAnnotations(javaType.getRawClass());
            Iterator<AbstractC4886i> it2 = this._factoryConfig.keyDeserializers().iterator();
            while (it2.hasNext() && (hVar = it2.next().findKeyDeserializer(javaType, config, introspectClassAnnotations)) == null) {
            }
        }
        if (hVar == null) {
            if (javaType.isEnumType()) {
                hVar = m53796a(deserializationContext, javaType);
            } else {
                hVar = StdKeyDeserializers.findStringBasedKeyDeserializer(config, javaType);
            }
        }
        if (hVar != null && this._factoryConfig.hasDeserializerModifiers()) {
            for (AbstractC4876b bVar : this._factoryConfig.deserializerModifiers()) {
                hVar = bVar.m53749a(config, javaType, hVar);
            }
        }
        return hVar;
    }

    /* renamed from: a */
    private AbstractC4928h m53796a(DeserializationContext deserializationContext, JavaType javaType) throws JsonMappingException {
        DeserializationConfig config = deserializationContext.getConfig();
        Class<?> rawClass = javaType.getRawClass();
        AbstractC4862b introspect = config.introspect(javaType);
        AbstractC4928h findKeyDeserializerFromAnnotation = findKeyDeserializerFromAnnotation(deserializationContext, introspect.mo53449d());
        if (findKeyDeserializerFromAnnotation != null) {
            return findKeyDeserializerFromAnnotation;
        }
        AbstractC4869d<?> _findCustomEnumDeserializer = _findCustomEnumDeserializer(rawClass, config, introspect);
        if (_findCustomEnumDeserializer != null) {
            return StdKeyDeserializers.constructDelegatingKeyDeserializer(config, javaType, _findCustomEnumDeserializer);
        }
        AbstractC4869d<Object> findDeserializerFromAnnotation = findDeserializerFromAnnotation(deserializationContext, introspect.mo53449d());
        if (findDeserializerFromAnnotation != null) {
            return StdKeyDeserializers.constructDelegatingKeyDeserializer(config, javaType, findDeserializerFromAnnotation);
        }
        EnumResolver constructEnumResolver = constructEnumResolver(rawClass, config, introspect.mo53437p());
        for (AnnotatedMethod annotatedMethod : introspect.mo53439n()) {
            if (_hasCreatorAnnotation(deserializationContext, annotatedMethod)) {
                if (annotatedMethod.getParameterCount() != 1 || !annotatedMethod.getRawReturnType().isAssignableFrom(rawClass)) {
                    throw new IllegalArgumentException("Unsuitable method (" + annotatedMethod + ") decorated with @JsonCreator (for Enum type " + rawClass.getName() + ")");
                } else if (annotatedMethod.getRawParameterType(0) == String.class) {
                    if (config.canOverrideAccessModifiers()) {
                        C5105g.m52788a(annotatedMethod.getMember(), deserializationContext.isEnabled(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
                    }
                    return StdKeyDeserializers.constructEnumKeyDeserializer(constructEnumResolver, annotatedMethod);
                } else {
                    throw new IllegalArgumentException("Parameter #0 type for factory method (" + annotatedMethod + ") not suitable, must be java.lang.String");
                }
            }
        }
        return StdKeyDeserializers.constructEnumKeyDeserializer(constructEnumResolver);
    }

    public AbstractC5000b findPropertyTypeDeserializer(DeserializationConfig deserializationConfig, JavaType javaType, AnnotatedMember annotatedMember) throws JsonMappingException {
        AbstractC5003d<?> findPropertyTypeResolver = deserializationConfig.getAnnotationIntrospector().findPropertyTypeResolver(deserializationConfig, annotatedMember, javaType);
        if (findPropertyTypeResolver == null) {
            return findTypeDeserializer(deserializationConfig, javaType);
        }
        return findPropertyTypeResolver.buildTypeDeserializer(deserializationConfig, javaType, deserializationConfig.getSubtypeResolver().collectAndResolveSubtypesByTypeId(deserializationConfig, annotatedMember, javaType));
    }

    public AbstractC5000b findPropertyContentTypeDeserializer(DeserializationConfig deserializationConfig, JavaType javaType, AnnotatedMember annotatedMember) throws JsonMappingException {
        AbstractC5003d<?> findPropertyContentTypeResolver = deserializationConfig.getAnnotationIntrospector().findPropertyContentTypeResolver(deserializationConfig, annotatedMember, javaType);
        JavaType contentType = javaType.getContentType();
        if (findPropertyContentTypeResolver == null) {
            return findTypeDeserializer(deserializationConfig, contentType);
        }
        return findPropertyContentTypeResolver.buildTypeDeserializer(deserializationConfig, contentType, deserializationConfig.getSubtypeResolver().collectAndResolveSubtypesByTypeId(deserializationConfig, annotatedMember, contentType));
    }

    public AbstractC4869d<?> findDefaultDeserializer(DeserializationContext deserializationContext, JavaType javaType, AbstractC4862b bVar) throws JsonMappingException {
        JavaType javaType2;
        JavaType javaType3;
        Class<?> rawClass = javaType.getRawClass();
        if (rawClass == f14529a) {
            DeserializationConfig config = deserializationContext.getConfig();
            if (this._factoryConfig.hasAbstractTypeResolvers()) {
                javaType2 = _findRemappedType(config, List.class);
                javaType3 = _findRemappedType(config, Map.class);
            } else {
                javaType2 = null;
                javaType3 = null;
            }
            return new UntypedObjectDeserializer(javaType2, javaType3);
        } else if (rawClass == f14530b || rawClass == f14531c) {
            return StringDeserializer.instance;
        } else {
            if (rawClass == f14532d) {
                TypeFactory typeFactory = deserializationContext.getTypeFactory();
                JavaType[] findTypeParameters = typeFactory.findTypeParameters(javaType, f14532d);
                return createCollectionDeserializer(deserializationContext, typeFactory.constructCollectionType(Collection.class, (findTypeParameters == null || findTypeParameters.length != 1) ? TypeFactory.unknownType() : findTypeParameters[0]), bVar);
            } else if (rawClass == f14533e) {
                JavaType containedTypeOrUnknown = javaType.containedTypeOrUnknown(0);
                JavaType containedTypeOrUnknown2 = javaType.containedTypeOrUnknown(1);
                AbstractC5000b bVar2 = (AbstractC5000b) containedTypeOrUnknown2.getTypeHandler();
                if (bVar2 == null) {
                    bVar2 = findTypeDeserializer(deserializationContext.getConfig(), containedTypeOrUnknown2);
                }
                return new MapEntryDeserializer(javaType, (AbstractC4928h) containedTypeOrUnknown.getValueHandler(), (AbstractC4869d) containedTypeOrUnknown2.getValueHandler(), bVar2);
            } else {
                String name = rawClass.getName();
                if (rawClass.isPrimitive() || name.startsWith("java.")) {
                    AbstractC4869d<?> a = NumberDeserializers.m53599a(rawClass, name);
                    if (a == null) {
                        a = DateDeserializers.m53608a(rawClass, name);
                    }
                    if (a != null) {
                        return a;
                    }
                }
                if (rawClass == C5122t.class) {
                    return new TokenBufferDeserializer();
                }
                AbstractC4869d<?> findOptionalStdDeserializer = findOptionalStdDeserializer(deserializationContext, javaType, bVar);
                return findOptionalStdDeserializer != null ? findOptionalStdDeserializer : C4918a.m53589a(rawClass, name);
            }
        }
    }

    protected JavaType _findRemappedType(DeserializationConfig deserializationConfig, Class<?> cls) throws JsonMappingException {
        JavaType mapAbstractType = mapAbstractType(deserializationConfig, deserializationConfig.constructType(cls));
        if (mapAbstractType == null || mapAbstractType.hasRawClass(cls)) {
            return null;
        }
        return mapAbstractType;
    }

    protected AbstractC4869d<?> _findCustomTreeNodeDeserializer(Class<? extends AbstractC4920e> cls, DeserializationConfig deserializationConfig, AbstractC4862b bVar) throws JsonMappingException {
        for (AbstractC4884h hVar : this._factoryConfig.deserializers()) {
            AbstractC4869d<?> findTreeNodeDeserializer = hVar.findTreeNodeDeserializer(cls, deserializationConfig, bVar);
            if (findTreeNodeDeserializer != null) {
                return findTreeNodeDeserializer;
            }
        }
        return null;
    }

    protected AbstractC4869d<?> _findCustomReferenceDeserializer(ReferenceType referenceType, DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC5000b bVar2, AbstractC4869d<?> dVar) throws JsonMappingException {
        for (AbstractC4884h hVar : this._factoryConfig.deserializers()) {
            AbstractC4869d<?> findReferenceDeserializer = hVar.findReferenceDeserializer(referenceType, deserializationConfig, bVar, bVar2, dVar);
            if (findReferenceDeserializer != null) {
                return findReferenceDeserializer;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4869d<Object> _findCustomBeanDeserializer(JavaType javaType, DeserializationConfig deserializationConfig, AbstractC4862b bVar) throws JsonMappingException {
        for (AbstractC4884h hVar : this._factoryConfig.deserializers()) {
            AbstractC4869d<?> findBeanDeserializer = hVar.findBeanDeserializer(javaType, deserializationConfig, bVar);
            if (findBeanDeserializer != null) {
                return findBeanDeserializer;
            }
        }
        return null;
    }

    protected AbstractC4869d<?> _findCustomArrayDeserializer(ArrayType arrayType, DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC5000b bVar2, AbstractC4869d<?> dVar) throws JsonMappingException {
        for (AbstractC4884h hVar : this._factoryConfig.deserializers()) {
            AbstractC4869d<?> findArrayDeserializer = hVar.findArrayDeserializer(arrayType, deserializationConfig, bVar, bVar2, dVar);
            if (findArrayDeserializer != null) {
                return findArrayDeserializer;
            }
        }
        return null;
    }

    protected AbstractC4869d<?> _findCustomCollectionDeserializer(CollectionType collectionType, DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC5000b bVar2, AbstractC4869d<?> dVar) throws JsonMappingException {
        for (AbstractC4884h hVar : this._factoryConfig.deserializers()) {
            AbstractC4869d<?> findCollectionDeserializer = hVar.findCollectionDeserializer(collectionType, deserializationConfig, bVar, bVar2, dVar);
            if (findCollectionDeserializer != null) {
                return findCollectionDeserializer;
            }
        }
        return null;
    }

    protected AbstractC4869d<?> _findCustomCollectionLikeDeserializer(CollectionLikeType collectionLikeType, DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC5000b bVar2, AbstractC4869d<?> dVar) throws JsonMappingException {
        for (AbstractC4884h hVar : this._factoryConfig.deserializers()) {
            AbstractC4869d<?> findCollectionLikeDeserializer = hVar.findCollectionLikeDeserializer(collectionLikeType, deserializationConfig, bVar, bVar2, dVar);
            if (findCollectionLikeDeserializer != null) {
                return findCollectionLikeDeserializer;
            }
        }
        return null;
    }

    protected AbstractC4869d<?> _findCustomEnumDeserializer(Class<?> cls, DeserializationConfig deserializationConfig, AbstractC4862b bVar) throws JsonMappingException {
        for (AbstractC4884h hVar : this._factoryConfig.deserializers()) {
            AbstractC4869d<?> findEnumDeserializer = hVar.findEnumDeserializer(cls, deserializationConfig, bVar);
            if (findEnumDeserializer != null) {
                return findEnumDeserializer;
            }
        }
        return null;
    }

    protected AbstractC4869d<?> _findCustomMapDeserializer(MapType mapType, DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC4928h hVar, AbstractC5000b bVar2, AbstractC4869d<?> dVar) throws JsonMappingException {
        for (AbstractC4884h hVar2 : this._factoryConfig.deserializers()) {
            AbstractC4869d<?> findMapDeserializer = hVar2.findMapDeserializer(mapType, deserializationConfig, bVar, hVar, bVar2, dVar);
            if (findMapDeserializer != null) {
                return findMapDeserializer;
            }
        }
        return null;
    }

    protected AbstractC4869d<?> _findCustomMapLikeDeserializer(MapLikeType mapLikeType, DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC4928h hVar, AbstractC5000b bVar2, AbstractC4869d<?> dVar) throws JsonMappingException {
        for (AbstractC4884h hVar2 : this._factoryConfig.deserializers()) {
            AbstractC4869d<?> findMapLikeDeserializer = hVar2.findMapLikeDeserializer(mapLikeType, deserializationConfig, bVar, hVar, bVar2, dVar);
            if (findMapLikeDeserializer != null) {
                return findMapLikeDeserializer;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4869d<Object> findDeserializerFromAnnotation(DeserializationContext deserializationContext, AbstractC4937a aVar) throws JsonMappingException {
        Object findDeserializer;
        AnnotationIntrospector annotationIntrospector = deserializationContext.getAnnotationIntrospector();
        if (annotationIntrospector == null || (findDeserializer = annotationIntrospector.findDeserializer(aVar)) == null) {
            return null;
        }
        return deserializationContext.deserializerInstance(aVar, findDeserializer);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4928h findKeyDeserializerFromAnnotation(DeserializationContext deserializationContext, AbstractC4937a aVar) throws JsonMappingException {
        Object findKeyDeserializer;
        AnnotationIntrospector annotationIntrospector = deserializationContext.getAnnotationIntrospector();
        if (annotationIntrospector == null || (findKeyDeserializer = annotationIntrospector.findKeyDeserializer(aVar)) == null) {
            return null;
        }
        return deserializationContext.keyDeserializerInstance(aVar, findKeyDeserializer);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4869d<Object> findContentDeserializerFromAnnotation(DeserializationContext deserializationContext, AbstractC4937a aVar) throws JsonMappingException {
        Object findContentDeserializer;
        AnnotationIntrospector annotationIntrospector = deserializationContext.getAnnotationIntrospector();
        if (annotationIntrospector == null || (findContentDeserializer = annotationIntrospector.findContentDeserializer(aVar)) == null) {
            return null;
        }
        return deserializationContext.deserializerInstance(aVar, findContentDeserializer);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public JavaType resolveMemberAndTypeAnnotations(DeserializationContext deserializationContext, AnnotatedMember annotatedMember, JavaType javaType) throws JsonMappingException {
        AbstractC4928h keyDeserializerInstance;
        AnnotationIntrospector annotationIntrospector = deserializationContext.getAnnotationIntrospector();
        if (annotationIntrospector == null) {
            return javaType;
        }
        if (!(!javaType.isMapLikeType() || javaType.getKeyType() == null || (keyDeserializerInstance = deserializationContext.keyDeserializerInstance(annotatedMember, annotationIntrospector.findKeyDeserializer(annotatedMember))) == null)) {
            javaType = ((MapLikeType) javaType).withKeyValueHandler(keyDeserializerInstance);
            javaType.getKeyType();
        }
        if (javaType.hasContentType()) {
            AbstractC4869d<Object> deserializerInstance = deserializationContext.deserializerInstance(annotatedMember, annotationIntrospector.findContentDeserializer(annotatedMember));
            if (deserializerInstance != null) {
                javaType = javaType.withContentValueHandler(deserializerInstance);
            }
            AbstractC5000b findPropertyContentTypeDeserializer = findPropertyContentTypeDeserializer(deserializationContext.getConfig(), javaType, annotatedMember);
            if (findPropertyContentTypeDeserializer != null) {
                javaType = javaType.withContentTypeHandler(findPropertyContentTypeDeserializer);
            }
        }
        AbstractC5000b findPropertyTypeDeserializer = findPropertyTypeDeserializer(deserializationContext.getConfig(), javaType, annotatedMember);
        if (findPropertyTypeDeserializer != null) {
            javaType = javaType.withTypeHandler(findPropertyTypeDeserializer);
        }
        return annotationIntrospector.refineDeserializationType(deserializationContext.getConfig(), annotatedMember, javaType);
    }

    protected EnumResolver constructEnumResolver(Class<?> cls, DeserializationConfig deserializationConfig, AnnotatedMember annotatedMember) {
        if (annotatedMember == null) {
            return EnumResolver.constructUnsafe(cls, deserializationConfig.getAnnotationIntrospector());
        }
        if (deserializationConfig.canOverrideAccessModifiers()) {
            C5105g.m52788a(annotatedMember.getMember(), deserializationConfig.isEnabled(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
        return EnumResolver.constructUnsafeUsingMethod(cls, annotatedMember, deserializationConfig.getAnnotationIntrospector());
    }

    protected boolean _hasCreatorAnnotation(DeserializationContext deserializationContext, AbstractC4937a aVar) {
        JsonCreator.Mode findCreatorAnnotation;
        AnnotationIntrospector annotationIntrospector = deserializationContext.getAnnotationIntrospector();
        return (annotationIntrospector == null || (findCreatorAnnotation = annotationIntrospector.findCreatorAnnotation(deserializationContext.getConfig(), aVar)) == null || findCreatorAnnotation == JsonCreator.Mode.DISABLED) ? false : true;
    }

    @Deprecated
    protected JavaType modifyTypeByAnnotation(DeserializationContext deserializationContext, AbstractC4937a aVar, JavaType javaType) throws JsonMappingException {
        AnnotationIntrospector annotationIntrospector = deserializationContext.getAnnotationIntrospector();
        return annotationIntrospector == null ? javaType : annotationIntrospector.refineDeserializationType(deserializationContext.getConfig(), aVar, javaType);
    }

    @Deprecated
    protected JavaType resolveType(DeserializationContext deserializationContext, AbstractC4862b bVar, JavaType javaType, AnnotatedMember annotatedMember) throws JsonMappingException {
        return resolveMemberAndTypeAnnotations(deserializationContext, annotatedMember, javaType);
    }

    @Deprecated
    protected AnnotatedMethod _findJsonValueFor(DeserializationConfig deserializationConfig, JavaType javaType) {
        if (javaType == null) {
            return null;
        }
        return deserializationConfig.introspect(javaType).mo53434s();
    }
}
