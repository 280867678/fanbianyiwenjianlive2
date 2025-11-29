package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.common.base.Function;
import com.google.common.base.Predicate;
import com.google.common.collect.Iterators;
import com.google.common.collect.Maps;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

@Beta
/* loaded from: classes2.dex */
public abstract class AbstractNetwork<N, E> implements Network<N, E> {

    /* renamed from: com.google.common.graph.AbstractNetwork$1 */
    /* loaded from: classes2.dex */
    public class C37631 extends AbstractGraph<N> {
        public final /* synthetic */ AbstractNetwork this$0;

        @Override // com.google.common.graph.AbstractBaseGraph, com.google.common.graph.BaseGraph
        /* renamed from: a */
        public Set<EndpointPair<N>> mo17410a() {
            if (this.this$0.mo17427e()) {
                return super.mo17410a();
            }
            return new AbstractSet<EndpointPair<N>>() { // from class: com.google.common.graph.AbstractNetwork.1.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public boolean contains(Object obj) {
                    if (!(obj instanceof EndpointPair)) {
                        return false;
                    }
                    EndpointPair<?> endpointPair = (EndpointPair) obj;
                    return C37631.this.m17480a(endpointPair) && C37631.this.mo17404d().contains(endpointPair.m17454e()) && C37631.this.mo17257b((C37631) endpointPair.m17454e()).contains(endpointPair.m17453h());
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public Iterator<EndpointPair<N>> iterator() {
                    return Iterators.m18281a(C37631.this.this$0.mo17433a().iterator(), new Function<E, EndpointPair<N>>() { // from class: com.google.common.graph.AbstractNetwork.1.1.1
                        @Override // com.google.common.base.Function
                        public EndpointPair<N> apply(E e) {
                            return C37631.this.this$0.mo17426g(e);
                        }
                    });
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public int size() {
                    return C37631.this.this$0.mo17433a().size();
                }
            };
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        /* renamed from: c */
        public boolean mo17406c() {
            return this.this$0.mo17430c();
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        /* renamed from: d */
        public Set<N> mo17404d() {
            return this.this$0.mo17428d();
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        /* renamed from: b */
        public boolean mo17407b() {
            return this.this$0.mo17431b();
        }

        @Override // com.google.common.graph.BaseGraph
        /* renamed from: c */
        public Set<N> mo17405c(N n) {
            return this.this$0.mo17429c(n);
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
        /* renamed from: b */
        public Set<N> mo17257b(N n) {
            return this.this$0.mo17257b((AbstractNetwork) n);
        }

        @Override // com.google.common.graph.BaseGraph, com.google.common.graph.Graph
        /* renamed from: a */
        public Set<N> mo17409a(N n) {
            return this.this$0.mo17432a((AbstractNetwork) n);
        }
    }

    /* renamed from: com.google.common.graph.AbstractNetwork$2 */
    /* loaded from: classes2.dex */
    public class C37662 implements Predicate<E> {

        /* renamed from: a */
        public final /* synthetic */ Object f25733a;

        /* renamed from: b */
        public final /* synthetic */ Object f25734b;
        public final /* synthetic */ AbstractNetwork this$0;

        @Override // com.google.common.base.Predicate
        public boolean apply(E e) {
            return this.this$0.mo17426g(e).m17456b(this.f25733a).equals(this.f25734b);
        }
    }

    /* renamed from: a */
    public static <N, E> Map<E, EndpointPair<N>> m17478a(final Network<N, E> network) {
        return Maps.m18049a((Set) network.mo17433a(), (Function) new Function<E, EndpointPair<N>>() { // from class: com.google.common.graph.AbstractNetwork.3
            @Override // com.google.common.base.Function
            public EndpointPair<N> apply(E e) {
                return Network.this.mo17426g(e);
            }
        });
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Network)) {
            return false;
        }
        Network network = (Network) obj;
        return mo17431b() == network.mo17431b() && mo17428d().equals(network.mo17428d()) && m17478a((Network) this).equals(m17478a(network));
    }

    public final int hashCode() {
        return m17478a((Network) this).hashCode();
    }

    public String toString() {
        return "isDirected: " + mo17431b() + ", allowsParallelEdges: " + mo17427e() + ", allowsSelfLoops: " + mo17430c() + ", nodes: " + mo17428d() + ", edges: " + m17478a((Network) this);
    }
}
