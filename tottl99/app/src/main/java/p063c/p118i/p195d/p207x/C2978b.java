package p063c.p118i.p195d.p207x;

import java.util.ArrayList;
import java.util.Map;
import p063c.p118i.p195d.C2916d;
import p063c.p118i.p195d.C2919g;
import p063c.p118i.p195d.C2922j;
import p063c.p118i.p195d.C2927o;
import p063c.p118i.p195d.C2929q;
import p063c.p118i.p195d.EnumC2913a;
import p063c.p118i.p195d.EnumC2917e;
import p063c.p118i.p195d.p199u.C2939a;

/* renamed from: c.i.d.x.b */
/* loaded from: classes.dex */
public final class C2978b extends AbstractC2987k {

    /* renamed from: a */
    static final int[][] f12608a = {new int[]{2, 1, 2, 2, 2, 2}, new int[]{2, 2, 2, 1, 2, 2}, new int[]{2, 2, 2, 2, 2, 1}, new int[]{1, 2, 1, 2, 2, 3}, new int[]{1, 2, 1, 3, 2, 2}, new int[]{1, 3, 1, 2, 2, 2}, new int[]{1, 2, 2, 2, 1, 3}, new int[]{1, 2, 2, 3, 1, 2}, new int[]{1, 3, 2, 2, 1, 2}, new int[]{2, 2, 1, 2, 1, 3}, new int[]{2, 2, 1, 3, 1, 2}, new int[]{2, 3, 1, 2, 1, 2}, new int[]{1, 1, 2, 2, 3, 2}, new int[]{1, 2, 2, 1, 3, 2}, new int[]{1, 2, 2, 2, 3, 1}, new int[]{1, 1, 3, 2, 2, 2}, new int[]{1, 2, 3, 1, 2, 2}, new int[]{1, 2, 3, 2, 2, 1}, new int[]{2, 2, 3, 2, 1, 1}, new int[]{2, 2, 1, 1, 3, 2}, new int[]{2, 2, 1, 2, 3, 1}, new int[]{2, 1, 3, 2, 1, 2}, new int[]{2, 2, 3, 1, 1, 2}, new int[]{3, 1, 2, 1, 3, 1}, new int[]{3, 1, 1, 2, 2, 2}, new int[]{3, 2, 1, 1, 2, 2}, new int[]{3, 2, 1, 2, 2, 1}, new int[]{3, 1, 2, 2, 1, 2}, new int[]{3, 2, 2, 1, 1, 2}, new int[]{3, 2, 2, 2, 1, 1}, new int[]{2, 1, 2, 1, 2, 3}, new int[]{2, 1, 2, 3, 2, 1}, new int[]{2, 3, 2, 1, 2, 1}, new int[]{1, 1, 1, 3, 2, 3}, new int[]{1, 3, 1, 1, 2, 3}, new int[]{1, 3, 1, 3, 2, 1}, new int[]{1, 1, 2, 3, 1, 3}, new int[]{1, 3, 2, 1, 1, 3}, new int[]{1, 3, 2, 3, 1, 1}, new int[]{2, 1, 1, 3, 1, 3}, new int[]{2, 3, 1, 1, 1, 3}, new int[]{2, 3, 1, 3, 1, 1}, new int[]{1, 1, 2, 1, 3, 3}, new int[]{1, 1, 2, 3, 3, 1}, new int[]{1, 3, 2, 1, 3, 1}, new int[]{1, 1, 3, 1, 2, 3}, new int[]{1, 1, 3, 3, 2, 1}, new int[]{1, 3, 3, 1, 2, 1}, new int[]{3, 1, 3, 1, 2, 1}, new int[]{2, 1, 1, 3, 3, 1}, new int[]{2, 3, 1, 1, 3, 1}, new int[]{2, 1, 3, 1, 1, 3}, new int[]{2, 1, 3, 3, 1, 1}, new int[]{2, 1, 3, 1, 3, 1}, new int[]{3, 1, 1, 1, 2, 3}, new int[]{3, 1, 1, 3, 2, 1}, new int[]{3, 3, 1, 1, 2, 1}, new int[]{3, 1, 2, 1, 1, 3}, new int[]{3, 1, 2, 3, 1, 1}, new int[]{3, 3, 2, 1, 1, 1}, new int[]{3, 1, 4, 1, 1, 1}, new int[]{2, 2, 1, 4, 1, 1}, new int[]{4, 3, 1, 1, 1, 1}, new int[]{1, 1, 1, 2, 2, 4}, new int[]{1, 1, 1, 4, 2, 2}, new int[]{1, 2, 1, 1, 2, 4}, new int[]{1, 2, 1, 4, 2, 1}, new int[]{1, 4, 1, 1, 2, 2}, new int[]{1, 4, 1, 2, 2, 1}, new int[]{1, 1, 2, 2, 1, 4}, new int[]{1, 1, 2, 4, 1, 2}, new int[]{1, 2, 2, 1, 1, 4}, new int[]{1, 2, 2, 4, 1, 1}, new int[]{1, 4, 2, 1, 1, 2}, new int[]{1, 4, 2, 2, 1, 1}, new int[]{2, 4, 1, 2, 1, 1}, new int[]{2, 2, 1, 1, 1, 4}, new int[]{4, 1, 3, 1, 1, 1}, new int[]{2, 4, 1, 1, 1, 2}, new int[]{1, 3, 4, 1, 1, 1}, new int[]{1, 1, 1, 2, 4, 2}, new int[]{1, 2, 1, 1, 4, 2}, new int[]{1, 2, 1, 2, 4, 1}, new int[]{1, 1, 4, 2, 1, 2}, new int[]{1, 2, 4, 1, 1, 2}, new int[]{1, 2, 4, 2, 1, 1}, new int[]{4, 1, 1, 2, 1, 2}, new int[]{4, 2, 1, 1, 1, 2}, new int[]{4, 2, 1, 2, 1, 1}, new int[]{2, 1, 2, 1, 4, 1}, new int[]{2, 1, 4, 1, 2, 1}, new int[]{4, 1, 2, 1, 2, 1}, new int[]{1, 1, 1, 1, 4, 3}, new int[]{1, 1, 1, 3, 4, 1}, new int[]{1, 3, 1, 1, 4, 1}, new int[]{1, 1, 4, 1, 1, 3}, new int[]{1, 1, 4, 3, 1, 1}, new int[]{4, 1, 1, 1, 1, 3}, new int[]{4, 1, 1, 3, 1, 1}, new int[]{1, 1, 3, 1, 4, 1}, new int[]{1, 1, 4, 1, 3, 1}, new int[]{3, 1, 1, 1, 4, 1}, new int[]{4, 1, 1, 1, 3, 1}, new int[]{2, 1, 1, 4, 1, 2}, new int[]{2, 1, 1, 2, 1, 4}, new int[]{2, 1, 1, 2, 3, 2}, new int[]{2, 3, 3, 1, 1, 1, 2}};

    /* renamed from: g */
    private static int m14203g(C2939a c2939a, int[] iArr, int i) {
        AbstractC2987k.m14238e(c2939a, i, iArr);
        float f = 0.25f;
        int i2 = -1;
        int i3 = 0;
        while (true) {
            int[][] iArr2 = f12608a;
            if (i3 >= iArr2.length) {
                break;
            }
            float m14237d = AbstractC2987k.m14237d(iArr, iArr2[i3], 0.7f);
            if (m14237d < f) {
                i2 = i3;
                f = m14237d;
            }
            i3++;
        }
        if (i2 >= 0) {
            return i2;
        }
        throw C2922j.m13963a();
    }

    /* renamed from: h */
    private static int[] m14204h(C2939a c2939a) {
        int mo10177k = c2939a.mo10177k();
        int mo10175i = c2939a.mo10175i(0);
        int[] iArr = new int[6];
        int i = mo10175i;
        boolean z = false;
        int i2 = 0;
        while (mo10175i < mo10177k) {
            if (c2939a.mo10172g(mo10175i) != z) {
                iArr[i2] = iArr[i2] + 1;
            } else {
                if (i2 == 5) {
                    float f = 0.25f;
                    int i3 = -1;
                    for (int i4 = 103; i4 <= 105; i4++) {
                        float m14237d = AbstractC2987k.m14237d(iArr, f12608a[i4], 0.7f);
                        if (m14237d < f) {
                            i3 = i4;
                            f = m14237d;
                        }
                    }
                    if (i3 >= 0 && c2939a.mo10179n(Math.max(0, i - ((mo10175i - i) / 2)), i, false)) {
                        return new int[]{i, mo10175i, i3};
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
            mo10175i++;
        }
        throw C2922j.m13963a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00be, code lost:
        if (r13.length() == 0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c0, code lost:
        r13.append("]C1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00c5, code lost:
        r13.append((char) 29);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00d2, code lost:
        if (r9 != false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0108, code lost:
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00f9, code lost:
        if (r13.length() == 0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0106, code lost:
        if (r9 != false) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010d A[PHI: r17 
      PHI: (r17v10 boolean) = (r17v6 boolean), (r17v19 boolean) binds: [B:79:0x00ef, B:52:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0119 A[PHI: r16 r17 
      PHI: (r16v4 boolean) = (r16v1 boolean), (r16v1 boolean), (r16v3 boolean), (r16v1 boolean), (r16v1 boolean), (r16v1 boolean), (r16v1 boolean) binds: [B:79:0x00ef, B:80:0x00f3, B:71:0x0117, B:57:0x00c5, B:56:0x00c0, B:52:0x00b3, B:53:0x00b8] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r17v9 boolean) = (r17v6 boolean), (r17v6 boolean), (r17v8 boolean), (r17v15 boolean), (r17v16 boolean), (r17v19 boolean), (r17v19 boolean) binds: [B:79:0x00ef, B:80:0x00f3, B:71:0x0117, B:57:0x00c5, B:56:0x00c0, B:52:0x00b3, B:53:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p063c.p118i.p195d.p207x.AbstractC2987k
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2927o mo10279b(int i, C2939a c2939a, Map<EnumC2917e, ?> map) {
        char c;
        boolean z;
        int i2;
        boolean z2 = false;
        boolean z3 = map != null && map.containsKey(EnumC2917e.ASSUME_GS1);
        int[] m14204h = m14204h(c2939a);
        int i3 = m14204h[2];
        ArrayList arrayList = new ArrayList(20);
        arrayList.add(Byte.valueOf((byte) i3));
        switch (i3) {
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
                throw C2919g.m13951a();
        }
        StringBuilder sb = new StringBuilder(20);
        int i4 = 6;
        int[] iArr = new int[6];
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = true;
        boolean z7 = false;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        char c2 = c;
        int i8 = m14204h[0];
        int i9 = m14204h[1];
        char c3 = c2;
        while (!z5) {
            int m14203g = m14203g(c2939a, iArr, i9);
            arrayList.add(Byte.valueOf((byte) m14203g));
            if (m14203g != 106) {
                z6 = true;
            }
            if (m14203g != 106) {
                i6++;
                i3 += i6 * m14203g;
            }
            int i10 = i9;
            for (int i11 = 0; i11 < i4; i11++) {
                i10 += iArr[i11];
            }
            switch (m14203g) {
                case 103:
                case 104:
                case 105:
                    throw C2919g.m13951a();
                default:
                    switch (c3) {
                        case 'c':
                            if (m14203g >= 100) {
                                if (m14203g != 106) {
                                    z6 = false;
                                }
                                if (m14203g != 106) {
                                    switch (m14203g) {
                                        case 100:
                                            z = false;
                                            c3 = 'd';
                                            break;
                                        case 101:
                                            z = false;
                                            c3 = 'e';
                                            break;
                                        case 102:
                                            if (z3) {
                                                if (sb.length() == 0) {
                                                    sb.append("]C1");
                                                } else {
                                                    sb.append((char) 29);
                                                }
                                            }
                                        default:
                                            z = false;
                                            break;
                                    }
                                } else {
                                    z = false;
                                    z5 = true;
                                    break;
                                }
                            } else {
                                if (m14203g < 10) {
                                    sb.append('0');
                                }
                                sb.append(m14203g);
                            }
                            z = false;
                        case 'd':
                            if (m14203g < 96) {
                                i2 = m14203g + 32;
                                if (z4 != z2) {
                                    i2 += 128;
                                }
                                sb.append((char) i2);
                                z = false;
                                z4 = false;
                                break;
                            } else {
                                if (m14203g != 106) {
                                    z6 = false;
                                }
                                if (m14203g != 106) {
                                    switch (m14203g) {
                                        case 96:
                                        case 97:
                                        default:
                                            z = false;
                                            break;
                                        case 98:
                                            z = true;
                                            c3 = 'e';
                                            break;
                                        case 99:
                                            z = false;
                                            c3 = 'c';
                                            break;
                                        case 100:
                                            if (z2 || !z4) {
                                                if (z2) {
                                                }
                                                z = false;
                                                z4 = true;
                                                break;
                                            }
                                            z2 = true;
                                            z = false;
                                            z4 = false;
                                            break;
                                        case 101:
                                            z = false;
                                            c3 = 'e';
                                            break;
                                        case 102:
                                            if (z3) {
                                                break;
                                            }
                                            z = false;
                                            break;
                                    }
                                }
                                z5 = true;
                                z = false;
                            }
                            break;
                        case 'e':
                            if (m14203g < 64) {
                                i2 = m14203g + 32;
                                if (z4 != z2) {
                                    i2 += 128;
                                }
                            } else if (m14203g < 96) {
                                i2 = z4 == z2 ? m14203g - 64 : m14203g + 64;
                            } else {
                                if (m14203g != 106) {
                                    z6 = false;
                                }
                                if (m14203g != 106) {
                                    switch (m14203g) {
                                        case 98:
                                            z = true;
                                            c3 = 'd';
                                            break;
                                        case 100:
                                            z = false;
                                            c3 = 'd';
                                            break;
                                        case 101:
                                            if (z2 || !z4) {
                                                if (z2) {
                                                }
                                                z = false;
                                                z4 = true;
                                                break;
                                            }
                                            z2 = true;
                                            z = false;
                                            z4 = false;
                                            break;
                                        case 102:
                                            if (z3) {
                                                break;
                                            }
                                            z = false;
                                            break;
                                    }
                                }
                                z5 = true;
                                z = false;
                            }
                            sb.append((char) i2);
                            z = false;
                            z4 = false;
                            break;
                        default:
                            z = false;
                            break;
                    }
                    if (z7) {
                        c3 = c3 == 'e' ? 'd' : 'e';
                    }
                    z7 = z;
                    i4 = 6;
                    i8 = i9;
                    i9 = i10;
                    i7 = i5;
                    i5 = m14203g;
                    break;
            }
        }
        int i12 = i9 - i8;
        int mo10176j = c2939a.mo10176j(i9);
        if (c2939a.mo10179n(mo10176j, Math.min(c2939a.mo10177k(), ((mo10176j - i8) / 2) + mo10176j), false)) {
            int i13 = i7;
            if ((i3 - (i6 * i13)) % 103 != i13) {
                throw C2916d.m13950a();
            }
            int length = sb.length();
            if (length == 0) {
                throw C2922j.m13963a();
            }
            if (length > 0 && z6) {
                sb.delete(c3 == 'c' ? length - 2 : length - 1, length);
            }
            float f = (m14204h[1] + m14204h[0]) / 2.0f;
            float f2 = i8 + (i12 / 2.0f);
            int size = arrayList.size();
            byte[] bArr = new byte[size];
            for (int i14 = 0; i14 < size; i14++) {
                bArr[i14] = ((Byte) arrayList.get(i14)).byteValue();
            }
            float f3 = i;
            return new C2927o(sb.toString(), bArr, new C2929q[]{new C2929q(f, f3), new C2929q(f2, f3)}, EnumC2913a.CODE_128);
        }
        throw C2922j.m13963a();
    }
}
