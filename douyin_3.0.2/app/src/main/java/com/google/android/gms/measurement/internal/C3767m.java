package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.m */
/* loaded from: classes.dex */
public final class C3767m implements Iterator<String> {

    /* renamed from: a */
    private Iterator<String> f21391a;

    /* renamed from: b */
    private final /* synthetic */ zzam f21392b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3767m(zzam zzamVar) {
        Bundle bundle;
        this.f21392b = zzamVar;
        bundle = this.f21392b.f21507a;
        this.f21391a = bundle.keySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21391a.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.f21391a.next();
    }
}
