package com.google.common.graph;

import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public final class UndirectedGraphConnections<N, V> implements GraphConnections<N, V> {

    /* renamed from: a */
    public final Map<N, V> f25822a;

    @Override // com.google.common.graph.GraphConnections
    /* renamed from: a */
    public Set<N> mo17418a() {
        return mo17415c();
    }

    @Override // com.google.common.graph.GraphConnections
    /* renamed from: b */
    public Set<N> mo17416b() {
        return mo17415c();
    }

    @Override // com.google.common.graph.GraphConnections
    /* renamed from: c */
    public Set<N> mo17415c() {
        return Collections.unmodifiableSet(this.f25822a.keySet());
    }

    @Override // com.google.common.graph.GraphConnections
    /* renamed from: a */
    public V mo17417a(N n) {
        return this.f25822a.get(n);
    }
}
