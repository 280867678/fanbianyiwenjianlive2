package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractIterator;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes2.dex */
public abstract class EndpointPairIterator<N> extends AbstractIterator<EndpointPair<N>> {

    /* renamed from: c */
    public final BaseGraph<N> f25769c;

    /* renamed from: d */
    public final Iterator<N> f25770d;

    /* renamed from: e */
    public N f25771e;

    /* renamed from: f */
    public Iterator<N> f25772f;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class Directed<N> extends EndpointPairIterator<N> {
        public Directed(BaseGraph<N> baseGraph) {
            super(baseGraph);
        }

        @Override // com.google.common.collect.AbstractIterator
        /* renamed from: a */
        public EndpointPair<N> mo17275a() {
            while (!this.f25772f.hasNext()) {
                if (!m17448f()) {
                    return m18746c();
                }
            }
            return EndpointPair.m17457a(this.f25771e, this.f25772f.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static final class Undirected<N> extends EndpointPairIterator<N> {

        /* renamed from: g */
        public Set<N> f25773g;

        public Undirected(BaseGraph<N> baseGraph) {
            super(baseGraph);
            this.f25773g = Sets.m17750a(baseGraph.mo17404d().size());
        }

        @Override // com.google.common.collect.AbstractIterator
        /* renamed from: a */
        public EndpointPair<N> mo17275a() {
            while (true) {
                if (this.f25772f.hasNext()) {
                    N next = this.f25772f.next();
                    if (!this.f25773g.contains(next)) {
                        return EndpointPair.m17455b(this.f25771e, next);
                    }
                } else {
                    this.f25773g.add(this.f25771e);
                    if (!m17448f()) {
                        this.f25773g = null;
                        return m18746c();
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public static <N> EndpointPairIterator<N> m17449a(BaseGraph<N> baseGraph) {
        return baseGraph.mo17407b() ? new Directed(baseGraph) : new Undirected(baseGraph);
    }

    /* renamed from: f */
    public final boolean m17448f() {
        Preconditions.m19019b(!this.f25772f.hasNext());
        if (!this.f25770d.hasNext()) {
            return false;
        }
        this.f25771e = this.f25770d.next();
        this.f25772f = this.f25769c.mo17257b((BaseGraph<N>) this.f25771e).iterator();
        return true;
    }

    public EndpointPairIterator(BaseGraph<N> baseGraph) {
        this.f25771e = null;
        this.f25772f = ImmutableSet.m18356q().iterator();
        this.f25769c = baseGraph;
        this.f25770d = baseGraph.mo17404d().iterator();
    }
}
