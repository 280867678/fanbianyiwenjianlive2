package com.google.common.graph;

import java.util.Set;

/* loaded from: classes2.dex */
public abstract class ForwardingNetwork<N, E> extends AbstractNetwork<N, E> {
    @Override // com.google.common.graph.Network
    /* renamed from: a */
    public Set<E> mo17433a() {
        return mo17446f().mo17433a();
    }

    @Override // com.google.common.graph.Network
    /* renamed from: c */
    public boolean mo17430c() {
        return mo17446f().mo17430c();
    }

    @Override // com.google.common.graph.Network
    /* renamed from: d */
    public Set<N> mo17428d() {
        return mo17446f().mo17428d();
    }

    @Override // com.google.common.graph.Network
    /* renamed from: e */
    public boolean mo17427e() {
        return mo17446f().mo17427e();
    }

    /* renamed from: f */
    public abstract Network<N, E> mo17446f();

    @Override // com.google.common.graph.Network
    /* renamed from: g */
    public EndpointPair<N> mo17426g(E e) {
        return mo17446f().mo17426g(e);
    }

    @Override // com.google.common.graph.Network
    /* renamed from: a */
    public Set<N> mo17432a(N n) {
        return mo17446f().mo17432a(n);
    }

    @Override // com.google.common.graph.Network
    /* renamed from: b */
    public boolean mo17431b() {
        return mo17446f().mo17431b();
    }

    @Override // com.google.common.graph.Network
    /* renamed from: c */
    public Set<N> mo17429c(N n) {
        return mo17446f().mo17429c(n);
    }

    @Override // com.google.common.graph.Network, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
    /* renamed from: b */
    public Set<N> mo17257b(N n) {
        return mo17446f().mo17257b((Network<N, E>) n);
    }
}
