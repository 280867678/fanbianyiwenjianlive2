package com.google.common.graph;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.Sets;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes2.dex */
public abstract class AbstractBaseGraph<N> implements BaseGraph<N> {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static abstract class IncidentEdgeSet<N> extends AbstractSet<EndpointPair<N>> {

        /* renamed from: a */
        public final N f25728a;

        /* renamed from: b */
        public final BaseGraph<N> f25729b;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes2.dex */
        public static final class Directed<N> extends IncidentEdgeSet<N> {
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (!(obj instanceof EndpointPair)) {
                    return false;
                }
                EndpointPair endpointPair = (EndpointPair) obj;
                if (!endpointPair.mo17452a()) {
                    return false;
                }
                Object i = endpointPair.mo17451i();
                Object j = endpointPair.mo17450j();
                return (this.f25728a.equals(i) && this.f25729b.mo17257b((BaseGraph<N>) this.f25728a).contains(j)) || (this.f25728a.equals(j) && this.f25729b.mo17409a(this.f25728a).contains(i));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return (this.f25729b.mo17401f(this.f25728a) + this.f25729b.mo17402e(this.f25728a)) - (this.f25729b.mo17257b((BaseGraph<N>) this.f25728a).contains(this.f25728a) ? 1 : 0);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public UnmodifiableIterator<EndpointPair<N>> iterator() {
                return Iterators.m18251j(Iterators.m18276a(Iterators.m18281a(this.f25729b.mo17409a(this.f25728a).iterator(), new Function<N, EndpointPair<N>>() { // from class: com.google.common.graph.AbstractBaseGraph.IncidentEdgeSet.Directed.1
                    @Override // com.google.common.base.Function
                    public EndpointPair<N> apply(N n) {
                        return EndpointPair.m17457a(n, Directed.this.f25728a);
                    }
                }), Iterators.m18281a((Iterator) Sets.m17741a(this.f25729b.mo17257b((BaseGraph<N>) this.f25728a), ImmutableSet.m18359b(this.f25728a)).iterator(), (Function) new Function<N, EndpointPair<N>>() { // from class: com.google.common.graph.AbstractBaseGraph.IncidentEdgeSet.Directed.2
                    @Override // com.google.common.base.Function
                    public EndpointPair<N> apply(N n) {
                        return EndpointPair.m17457a(Directed.this.f25728a, n);
                    }
                })));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes2.dex */
        public static final class Undirected<N> extends IncidentEdgeSet<N> {
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (!(obj instanceof EndpointPair)) {
                    return false;
                }
                EndpointPair endpointPair = (EndpointPair) obj;
                if (endpointPair.mo17452a()) {
                    return false;
                }
                Set<N> c = this.f25729b.mo17405c(this.f25728a);
                Object e = endpointPair.m17454e();
                Object h = endpointPair.m17453h();
                return (this.f25728a.equals(h) && c.contains(e)) || (this.f25728a.equals(e) && c.contains(h));
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.f25729b.mo17405c(this.f25728a).size();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public UnmodifiableIterator<EndpointPair<N>> iterator() {
                return Iterators.m18251j(Iterators.m18281a(this.f25729b.mo17405c(this.f25728a).iterator(), new Function<N, EndpointPair<N>>() { // from class: com.google.common.graph.AbstractBaseGraph.IncidentEdgeSet.Undirected.1
                    @Override // com.google.common.base.Function
                    public EndpointPair<N> apply(N n) {
                        return EndpointPair.m17455b(Undirected.this.f25728a, n);
                    }
                }));
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // com.google.common.graph.BaseGraph
    /* renamed from: a */
    public Set<EndpointPair<N>> mo17410a() {
        return new AbstractSet<EndpointPair<N>>() { // from class: com.google.common.graph.AbstractBaseGraph.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object obj) {
                if (!(obj instanceof EndpointPair)) {
                    return false;
                }
                EndpointPair<?> endpointPair = (EndpointPair) obj;
                return AbstractBaseGraph.this.m17480a(endpointPair) && AbstractBaseGraph.this.mo17404d().contains(endpointPair.m17454e()) && AbstractBaseGraph.this.mo17257b((AbstractBaseGraph) endpointPair.m17454e()).contains(endpointPair.m17453h());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return Ints.m17124b(AbstractBaseGraph.this.mo17447e());
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public UnmodifiableIterator<EndpointPair<N>> iterator() {
                return EndpointPairIterator.m17449a(AbstractBaseGraph.this);
            }
        };
    }

    @Override // com.google.common.graph.BaseGraph
    /* renamed from: d */
    public int mo17403d(N n) {
        if (mo17407b()) {
            return IntMath.m17235e(mo17409a((AbstractBaseGraph<N>) n).size(), mo17257b((AbstractBaseGraph<N>) n).size());
        }
        Set<N> c = mo17405c(n);
        return IntMath.m17235e(c.size(), (!mo17406c() || !c.contains(n)) ? 0 : 1);
    }

    /* renamed from: e */
    public long mo17447e() {
        Iterator<N> it;
        long j = 0;
        while (mo17404d().iterator().hasNext()) {
            j += mo17403d(it.next());
        }
        Preconditions.m19019b((1 & j) == 0);
        return j >>> 1;
    }

    @Override // com.google.common.graph.BaseGraph
    /* renamed from: f */
    public int mo17401f(N n) {
        return mo17407b() ? mo17409a((AbstractBaseGraph<N>) n).size() : mo17403d(n);
    }

    /* renamed from: a */
    public final boolean m17480a(EndpointPair<?> endpointPair) {
        return endpointPair.mo17452a() || !mo17407b();
    }

    @Override // com.google.common.graph.BaseGraph
    /* renamed from: e */
    public int mo17402e(N n) {
        return mo17407b() ? mo17257b((AbstractBaseGraph<N>) n).size() : mo17403d(n);
    }
}
