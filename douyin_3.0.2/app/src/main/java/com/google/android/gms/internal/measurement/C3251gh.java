package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.gh */
/* loaded from: classes.dex */
final class C3251gh extends C3257gn {

    /* renamed from: a */
    private final /* synthetic */ C3250gg f20214a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private C3251gh(C3250gg ggVar) {
        super(ggVar, null);
        this.f20214a = ggVar;
    }

    @Override // com.google.android.gms.internal.measurement.C3257gn, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, V>> iterator() {
        return new C3252gi(this.f20214a, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ C3251gh(C3250gg ggVar, C3249gf gfVar) {
        this(ggVar);
    }
}
