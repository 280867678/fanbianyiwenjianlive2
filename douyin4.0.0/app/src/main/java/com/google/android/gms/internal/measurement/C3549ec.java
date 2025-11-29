package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ec */
/* loaded from: classes.dex */
final class C3549ec extends AbstractC3507cp<Float> implements AbstractC3564el<Float>, AbstractC3604fy, RandomAccess {

    /* renamed from: a */
    private static final C3549ec f22130a;

    /* renamed from: b */
    private float[] f22131b;

    /* renamed from: c */
    private int f22132c;

    C3549ec() {
        this(new float[10], 0);
    }

    private C3549ec(float[] fArr, int i) {
        this.f22131b = fArr;
        this.f22132c = i;
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        m20702n_();
        if (i2 >= i) {
            float[] fArr = this.f22131b;
            System.arraycopy(fArr, i2, fArr, i, this.f22132c - i2);
            this.f22132c -= i2 - i;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3549ec)) {
            return super.equals(obj);
        }
        C3549ec ecVar = (C3549ec) obj;
        if (this.f22132c != ecVar.f22132c) {
            return false;
        }
        float[] fArr = ecVar.f22131b;
        for (int i = 0; i < this.f22132c; i++) {
            if (Float.floatToIntBits(this.f22131b[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f22132c; i2++) {
            i = (i * 31) + Float.floatToIntBits(this.f22131b[i2]);
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22132c;
    }

    /* renamed from: a */
    public final void m20585a(float f) {
        m20702n_();
        int i = this.f22132c;
        float[] fArr = this.f22131b;
        if (i == fArr.length) {
            float[] fArr2 = new float[((i * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            this.f22131b = fArr2;
        }
        float[] fArr3 = this.f22131b;
        int i2 = this.f22132c;
        this.f22132c = i2 + 1;
        fArr3[i2] = f;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        m20702n_();
        C3558ef.m20543a(collection);
        if (!(collection instanceof C3549ec)) {
            return super.addAll(collection);
        }
        C3549ec ecVar = (C3549ec) collection;
        int i = ecVar.f22132c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f22132c;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            float[] fArr = this.f22131b;
            if (i3 > fArr.length) {
                this.f22131b = Arrays.copyOf(fArr, i3);
            }
            System.arraycopy(ecVar.f22131b, 0, this.f22131b, this.f22132c, ecVar.f22132c);
            this.f22132c = i3;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m20702n_();
        for (int i = 0; i < this.f22132c; i++) {
            if (obj.equals(Float.valueOf(this.f22131b[i]))) {
                float[] fArr = this.f22131b;
                System.arraycopy(fArr, i + 1, fArr, i, (this.f22132c - i) - 1);
                this.f22132c--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    private final void m20584b(int i) {
        if (i < 0 || i >= this.f22132c) {
            throw new IndexOutOfBoundsException(m20583c(i));
        }
    }

    /* renamed from: c */
    private final String m20583c(int i) {
        int i2 = this.f22132c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        float floatValue = ((Float) obj).floatValue();
        m20702n_();
        m20584b(i);
        float[] fArr = this.f22131b;
        float f = fArr[i];
        fArr[i] = floatValue;
        return Float.valueOf(f);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        int i2;
        m20702n_();
        m20584b(i);
        float[] fArr = this.f22131b;
        float f = fArr[i];
        if (i < this.f22132c - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (i2 - i) - 1);
        }
        this.f22132c--;
        this.modCount++;
        return Float.valueOf(f);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        float floatValue = ((Float) obj).floatValue();
        m20702n_();
        if (i < 0 || i > (i2 = this.f22132c)) {
            throw new IndexOutOfBoundsException(m20583c(i));
        }
        float[] fArr = this.f22131b;
        if (i2 < fArr.length) {
            System.arraycopy(fArr, i, fArr, i + 1, i2 - i);
        } else {
            float[] fArr2 = new float[((i2 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            System.arraycopy(this.f22131b, i, fArr2, i + 1, this.f22132c - i);
            this.f22131b = fArr2;
        }
        this.f22131b[i] = floatValue;
        this.f22132c++;
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3507cp, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        m20585a(((Float) obj).floatValue());
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC3564el
    /* renamed from: a */
    public final /* synthetic */ AbstractC3564el<Float> mo20416a(int i) {
        if (i >= this.f22132c) {
            return new C3549ec(Arrays.copyOf(this.f22131b, i), this.f22132c);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        m20584b(i);
        return Float.valueOf(this.f22131b[i]);
    }

    static {
        C3549ec ecVar = new C3549ec(new float[0], 0);
        f22130a = ecVar;
        ecVar.mo20529b();
    }
}
