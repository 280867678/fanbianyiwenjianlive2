package com.google.common.graph;

import com.google.common.annotations.Beta;
import java.util.Set;

@Beta
/* loaded from: classes2.dex */
public interface ValueGraph<N, V> extends BaseGraph<N> {
    /* renamed from: a */
    V mo17408a(N n, N n2, V v);

    @Override // com.google.common.graph.BaseGraph
    /* renamed from: a */
    Set<EndpointPair<N>> mo17410a();

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* renamed from: a */
    Set<N> mo17409a(N n);

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
    /* renamed from: b */
    Set<N> mo17257b(N n);

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* renamed from: b */
    boolean mo17407b();

    @Override // com.google.common.graph.BaseGraph
    /* renamed from: c */
    Set<N> mo17405c(N n);

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* renamed from: c */
    boolean mo17406c();

    @Override // com.google.common.graph.BaseGraph
    /* renamed from: d */
    int mo17403d(N n);

    @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
    /* renamed from: d */
    Set<N> mo17404d();

    @Override // com.google.common.graph.BaseGraph
    /* renamed from: e */
    int mo17402e(N n);

    @Override // com.google.common.graph.BaseGraph
    /* renamed from: f */
    int mo17401f(N n);
}
