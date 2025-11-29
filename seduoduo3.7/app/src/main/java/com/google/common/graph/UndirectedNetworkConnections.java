package com.google.common.graph;

import com.google.common.collect.BiMap;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes2.dex */
public final class UndirectedNetworkConnections<N, E> extends AbstractUndirectedNetworkConnections<N, E> {
    @Override // com.google.common.graph.NetworkConnections
    /* renamed from: c */
    public Set<N> mo17411c() {
        return Collections.unmodifiableSet(((BiMap) this.f25736a).values());
    }
}
