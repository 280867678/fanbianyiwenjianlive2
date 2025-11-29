package com.google.android.gms.internal.measurement;

import java.util.ListIterator;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.gw */
/* loaded from: classes.dex */
final class C3266gw implements ListIterator<String> {

    /* renamed from: a */
    private ListIterator<String> f20235a;

    /* renamed from: b */
    private final /* synthetic */ int f20236b;

    /* renamed from: c */
    private final /* synthetic */ C3268gy f20237c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3266gw(C3268gy gyVar, int i) {
        AbstractC3208es esVar;
        this.f20237c = gyVar;
        this.f20236b = i;
        esVar = this.f20237c.f20238a;
        this.f20235a = esVar.listIterator(this.f20236b);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f20235a.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f20235a.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f20235a.nextIndex();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f20235a.previousIndex();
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
        return this.f20235a.previous();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.f20235a.next();
    }
}
