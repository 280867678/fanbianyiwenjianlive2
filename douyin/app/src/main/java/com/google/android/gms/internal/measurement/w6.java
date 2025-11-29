package com.google.android.gms.internal.measurement;

import java.util.ListIterator;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
final class w6 implements ListIterator<String> {
    private ListIterator<String> o0;
    private final /* synthetic */ int p0;
    private final /* synthetic */ y6 q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w6(y6 y6Var, int i) {
        s4 s4Var;
        this.q0 = y6Var;
        this.p0 = i;
        s4Var = this.q0.o0;
        this.o0 = s4Var.listIterator(this.p0);
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.o0.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.o0.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.o0.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.o0.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ String previous() {
        return this.o0.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.o0.previousIndex();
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
