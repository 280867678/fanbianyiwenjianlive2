package tencent.p465o7;

import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.v9 */
/* loaded from: classes.dex */
public final class C3991v9 {

    /* renamed from: f */
    public static final C3991v9 f16109f = new C3991v9(0, new int[0], new Object[0], false);

    /* renamed from: a */
    public int f16110a;

    /* renamed from: b */
    public int[] f16111b;

    /* renamed from: c */
    public Object[] f16112c;

    /* renamed from: d */
    public int f16113d;

    /* renamed from: e */
    public boolean f16114e;

    public C3991v9() {
        this(0, new int[8], new Object[8], true);
    }

    public C3991v9(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f16113d = -1;
        this.f16110a = i;
        this.f16111b = iArr;
        this.f16112c = objArr;
        this.f16114e = z;
    }

    /* renamed from: b */
    public static C3991v9 m5614b() {
        return new C3991v9(0, new int[8], new Object[8], true);
    }

    /* renamed from: a */
    public final int m5615a() {
        int i;
        int i2;
        int i3;
        int i4 = this.f16113d;
        if (i4 != -1) {
            return i4;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < this.f16110a; i6++) {
            int i7 = this.f16111b[i6];
            int i8 = i7 >>> 3;
            int i9 = i7 & 7;
            if (i9 != 0) {
                if (i9 == 1) {
                    ((Long) this.f16112c[i6]).longValue();
                    i3 = AbstractC3704c7.m6319a(i8 << 3) + 8;
                } else if (i9 == 2) {
                    int a = AbstractC3704c7.m6319a(i8 << 3);
                    int h = ((AbstractC4018x6) this.f16112c[i6]).mo5563h();
                    i5 = AbstractC3704c7.m6319a(h) + h + a + i5;
                } else if (i9 == 3) {
                    int w = AbstractC3704c7.m6312w(i8);
                    i2 = w + w;
                    i = ((C3991v9) this.f16112c[i6]).m5615a();
                } else if (i9 == 5) {
                    ((Integer) this.f16112c[i6]).intValue();
                    i3 = AbstractC3704c7.m6319a(i8 << 3) + 4;
                } else {
                    int i10 = C3705c8.f15585a;
                    throw new IllegalStateException(new C3690b8());
                }
                i5 = i3 + i5;
            } else {
                long longValue = ((Long) this.f16112c[i6]).longValue();
                i2 = AbstractC3704c7.m6319a(i8 << 3);
                i = AbstractC3704c7.m6318b(longValue);
            }
            i5 = i + i2 + i5;
        }
        this.f16113d = i5;
        return i5;
    }

    /* renamed from: c */
    public final void m5613c(int i, Object obj) {
        if (this.f16114e) {
            int i2 = this.f16110a;
            int[] iArr = this.f16111b;
            if (i2 == iArr.length) {
                int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
                this.f16111b = Arrays.copyOf(iArr, i3);
                this.f16112c = Arrays.copyOf(this.f16112c, i3);
            }
            int[] iArr2 = this.f16111b;
            int i4 = this.f16110a;
            iArr2[i4] = i;
            this.f16112c[i4] = obj;
            this.f16110a = i4 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    /* renamed from: d */
    public final void m5612d(AbstractC3857ma maVar) {
        if (this.f16110a != 0) {
            for (int i = 0; i < this.f16110a; i++) {
                int i2 = this.f16111b[i];
                Object obj = this.f16112c[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    ((C3719d7) maVar).f15602a.mo5468p(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    ((C3719d7) maVar).f15602a.mo5476h(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    ((C3719d7) maVar).f15602a.mo5479e(i3, (AbstractC4018x6) obj);
                } else if (i4 == 3) {
                    C3719d7 d7Var = (C3719d7) maVar;
                    d7Var.f15602a.mo5471m(i3, 3);
                    ((C3991v9) obj).m5612d(maVar);
                    d7Var.f15602a.mo5471m(i3, 4);
                } else if (i4 == 5) {
                    ((C3719d7) maVar).f15602a.mo5478f(i3, ((Integer) obj).intValue());
                } else {
                    int i5 = C3705c8.f15585a;
                    throw new RuntimeException(new C3690b8());
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C3991v9)) {
            return false;
        }
        C3991v9 v9Var = (C3991v9) obj;
        int i = this.f16110a;
        if (i == v9Var.f16110a) {
            int[] iArr = this.f16111b;
            int[] iArr2 = v9Var.f16111b;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    Object[] objArr = this.f16112c;
                    Object[] objArr2 = v9Var.f16112c;
                    int i3 = this.f16110a;
                    for (int i4 = 0; i4 < i3; i4++) {
                        if (objArr[i4].equals(objArr2[i4])) {
                        }
                    }
                    return true;
                } else if (iArr[i2] != iArr2[i2]) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f16110a;
        int i2 = (i + 527) * 31;
        int[] iArr = this.f16111b;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i2 + i4) * 31;
        Object[] objArr = this.f16112c;
        int i7 = this.f16110a;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }
}
