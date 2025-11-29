package com.google.common.graph;

import com.google.common.collect.AbstractIterator;
import com.google.common.collect.UnmodifiableIterator;
import java.util.AbstractSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public final class DirectedGraphConnections<N, V> implements GraphConnections<N, V> {

    /* renamed from: a */
    public static final Object f25748a = new Object();

    /* renamed from: b */
    public final Map<N, Object> f25749b;

    /* renamed from: c */
    public int f25750c;

    /* renamed from: d */
    public int f25751d;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class PredAndSucc {

        /* renamed from: a */
        public final Object f25754a;
    }

    /* renamed from: d */
    public static boolean m17466d(Object obj) {
        return obj == f25748a || (obj instanceof PredAndSucc);
    }

    /* renamed from: e */
    public static boolean m17465e(Object obj) {
        return (obj == f25748a || obj == null) ? false : true;
    }

    @Override // com.google.common.graph.GraphConnections
    /* renamed from: a */
    public Set<N> mo17418a() {
        return new AbstractSet<N>() { // from class: com.google.common.graph.DirectedGraphConnections.2
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return DirectedGraphConnections.m17465e(DirectedGraphConnections.this.f25749b.get(obj));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return DirectedGraphConnections.this.f25751d;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public UnmodifiableIterator<N> iterator() {
                final Iterator it = DirectedGraphConnections.this.f25749b.entrySet().iterator();
                return new AbstractIterator<N>() { // from class: com.google.common.graph.DirectedGraphConnections.2.1
                    @Override // com.google.common.collect.AbstractIterator
                    /* renamed from: a */
                    public N mo17275a() {
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            if (DirectedGraphConnections.m17465e(entry.getValue())) {
                                return (N) entry.getKey();
                            }
                        }
                        return m18746c();
                    }
                };
            }
        };
    }

    @Override // com.google.common.graph.GraphConnections
    /* renamed from: a */
    public V mo17417a(N n) {
        V v = (V) this.f25749b.get(n);
        if (v == f25748a) {
            return null;
        }
        return v instanceof PredAndSucc ? (V) ((PredAndSucc) v).f25754a : v;
    }

    @Override // com.google.common.graph.GraphConnections
    /* renamed from: b */
    public Set<N> mo17416b() {
        return new AbstractSet<N>() { // from class: com.google.common.graph.DirectedGraphConnections.1
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                return DirectedGraphConnections.m17466d(DirectedGraphConnections.this.f25749b.get(obj));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return DirectedGraphConnections.this.f25750c;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public UnmodifiableIterator<N> iterator() {
                final Iterator it = DirectedGraphConnections.this.f25749b.entrySet().iterator();
                return new AbstractIterator<N>() { // from class: com.google.common.graph.DirectedGraphConnections.1.1
                    @Override // com.google.common.collect.AbstractIterator
                    /* renamed from: a */
                    public N mo17275a() {
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            if (DirectedGraphConnections.m17466d(entry.getValue())) {
                                return (N) entry.getKey();
                            }
                        }
                        return m18746c();
                    }
                };
            }
        };
    }

    @Override // com.google.common.graph.GraphConnections
    /* renamed from: c */
    public Set<N> mo17415c() {
        return Collections.unmodifiableSet(this.f25749b.keySet());
    }
}
