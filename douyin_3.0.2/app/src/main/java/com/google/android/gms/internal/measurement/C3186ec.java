package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ec */
/* loaded from: classes.dex */
final class C3186ec extends AbstractC3144cp<Float> implements AbstractC3201el<Float>, AbstractC3241fy, RandomAccess {

    /* renamed from: a */
    private static final C3186ec f20104a;

    /* renamed from: b */
    private float[] f20105b;

    /* renamed from: c */
    private int f20106c;

    C3186ec() {
        this(new float[10], 0);
    }

    private C3186ec(float[] fArr, int i) {
        this.f20105b = fArr;
        this.f20106c = i;
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        m18117o_();
        if (i2 >= i) {
            float[] fArr = this.f20105b;
            System.arraycopy(fArr, i2, fArr, i, this.f20106c - i2);
            this.f20106c -= i2 - i;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3186ec)) {
            return super.equals(obj);
        }
        C3186ec ecVar = (C3186ec) obj;
        if (this.f20106c != ecVar.f20106c) {
            return false;
        }
        float[] fArr = ecVar.f20105b;
        for (int i = 0; i < this.f20106c; i++) {
            if (Float.floatToIntBits(this.f20105b[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f20106c; i2++) {
            i = (i * 31) + Float.floatToIntBits(this.f20105b[i2]);
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f20106c;
    }

    /* renamed from: a */
    public final void m18000a(float f) {
        m18117o_();
        int i = this.f20106c;
        float[] fArr = this.f20105b;
        if (i == fArr.length) {
            float[] fArr2 = new float[((i * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            this.f20105b = fArr2;
        }
        float[] fArr3 = this.f20105b;
        int i2 = this.f20106c;
        this.f20106c = i2 + 1;
        fArr3[i2] = f;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        m18117o_();
        C3195ef.m17958a(collection);
        if (!(collection instanceof C3186ec)) {
            return super.addAll(collection);
        }
        C3186ec ecVar = (C3186ec) collection;
        int i = ecVar.f20106c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f20106c;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            float[] fArr = this.f20105b;
            if (i3 > fArr.length) {
                this.f20105b = Arrays.copyOf(fArr, i3);
            }
            System.arraycopy(ecVar.f20105b, 0, this.f20105b, this.f20106c, ecVar.f20106c);
            this.f20106c = i3;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m18117o_();
        for (int i = 0; i < this.f20106c; i++) {
            if (obj.equals(Float.valueOf(this.f20105b[i]))) {
                float[] fArr = this.f20105b;
                System.arraycopy(fArr, i + 1, fArr, i, (this.f20106c - i) - 1);
                this.f20106c--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    private final void m17999b(int i) {
        if (i < 0 || i >= this.f20106c) {
            throw new IndexOutOfBoundsException(m17998c(i));
        }
    }

    /* renamed from: c */
    private final String m17998c(int i) {
        int i2 = this.f20106c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        float floatValue = ((Float) obj).floatValue();
        m18117o_();
        m17999b(i);
        float[] fArr = this.f20105b;
        float f = fArr[i];
        fArr[i] = floatValue;
        return Float.valueOf(f);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        int i2;
        m18117o_();
        m17999b(i);
        float[] fArr = this.f20105b;
        float f = fArr[i];
        if (i < this.f20106c - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (i2 - i) - 1);
        }
        this.f20106c--;
        this.modCount++;
        return Float.valueOf(f);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        float floatValue = ((Float) obj).floatValue();
        m18117o_();
        if (i < 0 || i > (i2 = this.f20106c)) {
            throw new IndexOutOfBoundsException(m17998c(i));
        }
        float[] fArr = this.f20105b;
        if (i2 < fArr.length) {
            System.arraycopy(fArr, i, fArr, i + 1, i2 - i);
        } else {
            float[] fArr2 = new float[((i2 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            System.arraycopy(this.f20105b, i, fArr2, i + 1, this.f20106c - i);
            this.f20105b = fArr2;
        }
        this.f20105b[i] = floatValue;
        this.f20106c++;
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3144cp, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        m18000a(((Float) obj).floatValue());
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3201el
    /* renamed from: a */
    public final /* synthetic */ AbstractC3201el<Float> mo17831a(int i) {
        if (i >= this.f20106c) {
            return new C3186ec(Arrays.copyOf(this.f20105b, i), this.f20106c);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m17999b(i);
        return Float.valueOf(this.f20105b[i]);
    }

    static {
        C3186ec ecVar = new C3186ec(new float[0], 0);
        f20104a = ecVar;
        ecVar.mo17944b();
    }
}
