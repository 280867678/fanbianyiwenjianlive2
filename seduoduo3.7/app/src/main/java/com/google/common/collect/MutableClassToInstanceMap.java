package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.primitives.Primitives;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

@GwtIncompatible
/* loaded from: classes2.dex */
public final class MutableClassToInstanceMap<B> extends ForwardingMap<Class<? extends B>, B> implements ClassToInstanceMap<B>, Serializable {

    /* renamed from: a */
    public final Map<Class<? extends B>, B> f25419a;

    /* loaded from: classes2.dex */
    private static final class SerializedForm<B> implements Serializable {
    }

    /* renamed from: b */
    public static <B, T extends B> T m17898b(Class<T> cls, B b) {
        return (T) Primitives.m17102a(cls).cast(b);
    }

    /* renamed from: c */
    public B put(Class<? extends B> cls, B b) {
        return (B) super.put(cls, m17898b(cls, b));
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map
    public Set<Map.Entry<Class<? extends B>, B>> entrySet() {
        return new ForwardingSet<Map.Entry<Class<? extends B>, B>>() { // from class: com.google.common.collect.MutableClassToInstanceMap.2
            @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<Class<? extends B>, B>> iterator() {
                return new TransformedIterator<Map.Entry<Class<? extends B>, B>, Map.Entry<Class<? extends B>, B>>(mo16793q().iterator()) { // from class: com.google.common.collect.MutableClassToInstanceMap.2.1
                    @Override // com.google.common.collect.TransformedIterator
                    /* renamed from: a */
                    public /* bridge */ /* synthetic */ Object mo17646a(Object obj) {
                        return m17896a((Map.Entry) ((Map.Entry) obj));
                    }

                    /* renamed from: a */
                    public Map.Entry<Class<? extends B>, B> m17896a(Map.Entry<Class<? extends B>, B> entry) {
                        return MutableClassToInstanceMap.m17899a(entry);
                    }
                };
            }

            @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
            public Object[] toArray() {
                return m18491r();
            }

            @Override // com.google.common.collect.ForwardingCollection, java.util.Collection, java.util.Set
            public <T> T[] toArray(T[] tArr) {
                return (T[]) m18494a(tArr);
            }

            @Override // com.google.common.collect.ForwardingSet, com.google.common.collect.ForwardingCollection, com.google.common.collect.ForwardingObject
            /* renamed from: q */
            public Set<Map.Entry<Class<? extends B>, B>> mo16793q() {
                return MutableClassToInstanceMap.this.mo16793q().entrySet();
            }
        };
    }

    @Override // com.google.common.collect.ForwardingMap, java.util.Map
    public void putAll(Map<? extends Class<? extends B>, ? extends B> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            m17898b((Class) entry.getKey(), entry.getValue());
        }
        super.putAll(linkedHashMap);
    }

    /* renamed from: a */
    public static <B> Map.Entry<Class<? extends B>, B> m17899a(final Map.Entry<Class<? extends B>, B> entry) {
        return new ForwardingMapEntry<Class<? extends B>, B>() { // from class: com.google.common.collect.MutableClassToInstanceMap.1
            @Override // com.google.common.collect.ForwardingMapEntry, java.util.Map.Entry
            public B setValue(B b) {
                return (B) super.setValue(MutableClassToInstanceMap.m17898b(getKey(), b));
            }

            @Override // com.google.common.collect.ForwardingMapEntry, com.google.common.collect.ForwardingObject
            /* renamed from: q */
            public Map.Entry<Class<? extends B>, B> mo16793q() {
                return entry;
            }
        };
    }

    @Override // com.google.common.collect.ForwardingMap, com.google.common.collect.ForwardingObject
    /* renamed from: q */
    public Map<Class<? extends B>, B> mo16793q() {
        return this.f25419a;
    }
}
