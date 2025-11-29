package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzft<E> extends zzff<E> {

    /* renamed from: c */
    public final transient E f20493c;

    /* renamed from: d */
    public transient int f20494d;

    public zzft(E e) {
        zzdw.m23895a(e);
        this.f20493c = e;
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    /* renamed from: a */
    public final int mo23823a(Object[] objArr, int i) {
        objArr[i] = this.f20493c;
        return i + 1;
    }

    @Override // com.google.android.gms.internal.measurement.zzff
    /* renamed from: b */
    public final boolean mo23822b() {
        return this.f20494d != 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzex, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f20493c.equals(obj);
    }

    @Override // com.google.android.gms.internal.measurement.zzff, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i = this.f20494d;
        if (i != 0) {
            return i;
        }
        int hashCode = this.f20493c.hashCode();
        this.f20494d = hashCode;
        return hashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    /* renamed from: j */
    public final boolean mo23821j() {
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    /* renamed from: l */
    public final zzfs<E> iterator() {
        return new zzfg(this.f20493c);
    }

    @Override // com.google.android.gms.internal.measurement.zzff
    /* renamed from: n */
    public final zzew<E> mo23819n() {
        return zzew.m23847b(this.f20493c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        String obj = this.f20493c.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(obj).length() + 2);
        sb.append('[');
        sb.append(obj);
        sb.append(']');
        return sb.toString();
    }

    public zzft(E e, int i) {
        this.f20493c = e;
        this.f20494d = i;
    }
}
