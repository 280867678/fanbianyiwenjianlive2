package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.AbstractC3550ed;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.gv */
/* loaded from: classes.dex */
public final class C3628gv {

    /* renamed from: a */
    private static final C3628gv f22255a = new C3628gv(0, new int[0], new Object[0], false);

    /* renamed from: b */
    private int f22256b;

    /* renamed from: c */
    private int[] f22257c;

    /* renamed from: d */
    private Object[] f22258d;

    /* renamed from: e */
    private int f22259e;

    /* renamed from: f */
    private boolean f22260f;

    /* renamed from: a */
    public static C3628gv m20255a() {
        return f22255a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C3628gv m20249b() {
        return new C3628gv();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C3628gv m20252a(C3628gv gvVar, C3628gv gvVar2) {
        int i = gvVar.f22256b + gvVar2.f22256b;
        int[] copyOf = Arrays.copyOf(gvVar.f22257c, i);
        System.arraycopy(gvVar2.f22257c, 0, copyOf, gvVar.f22256b, gvVar2.f22256b);
        Object[] copyOf2 = Arrays.copyOf(gvVar.f22258d, i);
        System.arraycopy(gvVar2.f22258d, 0, copyOf2, gvVar.f22256b, gvVar2.f22256b);
        return new C3628gv(i, copyOf, copyOf2, true);
    }

    private C3628gv() {
        this(0, new int[8], new Object[8], true);
    }

    private C3628gv(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f22259e = -1;
        this.f22256b = i;
        this.f22257c = iArr;
        this.f22258d = objArr;
        this.f22260f = z;
    }

    /* renamed from: c */
    public final void m20247c() {
        this.f22260f = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m20251a(AbstractC3652ho hoVar) throws IOException {
        if (hoVar.mo20152a() == AbstractC3550ed.C3555e.f22147k) {
            for (int i = this.f22256b - 1; i >= 0; i--) {
                hoVar.mo20144a(this.f22257c[i] >>> 3, this.f22258d[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.f22256b; i2++) {
            hoVar.mo20144a(this.f22257c[i2] >>> 3, this.f22258d[i2]);
        }
    }

    /* renamed from: b */
    public final void m20248b(AbstractC3652ho hoVar) throws IOException {
        if (this.f22256b != 0) {
            if (hoVar.mo20152a() == AbstractC3550ed.C3555e.f22146j) {
                for (int i = 0; i < this.f22256b; i++) {
                    m20253a(this.f22257c[i], this.f22258d[i], hoVar);
                }
                return;
            }
            for (int i2 = this.f22256b - 1; i2 >= 0; i2--) {
                m20253a(this.f22257c[i2], this.f22258d[i2], hoVar);
            }
        }
    }

    /* renamed from: a */
    private static void m20253a(int i, Object obj, AbstractC3652ho hoVar) throws IOException {
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 != 5) {
            switch (i3) {
                case 0:
                    hoVar.mo20147a(i2, ((Long) obj).longValue());
                    return;
                case 1:
                    hoVar.mo20126d(i2, ((Long) obj).longValue());
                    return;
                case 2:
                    hoVar.mo20145a(i2, (zzdu) obj);
                    return;
                case 3:
                    if (hoVar.mo20152a() == AbstractC3550ed.C3555e.f22146j) {
                        hoVar.mo20151a(i2);
                        ((C3628gv) obj).m20248b(hoVar);
                        hoVar.mo20137b(i2);
                        return;
                    }
                    hoVar.mo20137b(i2);
                    ((C3628gv) obj).m20248b(hoVar);
                    hoVar.mo20151a(i2);
                    return;
                default:
                    throw new RuntimeException(zzfo.m19186f());
            }
        } else {
            hoVar.mo20127d(i2, ((Integer) obj).intValue());
        }
    }

    /* renamed from: d */
    public final int m20246d() {
        int i = this.f22259e;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f22256b; i3++) {
            i2 += zzen.m19242d(this.f22257c[i3] >>> 3, (zzdu) this.f22258d[i3]);
        }
        this.f22259e = i2;
        return i2;
    }

    /* renamed from: e */
    public final int m20245e() {
        int i;
        int i2 = this.f22259e;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.f22256b; i4++) {
            int i5 = this.f22257c[i4];
            int i6 = i5 >>> 3;
            int i7 = i5 & 7;
            if (i7 != 5) {
                switch (i7) {
                    case 0:
                        i = zzen.m19239e(i6, ((Long) this.f22258d[i4]).longValue());
                        continue;
                    case 1:
                        i = zzen.m19231g(i6, ((Long) this.f22258d[i4]).longValue());
                        continue;
                    case 2:
                        i = zzen.m19246c(i6, (zzdu) this.f22258d[i4]);
                        continue;
                    case 3:
                        i = (zzen.m19240e(i6) << 1) + ((C3628gv) this.f22258d[i4]).m20245e();
                        continue;
                    default:
                        throw new IllegalStateException(zzfo.m19186f());
                }
            } else {
                i = zzen.m19224i(i6, ((Integer) this.f22258d[i4]).intValue());
            }
            i3 += i;
        }
        this.f22259e = i3;
        return i3;
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C3628gv)) {
            return false;
        }
        C3628gv gvVar = (C3628gv) obj;
        int i = this.f22256b;
        if (i == gvVar.f22256b) {
            int[] iArr = this.f22257c;
            int[] iArr2 = gvVar.f22257c;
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
                Object[] objArr = this.f22258d;
                Object[] objArr2 = gvVar.f22258d;
                int i3 = this.f22256b;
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
        int i = this.f22256b;
        int i2 = (i + 527) * 31;
        int[] iArr = this.f22257c;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i2 + i4) * 31;
        Object[] objArr = this.f22258d;
        int i7 = this.f22256b;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m20250a(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.f22256b; i2++) {
            C3592fm.m20475a(sb, i, String.valueOf(this.f22257c[i2] >>> 3), this.f22258d[i2]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m20254a(int i, Object obj) {
        if (this.f22260f) {
            int i2 = this.f22256b;
            if (i2 == this.f22257c.length) {
                int i3 = this.f22256b + (i2 < 4 ? 8 : i2 >> 1);
                this.f22257c = Arrays.copyOf(this.f22257c, i3);
                this.f22258d = Arrays.copyOf(this.f22258d, i3);
            }
            int[] iArr = this.f22257c;
            int i4 = this.f22256b;
            iArr[i4] = i;
            this.f22258d[i4] = obj;
            this.f22256b = i4 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }
}
