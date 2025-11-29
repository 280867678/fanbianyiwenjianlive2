package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class h6 extends n6 {
    private final /* synthetic */ g6 p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private h6(g6 g6Var) {
        super(g6Var, null);
        this.p0 = g6Var;
    }

    @Override // com.google.android.gms.internal.measurement.n6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, V>> iterator() {
        return new i6(this.p0, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ h6(g6 g6Var, f6 f6Var) {
        this(g6Var);
    }
}
