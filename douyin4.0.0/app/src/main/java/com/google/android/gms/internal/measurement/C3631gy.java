package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.gy */
/* loaded from: classes.dex */
public final class C3631gy extends AbstractList<String> implements AbstractC3571es, RandomAccess {

    /* renamed from: a */
    private final AbstractC3571es f22264a;

    public C3631gy(AbstractC3571es esVar) {
        this.f22264a = esVar;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3571es
    /* renamed from: c */
    public final AbstractC3571es mo20241c() {
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3571es
    /* renamed from: b */
    public final Object mo20242b(int i) {
        return this.f22264a.mo20242b(i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22264a.size();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3571es
    /* renamed from: a */
    public final void mo20243a(zzdu zzduVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i) {
        return new C3629gw(this, i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        return new C3638ha(this);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3571es
    /* renamed from: m_ */
    public final List<?> mo20240m_() {
        return this.f22264a.mo20240m_();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.f22264a.get(i);
    }
}
