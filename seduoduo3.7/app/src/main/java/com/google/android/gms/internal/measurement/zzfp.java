package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzfp<K> extends zzff<K> {

    /* renamed from: c */
    public final transient zzfb<K, ?> f20485c;

    /* renamed from: d */
    public final transient zzew<K> f20486d;

    public zzfp(zzfb<K, ?> zzfbVar, zzew<K> zzewVar) {
        this.f20485c = zzfbVar;
        this.f20486d = zzewVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    /* renamed from: a */
    public final int mo23823a(Object[] objArr, int i) {
        return mo23829m().mo23823a(objArr, i);
    }

    @Override // com.google.android.gms.internal.measurement.zzex, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f20485c.get(obj) != null;
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    /* renamed from: j */
    public final boolean mo23821j() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    /* renamed from: l */
    public final zzfs<K> iterator() {
        return (zzfs) mo23829m().iterator();
    }

    @Override // com.google.android.gms.internal.measurement.zzff
    /* renamed from: m */
    public final zzew<K> mo23829m() {
        return this.f20486d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f20485c.size();
    }
}
