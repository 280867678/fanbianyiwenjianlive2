package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.Iterators;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Iterator;

@Beta
/* loaded from: classes2.dex */
public abstract class EndpointPair<N> implements Iterable<N> {

    /* renamed from: a */
    public final N f25767a;

    /* renamed from: b */
    public final N f25768b;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class Ordered<N> extends EndpointPair<N> {
        @Override // com.google.common.graph.EndpointPair
        /* renamed from: a */
        public boolean mo17452a() {
            return true;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EndpointPair)) {
                return false;
            }
            EndpointPair endpointPair = (EndpointPair) obj;
            return mo17452a() == endpointPair.mo17452a() && mo17451i().equals(endpointPair.mo17451i()) && mo17450j().equals(endpointPair.mo17450j());
        }

        public int hashCode() {
            return Objects.m19051a(mo17451i(), mo17450j());
        }

        @Override // com.google.common.graph.EndpointPair
        /* renamed from: i */
        public N mo17451i() {
            return m17454e();
        }

        @Override // com.google.common.graph.EndpointPair, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return EndpointPair.super.iterator();
        }

        @Override // com.google.common.graph.EndpointPair
        /* renamed from: j */
        public N mo17450j() {
            return m17453h();
        }

        public String toString() {
            return "<" + mo17451i() + " -> " + mo17450j() + ">";
        }

        public Ordered(N n, N n2) {
            super(n, n2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class Unordered<N> extends EndpointPair<N> {
        @Override // com.google.common.graph.EndpointPair
        /* renamed from: a */
        public boolean mo17452a() {
            return false;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EndpointPair)) {
                return false;
            }
            EndpointPair endpointPair = (EndpointPair) obj;
            if (mo17452a() != endpointPair.mo17452a()) {
                return false;
            }
            if (m17454e().equals(endpointPair.m17454e())) {
                return m17453h().equals(endpointPair.m17453h());
            }
            return m17454e().equals(endpointPair.m17453h()) && m17453h().equals(endpointPair.m17454e());
        }

        public int hashCode() {
            return m17454e().hashCode() + m17453h().hashCode();
        }

        @Override // com.google.common.graph.EndpointPair
        /* renamed from: i */
        public N mo17451i() {
            throw new UnsupportedOperationException("Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don't.");
        }

        @Override // com.google.common.graph.EndpointPair, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return EndpointPair.super.iterator();
        }

        @Override // com.google.common.graph.EndpointPair
        /* renamed from: j */
        public N mo17450j() {
            throw new UnsupportedOperationException("Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don't.");
        }

        public String toString() {
            return "[" + m17454e() + ", " + m17453h() + "]";
        }

        public Unordered(N n, N n2) {
            super(n, n2);
        }
    }

    /* renamed from: a */
    public static <N> EndpointPair<N> m17457a(N n, N n2) {
        return new Ordered(n, n2);
    }

    /* renamed from: b */
    public static <N> EndpointPair<N> m17455b(N n, N n2) {
        return new Unordered(n2, n);
    }

    /* renamed from: a */
    public abstract boolean mo17452a();

    /* renamed from: e */
    public final N m17454e() {
        return this.f25767a;
    }

    /* renamed from: h */
    public final N m17453h() {
        return this.f25768b;
    }

    /* renamed from: i */
    public abstract N mo17451i();

    /* renamed from: j */
    public abstract N mo17450j();

    public EndpointPair(N n, N n2) {
        Preconditions.m19035a(n);
        this.f25767a = n;
        Preconditions.m19035a(n2);
        this.f25768b = n2;
    }

    /* renamed from: a */
    public static <N> EndpointPair<N> m17458a(Network<?, ?> network, N n, N n2) {
        return network.mo17431b() ? m17457a(n, n2) : m17455b(n, n2);
    }

    /* renamed from: b */
    public final N m17456b(Object obj) {
        if (obj.equals(this.f25767a)) {
            return this.f25768b;
        }
        if (obj.equals(this.f25768b)) {
            return this.f25767a;
        }
        throw new IllegalArgumentException("EndpointPair " + this + " does not contain node " + obj);
    }

    @Override // java.lang.Iterable
    public final UnmodifiableIterator<N> iterator() {
        return Iterators.m18266b(this.f25767a, this.f25768b);
    }
}
