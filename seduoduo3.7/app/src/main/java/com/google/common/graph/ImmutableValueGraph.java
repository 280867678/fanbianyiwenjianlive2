package com.google.common.graph;

import com.google.common.annotations.Beta;
import com.google.common.base.Function;

@Beta
/* loaded from: classes2.dex */
public final class ImmutableValueGraph<N, V> extends ConfigurableValueGraph<N, V> {

    /* renamed from: com.google.common.graph.ImmutableValueGraph$1 */
    /* loaded from: classes2.dex */
    public final class C37811 implements Function<N, V> {

        /* renamed from: a */
        public final /* synthetic */ ValueGraph f25787a;

        /* renamed from: b */
        public final /* synthetic */ Object f25788b;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.base.Function
        public V apply(N n) {
            return (V) this.f25787a.mo17408a(this.f25788b, n, null);
        }
    }
}
