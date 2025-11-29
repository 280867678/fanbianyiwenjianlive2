package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.m */
/* loaded from: classes.dex */
public final class C4130m implements Iterator<String> {

    /* renamed from: a */
    private Iterator<String> f23417a;

    /* renamed from: b */
    private final /* synthetic */ zzam f23418b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4130m(zzam zzamVar) {
        Bundle bundle;
        this.f23418b = zzamVar;
        bundle = this.f23418b.f23533a;
        this.f23417a = bundle.keySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f23417a.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.f23417a.next();
    }
}
