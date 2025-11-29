package com.google.common.graph;

import com.google.common.collect.BiMap;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes2.dex */
public final class DirectedNetworkConnections<N, E> extends AbstractDirectedNetworkConnections<N, E> {
    @Override // com.google.common.graph.NetworkConnections
    /* renamed from: a */
    public Set<N> mo17425a() {
        return Collections.unmodifiableSet(((BiMap) this.f25731b).values());
    }

    @Override // com.google.common.graph.NetworkConnections
    /* renamed from: b */
    public Set<N> mo17423b() {
        return Collections.unmodifiableSet(((BiMap) this.f25730a).values());
    }
}
