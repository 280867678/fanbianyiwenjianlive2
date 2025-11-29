package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public final class y6 extends AbstractList<String> implements s4, RandomAccess {
    private final s4 o0;

    public y6(s4 s4Var) {
        this.o0 = s4Var;
    }

    @Override // com.google.android.gms.internal.measurement.s4
    public final s4 R() {
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.s4
    public final void a(zzdu zzduVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.o0.get(i);
    }

    @Override // com.google.android.gms.internal.measurement.s4
    public final Object h(int i) {
        return this.o0.h(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        return new a7(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i) {
        return new w6(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.o0.size();
    }

    @Override // com.google.android.gms.internal.measurement.s4
    public final List<?> zzb() {
        return this.o0.zzb();
    }
}
