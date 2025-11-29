package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.annotation.AbstractC4738ab;
import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.AbstractC4928h;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.InjectableValues;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.cfg.AbstractC4867c;
import com.fasterxml.jackson.databind.deser.impl.C4902g;
import com.fasterxml.jackson.databind.introspect.AbstractC4937a;
import com.fasterxml.jackson.databind.util.C5105g;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public abstract class DefaultDeserializationContext extends DeserializationContext implements Serializable {
    private static final long serialVersionUID = 1;
    private List<AbstractC4738ab> _objectIdResolvers;
    protected transient LinkedHashMap<ObjectIdGenerator.IdKey, C4902g> _objectIds;

    public abstract DefaultDeserializationContext createInstance(DeserializationConfig deserializationConfig, JsonParser jsonParser, InjectableValues injectableValues);

    public abstract DefaultDeserializationContext with(AbstractC4883g gVar);

    protected DefaultDeserializationContext(AbstractC4883g gVar, DeserializerCache deserializerCache) {
        super(gVar, deserializerCache);
    }

    protected DefaultDeserializationContext(DefaultDeserializationContext defaultDeserializationContext, DeserializationConfig deserializationConfig, JsonParser jsonParser, InjectableValues injectableValues) {
        super(defaultDeserializationContext, deserializationConfig, jsonParser, injectableValues);
    }

    protected DefaultDeserializationContext(DefaultDeserializationContext defaultDeserializationContext, AbstractC4883g gVar) {
        super(defaultDeserializationContext, gVar);
    }

    protected DefaultDeserializationContext(DefaultDeserializationContext defaultDeserializationContext) {
        super(defaultDeserializationContext);
    }

    public DefaultDeserializationContext copy() {
        throw new IllegalStateException("DefaultDeserializationContext sub-class not overriding copy()");
    }

    @Override // com.fasterxml.jackson.databind.DeserializationContext
    public C4902g findObjectId(Object obj, ObjectIdGenerator<?> objectIdGenerator, AbstractC4738ab abVar) {
        AbstractC4738ab abVar2 = null;
        if (obj == null) {
            return null;
        }
        ObjectIdGenerator.IdKey key = objectIdGenerator.key(obj);
        LinkedHashMap<ObjectIdGenerator.IdKey, C4902g> linkedHashMap = this._objectIds;
        if (linkedHashMap == null) {
            this._objectIds = new LinkedHashMap<>();
        } else {
            C4902g gVar = linkedHashMap.get(key);
            if (gVar != null) {
                return gVar;
            }
        }
        List<AbstractC4738ab> list = this._objectIdResolvers;
        if (list != null) {
            Iterator<AbstractC4738ab> it2 = list.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                AbstractC4738ab next = it2.next();
                if (next.mo54866a(abVar)) {
                    abVar2 = next;
                    break;
                }
            }
        } else {
            this._objectIdResolvers = new ArrayList(8);
        }
        if (abVar2 == null) {
            abVar2 = abVar.mo54865a(this);
            this._objectIdResolvers.add(abVar2);
        }
        C4902g createReadableObjectId = createReadableObjectId(key);
        createReadableObjectId.m53628a(abVar2);
        this._objectIds.put(key, createReadableObjectId);
        return createReadableObjectId;
    }

    protected C4902g createReadableObjectId(ObjectIdGenerator.IdKey idKey) {
        return new C4902g(idKey);
    }

    @Override // com.fasterxml.jackson.databind.DeserializationContext
    public void checkUnresolvedObjectId() throws UnresolvedForwardReference {
        if (this._objectIds != null && isEnabled(DeserializationFeature.FAIL_ON_UNRESOLVED_OBJECT_IDS)) {
            UnresolvedForwardReference unresolvedForwardReference = null;
            for (Map.Entry<ObjectIdGenerator.IdKey, C4902g> entry : this._objectIds.entrySet()) {
                C4902g value = entry.getValue();
                if (value.m53623c() && !tryToResolveUnresolvedObjectId(value)) {
                    if (unresolvedForwardReference == null) {
                        unresolvedForwardReference = new UnresolvedForwardReference(getParser(), "Unresolved forward references for: ");
                    }
                    Object obj = value.m53629a().key;
                    Iterator<C4902g.AbstractC4903a> d = value.m53622d();
                    while (d.hasNext()) {
                        C4902g.AbstractC4903a next = d.next();
                        unresolvedForwardReference.addUnresolvedId(obj, next.m53619b(), next.m53620a());
                    }
                }
            }
            if (unresolvedForwardReference != null) {
                throw unresolvedForwardReference;
            }
        }
    }

    protected boolean tryToResolveUnresolvedObjectId(C4902g gVar) {
        return gVar.m53627a((DeserializationContext) this);
    }

    @Override // com.fasterxml.jackson.databind.DeserializationContext
    public AbstractC4869d<Object> deserializerInstance(AbstractC4937a aVar, Object obj) throws JsonMappingException {
        AbstractC4869d<?> dVar;
        AbstractC4869d<?> dVar2 = null;
        if (obj == null) {
            return null;
        }
        if (obj instanceof AbstractC4869d) {
            dVar = (AbstractC4869d) obj;
        } else if (obj instanceof Class) {
            Class<?> cls = (Class) obj;
            if (cls == AbstractC4869d.AbstractC4870a.class || C5105g.m52765f(cls)) {
                return null;
            }
            if (AbstractC4869d.class.isAssignableFrom(cls)) {
                AbstractC4867c handlerInstantiator = this._config.getHandlerInstantiator();
                if (handlerInstantiator != null) {
                    dVar2 = handlerInstantiator.m53811a(this._config, aVar, cls);
                }
                dVar = dVar2 == null ? (AbstractC4869d) C5105g.m52781b(cls, this._config.canOverrideAccessModifiers()) : dVar2;
            } else {
                throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<JsonDeserializer>");
            }
        } else {
            throw new IllegalStateException("AnnotationIntrospector returned deserializer definition of type " + obj.getClass().getName() + "; expected type JsonDeserializer or Class<JsonDeserializer> instead");
        }
        if (dVar instanceof AbstractC4906k) {
            ((AbstractC4906k) dVar).resolve(this);
        }
        return dVar;
    }

    @Override // com.fasterxml.jackson.databind.DeserializationContext
    public final AbstractC4928h keyDeserializerInstance(AbstractC4937a aVar, Object obj) throws JsonMappingException {
        AbstractC4928h hVar;
        AbstractC4928h hVar2 = null;
        if (obj == null) {
            return null;
        }
        if (obj instanceof AbstractC4928h) {
            hVar = (AbstractC4928h) obj;
        } else if (obj instanceof Class) {
            Class<?> cls = (Class) obj;
            if (cls == AbstractC4928h.AbstractC4929a.class || C5105g.m52765f(cls)) {
                return null;
            }
            if (AbstractC4928h.class.isAssignableFrom(cls)) {
                AbstractC4867c handlerInstantiator = this._config.getHandlerInstantiator();
                if (handlerInstantiator != null) {
                    hVar2 = handlerInstantiator.m53806b(this._config, aVar, cls);
                }
                hVar = hVar2 == null ? (AbstractC4928h) C5105g.m52781b(cls, this._config.canOverrideAccessModifiers()) : hVar2;
            } else {
                throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<KeyDeserializer>");
            }
        } else {
            throw new IllegalStateException("AnnotationIntrospector returned key deserializer definition of type " + obj.getClass().getName() + "; expected type KeyDeserializer or Class<KeyDeserializer> instead");
        }
        if (hVar instanceof AbstractC4906k) {
            ((AbstractC4906k) hVar).resolve(this);
        }
        return hVar;
    }

    /* loaded from: classes3.dex */
    public static final class Impl extends DefaultDeserializationContext {
        private static final long serialVersionUID = 1;

        public Impl(AbstractC4883g gVar) {
            super(gVar, (DeserializerCache) null);
        }

        protected Impl(Impl impl, DeserializationConfig deserializationConfig, JsonParser jsonParser, InjectableValues injectableValues) {
            super(impl, deserializationConfig, jsonParser, injectableValues);
        }

        protected Impl(Impl impl) {
            super(impl);
        }

        protected Impl(Impl impl, AbstractC4883g gVar) {
            super(impl, gVar);
        }

        @Override // com.fasterxml.jackson.databind.deser.DefaultDeserializationContext
        public DefaultDeserializationContext copy() {
            C5105g.m52799a(Impl.class, this, "copy");
            return new Impl(this);
        }

        @Override // com.fasterxml.jackson.databind.deser.DefaultDeserializationContext
        public DefaultDeserializationContext createInstance(DeserializationConfig deserializationConfig, JsonParser jsonParser, InjectableValues injectableValues) {
            return new Impl(this, deserializationConfig, jsonParser, injectableValues);
        }

        @Override // com.fasterxml.jackson.databind.deser.DefaultDeserializationContext
        public DefaultDeserializationContext with(AbstractC4883g gVar) {
            return new Impl(this, gVar);
        }
    }
}
