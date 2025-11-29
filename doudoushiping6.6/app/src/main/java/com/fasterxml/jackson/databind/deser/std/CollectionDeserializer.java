package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.annotation.AbstractC4850a;
import com.fasterxml.jackson.databind.deser.AbstractC4877c;
import com.fasterxml.jackson.databind.deser.AbstractC4905j;
import com.fasterxml.jackson.databind.deser.AbstractC4908m;
import com.fasterxml.jackson.databind.deser.UnresolvedForwardReference;
import com.fasterxml.jackson.databind.deser.impl.C4902g;
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import com.fasterxml.jackson.databind.util.C5105g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

@AbstractC4850a
/* loaded from: classes3.dex */
public class CollectionDeserializer extends ContainerDeserializerBase<Collection<Object>> implements AbstractC4877c {
    private static final long serialVersionUID = -1;
    protected final AbstractC4869d<Object> _delegateDeserializer;
    protected final AbstractC4869d<Object> _valueDeserializer;
    protected final AbstractC4908m _valueInstantiator;
    protected final AbstractC5000b _valueTypeDeserializer;

    public CollectionDeserializer(JavaType javaType, AbstractC4869d<Object> dVar, AbstractC5000b bVar, AbstractC4908m mVar) {
        this(javaType, dVar, bVar, mVar, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public CollectionDeserializer(JavaType javaType, AbstractC4869d<Object> dVar, AbstractC5000b bVar, AbstractC4908m mVar, AbstractC4869d<Object> dVar2, AbstractC4905j jVar, Boolean bool) {
        super(javaType, jVar, bool);
        this._valueDeserializer = dVar;
        this._valueTypeDeserializer = bVar;
        this._valueInstantiator = mVar;
        this._delegateDeserializer = dVar2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public CollectionDeserializer(CollectionDeserializer collectionDeserializer) {
        super(collectionDeserializer);
        this._valueDeserializer = collectionDeserializer._valueDeserializer;
        this._valueTypeDeserializer = collectionDeserializer._valueTypeDeserializer;
        this._valueInstantiator = collectionDeserializer._valueInstantiator;
        this._delegateDeserializer = collectionDeserializer._delegateDeserializer;
    }

    protected CollectionDeserializer withResolved(AbstractC4869d<?> dVar, AbstractC4869d<?> dVar2, AbstractC5000b bVar, AbstractC4905j jVar, Boolean bool) {
        return new CollectionDeserializer(this._containerType, dVar2, bVar, this._valueInstantiator, dVar, jVar, bool);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4869d
    public boolean isCachable() {
        return this._valueDeserializer == null && this._valueTypeDeserializer == null && this._delegateDeserializer == null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0097  */
    @Override // com.fasterxml.jackson.databind.deser.AbstractC4877c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.fasterxml.jackson.databind.deser.std.CollectionDeserializer createContextual(com.fasterxml.jackson.databind.DeserializationContext r8, com.fasterxml.jackson.databind.BeanProperty r9) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r7 = this;
            com.fasterxml.jackson.databind.deser.m r0 = r7._valueInstantiator
            if (r0 == 0) goto L71
            boolean r0 = r0.canCreateUsingDelegate()
            r1 = 1
            r2 = 0
            r3 = 2
            if (r0 == 0) goto L3b
            com.fasterxml.jackson.databind.deser.m r0 = r7._valueInstantiator
            com.fasterxml.jackson.databind.DeserializationConfig r4 = r8.getConfig()
            com.fasterxml.jackson.databind.JavaType r0 = r0.getDelegateType(r4)
            if (r0 != 0) goto L36
            com.fasterxml.jackson.databind.JavaType r4 = r7._containerType
            java.lang.Object[] r3 = new java.lang.Object[r3]
            com.fasterxml.jackson.databind.JavaType r5 = r7._containerType
            r3[r2] = r5
            com.fasterxml.jackson.databind.deser.m r2 = r7._valueInstantiator
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getName()
            r3[r1] = r2
            java.lang.String r1 = "Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'"
            java.lang.String r1 = java.lang.String.format(r1, r3)
            r8.reportBadDefinition(r4, r1)
        L36:
            com.fasterxml.jackson.databind.d r0 = r7.findDeserializer(r8, r0, r9)
            goto L72
        L3b:
            com.fasterxml.jackson.databind.deser.m r0 = r7._valueInstantiator
            boolean r0 = r0.canCreateUsingArrayDelegate()
            if (r0 == 0) goto L71
            com.fasterxml.jackson.databind.deser.m r0 = r7._valueInstantiator
            com.fasterxml.jackson.databind.DeserializationConfig r4 = r8.getConfig()
            com.fasterxml.jackson.databind.JavaType r0 = r0.getArrayDelegateType(r4)
            if (r0 != 0) goto L6c
            com.fasterxml.jackson.databind.JavaType r4 = r7._containerType
            java.lang.Object[] r3 = new java.lang.Object[r3]
            com.fasterxml.jackson.databind.JavaType r5 = r7._containerType
            r3[r2] = r5
            com.fasterxml.jackson.databind.deser.m r2 = r7._valueInstantiator
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getName()
            r3[r1] = r2
            java.lang.String r1 = "Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'"
            java.lang.String r1 = java.lang.String.format(r1, r3)
            r8.reportBadDefinition(r4, r1)
        L6c:
            com.fasterxml.jackson.databind.d r0 = r7.findDeserializer(r8, r0, r9)
            goto L72
        L71:
            r0 = 0
        L72:
            r2 = r0
            java.lang.Class<java.util.Collection> r0 = java.util.Collection.class
            com.fasterxml.jackson.annotation.JsonFormat$Feature r1 = com.fasterxml.jackson.annotation.JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY
            java.lang.Boolean r6 = r7.findFormatFeature(r8, r9, r0, r1)
            com.fasterxml.jackson.databind.d<java.lang.Object> r0 = r7._valueDeserializer
            com.fasterxml.jackson.databind.d r0 = r7.findConvertingContentDeserializer(r8, r9, r0)
            com.fasterxml.jackson.databind.JavaType r1 = r7._containerType
            com.fasterxml.jackson.databind.JavaType r1 = r1.getContentType()
            if (r0 != 0) goto L8e
            com.fasterxml.jackson.databind.d r0 = r8.findContextualValueDeserializer(r1, r9)
            goto L92
        L8e:
            com.fasterxml.jackson.databind.d r0 = r8.handleSecondaryContextualization(r0, r9, r1)
        L92:
            r3 = r0
            com.fasterxml.jackson.databind.jsontype.b r0 = r7._valueTypeDeserializer
            if (r0 == 0) goto L9b
            com.fasterxml.jackson.databind.jsontype.b r0 = r0.forProperty(r9)
        L9b:
            r4 = r0
            com.fasterxml.jackson.databind.deser.j r5 = r7.findContentNullProvider(r8, r9, r3)
            java.lang.Boolean r8 = r7._unwrapSingle
            if (r6 != r8) goto Lb6
            com.fasterxml.jackson.databind.deser.j r8 = r7._nullProvider
            if (r5 != r8) goto Lb6
            com.fasterxml.jackson.databind.d<java.lang.Object> r8 = r7._delegateDeserializer
            if (r2 != r8) goto Lb6
            com.fasterxml.jackson.databind.d<java.lang.Object> r8 = r7._valueDeserializer
            if (r3 != r8) goto Lb6
            com.fasterxml.jackson.databind.jsontype.b r8 = r7._valueTypeDeserializer
            if (r4 == r8) goto Lb5
            goto Lb6
        Lb5:
            return r7
        Lb6:
            r1 = r7
            com.fasterxml.jackson.databind.deser.std.CollectionDeserializer r8 = r1.withResolved(r2, r3, r4, r5, r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.std.CollectionDeserializer.createContextual(com.fasterxml.jackson.databind.DeserializationContext, com.fasterxml.jackson.databind.BeanProperty):com.fasterxml.jackson.databind.deser.std.CollectionDeserializer");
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
    public Collection<Object> deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        AbstractC4869d<Object> dVar = this._delegateDeserializer;
        if (dVar != null) {
            return (Collection) this._valueInstantiator.createUsingDelegate(deserializationContext, dVar.deserialize(jsonParser, deserializationContext));
        }
        if (jsonParser.mo53965a(JsonToken.VALUE_STRING)) {
            String G = jsonParser.mo52584G();
            if (G.length() == 0) {
                return (Collection) this._valueInstantiator.createFromString(deserializationContext, G);
            }
        }
        return deserialize(jsonParser, deserializationContext, createDefaultInstance(deserializationContext));
    }

    protected Collection<Object> createDefaultInstance(DeserializationContext deserializationContext) throws IOException {
        return (Collection) this._valueInstantiator.createUsingDefault(deserializationContext);
    }

    public Collection<Object> deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Collection<Object> collection) throws IOException {
        Object deserializeWithType;
        if (!jsonParser.mo53937z()) {
            return handleNonArray(jsonParser, deserializationContext, collection);
        }
        jsonParser.mo53963a(collection);
        AbstractC4869d<Object> dVar = this._valueDeserializer;
        if (dVar.getObjectIdReader() != null) {
            return _deserializeWithObjectId(jsonParser, deserializationContext, collection);
        }
        AbstractC5000b bVar = this._valueTypeDeserializer;
        while (true) {
            JsonToken n = jsonParser.mo52548n();
            if (n == JsonToken.END_ARRAY) {
                return collection;
            }
            try {
                if (n == JsonToken.VALUE_NULL) {
                    if (!this._skipNullValues) {
                        deserializeWithType = this._nullProvider.getNullValue(deserializationContext);
                    }
                } else if (bVar == null) {
                    deserializeWithType = dVar.deserialize(jsonParser, deserializationContext);
                } else {
                    deserializeWithType = dVar.deserializeWithType(jsonParser, deserializationContext, bVar);
                }
                collection.add(deserializeWithType);
            } catch (Exception e) {
                if (!(deserializationContext == null || deserializationContext.isEnabled(DeserializationFeature.WRAP_EXCEPTIONS))) {
                    C5105g.m52778b((Throwable) e);
                }
                throw JsonMappingException.wrapWithPath(e, collection, collection.size());
            }
        }
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdDeserializer, com.fasterxml.jackson.databind.AbstractC4869d
    public Object deserializeWithType(JsonParser jsonParser, DeserializationContext deserializationContext, AbstractC5000b bVar) throws IOException {
        return bVar.deserializeTypedFromArray(jsonParser, deserializationContext);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final Collection<Object> handleNonArray(JsonParser jsonParser, DeserializationContext deserializationContext, Collection<Object> collection) throws IOException {
        Object obj;
        if (!(this._unwrapSingle == Boolean.TRUE || (this._unwrapSingle == null && deserializationContext.isEnabled(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY)))) {
            return (Collection) deserializationContext.handleUnexpectedToken(this._containerType.getRawClass(), jsonParser);
        }
        AbstractC4869d<Object> dVar = this._valueDeserializer;
        AbstractC5000b bVar = this._valueTypeDeserializer;
        try {
            if (jsonParser.mo53940w() == JsonToken.VALUE_NULL) {
                if (this._skipNullValues) {
                    return collection;
                }
                obj = this._nullProvider.getNullValue(deserializationContext);
            } else if (bVar == null) {
                obj = dVar.deserialize(jsonParser, deserializationContext);
            } else {
                obj = dVar.deserializeWithType(jsonParser, deserializationContext, bVar);
            }
            collection.add(obj);
            return collection;
        } catch (Exception e) {
            throw JsonMappingException.wrapWithPath(e, Object.class, collection.size());
        }
    }

    protected Collection<Object> _deserializeWithObjectId(JsonParser jsonParser, DeserializationContext deserializationContext, Collection<Object> collection) throws IOException {
        Object deserializeWithType;
        if (!jsonParser.mo53937z()) {
            return handleNonArray(jsonParser, deserializationContext, collection);
        }
        jsonParser.mo53963a(collection);
        AbstractC4869d<Object> dVar = this._valueDeserializer;
        AbstractC5000b bVar = this._valueTypeDeserializer;
        C4914b bVar2 = new C4914b(this._containerType.getContentType().getRawClass(), collection);
        while (true) {
            JsonToken n = jsonParser.mo52548n();
            if (n == JsonToken.END_ARRAY) {
                return collection;
            }
            try {
            } catch (UnresolvedForwardReference e) {
                e.getRoid().m53626a(bVar2.m53611a(e));
            } catch (Exception e2) {
                if (!(deserializationContext == null || deserializationContext.isEnabled(DeserializationFeature.WRAP_EXCEPTIONS))) {
                    C5105g.m52778b((Throwable) e2);
                }
                throw JsonMappingException.wrapWithPath(e2, collection, collection.size());
            }
            if (n == JsonToken.VALUE_NULL) {
                if (!this._skipNullValues) {
                    deserializeWithType = this._nullProvider.getNullValue(deserializationContext);
                }
            } else if (bVar == null) {
                deserializeWithType = dVar.deserialize(jsonParser, deserializationContext);
            } else {
                deserializeWithType = dVar.deserializeWithType(jsonParser, deserializationContext, bVar);
            }
            bVar2.m53610a(deserializeWithType);
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$b */
    /* loaded from: classes4.dex */
    public static class C4914b {

        /* renamed from: a */
        private final Class<?> f14661a;

        /* renamed from: b */
        private final Collection<Object> f14662b;

        /* renamed from: c */
        private List<C4913a> f14663c = new ArrayList();

        public C4914b(Class<?> cls, Collection<Object> collection) {
            this.f14661a = cls;
            this.f14662b = collection;
        }

        /* renamed from: a */
        public void m53610a(Object obj) {
            if (this.f14663c.isEmpty()) {
                this.f14662b.add(obj);
                return;
            }
            List<C4913a> list = this.f14663c;
            list.get(list.size() - 1).f14659a.add(obj);
        }

        /* renamed from: a */
        public C4902g.AbstractC4903a m53611a(UnresolvedForwardReference unresolvedForwardReference) {
            C4913a aVar = new C4913a(this, unresolvedForwardReference, this.f14661a);
            this.f14663c.add(aVar);
            return aVar;
        }

        /* renamed from: a */
        public void m53609a(Object obj, Object obj2) throws IOException {
            Iterator<C4913a> it2 = this.f14663c.iterator();
            Collection collection = this.f14662b;
            while (it2.hasNext()) {
                C4913a next = it2.next();
                if (next.m53618b(obj)) {
                    it2.remove();
                    collection.add(obj2);
                    collection.addAll(next.f14659a);
                    return;
                }
                collection = next.f14659a;
            }
            throw new IllegalArgumentException("Trying to resolve a forward reference with id [" + obj + "] that wasn't previously seen as unresolved.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.fasterxml.jackson.databind.deser.std.CollectionDeserializer$a */
    /* loaded from: classes4.dex */
    public static final class C4913a extends C4902g.AbstractC4903a {

        /* renamed from: a */
        public final List<Object> f14659a = new ArrayList();

        /* renamed from: b */
        private final C4914b f14660b;

        C4913a(C4914b bVar, UnresolvedForwardReference unresolvedForwardReference, Class<?> cls) {
            super(unresolvedForwardReference, cls);
            this.f14660b = bVar;
        }

        @Override // com.fasterxml.jackson.databind.deser.impl.C4902g.AbstractC4903a
        /* renamed from: a */
        public void mo53603a(Object obj, Object obj2) throws IOException {
            this.f14660b.m53609a(obj, obj2);
        }
    }
}
