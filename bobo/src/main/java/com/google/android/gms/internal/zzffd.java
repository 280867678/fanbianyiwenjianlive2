package com.google.android.gms.internal;

import java.io.IOException;
import java.util.Arrays;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* access modifiers changed from: package-private */
public final class zzffd extends zzffb {
    private final byte[] buffer;
    private final boolean immutable;
    private int limit;
    private int pos;
    private int zzpfr;
    private int zzpfs;
    private int zzpft;
    private int zzpfu;

    private zzffd(byte[] bArr, int i, int i2, boolean z) {
        super();
        this.zzpfu = Integer.MAX_VALUE;
        this.buffer = bArr;
        this.limit = i2 + i;
        this.pos = i;
        this.zzpfs = this.pos;
        this.immutable = z;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00b0, code lost:
        if (((long) r2[r0]) >= 0) goto L_0x00b2;
     */
    private final long zzcwn() throws IOException {
        long j;
        long j2;
        long j3;
        int i;
        int i2 = this.pos;
        int i3 = this.limit;
        if (i3 != i2) {
            byte[] bArr = this.buffer;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.pos = i4;
                return (long) b;
            } else if (i3 - i4 >= 9) {
                int i5 = i4 + 1;
                int i6 = b ^ (bArr[i4] << 7);
                if (i6 < 0) {
                    i = i6 ^ -128;
                } else {
                    int i7 = i5 + 1;
                    int i8 = i6 ^ (bArr[i5] << 14);
                    if (i8 >= 0) {
                        i5 = i7;
                        j = (long) (i8 ^ 16256);
                    } else {
                        i5 = i7 + 1;
                        int i9 = i8 ^ (bArr[i7] << 21);
                        if (i9 < 0) {
                            i = i9 ^ -2080896;
                        } else {
                            long j4 = (long) i9;
                            int i10 = i5 + 1;
                            long j5 = j4 ^ (((long) bArr[i5]) << 28);
                            if (j5 >= 0) {
                                j3 = 266354560;
                            } else {
                                i5 = i10 + 1;
                                long j6 = j5 ^ (((long) bArr[i10]) << 35);
                                if (j6 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    i10 = i5 + 1;
                                    j5 = j6 ^ (((long) bArr[i5]) << 42);
                                    if (j5 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        i5 = i10 + 1;
                                        j6 = j5 ^ (((long) bArr[i10]) << 49);
                                        if (j6 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            i10 = i5 + 1;
                                            j = (j6 ^ (((long) bArr[i5]) << 56)) ^ 71499008037633920L;
                                            if (j < 0) {
                                                i5 = i10 + 1;
                                            }
                                            i5 = i10;
                                        }
                                    }
                                }
                                j = j6 ^ j2;
                            }
                            j = j3 ^ j5;
                            i5 = i10;
                        }
                    }
                    this.pos = i5;
                    return j;
                }
                j = (long) i;
                this.pos = i5;
                return j;
            }
        }
        return zzcwj();
    }

    private final int zzcwo() throws IOException {
        int i = this.pos;
        if (this.limit - i >= 4) {
            byte[] bArr = this.buffer;
            this.pos = i + 4;
            return ((bArr[i + 3] & UByte.MAX_VALUE) << 24) | (bArr[i] & UByte.MAX_VALUE) | ((bArr[i + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i + 2] & UByte.MAX_VALUE) << 16);
        }
        throw zzfge.zzcya();
    }

    private final long zzcwp() throws IOException {
        int i = this.pos;
        if (this.limit - i >= 8) {
            byte[] bArr = this.buffer;
            this.pos = i + 8;
            return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
        }
        throw zzfge.zzcya();
    }

    private final void zzcwq() {
        this.limit += this.zzpfr;
        int i = this.limit;
        int i2 = i - this.zzpfs;
        int i3 = this.zzpfu;
        if (i2 > i3) {
            this.zzpfr = i2 - i3;
            this.limit = i - this.zzpfr;
            return;
        }
        this.zzpfr = 0;
    }

    private final byte zzcwr() throws IOException {
        int i = this.pos;
        if (i != this.limit) {
            byte[] bArr = this.buffer;
            this.pos = i + 1;
            return bArr[i];
        }
        throw zzfge.zzcya();
    }

    @Override // com.google.android.gms.internal.zzffb
    public final double readDouble() throws IOException {
        return Double.longBitsToDouble(zzcwp());
    }

    @Override // com.google.android.gms.internal.zzffb
    public final float readFloat() throws IOException {
        return Float.intBitsToFloat(zzcwo());
    }

    @Override // com.google.android.gms.internal.zzffb
    public final String readString() throws IOException {
        int zzcwi = zzcwi();
        if (zzcwi > 0) {
            int i = this.limit;
            int i2 = this.pos;
            if (zzcwi <= i - i2) {
                String str = new String(this.buffer, i2, zzcwi, zzffz.UTF_8);
                this.pos += zzcwi;
                return str;
            }
        }
        if (zzcwi == 0) {
            return "";
        }
        if (zzcwi < 0) {
            throw zzfge.zzcyb();
        }
        throw zzfge.zzcya();
    }

    @Override // com.google.android.gms.internal.zzffb
    public final <T extends zzffu<T, ?>> T zza(T t, zzffm zzffm) throws IOException {
        int zzcwi = zzcwi();
        if (this.zzpfm < this.zzpfn) {
            int zzks = zzks(zzcwi);
            this.zzpfm++;
            T t2 = (T) zzffu.zza(t, this, zzffm);
            zzkp(0);
            this.zzpfm--;
            zzkt(zzks);
            return t2;
        }
        throw zzfge.zzcyg();
    }

    @Override // com.google.android.gms.internal.zzffb
    public final void zza(zzfhf zzfhf, zzffm zzffm) throws IOException {
        int zzcwi = zzcwi();
        if (this.zzpfm < this.zzpfn) {
            int zzks = zzks(zzcwi);
            this.zzpfm++;
            zzfhf.zzb(this, zzffm);
            zzkp(0);
            this.zzpfm--;
            zzkt(zzks);
            return;
        }
        throw zzfge.zzcyg();
    }

    @Override // com.google.android.gms.internal.zzffb
    public final int zzcvt() throws IOException {
        if (zzcwl()) {
            this.zzpft = 0;
            return 0;
        }
        this.zzpft = zzcwi();
        int i = this.zzpft;
        if ((i >>> 3) != 0) {
            return i;
        }
        throw zzfge.zzcyd();
    }

    @Override // com.google.android.gms.internal.zzffb
    public final long zzcvu() throws IOException {
        return zzcwn();
    }

    @Override // com.google.android.gms.internal.zzffb
    public final long zzcvv() throws IOException {
        return zzcwn();
    }

    @Override // com.google.android.gms.internal.zzffb
    public final int zzcvw() throws IOException {
        return zzcwi();
    }

    @Override // com.google.android.gms.internal.zzffb
    public final long zzcvx() throws IOException {
        return zzcwp();
    }

    @Override // com.google.android.gms.internal.zzffb
    public final int zzcvy() throws IOException {
        return zzcwo();
    }

    @Override // com.google.android.gms.internal.zzffb
    public final boolean zzcvz() throws IOException {
        return zzcwn() != 0;
    }

    @Override // com.google.android.gms.internal.zzffb
    public final String zzcwa() throws IOException {
        int zzcwi = zzcwi();
        if (zzcwi > 0) {
            int i = this.limit;
            int i2 = this.pos;
            if (zzcwi <= i - i2) {
                if (zzfis.zzk(this.buffer, i2, i2 + zzcwi)) {
                    int i3 = this.pos;
                    this.pos = i3 + zzcwi;
                    return new String(this.buffer, i3, zzcwi, zzffz.UTF_8);
                }
                throw zzfge.zzcyi();
            }
        }
        if (zzcwi == 0) {
            return "";
        }
        if (zzcwi <= 0) {
            throw zzfge.zzcyb();
        }
        throw zzfge.zzcya();
    }

    @Override // com.google.android.gms.internal.zzffb
    public final zzfes zzcwb() throws IOException {
        byte[] bArr;
        int zzcwi = zzcwi();
        if (zzcwi > 0) {
            int i = this.limit;
            int i2 = this.pos;
            if (zzcwi <= i - i2) {
                zzfes zze = zzfes.zze(this.buffer, i2, zzcwi);
                this.pos += zzcwi;
                return zze;
            }
        }
        if (zzcwi == 0) {
            return zzfes.zzpfg;
        }
        if (zzcwi > 0) {
            int i3 = this.limit;
            int i4 = this.pos;
            if (zzcwi <= i3 - i4) {
                this.pos = zzcwi + i4;
                bArr = Arrays.copyOfRange(this.buffer, i4, this.pos);
                return zzfes.zzba(bArr);
            }
        }
        if (zzcwi > 0) {
            throw zzfge.zzcya();
        } else if (zzcwi == 0) {
            bArr = zzffz.EMPTY_BYTE_ARRAY;
            return zzfes.zzba(bArr);
        } else {
            throw zzfge.zzcyb();
        }
    }

    @Override // com.google.android.gms.internal.zzffb
    public final int zzcwc() throws IOException {
        return zzcwi();
    }

    @Override // com.google.android.gms.internal.zzffb
    public final int zzcwd() throws IOException {
        return zzcwi();
    }

    @Override // com.google.android.gms.internal.zzffb
    public final int zzcwe() throws IOException {
        return zzcwo();
    }

    @Override // com.google.android.gms.internal.zzffb
    public final long zzcwf() throws IOException {
        return zzcwp();
    }

    @Override // com.google.android.gms.internal.zzffb
    public final int zzcwg() throws IOException {
        return zzkv(zzcwi());
    }

    @Override // com.google.android.gms.internal.zzffb
    public final long zzcwh() throws IOException {
        return zzcs(zzcwn());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0066, code lost:
        if (r2[r3] >= 0) goto L_0x0068;
     */
    @Override // com.google.android.gms.internal.zzffb
    public final int zzcwi() throws IOException {
        int i;
        int i2 = this.pos;
        int i3 = this.limit;
        if (i3 != i2) {
            byte[] bArr = this.buffer;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.pos = i4;
                return b;
            } else if (i3 - i4 >= 9) {
                int i5 = i4 + 1;
                int i6 = b ^ (bArr[i4] << 7);
                if (i6 < 0) {
                    i = i6 ^ -128;
                } else {
                    int i7 = i5 + 1;
                    int i8 = i6 ^ (bArr[i5] << 14);
                    if (i8 >= 0) {
                        i = i8 ^ 16256;
                    } else {
                        i5 = i7 + 1;
                        int i9 = i8 ^ (bArr[i7] << 21);
                        if (i9 < 0) {
                            i = i9 ^ -2080896;
                        } else {
                            i7 = i5 + 1;
                            byte b2 = bArr[i5];
                            i = (i9 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i5 = i7 + 1;
                                if (bArr[i7] < 0) {
                                    i7 = i5 + 1;
                                    if (bArr[i5] < 0) {
                                        i5 = i7 + 1;
                                        if (bArr[i7] < 0) {
                                            i7 = i5 + 1;
                                            if (bArr[i5] < 0) {
                                                i5 = i7 + 1;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    i5 = i7;
                }
                this.pos = i5;
                return i;
            }
        }
        return (int) zzcwj();
    }

    /* access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.zzffb
    public final long zzcwj() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            byte zzcwr = zzcwr();
            j |= ((long) (zzcwr & ByteCompanionObject.MAX_VALUE)) << i;
            if ((zzcwr & ByteCompanionObject.MIN_VALUE) == 0) {
                return j;
            }
        }
        throw zzfge.zzcyc();
    }

    @Override // com.google.android.gms.internal.zzffb
    public final int zzcwk() {
        int i = this.zzpfu;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - zzcwm();
    }

    @Override // com.google.android.gms.internal.zzffb
    public final boolean zzcwl() throws IOException {
        return this.pos == this.limit;
    }

    @Override // com.google.android.gms.internal.zzffb
    public final int zzcwm() {
        return this.pos - this.zzpfs;
    }

    @Override // com.google.android.gms.internal.zzffb
    public final void zzkp(int i) throws zzfge {
        if (this.zzpft != i) {
            throw zzfge.zzcye();
        }
    }

    @Override // com.google.android.gms.internal.zzffb
    public final boolean zzkq(int i) throws IOException {
        int zzcvt;
        int i2 = i & 7;
        int i3 = 0;
        if (i2 == 0) {
            if (this.limit - this.pos >= 10) {
                while (i3 < 10) {
                    byte[] bArr = this.buffer;
                    int i4 = this.pos;
                    this.pos = i4 + 1;
                    if (bArr[i4] < 0) {
                        i3++;
                    }
                }
                throw zzfge.zzcyc();
            }
            while (i3 < 10) {
                if (zzcwr() < 0) {
                    i3++;
                }
            }
            throw zzfge.zzcyc();
            return true;
        } else if (i2 == 1) {
            zzku(8);
            return true;
        } else if (i2 == 2) {
            zzku(zzcwi());
            return true;
        } else if (i2 == 3) {
            do {
                zzcvt = zzcvt();
                if (zzcvt == 0) {
                    break;
                }
            } while (zzkq(zzcvt));
            zzkp(((i >>> 3) << 3) | 4);
            return true;
        } else if (i2 == 4) {
            return false;
        } else {
            if (i2 == 5) {
                zzku(4);
                return true;
            }
            throw zzfge.zzcyf();
        }
    }

    @Override // com.google.android.gms.internal.zzffb
    public final int zzks(int i) throws zzfge {
        if (i >= 0) {
            int zzcwm = i + zzcwm();
            int i2 = this.zzpfu;
            if (zzcwm <= i2) {
                this.zzpfu = zzcwm;
                zzcwq();
                return i2;
            }
            throw zzfge.zzcya();
        }
        throw zzfge.zzcyb();
    }

    @Override // com.google.android.gms.internal.zzffb
    public final void zzkt(int i) {
        this.zzpfu = i;
        zzcwq();
    }

    @Override // com.google.android.gms.internal.zzffb
    public final void zzku(int i) throws IOException {
        if (i >= 0) {
            int i2 = this.limit;
            int i3 = this.pos;
            if (i <= i2 - i3) {
                this.pos = i3 + i;
                return;
            }
        }
        if (i < 0) {
            throw zzfge.zzcyb();
        }
        throw zzfge.zzcya();
    }
}
