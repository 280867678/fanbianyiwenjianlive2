package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.introspect.AbstractC4950k;
import com.fasterxml.jackson.databind.type.ClassKey;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class SimpleMixInResolver implements AbstractC4950k.AbstractC4951a, Serializable {
    private static final long serialVersionUID = 1;
    protected Map<ClassKey, Class<?>> _localMixIns;
    protected final AbstractC4950k.AbstractC4951a _overrides;

    public SimpleMixInResolver(AbstractC4950k.AbstractC4951a aVar) {
        this._overrides = aVar;
    }

    protected SimpleMixInResolver(AbstractC4950k.AbstractC4951a aVar, Map<ClassKey, Class<?>> map) {
        this._overrides = aVar;
        this._localMixIns = map;
    }

    public SimpleMixInResolver withOverrides(AbstractC4950k.AbstractC4951a aVar) {
        return new SimpleMixInResolver(aVar, this._localMixIns);
    }

    public SimpleMixInResolver withoutLocalDefinitions() {
        return new SimpleMixInResolver(this._overrides, null);
    }

    public void setLocalDefinitions(Map<Class<?>, Class<?>> map) {
        if (map == null || map.isEmpty()) {
            this._localMixIns = null;
            return;
        }
        HashMap hashMap = new HashMap(map.size());
        for (Map.Entry<Class<?>, Class<?>> entry : map.entrySet()) {
            hashMap.put(new ClassKey(entry.getKey()), entry.getValue());
        }
        this._localMixIns = hashMap;
    }

    public void addLocalDefinition(Class<?> cls, Class<?> cls2) {
        if (this._localMixIns == null) {
            this._localMixIns = new HashMap();
        }
        this._localMixIns.put(new ClassKey(cls), cls2);
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4950k.AbstractC4951a
    public SimpleMixInResolver copy() {
        AbstractC4950k.AbstractC4951a aVar = this._overrides;
        HashMap hashMap = null;
        AbstractC4950k.AbstractC4951a copy = aVar == null ? null : aVar.copy();
        Map<ClassKey, Class<?>> map = this._localMixIns;
        if (map != null) {
            hashMap = new HashMap(map);
        }
        return new SimpleMixInResolver(copy, hashMap);
    }

    @Override // com.fasterxml.jackson.databind.introspect.AbstractC4950k.AbstractC4951a
    public Class<?> findMixInClassFor(Class<?> cls) {
        Map<ClassKey, Class<?>> map;
        AbstractC4950k.AbstractC4951a aVar = this._overrides;
        Class<?> findMixInClassFor = aVar == null ? null : aVar.findMixInClassFor(cls);
        return (findMixInClassFor != null || (map = this._localMixIns) == null) ? findMixInClassFor : map.get(new ClassKey(cls));
    }

    public int localSize() {
        Map<ClassKey, Class<?>> map = this._localMixIns;
        if (map == null) {
            return 0;
        }
        return map.size();
    }
}
