package com.google.common.graph;

import com.google.common.graph.GraphConstants;

/* loaded from: classes2.dex */
public final class ConfigurableMutableGraph<N> extends ForwardingGraph<N> implements MutableGraph<N> {

    /* renamed from: a */
    public final MutableValueGraph<N, GraphConstants.Presence> f25738a;

    @Override // com.google.common.graph.ForwardingGraph
    /* renamed from: f */
    public BaseGraph<N> mo17444f() {
        return this.f25738a;
    }
}
