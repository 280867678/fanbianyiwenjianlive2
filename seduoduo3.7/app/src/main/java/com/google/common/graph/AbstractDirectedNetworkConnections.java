package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.Iterables;
import com.google.common.collect.Iterators;
import com.google.common.collect.Sets;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.math.IntMath;
import java.util.AbstractSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes2.dex */
public abstract class AbstractDirectedNetworkConnections<N, E> implements NetworkConnections<N, E> {

    /* renamed from: a */
    public final Map<E, N> f25730a;

    /* renamed from: b */
    public final Map<E, N> f25731b;

    /* renamed from: c */
    public int f25732c;

    /* renamed from: com.google.common.graph.AbstractDirectedNetworkConnections$1 */
    /* loaded from: classes2.dex */
    public class C37621 extends AbstractSet<E> {
        public final /* synthetic */ AbstractDirectedNetworkConnections this$0;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.this$0.f25730a.containsKey(obj) || this.this$0.f25731b.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return IntMath.m17235e(this.this$0.f25730a.size(), this.this$0.f25731b.size() - this.this$0.f25732c);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public UnmodifiableIterator<E> iterator() {
            Iterable iterable;
            if (this.this$0.f25732c == 0) {
                iterable = Iterables.m18305a((Iterable) this.this$0.f25730a.keySet(), (Iterable) this.this$0.f25731b.keySet());
            } else {
                iterable = Sets.m17736c(this.this$0.f25730a.keySet(), this.this$0.f25731b.keySet());
            }
            return Iterators.m18251j(iterable.iterator());
        }
    }

    @Override // com.google.common.graph.NetworkConnections
    /* renamed from: c */
    public Set<N> mo17411c() {
        return Sets.m17736c(mo17423b(), mo17425a());
    }

    @Override // com.google.common.graph.NetworkConnections
    /* renamed from: a */
    public N mo17424a(E e) {
        N n = this.f25731b.get(e);
        Preconditions.m19035a(n);
        return n;
    }
}
