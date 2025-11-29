package com.google.common.graph;

import com.google.common.annotations.Beta;

@Beta
/* loaded from: classes2.dex */
public class ImmutableGraph<N> extends ForwardingGraph<N> {

    /* renamed from: a */
    public final BaseGraph<N> f25782a;

    @Override // com.google.common.graph.ForwardingGraph
    /* renamed from: f */
    public BaseGraph<N> mo17444f() {
        return this.f25782a;
    }
}
