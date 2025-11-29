package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzhv;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzkq {

    /* renamed from: a */
    public static final zzkq f20778a = new zzkq(0, new int[0], new Object[0], false);

    /* renamed from: b */
    public int f20779b;

    /* renamed from: c */
    public int[] f20780c;

    /* renamed from: d */
    public Object[] f20781d;

    /* renamed from: e */
    public int f20782e;

    /* renamed from: f */
    public boolean f20783f;

    public zzkq() {
        this(0, new int[8], new Object[8], true);
    }

    /* renamed from: a */
    public static zzkq m23241a() {
        return f20778a;
    }

    /* renamed from: b */
    public static zzkq m23235b() {
        return new zzkq();
    }

    /* renamed from: c */
    public final void m23233c() {
        this.f20783f = false;
    }

    /* renamed from: d */
    public final int m23232d() {
        int i = this.f20782e;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.f20779b; i3++) {
            i2 += zzhf.m23679d(this.f20780c[i3] >>> 3, (zzgm) this.f20781d[i3]);
        }
        this.f20782e = i2;
        return i2;
    }

    /* renamed from: e */
    public final int m23231e() {
        int i;
        int i2 = this.f20782e;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.f20779b; i4++) {
            int i5 = this.f20780c[i4];
            int i6 = i5 >>> 3;
            int i7 = i5 & 7;
            if (i7 == 0) {
                i = zzhf.m23676e(i6, ((Long) this.f20781d[i4]).longValue());
            } else if (i7 == 1) {
                i = zzhf.m23668g(i6, ((Long) this.f20781d[i4]).longValue());
            } else if (i7 == 2) {
                i = zzhf.m23684c(i6, (zzgm) this.f20781d[i4]);
            } else if (i7 == 3) {
                i = (zzhf.m23677e(i6) << 1) + ((zzkq) this.f20781d[i4]).m23231e();
            } else if (i7 == 5) {
                i = zzhf.m23661i(i6, ((Integer) this.f20781d[i4]).intValue());
            } else {
                throw new IllegalStateException(zzig.m23520g());
            }
            i3 += i;
        }
        this.f20782e = i3;
        return i3;
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzkq)) {
            return false;
        }
        zzkq zzkqVar = (zzkq) obj;
        int i = this.f20779b;
        if (i == zzkqVar.f20779b) {
            int[] iArr = this.f20780c;
            int[] iArr2 = zzkqVar.f20780c;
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
                Object[] objArr = this.f20781d;
                Object[] objArr2 = zzkqVar.f20781d;
                int i3 = this.f20779b;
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
        int i = this.f20779b;
        int i2 = (i + 527) * 31;
        int[] iArr = this.f20780c;
        int i3 = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i2 + i4) * 31;
        Object[] objArr = this.f20781d;
        int i7 = this.f20779b;
        for (int i8 = 0; i8 < i7; i8++) {
            i3 = (i3 * 31) + objArr[i8].hashCode();
        }
        return i6 + i3;
    }

    public zzkq(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f20782e = -1;
        this.f20779b = i;
        this.f20780c = iArr;
        this.f20781d = objArr;
        this.f20783f = z;
    }

    /* renamed from: a */
    public static zzkq m23238a(zzkq zzkqVar, zzkq zzkqVar2) {
        int i = zzkqVar.f20779b + zzkqVar2.f20779b;
        int[] copyOf = Arrays.copyOf(zzkqVar.f20780c, i);
        System.arraycopy(zzkqVar2.f20780c, 0, copyOf, zzkqVar.f20779b, zzkqVar2.f20779b);
        Object[] copyOf2 = Arrays.copyOf(zzkqVar.f20781d, i);
        System.arraycopy(zzkqVar2.f20781d, 0, copyOf2, zzkqVar.f20779b, zzkqVar2.f20779b);
        return new zzkq(i, copyOf, copyOf2, true);
    }

    /* renamed from: b */
    public final void m23234b(zzlk zzlkVar) throws IOException {
        if (this.f20779b != 0) {
            if (zzlkVar.mo23119b() == zzhv.zze.f20660l) {
                for (int i = 0; i < this.f20779b; i++) {
                    m23239a(this.f20780c[i], this.f20781d[i], zzlkVar);
                }
                return;
            }
            for (int i2 = this.f20779b - 1; i2 >= 0; i2--) {
                m23239a(this.f20780c[i2], this.f20781d[i2], zzlkVar);
            }
        }
    }

    /* renamed from: a */
    public final void m23237a(zzlk zzlkVar) throws IOException {
        if (zzlkVar.mo23119b() == zzhv.zze.f20661m) {
            for (int i = this.f20779b - 1; i >= 0; i--) {
                zzlkVar.mo23126a(this.f20780c[i] >>> 3, this.f20781d[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.f20779b; i2++) {
            zzlkVar.mo23126a(this.f20780c[i2] >>> 3, this.f20781d[i2]);
        }
    }

    /* renamed from: a */
    public static void m23239a(int i, Object obj, zzlk zzlkVar) throws IOException {
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            zzlkVar.mo23110c(i2, ((Long) obj).longValue());
        } else if (i3 == 1) {
            zzlkVar.mo23107d(i2, ((Long) obj).longValue());
        } else if (i3 == 2) {
            zzlkVar.mo23128a(i2, (zzgm) obj);
        } else if (i3 != 3) {
            if (i3 == 5) {
                zzlkVar.mo23105e(i2, ((Integer) obj).intValue());
                return;
            }
            throw new RuntimeException(zzig.m23520g());
        } else if (zzlkVar.mo23119b() == zzhv.zze.f20660l) {
            zzlkVar.mo23133a(i2);
            ((zzkq) obj).m23234b(zzlkVar);
            zzlkVar.mo23118b(i2);
        } else {
            zzlkVar.mo23118b(i2);
            ((zzkq) obj).m23234b(zzlkVar);
            zzlkVar.mo23133a(i2);
        }
    }

    /* renamed from: a */
    public final void m23236a(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.f20779b; i2++) {
            zzjh.m23458a(sb, i, String.valueOf(this.f20780c[i2] >>> 3), this.f20781d[i2]);
        }
    }

    /* renamed from: a */
    public final void m23240a(int i, Object obj) {
        if (this.f20783f) {
            int i2 = this.f20779b;
            if (i2 == this.f20780c.length) {
                int i3 = this.f20779b + (i2 < 4 ? 8 : i2 >> 1);
                this.f20780c = Arrays.copyOf(this.f20780c, i3);
                this.f20781d = Arrays.copyOf(this.f20781d, i3);
            }
            int[] iArr = this.f20780c;
            int i4 = this.f20779b;
            iArr[i4] = i;
            this.f20781d[i4] = obj;
            this.f20779b = i4 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }
}
