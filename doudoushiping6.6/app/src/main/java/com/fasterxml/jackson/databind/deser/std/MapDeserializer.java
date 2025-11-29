package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.AbstractC4928h;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.annotation.AbstractC4850a;
import com.fasterxml.jackson.databind.deser.AbstractC4877c;
import com.fasterxml.jackson.databind.deser.AbstractC4878d;
import com.fasterxml.jackson.databind.deser.AbstractC4905j;
import com.fasterxml.jackson.databind.deser.AbstractC4906k;
import com.fasterxml.jackson.databind.deser.AbstractC4908m;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import com.fasterxml.jackson.databind.deser.impl.C4901f;
import com.fasterxml.jackson.databind.deser.impl.C4902g;
import com.fasterxml.jackson.databind.deser.impl.ObjectIdReader;
import com.fasterxml.jackson.databind.deser.impl.PropertyBasedCreator;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import com.fasterxml.jackson.databind.util.C5092b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@AbstractC4850a
/* loaded from: classes3.dex */
public class MapDeserializer extends ContainerDeserializerBase<Map<Object, Object>> implements AbstractC4877c, AbstractC4906k {
    private static final long serialVersionUID = 1;
    protected AbstractC4869d<Object> _delegateDeserializer;
    protected final boolean _hasDefaultCreator;
    protected Set<String> _ignorableProperties;
    protected final AbstractC4928h _keyDeserializer;
    protected PropertyBasedCreator _propertyBasedCreator;
    protected boolean _standardStringKey;
    protected final AbstractC4869d<Object> _valueDeserializer;
    protected final AbstractC4908m _valueInstantiator;
    protected final AbstractC5000b _valueTypeDeserializer;

    public MapDeserializer(JavaType javaType, AbstractC4908m mVar, AbstractC4928h hVar, AbstractC4869d<Object> dVar, AbstractC5000b bVar) {
        super(javaType, (AbstractC4905j) null, (Boolean) null);
        this._keyDeserializer = hVar;
        this._valueDeserializer = dVar;
        this._valueTypeDeserializer = bVar;
        this._valueInstantiator = mVar;
        this._hasDefaultCreator = mVar.canCreateUsingDefault();
        this._delegateDeserializer = null;
        this._propertyBasedCreator = null;
        this._standardStringKey = _isStdKeyDeser(javaType, hVar);
    }

    protected MapDeserializer(MapDeserializer mapDeserializer) {
        super(mapDeserializer);
        this._keyDeserializer = mapDeserializer._keyDeserializer;
        this._valueDeserializer = mapDeserializer._valueDeserializer;
        this._valueTypeDeserializer = mapDeserializer._valueTypeDeserializer;
        this._valueInstantiator = mapDeserializer._valueInstantiator;
        this._propertyBasedCreator = mapDeserializer._propertyBasedCreator;
        this._delegateDeserializer = mapDeserializer._delegateDeserializer;
        this._hasDefaultCreator = mapDeserializer._hasDefaultCreator;
        this._ignorableProperties = mapDeserializer._ignorableProperties;
        this._standardStringKey = mapDeserializer._standardStringKey;
    }

    protected MapDeserializer(MapDeserializer mapDeserializer, AbstractC4928h hVar, AbstractC4869d<Object> dVar, AbstractC5000b bVar, AbstractC4905j jVar, Set<String> set) {
        super(mapDeserializer, jVar, mapDeserializer._unwrapSingle);
        this._keyDeserializer = hVar;
        this._valueDeserializer = dVar;
        this._valueTypeDeserializer = bVar;
        this._valueInstantiator = mapDeserializer._valueInstantiator;
        this._propertyBasedCreator = mapDeserializer._propertyBasedCreator;
        this._delegateDeserializer = mapDeserializer._delegateDeserializer;
        this._hasDefaultCreator = mapDeserializer._hasDefaultCreator;
        this._ignorableProperties = set;
        this._standardStringKey = _isStdKeyDeser(this._containerType, hVar);
    }

    protected MapDeserializer withResolved(AbstractC4928h hVar, AbstractC5000b bVar, AbstractC4869d<?> dVar, AbstractC4905j jVar, Set<String> set) {
        return (this._keyDeserializer == hVar && this._valueDeserializer == dVar && this._valueTypeDeserializer == bVar && this._nullProvider == jVar && this._ignorableProperties == set) ? this : new MapDeserializer(this, hVar, dVar, bVar, jVar, set);
    }

    protected final boolean _isStdKeyDeser(JavaType javaType, AbstractC4928h hVar) {
        JavaType keyType;
        if (hVar == null || (keyType = javaType.getKeyType()) == null) {
            return true;
        }
        Class<?> rawClass = keyType.getRawClass();
        return (rawClass == String.class || rawClass == Object.class) && isDefaultKeyDeserializer(hVar);
    }

    public void setIgnorableProperties(String[] strArr) {
        this._ignorableProperties = (strArr == null || strArr.length == 0) ? null : C5092b.m52838a((Object[]) strArr);
    }

    public void setIgnorableProperties(Set<String> set) {
        if (set == null || set.size() == 0) {
            set = null;
        }
        this._ignorableProperties = set;
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4906k
    public void resolve(DeserializationContext deserializationContext) throws JsonMappingException {
        if (this._valueInstantiator.canCreateUsingDelegate()) {
            JavaType delegateType = this._valueInstantiator.getDelegateType(deserializationContext.getConfig());
            if (delegateType == null) {
                deserializationContext.reportBadDefinition(this._containerType, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'", this._containerType, this._valueInstantiator.getClass().getName()));
            }
            this._delegateDeserializer = findDeserializer(deserializationContext, delegateType, null);
        } else if (this._valueInstantiator.canCreateUsingArrayDelegate()) {
            JavaType arrayDelegateType = this._valueInstantiator.getArrayDelegateType(deserializationContext.getConfig());
            if (arrayDelegateType == null) {
                deserializationContext.reportBadDefinition(this._containerType, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'", this._containerType, this._valueInstantiator.getClass().getName()));
            }
            this._delegateDeserializer = findDeserializer(deserializationContext, arrayDelegateType, null);
        }
        if (this._valueInstantiator.canCreateFromObjectWith()) {
            this._propertyBasedCreator = PropertyBasedCreator.m53679a(deserializationContext, this._valueInstantiator, this._valueInstantiator.getFromObjectArguments(deserializationContext.getConfig()), deserializationContext.isEnabled(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES));
        }
        this._standardStringKey = _isStdKeyDeser(this._containerType, this._keyDeserializer);
    }

    @Override // com.fasterxml.jackson.databind.deser.AbstractC4877c
    public AbstractC4869d<?> createContextual(DeserializationContext deserializationContext, BeanProperty beanProperty) throws JsonMappingException {
        AbstractC4869d<?> dVar;
        AnnotatedMember member;
        JsonIgnoreProperties.Value findPropertyIgnorals;
        AbstractC4928h hVar = this._keyDeserializer;
        if (hVar == null) {
            hVar = deserializationContext.findKeyDeserializer(this._containerType.getKeyType(), beanProperty);
        } else if (hVar instanceof AbstractC4878d) {
            hVar = ((AbstractC4878d) hVar).m53739a(deserializationContext, beanProperty);
        }
        AbstractC4928h hVar2 = hVar;
        AbstractC4869d<?> dVar2 = this._valueDeserializer;
        if (beanProperty != null) {
            dVar2 = findConvertingContentDeserializer(deserializationContext, beanProperty, dVar2);
        }
        JavaType contentType = this._containerType.getContentType();
        if (dVar2 == null) {
            dVar = deserializationContext.findContextualValueDeserializer(contentType, beanProperty);
        } else {
            dVar = deserializationContext.handleSecondaryContextualization(dVar2, beanProperty, contentType);
        }
        AbstractC4869d<?> dVar3 = dVar;
        AbstractC5000b bVar = this._valueTypeDeserializer;
        if (bVar != null) {
            bVar = bVar.forProperty(beanProperty);
        }
        AbstractC5000b bVar2 = bVar;
        Set<String> set = this._ignorableProperties;
        AnnotationIntrospector annotationIntrospector = deserializationContext.getAnnotationIntrospector();
        if (!(!_neitherNull(annotationIntrospector, beanProperty) || (member = beanProperty.getMember()) == null || (findPropertyIgnorals = annotationIntrospector.findPropertyIgnorals(member)) == null)) {
            Set<String> findIgnoredForDeserialization = findPropertyIgnorals.findIgnoredForDeserialization();
            if (!findIgnoredForDeserialization.isEmpty()) {
                set = set == null ? new HashSet<>() : new HashSet<>(set);
                for (String str : findIgnoredForDeserialization) {
                    set.add(str);
                }
            }
        }
        return withResolved(hVar2, bVar2, dVar3, findContentNullProvider(deserializationContext, beanProperty, dVar3), set);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase
    public AbstractC4869d<Object> getContentDeserializer() {
        return this._valueDeserializer;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase, com.fasterxml.jackson.databind.deser.AbstractC4908m.AbstractC4910b
    public AbstractC4908m getValueInstantiator() {
        return this._valueInstantiator;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public boolean isCachable() {
        return this._valueDeserializer == null && this._keyDeserializer == null && this._valueTypeDeserializer == null && this._ignorableProperties == null;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public Map<Object, Object> deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (this._propertyBasedCreator != null) {
            return _deserializeUsingCreator(jsonParser, deserializationContext);
        }
        AbstractC4869d<Object> dVar = this._delegateDeserializer;
        if (dVar != null) {
            return (Map) this._valueInstantiator.createUsingDelegate(deserializationContext, dVar.deserialize(jsonParser, deserializationContext));
        }
        if (!this._hasDefaultCreator) {
            return (Map) deserializationContext.handleMissingInstantiator(getMapClass(), getValueInstantiator(), jsonParser, "no default constructor found", new Object[0]);
        }
        JsonToken w = jsonParser.mo53940w();
        if (w == JsonToken.START_OBJECT || w == JsonToken.FIELD_NAME || w == JsonToken.END_OBJECT) {
            Map<Object, Object> map = (Map) this._valueInstantiator.createUsingDefault(deserializationContext);
            if (this._standardStringKey) {
                _readAndBindStringKeyMap(jsonParser, deserializationContext, map);
                return map;
            }
            _readAndBind(jsonParser, deserializationContext, map);
            return map;
        } else if (w == JsonToken.VALUE_STRING) {
            return (Map) this._valueInstantiator.createFromString(deserializationContext, jsonParser.mo52584G());
        } else {
            return _deserializeFromEmpty(jsonParser, deserializationContext);
        }
    }

    public Map<Object, Object> deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Map<Object, Object> map) throws IOException {
        jsonParser.mo53963a(map);
        JsonToken w = jsonParser.mo53940w();
        if (w != JsonToken.START_OBJECT && w != JsonToken.FIELD_NAME) {
            return (Map) deserializationContext.handleUnexpectedToken(getMapClass(), jsonParser);
        }
        if (this._standardStringKey) {
            _readAndUpdateStringKeyMap(jsonParser, deserializationContext, map);
            return map;
        }
        _readAndUpdate(jsonParser, deserializationContext, map);
        return map;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.AbstractC4869d
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, AbstractC5000b bVar) throws IOException {
        return bVar.deserializeTypedFromObject(jsonParser, deserializationContext);
    }

    public final Class<?> getMapClass() {
        return this._containerType.getRawClass();
    }

    @Override // com.fasterxml.jackson.databind.deser.std.ContainerDeserializerBase, com.fasterxml.jackson.databind.deser.std.StdDeserializer
    public JavaType getValueType() {
        return this._containerType;
    }

    protected final void _readAndBind(JsonParser jsonParser, DeserializationContext deserializationContext, Map<Object, Object> map) throws IOException {
        String str;
        Object obj;
        AbstractC4928h hVar = this._keyDeserializer;
        AbstractC4869d<Object> dVar = this._valueDeserializer;
        AbstractC5000b bVar = this._valueTypeDeserializer;
        boolean z = dVar.getObjectIdReader() != null;
        C4916b bVar2 = z ? new C4916b(this._containerType.getContentType().getRawClass(), map) : null;
        if (jsonParser.mo53977A()) {
            str = jsonParser.mo52547p();
        } else {
            JsonToken w = jsonParser.mo53940w();
            if (w != JsonToken.FIELD_NAME) {
                if (w != JsonToken.END_OBJECT) {
                    deserializationContext.reportWrongTokenException(this, JsonToken.FIELD_NAME, (String) null, new Object[0]);
                } else {
                    return;
                }
            }
            str = jsonParser.mo52585E();
        }
        while (str != null) {
            Object deserializeKey = hVar.deserializeKey(str, deserializationContext);
            JsonToken n = jsonParser.mo52548n();
            Set<String> set = this._ignorableProperties;
            if (set == null || !set.contains(str)) {
                try {
                    if (n == JsonToken.VALUE_NULL) {
                        if (!this._skipNullValues) {
                            obj = this._nullProvider.getNullValue(deserializationContext);
                        }
                    } else if (bVar == null) {
                        obj = dVar.deserialize(jsonParser, deserializationContext);
                    } else {
                        obj = dVar.deserializeWithType(jsonParser, deserializationContext, bVar);
                    }
                    if (z) {
                        bVar2.m53601a(deserializeKey, obj);
                    } else {
                        map.put(deserializeKey, obj);
                    }
                } catch (UnresolvedForwardReference e) {
                    m53604a(deserializationContext, bVar2, deserializeKey, e);
                } catch (Exception e2) {
                    wrapAndThrow(e2, map, str);
                }
            } else {
                jsonParser.mo53025s();
            }
            str = jsonParser.mo52547p();
        }
    }

    protected final void _readAndBindStringKeyMap(JsonParser jsonParser, DeserializationContext deserializationContext, Map<Object, Object> map) throws IOException {
        String str;
        Object obj;
        AbstractC4869d<Object> dVar = this._valueDeserializer;
        AbstractC5000b bVar = this._valueTypeDeserializer;
        boolean z = dVar.getObjectIdReader() != null;
        C4916b bVar2 = z ? new C4916b(this._containerType.getContentType().getRawClass(), map) : null;
        if (jsonParser.mo53977A()) {
            str = jsonParser.mo52547p();
        } else {
            JsonToken w = jsonParser.mo53940w();
            if (w != JsonToken.END_OBJECT) {
                if (w != JsonToken.FIELD_NAME) {
                    deserializationContext.reportWrongTokenException(this, JsonToken.FIELD_NAME, (String) null, new Object[0]);
                }
                str = jsonParser.mo52585E();
            } else {
                return;
            }
        }
        while (str != null) {
            JsonToken n = jsonParser.mo52548n();
            Set<String> set = this._ignorableProperties;
            if (set == null || !set.contains(str)) {
                try {
                    if (n == JsonToken.VALUE_NULL) {
                        if (!this._skipNullValues) {
                            obj = this._nullProvider.getNullValue(deserializationContext);
                        }
                    } else if (bVar == null) {
                        obj = dVar.deserialize(jsonParser, deserializationContext);
                    } else {
                        obj = dVar.deserializeWithType(jsonParser, deserializationContext, bVar);
                    }
                    if (z) {
                        bVar2.m53601a(str, obj);
                    } else {
                        map.put(str, obj);
                    }
                } catch (UnresolvedForwardReference e) {
                    m53604a(deserializationContext, bVar2, str, e);
                } catch (Exception e2) {
                    wrapAndThrow(e2, map, str);
                }
            } else {
                jsonParser.mo53025s();
            }
            str = jsonParser.mo52547p();
        }
    }

    public Map<Object, Object> _deserializeUsingCreator(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        String str;
        Object obj;
        PropertyBasedCreator propertyBasedCreator = this._propertyBasedCreator;
        C4901f a = propertyBasedCreator.m53683a(jsonParser, deserializationContext, (ObjectIdReader) null);
        AbstractC4869d<Object> dVar = this._valueDeserializer;
        AbstractC5000b bVar = this._valueTypeDeserializer;
        if (jsonParser.mo53977A()) {
            str = jsonParser.mo52547p();
        } else {
            str = jsonParser.mo53965a(JsonToken.FIELD_NAME) ? jsonParser.mo52585E() : null;
        }
        while (str != null) {
            JsonToken n = jsonParser.mo52548n();
            Set<String> set = this._ignorableProperties;
            if (set == null || !set.contains(str)) {
                SettableBeanProperty a2 = propertyBasedCreator.m53678a(str);
                if (a2 == null) {
                    Object deserializeKey = this._keyDeserializer.deserializeKey(str, deserializationContext);
                    try {
                        if (n == JsonToken.VALUE_NULL) {
                            if (!this._skipNullValues) {
                                obj = this._nullProvider.getNullValue(deserializationContext);
                            }
                        } else if (bVar == null) {
                            obj = dVar.deserialize(jsonParser, deserializationContext);
                        } else {
                            obj = dVar.deserializeWithType(jsonParser, deserializationContext, bVar);
                        }
                        a.m53636a(deserializeKey, obj);
                    } catch (Exception e) {
                        wrapAndThrow(e, this._containerType.getRawClass(), str);
                        return null;
                    }
                } else if (a.m53637a(a2, a2.deserialize(jsonParser, deserializationContext))) {
                    jsonParser.mo52548n();
                    try {
                        Map<Object, Object> map = (Map) propertyBasedCreator.m53682a(deserializationContext, a);
                        _readAndBind(jsonParser, deserializationContext, map);
                        return map;
                    } catch (Exception e2) {
                        return (Map) wrapAndThrow(e2, this._containerType.getRawClass(), str);
                    }
                }
            } else {
                jsonParser.mo53025s();
            }
            str = jsonParser.mo52547p();
        }
        try {
            return (Map) propertyBasedCreator.m53682a(deserializationContext, a);
        } catch (Exception e3) {
            wrapAndThrow(e3, this._containerType.getRawClass(), str);
            return null;
        }
    }

    protected final void _readAndUpdate(JsonParser jsonParser, DeserializationContext deserializationContext, Map<Object, Object> map) throws IOException {
        String str;
        Object obj;
        AbstractC4928h hVar = this._keyDeserializer;
        AbstractC4869d<Object> dVar = this._valueDeserializer;
        AbstractC5000b bVar = this._valueTypeDeserializer;
        if (jsonParser.mo53977A()) {
            str = jsonParser.mo52547p();
        } else {
            JsonToken w = jsonParser.mo53940w();
            if (w != JsonToken.END_OBJECT) {
                if (w != JsonToken.FIELD_NAME) {
                    deserializationContext.reportWrongTokenException(this, JsonToken.FIELD_NAME, (String) null, new Object[0]);
                }
                str = jsonParser.mo52585E();
            } else {
                return;
            }
        }
        while (str != null) {
            Object deserializeKey = hVar.deserializeKey(str, deserializationContext);
            JsonToken n = jsonParser.mo52548n();
            Set<String> set = this._ignorableProperties;
            if (set == null || !set.contains(str)) {
                try {
                    if (n != JsonToken.VALUE_NULL) {
                        Object obj2 = map.get(deserializeKey);
                        if (obj2 != null) {
                            obj = dVar.deserialize(jsonParser, deserializationContext, obj2);
                        } else if (bVar == null) {
                            obj = dVar.deserialize(jsonParser, deserializationContext);
                        } else {
                            obj = dVar.deserializeWithType(jsonParser, deserializationContext, bVar);
                        }
                        if (obj != obj2) {
                            map.put(deserializeKey, obj);
                        }
                    } else if (!this._skipNullValues) {
                        map.put(deserializeKey, this._nullProvider.getNullValue(deserializationContext));
                    }
                } catch (Exception e) {
                    wrapAndThrow(e, map, str);
                }
            } else {
                jsonParser.mo53025s();
            }
            str = jsonParser.mo52547p();
        }
    }

    protected final void _readAndUpdateStringKeyMap(JsonParser jsonParser, DeserializationContext deserializationContext, Map<Object, Object> map) throws IOException {
        String str;
        Object obj;
        AbstractC4869d<Object> dVar = this._valueDeserializer;
        AbstractC5000b bVar = this._valueTypeDeserializer;
        if (jsonParser.mo53977A()) {
            str = jsonParser.mo52547p();
        } else {
            JsonToken w = jsonParser.mo53940w();
            if (w != JsonToken.END_OBJECT) {
                if (w != JsonToken.FIELD_NAME) {
                    deserializationContext.reportWrongTokenException(this, JsonToken.FIELD_NAME, (String) null, new Object[0]);
                }
                str = jsonParser.mo52585E();
            } else {
                return;
            }
        }
        while (str != null) {
            JsonToken n = jsonParser.mo52548n();
            Set<String> set = this._ignorableProperties;
            if (set == null || !set.contains(str)) {
                try {
                    if (n != JsonToken.VALUE_NULL) {
                        Object obj2 = map.get(str);
                        if (obj2 != null) {
                            obj = dVar.deserialize(jsonParser, deserializationContext, obj2);
                        } else if (bVar == null) {
                            obj = dVar.deserialize(jsonParser, deserializationContext);
                        } else {
                            obj = dVar.deserializeWithType(jsonParser, deserializationContext, bVar);
                        }
                        if (obj != obj2) {
                            map.put(str, obj);
                        }
                    } else if (!this._skipNullValues) {
                        map.put(str, this._nullProvider.getNullValue(deserializationContext));
                    }
                } catch (Exception e) {
                    wrapAndThrow(e, map, str);
                }
            } else {
                jsonParser.mo53025s();
            }
            str = jsonParser.mo52547p();
        }
    }

    /* renamed from: a */
    private void m53604a(DeserializationContext deserializationContext, C4916b bVar, Object obj, UnresolvedForwardReference unresolvedForwardReference) throws JsonMappingException {
        if (bVar == null) {
            deserializationContext.reportInputMismatch(this, "Unresolved forward reference but no identity info: " + unresolvedForwardReference, new Object[0]);
        }
        unresolvedForwardReference.getRoid().m53626a(bVar.m53602a(unresolvedForwardReference, obj));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.fasterxml.jackson.databind.deser.std.MapDeserializer$b */
    /* loaded from: classes4.dex */
    public static final class C4916b {

        /* renamed from: a */
        private final Class<?> f14670a;

        /* renamed from: b */
        private Map<Object, Object> f14671b;

        /* renamed from: c */
        private List<C4915a> f14672c = new ArrayList();

        public C4916b(Class<?> cls, Map<Object, Object> map) {
            this.f14670a = cls;
            this.f14671b = map;
        }

        /* renamed from: a */
        public void m53601a(Object obj, Object obj2) {
            if (this.f14672c.isEmpty()) {
                this.f14671b.put(obj, obj2);
                return;
            }
            List<C4915a> list = this.f14672c;
            list.get(list.size() - 1).f14667a.put(obj, obj2);
        }

        /* renamed from: a */
        public C4902g.AbstractC4903a m53602a(UnresolvedForwardReference unresolvedForwardReference, Object obj) {
            C4915a aVar = new C4915a(this, unresolvedForwardReference, this.f14670a, obj);
            this.f14672c.add(aVar);
            return aVar;
        }

        /* renamed from: b */
        public void m53600b(Object obj, Object obj2) throws IOException {
            Iterator<C4915a> it2 = this.f14672c.iterator();
            Map<Object, Object> map = this.f14671b;
            while (it2.hasNext()) {
                C4915a next = it2.next();
                if (next.m53618b(obj)) {
                    it2.remove();
                    map.put(next.f14668b, obj2);
                    map.putAll(next.f14667a);
                    return;
                }
                map = next.f14667a;
            }
            throw new IllegalArgumentException("Trying to resolve a forward reference with id [" + obj + "] that wasn't previously seen as unresolved.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.fasterxml.jackson.databind.deser.std.MapDeserializer$a */
    /* loaded from: classes4.dex */
    public static class C4915a extends C4902g.AbstractC4903a {

        /* renamed from: a */
        public final Map<Object, Object> f14667a = new LinkedHashMap();

        /* renamed from: b */
        public final Object f14668b;

        /* renamed from: c */
        private final C4916b f14669c;

        C4915a(C4916b bVar, UnresolvedForwardReference unresolvedForwardReference, Class<?> cls, Object obj) {
            super(unresolvedForwardReference, cls);
            this.f14669c = bVar;
            this.f14668b = obj;
        }

        @Override // com.fasterxml.jackson.databind.deser.impl.C4902g.AbstractC4903a
        /* renamed from: a */
        public void mo53603a(Object obj, Object obj2) throws IOException {
            this.f14669c.m53600b(obj, obj2);
        }
    }
}
