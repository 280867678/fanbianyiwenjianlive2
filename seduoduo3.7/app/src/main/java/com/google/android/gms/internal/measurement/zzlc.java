package com.google.android.gms.internal.measurement;

import com.tencent.smtt.sdk.TbsListener;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzlc extends zzkx {
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0061, code lost:
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00b9, code lost:
        return -1;
     */
    @Override // com.google.android.gms.internal.measurement.zzkx
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int mo23143a(int r16, byte[] r17, int r18, int r19) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlc.mo23143a(int, byte[], int, int):int");
    }

    @Override // com.google.android.gms.internal.measurement.zzkx
    /* renamed from: b */
    public final String mo23140b(byte[] bArr, int i, int i2) throws zzig {
        boolean d;
        boolean d2;
        boolean e;
        boolean f;
        boolean d3;
        if ((i | i2 | ((bArr.length - i) - i2)) >= 0) {
            int i3 = i + i2;
            char[] cArr = new char[i2];
            int i4 = 0;
            while (i < i3) {
                byte a = zzkt.m23214a(bArr, i);
                d3 = zzky.m23147d(a);
                if (!d3) {
                    break;
                }
                i++;
                i4++;
                zzky.m23149b(a, cArr, i4);
            }
            int i5 = i4;
            while (i < i3) {
                int i6 = i + 1;
                byte a2 = zzkt.m23214a(bArr, i);
                d = zzky.m23147d(a2);
                if (d) {
                    int i7 = i5 + 1;
                    zzky.m23149b(a2, cArr, i5);
                    while (i6 < i3) {
                        byte a3 = zzkt.m23214a(bArr, i6);
                        d2 = zzky.m23147d(a3);
                        if (!d2) {
                            break;
                        }
                        i6++;
                        i7++;
                        zzky.m23149b(a3, cArr, i7);
                    }
                    i = i6;
                    i5 = i7;
                } else {
                    e = zzky.m23146e(a2);
                    if (!e) {
                        f = zzky.m23145f(a2);
                        if (f) {
                            if (i6 < i3 - 1) {
                                int i8 = i6 + 1;
                                i = i8 + 1;
                                i5++;
                                zzky.m23151b(a2, zzkt.m23214a(bArr, i6), zzkt.m23214a(bArr, i8), cArr, i5);
                            } else {
                                throw zzig.m23518i();
                            }
                        } else if (i6 < i3 - 2) {
                            int i9 = i6 + 1;
                            int i10 = i9 + 1;
                            i = i10 + 1;
                            zzky.m23152b(a2, zzkt.m23214a(bArr, i6), zzkt.m23214a(bArr, i9), zzkt.m23214a(bArr, i10), cArr, i5);
                            i5 = i5 + 1 + 1;
                        } else {
                            throw zzig.m23518i();
                        }
                    } else if (i6 < i3) {
                        i = i6 + 1;
                        i5++;
                        zzky.m23150b(a2, zzkt.m23214a(bArr, i6), cArr, i5);
                    } else {
                        throw zzig.m23518i();
                    }
                }
            }
            return new String(cArr, 0, i5);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
    }

    @Override // com.google.android.gms.internal.measurement.zzkx
    /* renamed from: a */
    public final int mo23142a(CharSequence charSequence, byte[] bArr, int i, int i2) {
        char c;
        long j;
        long j2;
        long j3;
        int i3;
        char charAt;
        long j4 = i;
        long j5 = i2 + j4;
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
            c = 128;
            j = 1;
            if (i4 >= length || (charAt = charSequence.charAt(i4)) >= 128) {
                break;
            }
            j4 = 1 + j4;
            zzkt.m23213a(bArr, j4, (byte) charAt);
            i4++;
        }
        if (i4 == length) {
            return (int) j4;
        }
        while (i4 < length) {
            char charAt3 = charSequence.charAt(i4);
            if (charAt3 >= c || j4 >= j5) {
                if (charAt3 < 2048 && j4 <= j5 - 2) {
                    long j6 = j4 + j;
                    zzkt.m23213a(bArr, j4, (byte) ((charAt3 >>> 6) | 960));
                    j2 = j6 + j;
                    zzkt.m23213a(bArr, j6, (byte) ((charAt3 & '?') | 128));
                    j3 = j;
                } else if ((charAt3 < 55296 || 57343 < charAt3) && j4 <= j5 - 3) {
                    long j7 = j4 + j;
                    zzkt.m23213a(bArr, j4, (byte) ((charAt3 >>> '\f') | 480));
                    long j8 = j7 + j;
                    zzkt.m23213a(bArr, j7, (byte) (((charAt3 >>> 6) & 63) | 128));
                    j2 = j8 + 1;
                    zzkt.m23213a(bArr, j8, (byte) ((charAt3 & '?') | 128));
                    j3 = 1;
                } else if (j4 <= j5 - 4) {
                    int i5 = i4 + 1;
                    if (i5 != length) {
                        char charAt4 = charSequence.charAt(i5);
                        if (Character.isSurrogatePair(charAt3, charAt4)) {
                            int codePoint = Character.toCodePoint(charAt3, charAt4);
                            long j9 = j4 + 1;
                            zzkt.m23213a(bArr, j4, (byte) ((codePoint >>> 18) | TbsListener.ErrorCode.TPATCH_VERSION_FAILED));
                            long j10 = j9 + 1;
                            zzkt.m23213a(bArr, j9, (byte) (((codePoint >>> 12) & 63) | 128));
                            long j11 = j10 + 1;
                            zzkt.m23213a(bArr, j10, (byte) (((codePoint >>> 6) & 63) | 128));
                            j3 = 1;
                            j2 = j11 + 1;
                            zzkt.m23213a(bArr, j11, (byte) ((codePoint & 63) | 128));
                            i4 = i5;
                        } else {
                            i4 = i5;
                        }
                    }
                    throw new zzkz(i4 - 1, length);
                } else if (55296 > charAt3 || charAt3 > 57343 || ((i3 = i4 + 1) != length && Character.isSurrogatePair(charAt3, charSequence.charAt(i3)))) {
                    StringBuilder sb2 = new StringBuilder(46);
                    sb2.append("Failed writing ");
                    sb2.append(charAt3);
                    sb2.append(" at index ");
                    sb2.append(j4);
                    throw new ArrayIndexOutOfBoundsException(sb2.toString());
                } else {
                    throw new zzkz(i4, length);
                }
                i4++;
                c = 128;
                j = j3;
                j4 = j2;
            } else {
                j2 = j4 + j;
                zzkt.m23213a(bArr, j4, (byte) charAt3);
                j3 = j;
            }
            i4++;
            c = 128;
            j = j3;
            j4 = j2;
        }
        return (int) j4;
    }

    /* renamed from: a */
    public static int m23141a(byte[] bArr, int i, long j, int i2) {
        int b;
        int b2;
        int b3;
        if (i2 == 0) {
            b = zzkw.m23165b(i);
            return b;
        } else if (i2 == 1) {
            b2 = zzkw.m23164b(i, zzkt.m23214a(bArr, j));
            return b2;
        } else if (i2 == 2) {
            b3 = zzkw.m23163b(i, zzkt.m23214a(bArr, j), zzkt.m23214a(bArr, j + 1));
            return b3;
        } else {
            throw new AssertionError();
        }
    }
}
