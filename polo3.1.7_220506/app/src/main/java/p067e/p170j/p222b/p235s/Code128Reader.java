package p067e.p170j.p222b.p235s;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import java.util.ArrayList;
import java.util.Map;
import p067e.p170j.p222b.Result;
import p067e.p170j.p222b.ResultPoint;
import p067e.p170j.p222b.p226o.BitArray;

/* renamed from: e.j.b.s.c */
/* loaded from: classes.dex */
public final class Code128Reader extends OneDReader {

    /* renamed from: a */
    public static final int[][] f16854a = {new int[]{2, 1, 2, 2, 2, 2}, new int[]{2, 2, 2, 1, 2, 2}, new int[]{2, 2, 2, 2, 2, 1}, new int[]{1, 2, 1, 2, 2, 3}, new int[]{1, 2, 1, 3, 2, 2}, new int[]{1, 3, 1, 2, 2, 2}, new int[]{1, 2, 2, 2, 1, 3}, new int[]{1, 2, 2, 3, 1, 2}, new int[]{1, 3, 2, 2, 1, 2}, new int[]{2, 2, 1, 2, 1, 3}, new int[]{2, 2, 1, 3, 1, 2}, new int[]{2, 3, 1, 2, 1, 2}, new int[]{1, 1, 2, 2, 3, 2}, new int[]{1, 2, 2, 1, 3, 2}, new int[]{1, 2, 2, 2, 3, 1}, new int[]{1, 1, 3, 2, 2, 2}, new int[]{1, 2, 3, 1, 2, 2}, new int[]{1, 2, 3, 2, 2, 1}, new int[]{2, 2, 3, 2, 1, 1}, new int[]{2, 2, 1, 1, 3, 2}, new int[]{2, 2, 1, 2, 3, 1}, new int[]{2, 1, 3, 2, 1, 2}, new int[]{2, 2, 3, 1, 1, 2}, new int[]{3, 1, 2, 1, 3, 1}, new int[]{3, 1, 1, 2, 2, 2}, new int[]{3, 2, 1, 1, 2, 2}, new int[]{3, 2, 1, 2, 2, 1}, new int[]{3, 1, 2, 2, 1, 2}, new int[]{3, 2, 2, 1, 1, 2}, new int[]{3, 2, 2, 2, 1, 1}, new int[]{2, 1, 2, 1, 2, 3}, new int[]{2, 1, 2, 3, 2, 1}, new int[]{2, 3, 2, 1, 2, 1}, new int[]{1, 1, 1, 3, 2, 3}, new int[]{1, 3, 1, 1, 2, 3}, new int[]{1, 3, 1, 3, 2, 1}, new int[]{1, 1, 2, 3, 1, 3}, new int[]{1, 3, 2, 1, 1, 3}, new int[]{1, 3, 2, 3, 1, 1}, new int[]{2, 1, 1, 3, 1, 3}, new int[]{2, 3, 1, 1, 1, 3}, new int[]{2, 3, 1, 3, 1, 1}, new int[]{1, 1, 2, 1, 3, 3}, new int[]{1, 1, 2, 3, 3, 1}, new int[]{1, 3, 2, 1, 3, 1}, new int[]{1, 1, 3, 1, 2, 3}, new int[]{1, 1, 3, 3, 2, 1}, new int[]{1, 3, 3, 1, 2, 1}, new int[]{3, 1, 3, 1, 2, 1}, new int[]{2, 1, 1, 3, 3, 1}, new int[]{2, 3, 1, 1, 3, 1}, new int[]{2, 1, 3, 1, 1, 3}, new int[]{2, 1, 3, 3, 1, 1}, new int[]{2, 1, 3, 1, 3, 1}, new int[]{3, 1, 1, 1, 2, 3}, new int[]{3, 1, 1, 3, 2, 1}, new int[]{3, 3, 1, 1, 2, 1}, new int[]{3, 1, 2, 1, 1, 3}, new int[]{3, 1, 2, 3, 1, 1}, new int[]{3, 3, 2, 1, 1, 1}, new int[]{3, 1, 4, 1, 1, 1}, new int[]{2, 2, 1, 4, 1, 1}, new int[]{4, 3, 1, 1, 1, 1}, new int[]{1, 1, 1, 2, 2, 4}, new int[]{1, 1, 1, 4, 2, 2}, new int[]{1, 2, 1, 1, 2, 4}, new int[]{1, 2, 1, 4, 2, 1}, new int[]{1, 4, 1, 1, 2, 2}, new int[]{1, 4, 1, 2, 2, 1}, new int[]{1, 1, 2, 2, 1, 4}, new int[]{1, 1, 2, 4, 1, 2}, new int[]{1, 2, 2, 1, 1, 4}, new int[]{1, 2, 2, 4, 1, 1}, new int[]{1, 4, 2, 1, 1, 2}, new int[]{1, 4, 2, 2, 1, 1}, new int[]{2, 4, 1, 2, 1, 1}, new int[]{2, 2, 1, 1, 1, 4}, new int[]{4, 1, 3, 1, 1, 1}, new int[]{2, 4, 1, 1, 1, 2}, new int[]{1, 3, 4, 1, 1, 1}, new int[]{1, 1, 1, 2, 4, 2}, new int[]{1, 2, 1, 1, 4, 2}, new int[]{1, 2, 1, 2, 4, 1}, new int[]{1, 1, 4, 2, 1, 2}, new int[]{1, 2, 4, 1, 1, 2}, new int[]{1, 2, 4, 2, 1, 1}, new int[]{4, 1, 1, 2, 1, 2}, new int[]{4, 2, 1, 1, 1, 2}, new int[]{4, 2, 1, 2, 1, 1}, new int[]{2, 1, 2, 1, 4, 1}, new int[]{2, 1, 4, 1, 2, 1}, new int[]{4, 1, 2, 1, 2, 1}, new int[]{1, 1, 1, 1, 4, 3}, new int[]{1, 1, 1, 3, 4, 1}, new int[]{1, 3, 1, 1, 4, 1}, new int[]{1, 1, 4, 1, 1, 3}, new int[]{1, 1, 4, 3, 1, 1}, new int[]{4, 1, 1, 1, 1, 3}, new int[]{4, 1, 1, 3, 1, 1}, new int[]{1, 1, 3, 1, 4, 1}, new int[]{1, 1, 4, 1, 3, 1}, new int[]{3, 1, 1, 1, 4, 1}, new int[]{4, 1, 1, 1, 3, 1}, new int[]{2, 1, 1, 4, 1, 2}, new int[]{2, 1, 1, 2, 1, 4}, new int[]{2, 1, 1, 2, 3, 2}, new int[]{2, 3, 3, 1, 1, 1, 2}};

    /* renamed from: a */
    public static int[] m5513a(BitArray aVar) throws NotFoundException {
        int c = aVar.m5830c();
        int c2 = aVar.m5829c(0);
        int[] iArr = new int[6];
        int i = c2;
        boolean z = false;
        int i2 = 0;
        while (c2 < c) {
            if (aVar.m5833b(c2) != z) {
                iArr[i2] = iArr[i2] + 1;
            } else {
                if (i2 == 5) {
                    float f = 0.25f;
                    int i3 = -1;
                    for (int i4 = 103; i4 <= 105; i4++) {
                        float a = OneDReader.m5484a(iArr, f16854a[i4], 0.7f);
                        if (a < f) {
                            i3 = i4;
                            f = a;
                        }
                    }
                    if (i3 >= 0 && aVar.m5838a(Math.max(0, i - ((c2 - i) / 2)), i, false)) {
                        return new int[]{i, c2, i3};
                    }
                    i += iArr[0] + iArr[1];
                    int i5 = i2 - 1;
                    System.arraycopy(iArr, 2, iArr, 0, i5);
                    iArr[i5] = 0;
                    iArr[i2] = 0;
                    i2--;
                } else {
                    i2++;
                }
                iArr[i2] = 1;
                z = !z;
            }
            c2++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* renamed from: a */
    public static int m5512a(BitArray aVar, int[] iArr, int i) throws NotFoundException {
        OneDReader.m5485a(aVar, i, iArr);
        float f = 0.25f;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            int[][] iArr2 = f16854a;
            if (i3 >= iArr2.length) {
                break;
            }
            float a = OneDReader.m5484a(iArr, iArr2[i3], 0.7f);
            if (a < f) {
                i2 = i3;
                f = a;
            }
            i3++;
        }
        if (i2 >= 0) {
            return i2;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e1, code lost:
        if (r5 != false) goto L_0x0135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0133, code lost:
        if (r5 != false) goto L_0x0135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0135, code lost:
        r5 = false;
        r11 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013f A[PHI: r19 
      PHI: (r19v13 boolean) = (r19v18 boolean), (r19v20 boolean) binds: [B:66:0x010e, B:44:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0149 A[PHI: r6 r19 
      PHI: (r6v12 boolean) = (r6v13 boolean), (r6v2 boolean), (r6v2 boolean), (r6v2 boolean), (r6v2 boolean), (r6v2 boolean), (r6v2 boolean), (r6v2 boolean), (r6v2 boolean) binds: [B:83:0x0148, B:66:0x010e, B:67:0x0112, B:71:0x011e, B:70:0x011a, B:44:0x00c1, B:45:0x00c6, B:49:0x00d3, B:48:0x00ce] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r19v10 boolean) = (r19v11 boolean), (r19v18 boolean), (r19v18 boolean), (r19v18 boolean), (r19v18 boolean), (r19v20 boolean), (r19v20 boolean), (r19v20 boolean), (r19v20 boolean) binds: [B:83:0x0148, B:66:0x010e, B:67:0x0112, B:71:0x011e, B:70:0x011a, B:44:0x00c1, B:45:0x00c6, B:49:0x00d3, B:48:0x00ce] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p067e.p170j.p222b.p235s.OneDReader
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Result mo5467a(int i, BitArray aVar, Map<DecodeHintType, ?> map) throws NotFoundException, FormatException, ChecksumException {
        char c;
        boolean z = map != null && map.containsKey(DecodeHintType.ASSUME_GS1);
        int[] a = m5513a(aVar);
        int i2 = a[2];
        ArrayList arrayList = new ArrayList(20);
        arrayList.add(Byte.valueOf((byte) i2));
        switch (i2) {
            case 103:
                c = 'e';
                break;
            case 104:
                c = 'd';
                break;
            case 105:
                c = 'c';
                break;
            default:
                throw FormatException.getFormatInstance();
        }
        StringBuilder sb = new StringBuilder(20);
        int i3 = 6;
        int[] iArr = new int[6];
        int i4 = i2;
        boolean z2 = false;
        boolean z3 = false;
        int i5 = 0;
        boolean z4 = false;
        i5 = 0;
        int i6 = 0;
        boolean z5 = true;
        int i7 = a[0];
        int i8 = a[1];
        boolean z6 = false;
        while (!z3) {
            int a2 = m5512a(aVar, iArr, i8);
            arrayList.add(Byte.valueOf((byte) a2));
            if (a2 != 106) {
                z5 = true;
            }
            if (a2 != 106) {
                i6++;
                i4 += i6 * a2;
            }
            int i9 = i8;
            for (int i10 = 0; i10 < i3; i10++) {
                i9 += iArr[i10];
            }
            switch (a2) {
                case 103:
                case 104:
                case 105:
                    throw FormatException.getFormatInstance();
                default:
                    switch (c) {
                        case 'c':
                            if (a2 >= 100) {
                                if (a2 != 106) {
                                    z5 = false;
                                }
                                if (a2 != 106) {
                                    switch (a2) {
                                        case 100:
                                            z2 = z2;
                                            c = 'd';
                                            break;
                                        case 101:
                                            z2 = z2;
                                            c = 'e';
                                            break;
                                        case 102:
                                            if (z) {
                                                if (sb.length() == 0) {
                                                    sb.append("]C1");
                                                } else {
                                                    sb.append((char) 29);
                                                }
                                            }
                                        default:
                                            z2 = z2;
                                            break;
                                    }
                                    z6 = false;
                                    break;
                                } else {
                                    z2 = z2;
                                    z6 = false;
                                    z3 = true;
                                    break;
                                }
                            } else {
                                if (a2 < 10) {
                                    sb.append('0');
                                }
                                sb.append(a2);
                            }
                            z2 = z2;
                            z6 = false;
                        case 'd':
                            if (a2 < 96) {
                                if (z2 == z4) {
                                    sb.append((char) (a2 + 32));
                                } else {
                                    sb.append((char) (a2 + 32 + 128));
                                }
                                z6 = false;
                                z2 = false;
                                break;
                            } else {
                                if (a2 != 106) {
                                    z5 = false;
                                }
                                if (a2 != 106) {
                                    switch (a2) {
                                        case 96:
                                        case 97:
                                        default:
                                            z2 = z2;
                                            z6 = false;
                                            break;
                                        case 98:
                                            z2 = z2;
                                            c = 'e';
                                            z6 = true;
                                            break;
                                        case 99:
                                            z2 = z2;
                                            c = 'c';
                                            z6 = false;
                                            break;
                                        case 100:
                                            if (z4 || !z2) {
                                                if (z4) {
                                                }
                                                z6 = false;
                                                z2 = true;
                                                break;
                                            }
                                            z6 = false;
                                            z4 = true;
                                            z2 = false;
                                            break;
                                        case 101:
                                            z2 = z2;
                                            c = 'e';
                                            z6 = false;
                                            break;
                                        case 102:
                                            if (z) {
                                                if (sb.length() == 0) {
                                                    sb.append("]C1");
                                                } else {
                                                    sb.append((char) 29);
                                                }
                                            }
                                            z2 = z2;
                                            z6 = false;
                                            break;
                                    }
                                }
                                z3 = true;
                                z2 = z2;
                                z6 = false;
                            }
                            break;
                        case 'e':
                            if (a2 < 64) {
                                if (z2 == z4) {
                                    sb.append((char) (a2 + 32));
                                } else {
                                    sb.append((char) (a2 + 32 + 128));
                                }
                            } else if (a2 >= 96) {
                                if (a2 != 106) {
                                    z5 = false;
                                }
                                if (a2 != 106) {
                                    switch (a2) {
                                        case 98:
                                            z2 = z2;
                                            c = 'd';
                                            z6 = true;
                                            break;
                                        case 100:
                                            z2 = z2;
                                            c = 'd';
                                            z6 = false;
                                            break;
                                        case 101:
                                            if (z4 || !z2) {
                                                if (z4) {
                                                }
                                                z6 = false;
                                                z2 = true;
                                                break;
                                            }
                                            z6 = false;
                                            z4 = true;
                                            z2 = false;
                                            break;
                                        case 102:
                                            if (z) {
                                                if (sb.length() == 0) {
                                                    sb.append("]C1");
                                                } else {
                                                    sb.append((char) 29);
                                                }
                                            }
                                            z2 = z2;
                                            z6 = false;
                                            break;
                                    }
                                }
                                z3 = true;
                                z2 = z2;
                                z6 = false;
                            } else if (z2 == z4) {
                                sb.append((char) (a2 - 64));
                            } else {
                                sb.append((char) (a2 + 64));
                            }
                            z6 = false;
                            z2 = false;
                            break;
                        default:
                            z2 = z2;
                            z6 = false;
                            break;
                    }
                    if (z6) {
                        c = c == 'e' ? 'd' : 'e';
                    }
                    i3 = 6;
                    i7 = i8;
                    i8 = i9;
                    i5 = a2;
                    break;
            }
        }
        int i11 = i8 - i7;
        int d = aVar.m5827d(i8);
        if (!aVar.m5838a(d, Math.min(aVar.m5830c(), ((d - i7) / 2) + d), false)) {
            throw NotFoundException.getNotFoundInstance();
        } else if ((i4 - (i6 * i5)) % 103 == i5) {
            int length = sb.length();
            if (length != 0) {
                if (length > 0 && z5) {
                    if (c == 'c') {
                        sb.delete(length - 2, length);
                    } else {
                        sb.delete(length - 1, length);
                    }
                }
                float f = (a[1] + a[0]) / 2.0f;
                float f2 = i7 + (i11 / 2.0f);
                int size = arrayList.size();
                byte[] bArr = new byte[size];
                for (int i12 = 0; i12 < size; i12++) {
                    bArr[i12] = ((Byte) arrayList.get(i12)).byteValue();
                }
                float f3 = i;
                return new Result(sb.toString(), bArr, new ResultPoint[]{new ResultPoint(f, f3), new ResultPoint(f2, f3)}, BarcodeFormat.CODE_128);
            }
            throw NotFoundException.getNotFoundInstance();
        } else {
            throw ChecksumException.getChecksumInstance();
        }
    }
}
