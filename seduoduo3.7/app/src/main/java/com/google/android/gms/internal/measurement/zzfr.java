package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzfr<E> extends zzff<E> {

    /* renamed from: c */
    public static final zzfr<Object> f20487c = new zzfr<>(new Object[0], 0, null, 0, 0);

    /* renamed from: d */
    public final transient Object[] f20488d;

    /* renamed from: e */
    public final transient Object[] f20489e;

    /* renamed from: f */
    public final transient int f20490f;

    /* renamed from: g */
    public final transient int f20491g;

    /* renamed from: h */
    public final transient int f20492h;

    public zzfr(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        this.f20488d = objArr;
        this.f20489e = objArr2;
        this.f20490f = i2;
        this.f20491g = i;
        this.f20492h = i3;
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    /* renamed from: a */
    public final int mo23823a(Object[] objArr, int i) {
        System.arraycopy(this.f20488d, 0, objArr, i, this.f20492h);
        return i + this.f20492h;
    }

    @Override // com.google.android.gms.internal.measurement.zzff
    /* renamed from: b */
    public final boolean mo23822b() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzex, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        Object[] objArr = this.f20489e;
        if (obj == null || objArr == null) {
            return false;
        }
        int a = zzeu.m23849a(obj);
        while (true) {
            int i = a & this.f20490f;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            a = i + 1;
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    /* renamed from: e */
    public final Object[] mo23826e() {
        return this.f20488d;
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    /* renamed from: h */
    public final int mo23825h() {
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.zzff, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f20491g;
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    /* renamed from: i */
    public final int mo23824i() {
        return this.f20492h;
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    /* renamed from: j */
    public final boolean mo23821j() {
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zzex
    /* renamed from: l */
    public final zzfs<E> iterator() {
        return (zzfs) mo23829m().iterator();
    }

    @Override // com.google.android.gms.internal.measurement.zzff
    /* renamed from: n */
    public final zzew<E> mo23819n() {
        return zzew.m23846b(this.f20488d, this.f20492h);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f20492h;
    }
}
