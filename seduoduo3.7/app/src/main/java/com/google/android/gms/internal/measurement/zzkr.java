package com.google.android.gms.internal.measurement;

import java.util.ListIterator;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzkr implements ListIterator<String> {

    /* renamed from: a */
    public ListIterator<String> f20784a;

    /* renamed from: b */
    public final /* synthetic */ int f20785b;

    /* renamed from: c */
    public final /* synthetic */ zzks f20786c;

    public zzkr(zzks zzksVar, int i) {
        zzin zzinVar;
        this.f20786c = zzksVar;
        this.f20785b = i;
        zzinVar = this.f20786c.f20787a;
        this.f20784a = zzinVar.listIterator(this.f20785b);
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f20784a.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f20784a.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.f20784a.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f20784a.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ String previous() {
        return this.f20784a.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f20784a.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void set(String str) {
        throw new UnsupportedOperationException();
    }
}
