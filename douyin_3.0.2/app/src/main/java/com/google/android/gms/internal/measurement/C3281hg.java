package com.google.android.gms.internal.measurement;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.hg */
/* loaded from: classes.dex */
final class C3281hg extends AbstractC3278hd {
    @Override // com.google.android.gms.internal.measurement.AbstractC3278hd
    /* renamed from: a */
    final int mo17572a(int i, byte[] bArr, int i2, int i3) {
        int d;
        int d2;
        while (i2 < i3 && bArr[i2] >= 0) {
            i2++;
        }
        if (i2 >= i3) {
            return 0;
        }
        while (i2 < i3) {
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                i2 = i4;
            } else if (b < -32) {
                if (i4 >= i3) {
                    return b;
                }
                if (b >= -62) {
                    i2 = i4 + 1;
                    if (bArr[i4] > -65) {
                    }
                }
                return -1;
            } else if (b < -16) {
                if (i4 >= i3 - 1) {
                    d = C3277hc.m17589d(bArr, i4, i3);
                    return d;
                }
                int i5 = i4 + 1;
                byte b2 = bArr[i4];
                if (b2 <= -65 && ((b != -32 || b2 >= -96) && (b != -19 || b2 < -96))) {
                    i2 = i5 + 1;
                    if (bArr[i5] > -65) {
                    }
                }
                return -1;
            } else if (i4 >= i3 - 2) {
                d2 = C3277hc.m17589d(bArr, i4, i3);
                return d2;
            } else {
                int i6 = i4 + 1;
                byte b3 = bArr[i4];
                if (b3 <= -65 && (((b << 28) + (b3 + 112)) >> 30) == 0) {
                    int i7 = i6 + 1;
                    if (bArr[i6] <= -65) {
                        i2 = i7 + 1;
                        if (bArr[i7] > -65) {
                        }
                    }
                }
                return -1;
            }
        }
        return 0;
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
                byte b = bArr[i];
                d3 = C3279he.m17576d(b);
                if (!d3) {
                    break;
                }
                i++;
                i4++;
                C3279he.m17578b(b, cArr, i4);
            }
            int i5 = i4;
            while (i < i3) {
                int i6 = i + 1;
                byte b2 = bArr[i];
                d = C3279he.m17576d(b2);
                if (d) {
                    int i7 = i5 + 1;
                    C3279he.m17578b(b2, cArr, i5);
                    while (i6 < i3) {
                        byte b3 = bArr[i6];
                        d2 = C3279he.m17576d(b3);
                        if (!d2) {
                            break;
                        }
                        i6++;
                        i7++;
                        C3279he.m17578b(b3, cArr, i7);
                    }
                    i = i6;
                    i5 = i7;
                } else {
                    e = C3279he.m17575e(b2);
                    if (!e) {
                        f = C3279he.m17574f(b2);
                        if (f) {
                            if (i6 < i3 - 1) {
                                int i8 = i6 + 1;
                                i = i8 + 1;
                                i5++;
                                C3279he.m17580b(b2, bArr[i6], bArr[i8], cArr, i5);
                            } else {
                                throw zzfo.m16599h();
                            }
                        } else if (i6 < i3 - 2) {
                            int i9 = i6 + 1;
                            byte b4 = bArr[i6];
                            int i10 = i9 + 1;
                            i = i10 + 1;
                            C3279he.m17581b(b2, b4, bArr[i9], bArr[i10], cArr, i5);
                            i5 = i5 + 1 + 1;
                        } else {
                            throw zzfo.m16599h();
                        }
                    } else if (i6 < i3) {
                        i = i6 + 1;
                        i5++;
                        C3279he.m17579b(b2, bArr[i6], cArr, i5);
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
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
        return r10 + r0;
     */
    @Override // com.google.android.gms.internal.measurement.AbstractC3278hd
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int mo17571a(java.lang.CharSequence r8, byte[] r9, int r10, int r11) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C3281hg.mo17571a(java.lang.CharSequence, byte[], int, int):int");
    }
}
