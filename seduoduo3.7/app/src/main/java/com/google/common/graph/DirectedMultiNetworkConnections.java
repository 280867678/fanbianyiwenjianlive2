package com.google.common.graph;

import com.google.common.collect.HashMultiset;
import com.google.common.collect.Multiset;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes2.dex */
public final class DirectedMultiNetworkConnections<N, E> extends AbstractDirectedNetworkConnections<N, E> {

    /* renamed from: d */
    public transient Reference<Multiset<N>> f25755d;

    /* renamed from: e */
    public transient Reference<Multiset<N>> f25756e;

    /* renamed from: com.google.common.graph.DirectedMultiNetworkConnections$1 */
    /* loaded from: classes2.dex */
    public class C37741 extends MultiEdgesConnecting<E> {

        /* renamed from: c */
        public final /* synthetic */ Object f25757c;
        public final /* synthetic */ DirectedMultiNetworkConnections this$0;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.this$0.m17460e().mo17621a(this.f25757c);
        }
    }

    @Override // com.google.common.graph.NetworkConnections
    /* renamed from: b */
    public Set<N> mo17423b() {
        return Collections.unmodifiableSet(m17461d().mo17521f());
    }

    /* renamed from: d */
    public final Multiset<N> m17461d() {
        Multiset<N> multiset = (Multiset) m17462a((Reference<Object>) this.f25755d);
        if (multiset != null) {
            return multiset;
        }
        HashMultiset a = HashMultiset.m18436a((Iterable) this.f25730a.values());
        this.f25755d = new SoftReference(a);
        return a;
    }

    /* renamed from: e */
    public final Multiset<N> m17460e() {
        Multiset<N> multiset = (Multiset) m17462a((Reference<Object>) this.f25756e);
        if (multiset != null) {
            return multiset;
        }
        HashMultiset a = HashMultiset.m18436a((Iterable) this.f25731b.values());
        this.f25756e = new SoftReference(a);
        return a;
    }

    @Override // com.google.common.graph.NetworkConnections
    /* renamed from: a */
    public Set<N> mo17425a() {
        return Collections.unmodifiableSet(m17460e().mo17521f());
    }

    /* renamed from: a */
    public static <T> T m17462a(Reference<T> reference) {
        if (reference == null) {
            return null;
        }
        return reference.get();
    }
}
