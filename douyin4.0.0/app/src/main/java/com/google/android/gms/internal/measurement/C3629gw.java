package com.google.android.gms.internal.measurement;

import java.util.ListIterator;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.gw */
/* loaded from: classes.dex */
final class C3629gw implements ListIterator<String> {

    /* renamed from: a */
    private ListIterator<String> f22261a;

    /* renamed from: b */
    private final /* synthetic */ int f22262b;

    /* renamed from: c */
    private final /* synthetic */ C3631gy f22263c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3629gw(C3631gy gyVar, int i) {
        AbstractC3571es esVar;
        this.f22263c = gyVar;
        this.f22262b = i;
        esVar = this.f22263c.f22264a;
        this.f22261a = esVar.listIterator(this.f22262b);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f22261a.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f22261a.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f22261a.nextIndex();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f22261a.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void set(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ String previous() {
        return this.f22261a.previous();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.f22261a.next();
    }
}
