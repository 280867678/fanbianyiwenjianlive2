package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.common.base.Function;
import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Set;

@Beta
/* loaded from: classes2.dex */
public abstract class AbstractValueGraph<N, V> extends AbstractBaseGraph<N> implements ValueGraph<N, V> {

    /* renamed from: com.google.common.graph.AbstractValueGraph$1 */
    /* loaded from: classes2.dex */
    public class C37681 extends AbstractGraph<N> {
        public final /* synthetic */ AbstractValueGraph this$0;

        @Override // com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        /* renamed from: a */
        public Set<EndpointPair<N>> mo17410a() {
            return this.this$0.mo17410a();
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        /* renamed from: c */
        public boolean mo17406c() {
            return this.this$0.mo17406c();
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        /* renamed from: d */
        public Set<N> mo17404d() {
            return this.this$0.mo17404d();
        }

        @Override // com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        /* renamed from: e */
        public int mo17402e(N n) {
            return this.this$0.mo17402e(n);
        }

        @Override // com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        /* renamed from: f */
        public int mo17401f(N n) {
            return this.this$0.mo17401f(n);
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        /* renamed from: a */
        public Set<N> mo17409a(N n) {
            return this.this$0.mo17409a((AbstractValueGraph) n);
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        /* renamed from: b */
        public boolean mo17407b() {
            return this.this$0.mo17407b();
        }

        @Override // com.google.common.graph.BaseGraph
        /* renamed from: c */
        public Set<N> mo17405c(N n) {
            return this.this$0.mo17405c(n);
        }

        @Override // com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        /* renamed from: d */
        public int mo17403d(N n) {
            return this.this$0.mo17403d(n);
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
        /* renamed from: b */
        public Set<N> mo17257b(N n) {
            return this.this$0.mo17257b((AbstractValueGraph) n);
        }
    }

    /* renamed from: a */
    public static <N, V> Map<EndpointPair<N>, V> m17477a(final ValueGraph<N, V> valueGraph) {
        return Maps.m18049a((Set) valueGraph.mo17410a(), (Function) new Function<EndpointPair<N>, V>() { // from class: com.google.common.graph.AbstractValueGraph.2
            /* renamed from: a */
            public V apply(EndpointPair<N> endpointPair) {
                return (V) ValueGraph.this.mo17408a(endpointPair.m17454e(), endpointPair.m17453h(), null);
            }
        });
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ValueGraph)) {
            return false;
        }
        ValueGraph valueGraph = (ValueGraph) obj;
        return mo17407b() == valueGraph.mo17407b() && mo17404d().equals(valueGraph.mo17404d()) && m17477a((ValueGraph) this).equals(m17477a(valueGraph));
    }

    public final int hashCode() {
        return m17477a((ValueGraph) this).hashCode();
    }

    public String toString() {
        return "isDirected: " + mo17407b() + ", allowsSelfLoops: " + mo17406c() + ", nodes: " + mo17404d() + ", edges: " + m17477a((ValueGraph) this);
    }
}
