package com.google.android.gms.internal;

import java.util.ArrayList;
import java.util.List;

final class zzfho<E> extends zzfeo<E> {
    private static final zzfho<Object> zzpje;
    private final List<E> zzpjf;

    static {
        zzfho<Object> zzfho = new zzfho<>();
        zzpje = zzfho;
        zzfho.zzbiy();
    }

    zzfho() {
        this(new ArrayList(10));
    }

    private zzfho(List<E> list) {
        this.zzpjf = list;
    }

    public static <E> zzfho<E> zzcza() {
        return (zzfho<E>) zzpje;
    }

    @Override // java.util.List, java.util.AbstractList, com.google.android.gms.internal.zzfeo
    public final void add(int i, E e) {
        zzcvj();
        this.zzpjf.add(i, e);
        this.modCount++;
    }

    @Override // java.util.List, java.util.AbstractList
    public final E get(int i) {
        return this.zzpjf.get(i);
    }

    @Override // java.util.List, java.util.AbstractList, com.google.android.gms.internal.zzfeo
    public final E remove(int i) {
        zzcvj();
        E remove = this.zzpjf.remove(i);
        this.modCount++;
        return remove;
    }

    @Override // java.util.List, java.util.AbstractList, com.google.android.gms.internal.zzfeo
    public final E set(int i, E e) {
        zzcvj();
        E e2 = this.zzpjf.set(i, e);
        this.modCount++;
        return e2;
    }

    public final int size() {
        return this.zzpjf.size();
    }

    @Override // com.google.android.gms.internal.zzfgd
    public final /* synthetic */ zzfgd zzly(int i) {
        if (i >= size()) {
            ArrayList arrayList = new ArrayList(i);
            arrayList.addAll(this.zzpjf);
            return new zzfho(arrayList);
        }
        throw new IllegalArgumentException();
    }
}
