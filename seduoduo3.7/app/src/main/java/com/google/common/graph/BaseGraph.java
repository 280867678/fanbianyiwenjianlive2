package com.google.common.graph;

import java.util.Set;

/* loaded from: classes2.dex */
public interface BaseGraph<N> extends SuccessorsFunction<N>, PredecessorsFunction<N> {
    /* renamed from: a */
    Set<EndpointPair<N>> mo17410a();

    /* renamed from: a */
    Set<N> mo17409a(N n);

    @Override // com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
    /* renamed from: b */
    Set<N> mo17257b(N n);

    /* renamed from: b */
    boolean mo17407b();

    /* renamed from: c */
    Set<N> mo17405c(N n);

    /* renamed from: c */
    boolean mo17406c();

    /* renamed from: d */
    int mo17403d(N n);

    /* renamed from: d */
    Set<N> mo17404d();

    /* renamed from: e */
    int mo17402e(N n);

    /* renamed from: f */
    int mo17401f(N n);
}
