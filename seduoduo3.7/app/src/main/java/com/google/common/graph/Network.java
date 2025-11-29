package com.google.common.graph;

import com.google.common.annotations.Beta;
import java.util.Set;

@Beta
/* loaded from: classes2.dex */
public interface Network<N, E> extends SuccessorsFunction<N>, PredecessorsFunction<N> {
    /* renamed from: a */
    Set<E> mo17433a();

    /* renamed from: a */
    Set<N> mo17432a(N n);

    @Override // com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
    /* renamed from: b */
    Set<N> mo17257b(N n);

    /* renamed from: b */
    boolean mo17431b();

    /* renamed from: c */
    Set<N> mo17429c(N n);

    /* renamed from: c */
    boolean mo17430c();

    /* renamed from: d */
    Set<N> mo17428d();

    /* renamed from: e */
    boolean mo17427e();

    /* renamed from: g */
    EndpointPair<N> mo17426g(E e);
}
