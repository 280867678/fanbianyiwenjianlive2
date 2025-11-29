package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.gy */
/* loaded from: classes.dex */
public final class C3268gy extends AbstractList<String> implements AbstractC3208es, RandomAccess {

    /* renamed from: a */
    private final AbstractC3208es f20238a;

    public C3268gy(AbstractC3208es esVar) {
        this.f20238a = esVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3208es
    /* renamed from: c */
    public final AbstractC3208es mo17656c() {
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3208es
    /* renamed from: b */
    public final Object mo17657b(int i) {
        return this.f20238a.mo17657b(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20238a.size();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3208es
    /* renamed from: a */
    public final void mo17658a(zzdu zzduVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i) {
        return new C3266gw(this, i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        return new C3275ha(this);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3208es
    /* renamed from: n_ */
    public final List<?> mo17655n_() {
        return this.f20238a.mo17655n_();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.f20238a.get(i);
    }
}
