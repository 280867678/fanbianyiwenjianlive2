package com.google.common.graph;

import com.google.common.base.Preconditions;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public abstract class AbstractUndirectedNetworkConnections<N, E> implements NetworkConnections<N, E> {

    /* renamed from: a */
    public final Map<E, N> f25736a;

    @Override // com.google.common.graph.NetworkConnections
    /* renamed from: a */
    public Set<N> mo17425a() {
        return mo17411c();
    }

    @Override // com.google.common.graph.NetworkConnections
    /* renamed from: b */
    public Set<N> mo17423b() {
        return mo17411c();
    }

    @Override // com.google.common.graph.NetworkConnections
    /* renamed from: a */
    public N mo17424a(E e) {
        N n = this.f25736a.get(e);
        Preconditions.m19035a(n);
        return n;
    }
}
