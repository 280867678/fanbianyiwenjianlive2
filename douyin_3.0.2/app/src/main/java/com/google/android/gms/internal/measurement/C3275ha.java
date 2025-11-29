package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ha */
/* loaded from: classes.dex */
final class C3275ha implements Iterator<String> {

    /* renamed from: a */
    private Iterator<String> f20265a;

    /* renamed from: b */
    private final /* synthetic */ C3268gy f20266b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3275ha(C3268gy gyVar) {
        AbstractC3208es esVar;
        this.f20266b = gyVar;
        esVar = this.f20266b.f20238a;
        this.f20265a = esVar.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f20265a.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.f20265a.next();
    }
}
