package com.google.common.graph;

import com.google.common.annotations.Beta;

@Beta
/* loaded from: classes2.dex */
public abstract class AbstractGraph<N> extends AbstractBaseGraph<N> implements Graph<N> {
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Graph)) {
            return false;
        }
        Graph graph = (Graph) obj;
        return mo17407b() == graph.mo17407b() && mo17404d().equals(graph.mo17404d()) && mo17410a().equals(graph.mo17410a());
    }

    public final int hashCode() {
        return mo17410a().hashCode();
    }

    public String toString() {
        return "isDirected: " + mo17407b() + ", allowsSelfLoops: " + mo17406c() + ", nodes: " + mo17404d() + ", edges: " + mo17410a();
    }
}
