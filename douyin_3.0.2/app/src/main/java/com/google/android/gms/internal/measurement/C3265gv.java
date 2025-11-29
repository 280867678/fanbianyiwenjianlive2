package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3187ed;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.gv */
/* loaded from: classes.dex */
public final class C3265gv {

    /* renamed from: a */
    private static final C3265gv f20229a = new C3265gv(0, new int[0], new Object[0], false);

    /* renamed from: b */
    private int f20230b;

    /* renamed from: c */
    private int[] f20231c;

    /* renamed from: d */
    private Object[] f20232d;

    /* renamed from: e */
    private int f20233e;

    /* renamed from: f */
    private boolean f20234f;

    /* renamed from: a */
    public static C3265gv m17670a() {
        return f20229a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C3265gv m17664b() {
        return new C3265gv();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C3265gv m17667a(C3265gv gvVar, C3265gv gvVar2) {
        int i = gvVar.f20230b + gvVar2.f20230b;
        int[] copyOf = Arrays.copyOf(gvVar.f20231c, i);
        System.arraycopy(gvVar2.f20231c, 0, copyOf, gvVar.f20230b, gvVar2.f20230b);
        Object[] copyOf2 = Arrays.copyOf(gvVar.f20232d, i);
        System.arraycopy(gvVar2.f20232d, 0, copyOf2, gvVar.f20230b, gvVar2.f20230b);
        return new C3265gv(i, copyOf, copyOf2, true);
    }

    private C3265gv() {
        this(0, new int[8], new Object[8], true);
    }

    private C3265gv(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f20233e = -1;
        this.f20230b = i;
        this.f20231c = iArr;
        this.f20232d = objArr;
        this.f20234f = z;
    }

    /* renamed from: c */
    public final void m17662c() {
        this.f20234f = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m17666a(AbstractC3289ho hoVar) throws IOException {
        if (hoVar.mo17567a() == AbstractC3187ed.C3192e.f20121k) {
            for (int i = this.f20230b - 1; i >= 0; i--) {
                hoVar.mo17559a(this.f20231c[i] >>> 3, this.f20232d[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.f20230b; i2++) {
            hoVar.mo17559a(this.f20231c[i2] >>> 3, this.f20232d[i2]);
        }
    }

    /* renamed from: b */
    public final void m17663b(AbstractC3289ho hoVar) throws IOException {
        if (this.f20230b != 0) {
            if (hoVar.mo17567a() == AbstractC3187ed.C3192e.f20120j) {
                for (int i = 0; i < this.f20230b; i++) {
                    m17668a(this.f20231c[i], this.f20232d[i], hoVar);
                }
                return;
            }
            for (int i2 = this.f20230b - 1; i2 >= 0; i2--) {
                m17668a(this.f20231c[i2], this.f20232d[i2], hoVar);
            }
        }
    }

    /* renamed from: a */
    private static void m17668a(int i, Object obj, AbstractC3289ho hoVar) throws IOException {
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 != 5) {
            switch (i3) {
                case 0:
                    hoVar.mo17562a(i2, ((Long) obj).longValue());
                    return;
                case 1:
                    hoVar.mo17541d(i2, ((Long) obj).longValue());
                    return;
                case 2:
                    hoVar.mo17560a(i2, (zzdu) obj);
                    return;
                case 3:
                    if (hoVar.mo17567a() == AbstractC3187ed.C3192e.f20120j) {
                        hoVar.mo17566a(i2);
                        ((C3265gv) obj).m17663b(hoVar);
                        hoVar.mo17552b(i2);
                        return;
                    }
                    hoVar.mo17552b(i2);
                    ((C3265gv) obj).m17663b(hoVar);
                    hoVar.mo17566a(i2);
                    return;
                default:
                    throw new RuntimeException(zzfo.m16601f());
            }
        } else {
            hoVar.mo17542d(i2, ((Integer) obj).intValue());
        }
    }

    /* renamed from: d */
    public final int m17661d() {
        int i = this.f20233e;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f20230b; i3++) {
            i2 += zzen.m16657d(this.f20231c[i3] >>> 3, (zzdu) this.f20232d[i3]);
        }
        this.f20233e = i2;
        return i2;
    }

    /* renamed from: e */
    public final int m17660e() {
        int i;
        int i2 = this.f20233e;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.f20230b; i4++) {
            int i5 = this.f20231c[i4];
            int i6 = i5 >>> 3;
            int i7 = i5 & 7;
            if (i7 != 5) {
                switch (i7) {
                    case 0:
                        i = zzen.m16654e(i6, ((Long) this.f20232d[i4]).longValue());
                        continue;
                    case 1:
                        i = zzen.m16646g(i6, ((Long) this.f20232d[i4]).longValue());
                        continue;
                    case 2:
                        i = zzen.m16661c(i6, (zzdu) this.f20232d[i4]);
                        continue;
                    case 3:
                        i = (zzen.m16655e(i6) << 1) + ((C3265gv) this.f20232d[i4]).m17660e();
                        continue;
                    default:
                        throw new IllegalStateException(zzfo.m16601f());
                }
            } else {
                i = zzen.m16639i(i6, ((Integer) this.f20232d[i4]).intValue());
            }
            i3 += i;
        }
        this.f20233e = i3;
        return i3;
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C3265gv)) {
            return false;
        }
        C3265gv gvVar = (C3265gv) obj;
        int i = this.f20230b;
        if (i == gvVar.f20230b) {
            int[] iArr = this.f20231c;
            int[] iArr2 = gvVar.f20231c;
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
                Object[] objArr = this.f20232d;
                Object[] objArr2 = gvVar.f20232d;
                int i3 = this.f20230b;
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
        int i = this.f20230b;
        int i2 = (i + 527) * 31;
        int[] iArr = this.f20231c;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i2 + i4) * 31;
        Object[] objArr = this.f20232d;
        int i7 = this.f20230b;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m17665a(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.f20230b; i2++) {
            C3229fm.m17890a(sb, i, String.valueOf(this.f20231c[i2] >>> 3), this.f20232d[i2]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m17669a(int i, Object obj) {
        if (this.f20234f) {
            int i2 = this.f20230b;
            if (i2 == this.f20231c.length) {
                int i3 = this.f20230b + (i2 < 4 ? 8 : i2 >> 1);
                this.f20231c = Arrays.copyOf(this.f20231c, i3);
                this.f20232d = Arrays.copyOf(this.f20232d, i3);
            }
            int[] iArr = this.f20231c;
            int i4 = this.f20230b;
            iArr[i4] = i;
            this.f20232d[i4] = obj;
            this.f20230b = i4 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }
}
