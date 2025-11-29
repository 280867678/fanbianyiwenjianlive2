package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.d4;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* loaded from: classes.dex */
public final class v6 {
    private static final v6 f = new v6(0, new int[0], new Object[0], false);

    /* renamed from: a  reason: collision with root package name */
    private int f6347a;

    /* renamed from: b  reason: collision with root package name */
    private int[] f6348b;

    /* renamed from: c  reason: collision with root package name */
    private Object[] f6349c;

    /* renamed from: d  reason: collision with root package name */
    private int f6350d;
    private boolean e;

    private v6() {
        this(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static v6 a(v6 v6Var, v6 v6Var2) {
        int i = v6Var.f6347a + v6Var2.f6347a;
        int[] copyOf = Arrays.copyOf(v6Var.f6348b, i);
        System.arraycopy(v6Var2.f6348b, 0, copyOf, v6Var.f6347a, v6Var2.f6347a);
        Object[] copyOf2 = Arrays.copyOf(v6Var.f6349c, i);
        System.arraycopy(v6Var2.f6349c, 0, copyOf2, v6Var.f6347a, v6Var2.f6347a);
        return new v6(i, copyOf, copyOf2, true);
    }

    public static v6 d() {
        return f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static v6 e() {
        return new v6();
    }

    public final void b(o7 o7Var) throws IOException {
        if (this.f6347a != 0) {
            if (o7Var.zza() == d4.e.l) {
                for (int i = 0; i < this.f6347a; i++) {
                    a(this.f6348b[i], this.f6349c[i], o7Var);
                }
                return;
            }
            for (int i2 = this.f6347a - 1; i2 >= 0; i2--) {
                a(this.f6348b[i2], this.f6349c[i2], o7Var);
            }
        }
    }

    public final int c() {
        int i;
        int i2 = this.f6350d;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.f6347a; i4++) {
            int i5 = this.f6348b[i4];
            int i6 = i5 >>> 3;
            int i7 = i5 & 7;
            if (i7 == 0) {
                i = zzen.e(i6, ((Long) this.f6349c[i4]).longValue());
            } else if (i7 == 1) {
                i = zzen.g(i6, ((Long) this.f6349c[i4]).longValue());
            } else if (i7 == 2) {
                i = zzen.c(i6, (zzdu) this.f6349c[i4]);
            } else if (i7 == 3) {
                i = (zzen.e(i6) << 1) + ((v6) this.f6349c[i4]).c();
            } else if (i7 == 5) {
                i = zzen.i(i6, ((Integer) this.f6349c[i4]).intValue());
            } else {
                throw new IllegalStateException(zzfo.f());
            }
            i3 += i;
        }
        this.f6350d = i3;
        return i3;
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof v6)) {
            return false;
        }
        v6 v6Var = (v6) obj;
        int i = this.f6347a;
        if (i == v6Var.f6347a) {
            int[] iArr = this.f6348b;
            int[] iArr2 = v6Var.f6348b;
            int i2 = 0;
            while (true) {
                if (i2 >= i) {
                    z = true;
                    break;
                } else if (iArr[i2] != iArr2[i2]) {
                    z = false;
                    break;
                } else {
                    i2++;
                }
            }
            if (z) {
                Object[] objArr = this.f6349c;
                Object[] objArr2 = v6Var.f6349c;
                int i3 = this.f6347a;
                int i4 = 0;
                while (true) {
                    if (i4 >= i3) {
                        z2 = true;
                        break;
                    } else if (!objArr[i4].equals(objArr2[i4])) {
                        z2 = false;
                        break;
                    } else {
                        i4++;
                    }
                }
                if (z2) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f6347a;
        int i2 = (i + 527) * 31;
        int[] iArr = this.f6348b;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i2 + i4) * 31;
        Object[] objArr = this.f6349c;
        int i7 = this.f6347a;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }

    private v6(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f6350d = -1;
        this.f6347a = i;
        this.f6348b = iArr;
        this.f6349c = objArr;
        this.e = z;
    }

    public final void a() {
        this.e = false;
    }

    public final int b() {
        int i = this.f6350d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f6347a; i3++) {
            i2 += zzen.d(this.f6348b[i3] >>> 3, (zzdu) this.f6349c[i3]);
        }
        this.f6350d = i2;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(o7 o7Var) throws IOException {
        if (o7Var.zza() == d4.e.m) {
            for (int i = this.f6347a - 1; i >= 0; i--) {
                o7Var.a(this.f6348b[i] >>> 3, this.f6349c[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.f6347a; i2++) {
            o7Var.a(this.f6348b[i2] >>> 3, this.f6349c[i2]);
        }
    }

    private static void a(int i, Object obj, o7 o7Var) throws IOException {
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            o7Var.c(i2, ((Long) obj).longValue());
        } else if (i3 == 1) {
            o7Var.d(i2, ((Long) obj).longValue());
        } else if (i3 == 2) {
            o7Var.a(i2, (zzdu) obj);
        } else if (i3 != 3) {
            if (i3 == 5) {
                o7Var.e(i2, ((Integer) obj).intValue());
                return;
            }
            throw new RuntimeException(zzfo.f());
        } else if (o7Var.zza() == d4.e.l) {
            o7Var.zza(i2);
            ((v6) obj).b(o7Var);
            o7Var.h(i2);
        } else {
            o7Var.h(i2);
            ((v6) obj).b(o7Var);
            o7Var.zza(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.f6347a; i2++) {
            m5.a(sb, i, String.valueOf(this.f6348b[i2] >>> 3), this.f6349c[i2]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(int i, Object obj) {
        if (this.e) {
            int i2 = this.f6347a;
            if (i2 == this.f6348b.length) {
                int i3 = this.f6347a + (i2 < 4 ? 8 : i2 >> 1);
                this.f6348b = Arrays.copyOf(this.f6348b, i3);
                this.f6349c = Arrays.copyOf(this.f6349c, i3);
            }
            int[] iArr = this.f6348b;
            int i4 = this.f6347a;
            iArr[i4] = i;
            this.f6349c[i4] = obj;
            this.f6347a = i4 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }
}
