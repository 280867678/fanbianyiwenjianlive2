package com.google.android.gms.internal.measurement;

import java.util.AbstractCollection;
import java.util.Iterator;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzet extends AbstractCollection<V> {

    /* renamed from: a */
    public final /* synthetic */ zzel f20448a;

    public zzet(zzel zzelVar) {
        this.f20448a = zzelVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f20448a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<V> iterator() {
        return this.f20448a.m23862i();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f20448a.size();
    }
}
