package com.google.android.gms.internal.measurement;

import java.util.AbstractMap;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzfm extends zzew<Map.Entry<K, V>> {

    /* renamed from: c */
    public final /* synthetic */ zzfn f20477c;

    public zzfm(zzfn zzfnVar) {
        this.f20477c = zzfnVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        int i2;
        Object[] objArr;
        Object[] objArr2;
        i2 = this.f20477c.f20481f;
        zzdw.m23898a(i, i2);
        objArr = this.f20477c.f20479d;
        int i3 = i * 2;
        Object obj = objArr[i3];
        objArr2 = this.f20477c.f20479d;
        return new AbstractMap.SimpleImmutableEntry(obj, objArr2[i3 + 1]);
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    /* renamed from: j */
    public final boolean mo23821j() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        int i;
        i = this.f20477c.f20481f;
        return i;
    }
}
