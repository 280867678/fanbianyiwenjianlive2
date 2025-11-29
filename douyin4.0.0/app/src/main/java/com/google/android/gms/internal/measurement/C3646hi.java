package com.google.android.gms.internal.measurement;

import com.google.android.exoplayer2.extractor.p188ts.PsExtractor;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.hi */
/* loaded from: classes.dex */
final class C3646hi extends AbstractC3641hd {
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0061, code lost:
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00bd, code lost:
        return -1;
     */
    @Override // com.google.android.gms.internal.measurement.AbstractC3641hd
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final int mo20157a(int r16, byte[] r17, int r18, int r19) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C3646hi.mo20157a(int, byte[], int, int):int");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3641hd
    /* renamed from: b */
    public final String mo20154b(byte[] bArr, int i, int i2) throws zzfo {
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
                byte a = C3632gz.m20228a(bArr, i);
                d3 = C3642he.m20161d(a);
                if (!d3) {
                    break;
                }
                i++;
                i4++;
                C3642he.m20163b(a, cArr, i4);
            }
            int i5 = i4;
            while (i < i3) {
                int i6 = i + 1;
                byte a2 = C3632gz.m20228a(bArr, i);
                d = C3642he.m20161d(a2);
                if (d) {
                    int i7 = i5 + 1;
                    C3642he.m20163b(a2, cArr, i5);
                    while (i6 < i3) {
                        byte a3 = C3632gz.m20228a(bArr, i6);
                        d2 = C3642he.m20161d(a3);
                        if (!d2) {
                            break;
                        }
                        i6++;
                        i7++;
                        C3642he.m20163b(a3, cArr, i7);
                    }
                    i = i6;
                    i5 = i7;
                } else {
                    e = C3642he.m20160e(a2);
                    if (!e) {
                        f = C3642he.m20159f(a2);
                        if (f) {
                            if (i6 < i3 - 1) {
                                int i8 = i6 + 1;
                                i = i8 + 1;
                                i5++;
                                C3642he.m20165b(a2, C3632gz.m20228a(bArr, i6), C3632gz.m20228a(bArr, i8), cArr, i5);
                            } else {
                                throw zzfo.m19184h();
                            }
                        } else if (i6 < i3 - 2) {
                            int i9 = i6 + 1;
                            int i10 = i9 + 1;
                            i = i10 + 1;
                            C3642he.m20166b(a2, C3632gz.m20228a(bArr, i6), C3632gz.m20228a(bArr, i9), C3632gz.m20228a(bArr, i10), cArr, i5);
                            i5 = i5 + 1 + 1;
                        } else {
                            throw zzfo.m19184h();
                        }
                    } else if (i6 < i3) {
                        i = i6 + 1;
                        i5++;
                        C3642he.m20164b(a2, C3632gz.m20228a(bArr, i6), cArr, i5);
                    } else {
                        throw zzfo.m19184h();
                    }
                }
            }
            return new String(cArr, 0, i5);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.measurement.AbstractC3641hd
    /* renamed from: a */
    public final int mo20156a(CharSequence charSequence, byte[] bArr, int i, int i2) {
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
            C3632gz.m20227a(bArr, j, (byte) charAt);
            i4++;
        }
        if (i4 == length) {
            return (int) j;
        }
        while (i4 < length) {
            char charAt3 = charSequence.charAt(i4);
            if (charAt3 < 128 && j < j2) {
                j++;
                C3632gz.m20227a(bArr, j, (byte) charAt3);
            } else if (charAt3 < 2048 && j <= j2 - 2) {
                long j3 = j + 1;
                C3632gz.m20227a(bArr, j, (byte) ((charAt3 >>> 6) | 960));
                j = j3 + 1;
                C3632gz.m20227a(bArr, j3, (byte) ((charAt3 & '?') | 128));
            } else if ((charAt3 < 55296 || 57343 < charAt3) && j <= j2 - 3) {
                long j4 = j + 1;
                C3632gz.m20227a(bArr, j, (byte) ((charAt3 >>> '\f') | 480));
                long j5 = j4 + 1;
                C3632gz.m20227a(bArr, j4, (byte) (((charAt3 >>> 6) & 63) | 128));
                j = j5 + 1;
                C3632gz.m20227a(bArr, j5, (byte) ((charAt3 & '?') | 128));
            } else if (j <= j2 - 4) {
                int i5 = i4 + 1;
                if (i5 != length) {
                    char charAt4 = charSequence.charAt(i5);
                    if (Character.isSurrogatePair(charAt3, charAt4)) {
                        int codePoint = Character.toCodePoint(charAt3, charAt4);
                        long j6 = j + 1;
                        C3632gz.m20227a(bArr, j, (byte) ((codePoint >>> 18) | PsExtractor.f17129i));
                        long j7 = j6 + 1;
                        C3632gz.m20227a(bArr, j6, (byte) (((codePoint >>> 12) & 63) | 128));
                        long j8 = j7 + 1;
                        C3632gz.m20227a(bArr, j7, (byte) (((codePoint >>> 6) & 63) | 128));
                        j = j8 + 1;
                        C3632gz.m20227a(bArr, j8, (byte) ((codePoint & 63) | 128));
                        i4 = i5;
                    }
                } else {
                    i5 = i4;
                }
                throw new C3643hf(i5 - 1, length);
            } else if (55296 > charAt3 || charAt3 > 57343 || ((i3 = i4 + 1) != length && Character.isSurrogatePair(charAt3, charSequence.charAt(i3)))) {
                StringBuilder sb2 = new StringBuilder(46);
                sb2.append("Failed writing ");
                sb2.append(charAt3);
                sb2.append(" at index ");
                sb2.append(j);
                throw new ArrayIndexOutOfBoundsException(sb2.toString());
            } else {
                throw new C3643hf(i4, length);
            }
            i4++;
        }
        return (int) j;
    }

    /* renamed from: a */
    private static int m20155a(byte[] bArr, int i, long j, int i2) {
        int b;
        int b2;
        int b3;
        switch (i2) {
            case 0:
                b = C3640hc.m20179b(i);
                return b;
            case 1:
                b2 = C3640hc.m20178b(i, C3632gz.m20228a(bArr, j));
                return b2;
            case 2:
                b3 = C3640hc.m20177b(i, C3632gz.m20228a(bArr, j), C3632gz.m20228a(bArr, j + 1));
                return b3;
            default:
                throw new AssertionError();
        }
    }
}
