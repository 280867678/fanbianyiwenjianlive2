package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzks extends AbstractList<String> implements zzin, RandomAccess {

    /* renamed from: a */
    public final zzin f20787a;

    public zzks(zzin zzinVar) {
        this.f20787a = zzinVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzin
    /* renamed from: a */
    public final void mo23230a(zzgm zzgmVar) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.measurement.zzin
    /* renamed from: b */
    public final Object mo23228b(int i) {
        return this.f20787a.mo23228b(i);
    }

    @Override // com.google.android.gms.internal.measurement.zzin
    /* renamed from: d */
    public final zzin mo23227d() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.f20787a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        return new zzku(this);
    }

    @Override // com.google.android.gms.internal.measurement.zzin
    /* renamed from: l */
    public final List<?> mo23226l() {
        return this.f20787a.mo23226l();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i) {
        return new zzkr(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20787a.size();
    }
}
