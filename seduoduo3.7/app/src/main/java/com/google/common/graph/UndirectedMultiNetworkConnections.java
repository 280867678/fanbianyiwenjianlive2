package com.google.common.graph;

import com.google.common.collect.HashMultiset;
import com.google.common.collect.Multiset;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes2.dex */
public final class UndirectedMultiNetworkConnections<N, E> extends AbstractUndirectedNetworkConnections<N, E> {

    /* renamed from: b */
    public transient Reference<Multiset<N>> f25823b;

    /* renamed from: com.google.common.graph.UndirectedMultiNetworkConnections$1 */
    /* loaded from: classes2.dex */
    public class C37921 extends MultiEdgesConnecting<E> {

        /* renamed from: c */
        public final /* synthetic */ Object f25824c;
        public final /* synthetic */ UndirectedMultiNetworkConnections this$0;

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.this$0.m17412d().mo17621a(this.f25824c);
        }
    }

    @Override // com.google.common.graph.NetworkConnections
    /* renamed from: c */
    public Set<N> mo17411c() {
        return Collections.unmodifiableSet(m17412d().mo17521f());
    }

    /* renamed from: d */
    public final Multiset<N> m17412d() {
        Multiset<N> multiset = (Multiset) m17413a((Reference<Object>) this.f25823b);
        if (multiset != null) {
            return multiset;
        }
        HashMultiset a = HashMultiset.m18436a((Iterable) this.f25736a.values());
        this.f25823b = new SoftReference(a);
        return a;
    }

    /* renamed from: a */
    public static <T> T m17413a(Reference<T> reference) {
        if (reference == null) {
            return null;
        }
        return reference.get();
    }
}
