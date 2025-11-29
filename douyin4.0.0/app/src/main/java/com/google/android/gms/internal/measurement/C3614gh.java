package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.gh */
/* loaded from: classes.dex */
final class C3614gh extends C3620gn {

    /* renamed from: a */
    private final /* synthetic */ C3613gg f22240a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private C3614gh(C3613gg ggVar) {
        super(ggVar, null);
        this.f22240a = ggVar;
    }

    @Override // com.google.android.gms.internal.measurement.C3620gn, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry<K, V>> iterator() {
        return new C3615gi(this.f22240a, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ C3614gh(C3613gg ggVar, C3612gf gfVar) {
        this(ggVar);
    }
}
