package com.google.common.graph;

import com.google.common.annotations.Beta;
import java.util.Set;

@Beta
/* loaded from: classes2.dex */
public interface Graph<N> extends BaseGraph<N> {
    @Override // com.google.common.graph.BaseGraph
    /* renamed from: a */
    Set<EndpointPair<N>> mo17410a();

    @Override // 
    /* renamed from: a */
    Set<N> mo17409a(N n);

    @Override // 
    /* renamed from: b */
    Set<N> mo17257b(N n);

    @Override // 
    /* renamed from: b */
    boolean mo17407b();

    @Override // 
    /* renamed from: c */
    boolean mo17406c();

    @Override // 
    /* renamed from: d */
    Set<N> mo17404d();

    @Override // com.google.common.graph.BaseGraph
    /* renamed from: e */
    int mo17402e(N n);

    @Override // com.google.common.graph.BaseGraph
    /* renamed from: f */
    int mo17401f(N n);
}
