package com.google.common.graph;

import com.google.common.base.Preconditions;
import java.util.Set;

/* loaded from: classes2.dex */
public class ConfigurableValueGraph<N, V> extends AbstractValueGraph<N, V> {

    /* renamed from: a */
    public final boolean f25744a;

    /* renamed from: b */
    public final boolean f25745b;

    /* renamed from: c */
    public final MapIteratorCache<N, GraphConnections<N, V>> f25746c;

    /* renamed from: d */
    public long f25747d;

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* renamed from: a */
    public Set<N> mo17409a(N n) {
        return m17472g(n).mo17416b();
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* renamed from: c */
    public boolean mo17406c() {
        return this.f25745b;
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* renamed from: d */
    public Set<N> mo17404d() {
        return this.f25746c.m17443a();
    }

    @Override // com.google.common.graph.AbstractBaseGraph
    /* renamed from: e */
    public long mo17447e() {
        return this.f25747d;
    }

    /* renamed from: g */
    public final GraphConnections<N, V> m17472g(N n) {
        GraphConnections<N, V> b = this.f25746c.mo17436b(n);
        if (b != null) {
            return b;
        }
        Preconditions.m19035a(n);
        throw new IllegalArgumentException("Node " + n + " is not an element of this graph.");
    }

    @Override // com.google.common.graph.ValueGraph
    /* renamed from: a */
    public V mo17408a(N n, N n2, V v) {
        Preconditions.m19035a(n);
        Preconditions.m19035a(n2);
        return m17473b(n, n2, v);
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* renamed from: b */
    public boolean mo17407b() {
        return this.f25744a;
    }

    @Override // com.google.common.graph.BaseGraph
    /* renamed from: c */
    public Set<N> mo17405c(N n) {
        return m17472g(n).mo17415c();
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
    /* renamed from: b */
    public Set<N> mo17257b(N n) {
        return m17472g(n).mo17418a();
    }

    /* renamed from: b */
    public final V m17473b(N n, N n2, V v) {
        GraphConnections<N, V> b = this.f25746c.mo17436b(n);
        V a = b == null ? null : b.mo17417a(n2);
        return a == null ? v : a;
    }
}
