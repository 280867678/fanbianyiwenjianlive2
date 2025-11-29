package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.audio.DtsUtil;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class zzgjj extends zzgjn {
    public final Iterable<ByteBuffer> zze;
    public final Iterator<ByteBuffer> zzf;
    public ByteBuffer zzg;
    public int zzh;
    public int zzi;
    public int zzk;
    public long zzm;
    public long zzn;
    public long zzo;
    public int zzj = Integer.MAX_VALUE;
    public int zzl = 0;

    public /* synthetic */ zzgjj(Iterable iterable, int i, boolean z, zzgji zzgjiVar) {
        super(null);
        this.zzh = i;
        this.zze = iterable;
        this.zzf = iterable.iterator();
        if (i == 0) {
            this.zzg = zzgkv.zze;
            this.zzm = 0L;
            this.zzn = 0L;
            this.zzo = 0L;
            return;
        }
        zzM();
    }

    private final int zzI() {
        return (int) (((this.zzh - this.zzl) - this.zzm) + this.zzn);
    }

    private final void zzJ() throws zzgkx {
        if (this.zzf.hasNext()) {
            zzM();
            return;
        }
        throw zzgkx.zzj();
    }

    private final void zzK(byte[] bArr, int i, int i2) throws IOException {
        if (i2 <= zzI()) {
            int i3 = i2;
            while (i3 > 0) {
                if (this.zzo - this.zzm == 0) {
                    zzJ();
                }
                int min = Math.min(i3, (int) (this.zzo - this.zzm));
                long j = min;
                zzgnp.zzo(this.zzm, bArr, i2 - i3, j);
                i3 -= min;
                this.zzm += j;
            }
        } else if (i2 > 0) {
            throw zzgkx.zzj();
        }
    }

    private final void zzL() {
        int i = this.zzh + this.zzi;
        this.zzh = i;
        int i2 = this.zzj;
        if (i > i2) {
            int i3 = i - i2;
            this.zzi = i3;
            this.zzh = i - i3;
            return;
        }
        this.zzi = 0;
    }

    private final void zzM() {
        ByteBuffer next = this.zzf.next();
        this.zzg = next;
        this.zzl += (int) (this.zzm - this.zzn);
        long position = next.position();
        this.zzm = position;
        this.zzn = position;
        this.zzo = this.zzg.limit();
        long zze = zzgnp.zze(this.zzg);
        this.zzm += zze;
        this.zzn += zze;
        this.zzo += zze;
    }

    @Override // com.google.android.gms.internal.ads.zzgjn
    public final void zzA(int i) {
        this.zzj = i;
        zzL();
    }

    public final void zzB(int i) throws IOException {
        if (i >= 0 && i <= ((this.zzh - this.zzl) - this.zzm) + this.zzn) {
            while (i > 0) {
                if (this.zzo - this.zzm == 0) {
                    zzJ();
                }
                int min = Math.min(i, (int) (this.zzo - this.zzm));
                i -= min;
                this.zzm += min;
            }
        } else if (i < 0) {
            throw zzgkx.zzf();
        } else {
            throw zzgkx.zzj();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgjn
    public final boolean zzC() throws IOException {
        return (((long) this.zzl) + this.zzm) - this.zzn == ((long) this.zzh);
    }

    @Override // com.google.android.gms.internal.ads.zzgjn
    public final boolean zzD() throws IOException {
        return zzr() != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzgjn
    public final boolean zzE(int i) throws IOException {
        int zzm;
        int i2 = i & 7;
        if (i2 == 0) {
            for (int i3 = 0; i3 < 10; i3++) {
                if (zza() >= 0) {
                    return true;
                }
            }
            throw zzgkx.zze();
        } else if (i2 == 1) {
            zzB(8);
            return true;
        } else if (i2 == 2) {
            zzB(zzj());
            return true;
        } else if (i2 == 3) {
            do {
                zzm = zzm();
                if (zzm == 0) {
                    break;
                }
            } while (zzE(zzm));
            zzz(((i >>> 3) << 3) | 4);
            return true;
        } else if (i2 == 4) {
            return false;
        } else {
            if (i2 == 5) {
                zzB(4);
                return true;
            }
            throw zzgkx.zza();
        }
    }

    public final byte zza() throws IOException {
        if (this.zzo - this.zzm == 0) {
            zzJ();
        }
        long j = this.zzm;
        this.zzm = 1 + j;
        return zzgnp.zza(j);
    }

    @Override // com.google.android.gms.internal.ads.zzgjn
    public final double zzb() throws IOException {
        return Double.longBitsToDouble(zzq());
    }

    @Override // com.google.android.gms.internal.ads.zzgjn
    public final float zzc() throws IOException {
        return Float.intBitsToFloat(zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzgjn
    public final int zzd() {
        return (int) ((this.zzl + this.zzm) - this.zzn);
    }

    @Override // com.google.android.gms.internal.ads.zzgjn
    public final int zze(int i) throws zzgkx {
        if (i >= 0) {
            int zzd = i + zzd();
            int i2 = this.zzj;
            if (zzd <= i2) {
                this.zzj = zzd;
                zzL();
                return i2;
            }
            throw zzgkx.zzj();
        }
        throw zzgkx.zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzgjn
    public final int zzf() throws IOException {
        return zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzgjn
    public final int zzg() throws IOException {
        return zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzgjn
    public final int zzh() throws IOException {
        return zzj();
    }

    public final int zzi() throws IOException {
        int zza;
        byte zza2;
        long j = this.zzo;
        long j2 = this.zzm;
        if (j - j2 >= 4) {
            this.zzm = 4 + j2;
            zza = (zzgnp.zza(j2) & 255) | ((zzgnp.zza(1 + j2) & 255) << 8) | ((zzgnp.zza(2 + j2) & 255) << 16);
            zza2 = zzgnp.zza(j2 + 3);
        } else {
            zza = (zza() & 255) | ((zza() & 255) << 8) | ((zza() & 255) << 16);
            zza2 = zza();
        }
        return zza | ((zza2 & 255) << 24);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0087, code lost:
        if (com.google.android.gms.internal.ads.zzgnp.zza(r4) >= 0) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zzj() throws java.io.IOException {
        /*
            r10 = this;
            long r0 = r10.zzm
            long r2 = r10.zzo
            int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r4 != 0) goto La
            goto L8c
        La:
            r2 = 1
            long r4 = r0 + r2
            byte r0 = com.google.android.gms.internal.ads.zzgnp.zza(r0)
            if (r0 < 0) goto L1a
            long r4 = r10.zzm
            long r4 = r4 + r2
            r10.zzm = r4
            return r0
        L1a:
            long r6 = r10.zzo
            long r8 = r10.zzm
            long r6 = r6 - r8
            r8 = 10
            int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r1 < 0) goto L8c
            long r6 = r4 + r2
            byte r1 = com.google.android.gms.internal.ads.zzgnp.zza(r4)
            int r1 = r1 << 7
            r0 = r0 ^ r1
            if (r0 >= 0) goto L33
            r0 = r0 ^ (-128(0xffffffffffffff80, float:NaN))
            goto L89
        L33:
            long r4 = r6 + r2
            byte r1 = com.google.android.gms.internal.ads.zzgnp.zza(r6)
            int r1 = r1 << 14
            r0 = r0 ^ r1
            if (r0 < 0) goto L42
            r0 = r0 ^ 16256(0x3f80, float:2.278E-41)
        L40:
            r6 = r4
            goto L89
        L42:
            long r6 = r4 + r2
            byte r1 = com.google.android.gms.internal.ads.zzgnp.zza(r4)
            int r1 = r1 << 21
            r0 = r0 ^ r1
            if (r0 >= 0) goto L52
            r1 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r1
            goto L89
        L52:
            long r4 = r6 + r2
            byte r1 = com.google.android.gms.internal.ads.zzgnp.zza(r6)
            int r6 = r1 << 28
            r0 = r0 ^ r6
            r6 = 266354560(0xfe03f80, float:2.2112565E-29)
            r0 = r0 ^ r6
            if (r1 >= 0) goto L40
            long r6 = r4 + r2
            byte r1 = com.google.android.gms.internal.ads.zzgnp.zza(r4)
            if (r1 >= 0) goto L89
            long r4 = r6 + r2
            byte r1 = com.google.android.gms.internal.ads.zzgnp.zza(r6)
            if (r1 >= 0) goto L40
            long r6 = r4 + r2
            byte r1 = com.google.android.gms.internal.ads.zzgnp.zza(r4)
            if (r1 >= 0) goto L89
            long r4 = r6 + r2
            byte r1 = com.google.android.gms.internal.ads.zzgnp.zza(r6)
            if (r1 >= 0) goto L40
            long r6 = r4 + r2
            byte r1 = com.google.android.gms.internal.ads.zzgnp.zza(r4)
            if (r1 < 0) goto L8c
        L89:
            r10.zzm = r6
            return r0
        L8c:
            long r0 = r10.zzs()
            int r1 = (int) r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgjj.zzj():int");
    }

    @Override // com.google.android.gms.internal.ads.zzgjn
    public final int zzk() throws IOException {
        return zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzgjn
    public final int zzl() throws IOException {
        return zzgjn.zzF(zzj());
    }

    @Override // com.google.android.gms.internal.ads.zzgjn
    public final int zzm() throws IOException {
        if (zzC()) {
            this.zzk = 0;
            return 0;
        }
        int zzj = zzj();
        this.zzk = zzj;
        if ((zzj >>> 3) != 0) {
            return zzj;
        }
        throw zzgkx.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzgjn
    public final int zzn() throws IOException {
        return zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzgjn
    public final long zzo() throws IOException {
        return zzq();
    }

    @Override // com.google.android.gms.internal.ads.zzgjn
    public final long zzp() throws IOException {
        return zzr();
    }

    public final long zzq() throws IOException {
        long zza;
        byte zza2;
        long j = this.zzo;
        long j2 = this.zzm;
        if (j - j2 >= 8) {
            this.zzm = 8 + j2;
            zza = (zzgnp.zza(j2) & 255) | ((zzgnp.zza(1 + j2) & 255) << 8) | ((zzgnp.zza(2 + j2) & 255) << 16) | ((zzgnp.zza(3 + j2) & 255) << 24) | ((zzgnp.zza(4 + j2) & 255) << 32) | ((zzgnp.zza(5 + j2) & 255) << 40) | ((zzgnp.zza(6 + j2) & 255) << 48);
            zza2 = zzgnp.zza(j2 + 7);
        } else {
            zza = (zza() & 255) | ((zza() & 255) << 8) | ((zza() & 255) << 16) | ((zza() & 255) << 24) | ((zza() & 255) << 32) | ((zza() & 255) << 40) | ((zza() & 255) << 48);
            zza2 = zza();
        }
        return zza | ((zza2 & 255) << 56);
    }

    public final long zzr() throws IOException {
        long j;
        long j2;
        long j3;
        int i;
        long j4 = this.zzm;
        if (this.zzo != j4) {
            long j5 = j4 + 1;
            byte zza = zzgnp.zza(j4);
            if (zza >= 0) {
                this.zzm++;
                return zza;
            } else if (this.zzo - this.zzm >= 10) {
                long j6 = j5 + 1;
                int zza2 = zza ^ (zzgnp.zza(j5) << 7);
                if (zza2 < 0) {
                    i = zza2 ^ (-128);
                } else {
                    long j7 = j6 + 1;
                    int zza3 = zza2 ^ (zzgnp.zza(j6) << 14);
                    if (zza3 >= 0) {
                        j = zza3 ^ 16256;
                    } else {
                        j6 = j7 + 1;
                        int zza4 = zza3 ^ (zzgnp.zza(j7) << 21);
                        if (zza4 < 0) {
                            i = zza4 ^ (-2080896);
                        } else {
                            j7 = j6 + 1;
                            long zza5 = zza4 ^ (zzgnp.zza(j6) << 28);
                            if (zza5 >= 0) {
                                j3 = 266354560;
                            } else {
                                long j8 = j7 + 1;
                                long zza6 = zza5 ^ (zzgnp.zza(j7) << 35);
                                if (zza6 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    j7 = j8 + 1;
                                    zza5 = zza6 ^ (zzgnp.zza(j8) << 42);
                                    if (zza5 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        j8 = j7 + 1;
                                        zza6 = zza5 ^ (zzgnp.zza(j7) << 49);
                                        if (zza6 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            j7 = j8 + 1;
                                            j = (zza6 ^ (zzgnp.zza(j8) << 56)) ^ 71499008037633920L;
                                            if (j < 0) {
                                                j6 = 1 + j7;
                                                if (zzgnp.zza(j7) >= 0) {
                                                    this.zzm = j6;
                                                    return j;
                                                }
                                            }
                                        }
                                    }
                                }
                                j = zza6 ^ j2;
                                j6 = j8;
                                this.zzm = j6;
                                return j;
                            }
                            j = zza5 ^ j3;
                        }
                    }
                    j6 = j7;
                    this.zzm = j6;
                    return j;
                }
                j = i;
                this.zzm = j6;
                return j;
            }
        }
        return zzs();
    }

    public final long zzs() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte zza = zza();
            j |= (zza & DtsUtil.FIRST_BYTE_BE) << i;
            if ((zza & 128) == 0) {
                return j;
            }
        }
        throw zzgkx.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzgjn
    public final long zzt() throws IOException {
        return zzq();
    }

    @Override // com.google.android.gms.internal.ads.zzgjn
    public final long zzu() throws IOException {
        return zzgjn.zzG(zzr());
    }

    @Override // com.google.android.gms.internal.ads.zzgjn
    public final long zzv() throws IOException {
        return zzr();
    }

    @Override // com.google.android.gms.internal.ads.zzgjn
    public final zzgjf zzw() throws IOException {
        int zzj = zzj();
        if (zzj > 0) {
            long j = zzj;
            long j2 = this.zzo;
            long j3 = this.zzm;
            if (j <= j2 - j3) {
                byte[] bArr = new byte[zzj];
                zzgnp.zzo(j3, bArr, 0L, j);
                this.zzm += j;
                return zzgjf.zzz(bArr);
            }
        }
        if (zzj > 0 && zzj <= zzI()) {
            byte[] bArr2 = new byte[zzj];
            zzK(bArr2, 0, zzj);
            return zzgjf.zzz(bArr2);
        } else if (zzj == 0) {
            return zzgjf.zzb;
        } else {
            if (zzj < 0) {
                throw zzgkx.zzf();
            }
            throw zzgkx.zzj();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgjn
    public final String zzx() throws IOException {
        int zzj = zzj();
        if (zzj > 0) {
            long j = zzj;
            long j2 = this.zzo;
            long j3 = this.zzm;
            if (j <= j2 - j3) {
                byte[] bArr = new byte[zzj];
                zzgnp.zzo(j3, bArr, 0L, j);
                String str = new String(bArr, zzgkv.zzb);
                this.zzm += j;
                return str;
            }
        }
        if (zzj > 0 && zzj <= zzI()) {
            byte[] bArr2 = new byte[zzj];
            zzK(bArr2, 0, zzj);
            return new String(bArr2, zzgkv.zzb);
        } else if (zzj == 0) {
            return "";
        } else {
            if (zzj < 0) {
                throw zzgkx.zzf();
            }
            throw zzgkx.zzj();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgjn
    public final String zzy() throws IOException {
        int zzj = zzj();
        if (zzj > 0) {
            long j = zzj;
            long j2 = this.zzo;
            long j3 = this.zzm;
            if (j <= j2 - j3) {
                String zzg = zzgnu.zzg(this.zzg, (int) (j3 - this.zzn), zzj);
                this.zzm += j;
                return zzg;
            }
        }
        if (zzj >= 0 && zzj <= zzI()) {
            byte[] bArr = new byte[zzj];
            zzK(bArr, 0, zzj);
            return zzgnu.zzh(bArr, 0, zzj);
        } else if (zzj == 0) {
            return "";
        } else {
            if (zzj <= 0) {
                throw zzgkx.zzf();
            }
            throw zzgkx.zzj();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgjn
    public final void zzz(int i) throws zzgkx {
        if (this.zzk != i) {
            throw zzgkx.zzb();
        }
    }
}
