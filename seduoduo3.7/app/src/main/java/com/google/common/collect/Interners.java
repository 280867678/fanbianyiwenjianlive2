package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Function;
import com.google.common.collect.MapMaker;

@Beta
@GwtIncompatible
/* loaded from: classes2.dex */
public final class Interners {

    /* loaded from: classes2.dex */
    public static class InternerBuilder {

        /* renamed from: a */
        public final MapMaker f25100a = new MapMaker();

        /* renamed from: b */
        public boolean f25101b = true;
    }

    /* loaded from: classes2.dex */
    private static class InternerFunction<E> implements Function<E, E> {

        /* renamed from: a */
        public final Interner<E> f25102a;

        @Override // com.google.common.base.Function
        public E apply(E e) {
            return this.f25102a.mo18313a(e);
        }

        @Override // com.google.common.base.Function
        public boolean equals(Object obj) {
            if (obj instanceof InternerFunction) {
                return this.f25102a.equals(((InternerFunction) obj).f25102a);
            }
            return false;
        }

        public int hashCode() {
            return this.f25102a.hashCode();
        }
    }

    @VisibleForTesting
    /* loaded from: classes2.dex */
    static final class InternerImpl<E> implements Interner<E> {
        @VisibleForTesting

        /* renamed from: a */
        public final MapMakerInternalMap<E, MapMaker.Dummy, ?, ?> f25103a;

        /* JADX WARN: Type inference failed for: r0v1, types: [com.google.common.collect.MapMakerInternalMap$InternalEntry] */
        @Override // com.google.common.collect.Interner
        /* renamed from: a */
        public E mo18313a(E e) {
            E e2;
            do {
                ?? a = this.f25103a.m18169a((Object) e);
                if (a != 0 && (e2 = (E) a.getKey()) != null) {
                    return e2;
                }
            } while (this.f25103a.putIfAbsent(e, MapMaker.Dummy.VALUE) != null);
            return e;
        }
    }
}
