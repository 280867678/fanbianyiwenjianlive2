package com.google.common.graph;

import com.google.common.base.Preconditions;
import java.util.Set;

/* loaded from: classes2.dex */
public class ConfigurableNetwork<N, E> extends AbstractNetwork<N, E> {

    /* renamed from: a */
    public final boolean f25739a;

    /* renamed from: b */
    public final boolean f25740b;

    /* renamed from: c */
    public final boolean f25741c;

    /* renamed from: d */
    public final MapIteratorCache<N, NetworkConnections<N, E>> f25742d;

    /* renamed from: e */
    public final MapIteratorCache<E, N> f25743e;

    @Override // com.google.common.graph.Network
    /* renamed from: a */
    public Set<E> mo17433a() {
        return this.f25743e.m17443a();
    }

    @Override // com.google.common.graph.Network
    /* renamed from: c */
    public boolean mo17430c() {
        return this.f25741c;
    }

    @Override // com.google.common.graph.Network
    /* renamed from: d */
    public Set<N> mo17428d() {
        return this.f25742d.m17443a();
    }

    @Override // com.google.common.graph.Network
    /* renamed from: e */
    public boolean mo17427e() {
        return this.f25740b;
    }

    @Override // com.google.common.graph.Network
    /* renamed from: g */
    public EndpointPair<N> mo17426g(E e) {
        N e2 = m17474e(e);
        return EndpointPair.m17458a(this, e2, this.f25742d.mo17436b(e2).mo17424a(e));
    }

    @Override // com.google.common.graph.Network
    /* renamed from: a */
    public Set<N> mo17432a(N n) {
        return m17475d(n).mo17423b();
    }

    @Override // com.google.common.graph.Network
    /* renamed from: b */
    public boolean mo17431b() {
        return this.f25739a;
    }

    @Override // com.google.common.graph.Network
    /* renamed from: c */
    public Set<N> mo17429c(N n) {
        return m17475d(n).mo17411c();
    }

    /* renamed from: d */
    public final NetworkConnections<N, E> m17475d(N n) {
        NetworkConnections<N, E> b = this.f25742d.mo17436b(n);
        if (b != null) {
            return b;
        }
        Preconditions.m19035a(n);
        throw new IllegalArgumentException(String.format("Node %s is not an element of this graph.", n));
    }

    /* renamed from: e */
    public final N m17474e(E e) {
        N b = this.f25743e.mo17436b(e);
        if (b != null) {
            return b;
        }
        Preconditions.m19035a(e);
        throw new IllegalArgumentException(String.format("Edge %s is not an element of this graph.", e));
    }

    @Override // com.google.common.graph.Network, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
    /* renamed from: b */
    public Set<N> mo17257b(N n) {
        return m17475d(n).mo17425a();
    }
}
