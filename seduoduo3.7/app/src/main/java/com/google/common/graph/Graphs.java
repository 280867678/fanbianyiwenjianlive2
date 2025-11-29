package com.google.common.graph;

import com.google.common.annotations.Beta;
import java.util.Set;

@Beta
/* loaded from: classes2.dex */
public final class Graphs {

    /* loaded from: classes2.dex */
    private enum NodeVisitState {
        PENDING,
        COMPLETE
    }

    /* loaded from: classes2.dex */
    private static class TransposedGraph<N> extends ForwardingGraph<N> {

        /* renamed from: a */
        public final Graph<N> f25779a;

        @Override // com.google.common.graph.ForwardingGraph, com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        /* renamed from: a */
        public Set<N> mo17409a(N n) {
            return mo17444f().mo17257b((Graph<N>) n);
        }

        @Override // com.google.common.graph.ForwardingGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        /* renamed from: e */
        public int mo17402e(N n) {
            return mo17444f().mo17401f(n);
        }

        @Override // com.google.common.graph.ForwardingGraph, com.google.common.graph.BaseGraph, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
        /* renamed from: b */
        public Set<N> mo17257b(N n) {
            return mo17444f().mo17409a(n);
        }

        @Override // com.google.common.graph.ForwardingGraph
        /* renamed from: f */
        public Graph<N> mo17444f() {
            return this.f25779a;
        }

        @Override // com.google.common.graph.ForwardingGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        /* renamed from: f */
        public int mo17401f(N n) {
            return mo17444f().mo17402e(n);
        }
    }

    /* loaded from: classes2.dex */
    private static class TransposedNetwork<N, E> extends ForwardingNetwork<N, E> {

        /* renamed from: a */
        public final Network<N, E> f25780a;

        @Override // com.google.common.graph.ForwardingNetwork, com.google.common.graph.Network
        /* renamed from: a */
        public Set<N> mo17432a(N n) {
            return mo17446f().mo17257b((Network<N, E>) n);
        }

        @Override // com.google.common.graph.ForwardingNetwork
        /* renamed from: f */
        public Network<N, E> mo17446f() {
            return this.f25780a;
        }

        @Override // com.google.common.graph.ForwardingNetwork, com.google.common.graph.Network
        /* renamed from: g */
        public EndpointPair<N> mo17426g(E e) {
            EndpointPair<N> g = mo17446f().mo17426g(e);
            return EndpointPair.m17458a(this.f25780a, g.m17453h(), g.m17454e());
        }

        @Override // com.google.common.graph.ForwardingNetwork, com.google.common.graph.Network, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
        /* renamed from: b */
        public Set<N> mo17257b(N n) {
            return mo17446f().mo17432a(n);
        }
    }

    /* loaded from: classes2.dex */
    private static class TransposedValueGraph<N, V> extends ForwardingValueGraph<N, V> {

        /* renamed from: a */
        public final ValueGraph<N, V> f25781a;

        @Override // com.google.common.graph.ForwardingValueGraph, com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        /* renamed from: a */
        public Set<N> mo17409a(N n) {
            return mo17445f().mo17257b((ValueGraph<N, V>) n);
        }

        @Override // com.google.common.graph.ForwardingValueGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        /* renamed from: e */
        public int mo17402e(N n) {
            return mo17445f().mo17401f(n);
        }

        @Override // com.google.common.graph.ForwardingValueGraph
        /* renamed from: f */
        public ValueGraph<N, V> mo17445f() {
            return this.f25781a;
        }

        @Override // com.google.common.graph.ForwardingValueGraph, com.google.common.graph.ValueGraph
        /* renamed from: a */
        public V mo17408a(N n, N n2, V v) {
            return mo17445f().mo17408a(n2, n, v);
        }

        @Override // com.google.common.graph.ForwardingValueGraph, com.google.common.graph.BaseGraph, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
        /* renamed from: b */
        public Set<N> mo17257b(N n) {
            return mo17445f().mo17409a(n);
        }

        @Override // com.google.common.graph.ForwardingValueGraph, com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        /* renamed from: f */
        public int mo17401f(N n) {
            return mo17445f().mo17402e(n);
        }
    }
}
