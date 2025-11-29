package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.common.base.Function;

@Beta
/* loaded from: classes2.dex */
public final class ImmutableNetwork<N, E> extends ConfigurableNetwork<N, E> {

    /* renamed from: com.google.common.graph.ImmutableNetwork$1 */
    /* loaded from: classes2.dex */
    public final class C37781 implements Function<E, N> {

        /* renamed from: a */
        public final /* synthetic */ Network f25783a;

        @Override // com.google.common.base.Function
        public N apply(E e) {
            return this.f25783a.mo17426g(e).mo17451i();
        }
    }

    /* renamed from: com.google.common.graph.ImmutableNetwork$2 */
    /* loaded from: classes2.dex */
    public final class C37792 implements Function<E, N> {

        /* renamed from: a */
        public final /* synthetic */ Network f25784a;

        @Override // com.google.common.base.Function
        public N apply(E e) {
            return this.f25784a.mo17426g(e).mo17450j();
        }
    }

    /* renamed from: com.google.common.graph.ImmutableNetwork$3 */
    /* loaded from: classes2.dex */
    public final class C37803 implements Function<E, N> {

        /* renamed from: a */
        public final /* synthetic */ Network f25785a;

        /* renamed from: b */
        public final /* synthetic */ Object f25786b;

        @Override // com.google.common.base.Function
        public N apply(E e) {
            return this.f25785a.mo17426g(e).m17456b(this.f25786b);
        }
    }
}
