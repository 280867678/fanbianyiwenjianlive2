package com.google.android.gms.internal;

import com.google.android.gms.internal.zzffu;
import java.io.IOException;
import java.util.Arrays;

public final class zzfio {
    private static final zzfio zzpkp = new zzfio(0, new int[0], new Object[0], false);
    private int count;
    private boolean zzpfc;
    private int zzpgs;
    private int[] zzpkq;
    private Object[] zzpkr;

    private zzfio() {
        this(0, new int[8], new Object[8], true);
    }

    private zzfio(int i, int[] iArr, Object[] objArr, boolean z) {
        this.zzpgs = -1;
        this.count = i;
        this.zzpkq = iArr;
        this.zzpkr = objArr;
        this.zzpfc = z;
    }

    static zzfio zzb(zzfio zzfio, zzfio zzfio2) {
        int i = zzfio.count + zzfio2.count;
        int[] copyOf = Arrays.copyOf(zzfio.zzpkq, i);
        System.arraycopy(zzfio2.zzpkq, 0, copyOf, zzfio.count, zzfio2.count);
        Object[] copyOf2 = Arrays.copyOf(zzfio.zzpkr, i);
        System.arraycopy(zzfio2.zzpkr, 0, copyOf2, zzfio.count, zzfio2.count);
        return new zzfio(i, copyOf, copyOf2, true);
    }

    private void zzc(int i, Object obj) {
        zzczl();
        int i2 = this.count;
        if (i2 == this.zzpkq.length) {
            int i3 = this.count + (i2 < 4 ? 8 : i2 >> 1);
            this.zzpkq = Arrays.copyOf(this.zzpkq, i3);
            this.zzpkr = Arrays.copyOf(this.zzpkr, i3);
        }
        int[] iArr = this.zzpkq;
        int i4 = this.count;
        iArr[i4] = i;
        this.zzpkr[i4] = obj;
        this.count = i4 + 1;
    }

    private final void zzczl() {
        if (!this.zzpfc) {
            throw new UnsupportedOperationException();
        }
    }

    public static zzfio zzczu() {
        return zzpkp;
    }

    static zzfio zzczv() {
        return new zzfio();
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzfio)) {
            return false;
        }
        zzfio zzfio = (zzfio) obj;
        int i = this.count;
        if (i == zzfio.count) {
            int[] iArr = this.zzpkq;
            int[] iArr2 = zzfio.zzpkq;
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
                Object[] objArr = this.zzpkr;
                Object[] objArr2 = zzfio.zzpkr;
                int i3 = this.count;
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
                return z2;
            }
        }
    }

    public final int hashCode() {
        return ((((this.count + 527) * 31) + Arrays.hashCode(this.zzpkq)) * 31) + Arrays.deepHashCode(this.zzpkr);
    }

    public final void zza(zzffg zzffg) throws IOException {
        for (int i = 0; i < this.count; i++) {
            int i2 = this.zzpkq[i];
            int i3 = i2 >>> 3;
            int i4 = i2 & 7;
            if (i4 == 0) {
                zzffg.zza(i3, ((Long) this.zzpkr[i]).longValue());
            } else if (i4 == 1) {
                zzffg.zzb(i3, ((Long) this.zzpkr[i]).longValue());
            } else if (i4 == 2) {
                zzffg.zza(i3, (zzfes) this.zzpkr[i]);
            } else if (i4 == 3) {
                zzffg.zzz(i3, 3);
                ((zzfio) this.zzpkr[i]).zza(zzffg);
                zzffg.zzz(i3, 4);
            } else if (i4 == 5) {
                zzffg.zzac(i3, ((Integer) this.zzpkr[i]).intValue());
            } else {
                throw zzfge.zzcyf();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public final void zza(zzfji zzfji) {
        if (zzfji.zzcwv() == zzffu.zzg.zzpho) {
            for (int i = this.count - 1; i >= 0; i--) {
                zzfji.zzb(this.zzpkq[i] >>> 3, this.zzpkr[i]);
            }
            return;
        }
        for (int i2 = 0; i2 < this.count; i2++) {
            zzfji.zzb(this.zzpkq[i2] >>> 3, this.zzpkr[i2]);
        }
    }

    /* access modifiers changed from: package-private */
    public final boolean zzb(int i, zzffb zzffb) throws IOException {
        int zzcvt;
        zzczl();
        int i2 = i >>> 3;
        int i3 = i & 7;
        if (i3 == 0) {
            zzc(i, Long.valueOf(zzffb.zzcvv()));
            return true;
        } else if (i3 == 1) {
            zzc(i, Long.valueOf(zzffb.zzcvx()));
            return true;
        } else if (i3 == 2) {
            zzc(i, zzffb.zzcwb());
            return true;
        } else if (i3 == 3) {
            zzfio zzfio = new zzfio();
            do {
                zzcvt = zzffb.zzcvt();
                if (zzcvt == 0) {
                    break;
                }
            } while (zzfio.zzb(zzcvt, zzffb));
            zzffb.zzkp((i2 << 3) | 4);
            zzc(i, zzfio);
            return true;
        } else if (i3 == 4) {
            return false;
        } else {
            if (i3 == 5) {
                zzc(i, Integer.valueOf(zzffb.zzcvy()));
                return true;
            }
            throw zzfge.zzcyf();
        }
    }

    public final void zzbiy() {
        this.zzpfc = false;
    }

    public final int zzczw() {
        int i = this.zzpgs;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.count; i3++) {
            i2 += zzffg.zzd(this.zzpkq[i3] >>> 3, (zzfes) this.zzpkr[i3]);
        }
        this.zzpgs = i2;
        return i2;
    }

    /* access modifiers changed from: package-private */
    public final void zzd(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.count; i2++) {
            zzfhh.zzb(sb, i, String.valueOf(this.zzpkq[i2] >>> 3), this.zzpkr[i2]);
        }
    }

    public final int zzho() {
        int i;
        int i2 = this.zzpgs;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.count; i4++) {
            int i5 = this.zzpkq[i4];
            int i6 = i5 >>> 3;
            int i7 = i5 & 7;
            if (i7 == 0) {
                i = zzffg.zzd(i6, ((Long) this.zzpkr[i4]).longValue());
            } else if (i7 == 1) {
                i = zzffg.zze(i6, ((Long) this.zzpkr[i4]).longValue());
            } else if (i7 == 2) {
                i = zzffg.zzc(i6, (zzfes) this.zzpkr[i4]);
            } else if (i7 == 3) {
                i = (zzffg.zzlg(i6) << 1) + ((zzfio) this.zzpkr[i4]).zzho();
            } else if (i7 == 5) {
                i = zzffg.zzaf(i6, ((Integer) this.zzpkr[i4]).intValue());
            } else {
                throw new IllegalStateException(zzfge.zzcyf());
            }
            i3 += i;
        }
        this.zzpgs = i3;
        return i3;
    }
}
