package com.google.android.gms.internal;

final class zzfiw extends zzfit {
    zzfiw() {
    }

    private static int zza(byte[] bArr, int i, long j, int i2) {
        if (i2 == 0) {
            return zzfis.zzme(i);
        }
        if (i2 == 1) {
            return zzfis.zzaj(i, zzfiq.zzb(bArr, j));
        }
        if (i2 == 2) {
            return zzfis.zzi(i, zzfiq.zzb(bArr, j), zzfiq.zzb(bArr, j + 1));
        }
        throw new AssertionError();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x004f, code lost:
        return -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00aa, code lost:
        return -1;
     */
    private static int zzb(byte[] bArr, long j, int i) {
        int i2;
        byte b;
        long j2;
        if (i >= 16) {
            long j3 = j;
            i2 = 0;
            while (true) {
                if (i2 >= i) {
                    i2 = i;
                    break;
                }
                long j4 = j3 + 1;
                if (zzfiq.zzb(bArr, j3) < 0) {
                    break;
                }
                i2++;
                j3 = j4;
            }
        } else {
            i2 = 0;
        }
        int i3 = i - i2;
        long j5 = j + ((long) i2);
        while (true) {
            byte b2 = 0;
            while (true) {
                if (i3 <= 0) {
                    b = b2;
                    j2 = j5;
                    break;
                }
                j2 = j5 + 1;
                b = zzfiq.zzb(bArr, j5);
                if (b < 0) {
                    break;
                }
                i3--;
                b2 = b;
                j5 = j2;
            }
            if (i3 != 0) {
                int i4 = i3 - 1;
                if (b >= -32) {
                    if (b >= -16) {
                        if (i4 >= 3) {
                            i3 = i4 - 3;
                            long j6 = j2 + 1;
                            byte zzb = zzfiq.zzb(bArr, j2);
                            if (zzb > -65 || (((b << 28) + (zzb + 112)) >> 30) != 0) {
                                break;
                            }
                            long j7 = j6 + 1;
                            if (zzfiq.zzb(bArr, j6) > -65) {
                                break;
                            }
                            long j8 = j7 + 1;
                            if (zzfiq.zzb(bArr, j7) > -65) {
                                break;
                            }
                            j5 = j8;
                        } else {
                            return zza(bArr, b, j2, i4);
                        }
                    } else if (i4 >= 2) {
                        i3 = i4 - 2;
                        long j9 = j2 + 1;
                        byte zzb2 = zzfiq.zzb(bArr, j2);
                        if (zzb2 > -65 || ((b == -32 && zzb2 < -96) || (b == -19 && zzb2 >= -96))) {
                            break;
                        }
                        j5 = j9 + 1;
                        if (zzfiq.zzb(bArr, j9) > -65) {
                            break;
                        }
                    } else {
                        return zza(bArr, b, j2, i4);
                    }
                } else if (i4 != 0) {
                    i3 = i4 - 1;
                    if (b < -62) {
                        break;
                    }
                    j5 = j2 + 1;
                    if (zzfiq.zzb(bArr, j2) > -65) {
                        break;
                    }
                } else {
                    return b;
                }
            } else {
                return 0;
            }
        }
        return -1;
    }

    /* access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.zzfit
    public final int zzb(int i, byte[] bArr, int i2, int i3) {
        if ((i2 | i3 | (bArr.length - i3)) >= 0) {
            long j = (long) i2;
            return zzb(bArr, j, (int) (((long) i3) - j));
        }
        throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i3)));
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0033 A[LOOP:1: B:13:0x0033->B:38:0x00fb, LOOP_START, PHI: r2 r3 r4 r11 
      PHI: (r2v4 int) = (r2v3 int), (r2v6 int) binds: [B:10:0x002f, B:38:0x00fb] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r3v3 char) = (r3v2 char), (r3v4 char) binds: [B:10:0x002f, B:38:0x00fb] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r4v3 long) = (r4v2 long), (r4v5 long) binds: [B:10:0x002f, B:38:0x00fb] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r11v3 long) = (r11v2 long), (r11v4 long) binds: [B:10:0x002f, B:38:0x00fb] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.zzfit
    public final int zzb(CharSequence charSequence, byte[] bArr, int i, int i2) {
        long j;
        long j2;
        int i3;
        char charAt;
        long j3 = (long) i;
        long j4 = ((long) i2) + j3;
        int length = charSequence.length();
        if (length > i2 || bArr.length - i2 < i) {
            char charAt2 = charSequence.charAt(length - 1);
            StringBuilder sb = new StringBuilder(37);
            sb.append("Failed writing ");
            sb.append(charAt2);
            sb.append(" at index ");
            sb.append(i + i2);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        int i4 = 0;
        while (true) {
            char c = 128;
            long j5 = 1;
            if (i4 < length && (charAt = charSequence.charAt(i4)) < 128) {
                zzfiq.zza(bArr, j3, (byte) charAt);
                i4++;
                j3 = 1 + j3;
            } else if (i4 != length) {
                return (int) j3;
            } else {
                while (i4 < length) {
                    char charAt3 = charSequence.charAt(i4);
                    if (charAt3 < c && j3 < j4) {
                        long j6 = j3 + j5;
                        zzfiq.zza(bArr, j3, (byte) charAt3);
                        j2 = j5;
                        j = j6;
                    } else if (charAt3 < 2048 && j3 <= j4 - 2) {
                        long j7 = j3 + j5;
                        zzfiq.zza(bArr, j3, (byte) ((charAt3 >>> 6) | 960));
                        zzfiq.zza(bArr, j7, (byte) ((charAt3 & '?') | 128));
                        j = j7 + j5;
                        j2 = j5;
                        i4++;
                        c = 128;
                        j3 = j;
                        j5 = j2;
                    } else if ((charAt3 < 55296 || 57343 < charAt3) && j3 <= j4 - 3) {
                        long j8 = j3 + j5;
                        zzfiq.zza(bArr, j3, (byte) ((charAt3 >>> '\f') | 480));
                        long j9 = j8 + j5;
                        zzfiq.zza(bArr, j8, (byte) (((charAt3 >>> 6) & 63) | 128));
                        zzfiq.zza(bArr, j9, (byte) ((charAt3 & '?') | 128));
                        j = j9 + 1;
                        j2 = 1;
                    } else if (j3 <= j4 - 4) {
                        int i5 = i4 + 1;
                        if (i5 != length) {
                            char charAt4 = charSequence.charAt(i5);
                            if (Character.isSurrogatePair(charAt3, charAt4)) {
                                int codePoint = Character.toCodePoint(charAt3, charAt4);
                                long j10 = j3 + 1;
                                zzfiq.zza(bArr, j3, (byte) ((codePoint >>> 18) | 240));
                                long j11 = j10 + 1;
                                zzfiq.zza(bArr, j10, (byte) (((codePoint >>> 12) & 63) | 128));
                                long j12 = j11 + 1;
                                zzfiq.zza(bArr, j11, (byte) (((codePoint >>> 6) & 63) | 128));
                                j2 = 1;
                                j = j12 + 1;
                                zzfiq.zza(bArr, j12, (byte) ((codePoint & 63) | 128));
                                i4 = i5;
                                i4++;
                                c = 128;
                                j3 = j;
                                j5 = j2;
                            } else {
                                i4 = i5;
                            }
                        }
                        throw new zzfiv(i4 - 1, length);
                    } else if (55296 > charAt3 || charAt3 > 57343 || ((i3 = i4 + 1) != length && Character.isSurrogatePair(charAt3, charSequence.charAt(i3)))) {
                        StringBuilder sb2 = new StringBuilder(46);
                        sb2.append("Failed writing ");
                        sb2.append(charAt3);
                        sb2.append(" at index ");
                        sb2.append(j3);
                        throw new ArrayIndexOutOfBoundsException(sb2.toString());
                    } else {
                        throw new zzfiv(i4, length);
                    }
                    i4++;
                    c = 128;
                    j3 = j;
                    j5 = j2;
                }
                return (int) j3;
            }
        }
        if (i4 != length) {
        }
    }
}
