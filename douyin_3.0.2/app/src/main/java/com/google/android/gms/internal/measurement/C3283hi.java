package com.google.android.gms.internal.measurement;

import com.google.android.exoplayer2.extractor.p168ts.PsExtractor;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.hi */
/* loaded from: classes.dex */
final class C3283hi extends AbstractC3278hd {
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0061, code lost:
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00bd, code lost:
        return -1;
     */
    @Override // com.google.android.gms.internal.measurement.AbstractC3278hd
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final int mo17572a(int r16, byte[] r17, int r18, int r19) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C3283hi.mo17572a(int, byte[], int, int):int");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3278hd
    /* renamed from: b */
    public final String mo17569b(byte[] bArr, int i, int i2) throws zzfo {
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
                byte a = C3269gz.m17643a(bArr, i);
                d3 = C3279he.m17576d(a);
                if (!d3) {
                    break;
                }
                i++;
                i4++;
                C3279he.m17578b(a, cArr, i4);
            }
            int i5 = i4;
            while (i < i3) {
                int i6 = i + 1;
                byte a2 = C3269gz.m17643a(bArr, i);
                d = C3279he.m17576d(a2);
                if (d) {
                    int i7 = i5 + 1;
                    C3279he.m17578b(a2, cArr, i5);
                    while (i6 < i3) {
                        byte a3 = C3269gz.m17643a(bArr, i6);
                        d2 = C3279he.m17576d(a3);
                        if (!d2) {
                            break;
                        }
                        i6++;
                        i7++;
                        C3279he.m17578b(a3, cArr, i7);
                    }
                    i = i6;
                    i5 = i7;
                } else {
                    e = C3279he.m17575e(a2);
                    if (!e) {
                        f = C3279he.m17574f(a2);
                        if (f) {
                            if (i6 < i3 - 1) {
                                int i8 = i6 + 1;
                                i = i8 + 1;
                                i5++;
                                C3279he.m17580b(a2, C3269gz.m17643a(bArr, i6), C3269gz.m17643a(bArr, i8), cArr, i5);
                            } else {
                                throw zzfo.m16599h();
                            }
                        } else if (i6 < i3 - 2) {
                            int i9 = i6 + 1;
                            int i10 = i9 + 1;
                            i = i10 + 1;
                            C3279he.m17581b(a2, C3269gz.m17643a(bArr, i6), C3269gz.m17643a(bArr, i9), C3269gz.m17643a(bArr, i10), cArr, i5);
                            i5 = i5 + 1 + 1;
                        } else {
                            throw zzfo.m16599h();
                        }
                    } else if (i6 < i3) {
                        i = i6 + 1;
                        i5++;
                        C3279he.m17579b(a2, C3269gz.m17643a(bArr, i6), cArr, i5);
                    } else {
                        throw zzfo.m16599h();
                    }
                }
            }
            return new String(cArr, 0, i5);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3278hd
    /* renamed from: a */
    public final int mo17571a(CharSequence charSequence, byte[] bArr, int i, int i2) {
        int i3;
        char charAt;
        long j = i;
        long j2 = i2 + j;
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
        while (i4 < length && (charAt = charSequence.charAt(i4)) < 128) {
            j = 1 + j;
            C3269gz.m17642a(bArr, j, (byte) charAt);
            i4++;
        }
        if (i4 == length) {
            return (int) j;
        }
        while (i4 < length) {
            char charAt3 = charSequence.charAt(i4);
            if (charAt3 < 128 && j < j2) {
                j++;
                C3269gz.m17642a(bArr, j, (byte) charAt3);
            } else if (charAt3 < 2048 && j <= j2 - 2) {
                long j3 = j + 1;
                C3269gz.m17642a(bArr, j, (byte) ((charAt3 >>> 6) | 960));
                j = j3 + 1;
                C3269gz.m17642a(bArr, j3, (byte) ((charAt3 & '?') | 128));
            } else if ((charAt3 < 55296 || 57343 < charAt3) && j <= j2 - 3) {
                long j4 = j + 1;
                C3269gz.m17642a(bArr, j, (byte) ((charAt3 >>> '\f') | 480));
                long j5 = j4 + 1;
                C3269gz.m17642a(bArr, j4, (byte) (((charAt3 >>> 6) & 63) | 128));
                j = j5 + 1;
                C3269gz.m17642a(bArr, j5, (byte) ((charAt3 & '?') | 128));
            } else if (j <= j2 - 4) {
                int i5 = i4 + 1;
                if (i5 != length) {
                    char charAt4 = charSequence.charAt(i5);
                    if (Character.isSurrogatePair(charAt3, charAt4)) {
                        int codePoint = Character.toCodePoint(charAt3, charAt4);
                        long j6 = j + 1;
                        C3269gz.m17642a(bArr, j, (byte) ((codePoint >>> 18) | PsExtractor.f15103i));
                        long j7 = j6 + 1;
                        C3269gz.m17642a(bArr, j6, (byte) (((codePoint >>> 12) & 63) | 128));
                        long j8 = j7 + 1;
                        C3269gz.m17642a(bArr, j7, (byte) (((codePoint >>> 6) & 63) | 128));
                        j = j8 + 1;
                        C3269gz.m17642a(bArr, j8, (byte) ((codePoint & 63) | 128));
                        i4 = i5;
                    }
                } else {
                    i5 = i4;
                }
                throw new C3280hf(i5 - 1, length);
            } else if (55296 > charAt3 || charAt3 > 57343 || ((i3 = i4 + 1) != length && Character.isSurrogatePair(charAt3, charSequence.charAt(i3)))) {
                StringBuilder sb2 = new StringBuilder(46);
                sb2.append("Failed writing ");
                sb2.append(charAt3);
                sb2.append(" at index ");
                sb2.append(j);
                throw new ArrayIndexOutOfBoundsException(sb2.toString());
            } else {
                throw new C3280hf(i4, length);
            }
            i4++;
        }
        return (int) j;
    }

    /* renamed from: a */
    private static int m17570a(byte[] bArr, int i, long j, int i2) {
        int b;
        int b2;
        int b3;
        switch (i2) {
            case 0:
                b = C3277hc.m17594b(i);
                return b;
            case 1:
                b2 = C3277hc.m17593b(i, C3269gz.m17643a(bArr, j));
                return b2;
            case 2:
                b3 = C3277hc.m17592b(i, C3269gz.m17643a(bArr, j), C3269gz.m17643a(bArr, j + 1));
                return b3;
            default:
                throw new AssertionError();
        }
    }
}
