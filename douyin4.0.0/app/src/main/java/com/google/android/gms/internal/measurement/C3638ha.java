package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ha */
/* loaded from: classes.dex */
final class C3638ha implements Iterator<String> {

    /* renamed from: a */
    private Iterator<String> f22291a;

    /* renamed from: b */
    private final /* synthetic */ C3631gy f22292b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3638ha(C3631gy gyVar) {
        AbstractC3571es esVar;
        this.f22292b = gyVar;
        esVar = this.f22292b.f22264a;
        this.f22291a = esVar.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f22291a.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.f22291a.next();
    }
}
