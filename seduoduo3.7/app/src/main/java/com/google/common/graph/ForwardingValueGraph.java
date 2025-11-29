package com.google.common.graph;

import java.util.Set;

/* loaded from: classes2.dex */
public abstract class ForwardingValueGraph<N, V> extends AbstractValueGraph<N, V> {
    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* renamed from: a */
    public Set<N> mo17409a(N n) {
        return mo17445f().mo17409a(n);
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* renamed from: c */
    public boolean mo17406c() {
        return mo17445f().mo17406c();
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* renamed from: d */
    public Set<N> mo17404d() {
        return mo17445f().mo17404d();
    }

    @Override // com.google.common.graph.AbstractBaseGraph
    /* renamed from: e */
    public long mo17447e() {
        return mo17445f().mo17410a().size();
    }

    @Override // com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    /* renamed from: f */
    public int mo17401f(N n) {
        return mo17445f().mo17401f(n);
    }

    /* renamed from: f */
    public abstract ValueGraph<N, V> mo17445f();

    @Override // com.google.common.graph.ValueGraph
    /* renamed from: a */
    public V mo17408a(N n, N n2, V v) {
        return mo17445f().mo17408a(n, n2, v);
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* renamed from: b */
    public boolean mo17407b() {
        return mo17445f().mo17407b();
    }

    @Override // com.google.common.graph.BaseGraph
    /* renamed from: c */
    public Set<N> mo17405c(N n) {
        return mo17445f().mo17405c(n);
    }

    @Override // com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    /* renamed from: d */
    public int mo17403d(N n) {
        return mo17445f().mo17403d(n);
    }

    @Override // com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
    /* renamed from: e */
    public int mo17402e(N n) {
        return mo17445f().mo17402e(n);
    }

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
    /* renamed from: b */
    public Set<N> mo17257b(N n) {
        return mo17445f().mo17257b((ValueGraph<N, V>) n);
    }
}
