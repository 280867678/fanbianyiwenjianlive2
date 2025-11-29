package p063c.p254o.p261b.p262a.p263a;

import android.annotation.SuppressLint;
import java.io.UnsupportedEncodingException;

/* renamed from: c.o.b.a.a.b */
/* loaded from: classes.dex */
public class C3189b {

    /* renamed from: a */
    static final /* synthetic */ boolean f13235a = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.o.b.a.a.b$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC3190a {

        /* renamed from: a */
        public byte[] f13236a;

        /* renamed from: b */
        public int f13237b;

        AbstractC3190a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.o.b.a.a.b$b */
    /* loaded from: classes.dex */
    public static class C3191b extends AbstractC3190a {

        /* renamed from: c */
        private static final int[] f13238c = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* renamed from: d */
        private static final int[] f13239d = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* renamed from: e */
        private int f13240e;

        /* renamed from: f */
        private int f13241f;

        /* renamed from: g */
        private final int[] f13242g;

        public C3191b(int i, byte[] bArr) {
            this.f13236a = bArr;
            this.f13242g = (i & 8) == 0 ? f13238c : f13239d;
            this.f13240e = 0;
            this.f13241f = 0;
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x00fe, code lost:
            if (r5 != 4) goto L27;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean mo10669a(byte[] bArr, int i, int i2, boolean z) {
            int i3 = this.f13240e;
            if (i3 == 6) {
                return false;
            }
            int i4 = i2 + i;
            int i5 = this.f13241f;
            byte[] bArr2 = this.f13236a;
            int[] iArr = this.f13242g;
            int i6 = i5;
            int i7 = 0;
            int i8 = i3;
            int i9 = i;
            while (i9 < i4) {
                if (i8 == 0) {
                    while (true) {
                        int i10 = i9 + 4;
                        if (i10 > i4 || (i6 = (iArr[bArr[i9] & 255] << 18) | (iArr[bArr[i9 + 1] & 255] << 12) | (iArr[bArr[i9 + 2] & 255] << 6) | iArr[bArr[i9 + 3] & 255]) < 0) {
                            break;
                        }
                        bArr2[i7 + 2] = (byte) i6;
                        bArr2[i7 + 1] = (byte) (i6 >> 8);
                        bArr2[i7] = (byte) (i6 >> 16);
                        i7 += 3;
                        i9 = i10;
                    }
                    if (i9 >= i4) {
                        break;
                    }
                }
                int i11 = i9 + 1;
                int i12 = iArr[bArr[i9] & 255];
                if (i8 != 0) {
                    if (i8 == 1) {
                        if (i12 < 0) {
                            if (i12 != -1) {
                                this.f13240e = 6;
                                return false;
                            }
                        }
                        i12 |= i6 << 6;
                    } else if (i8 == 2) {
                        if (i12 < 0) {
                            if (i12 == -2) {
                                bArr2[i7] = (byte) (i6 >> 4);
                                i7++;
                                i8 = 4;
                            } else if (i12 != -1) {
                                this.f13240e = 6;
                                return false;
                            }
                        }
                        i12 |= i6 << 6;
                    } else if (i8 != 3) {
                        if (i8 != 4) {
                            if (i8 == 5 && i12 != -1) {
                                this.f13240e = 6;
                                return false;
                            }
                        } else if (i12 == -2) {
                            i8++;
                        } else if (i12 != -1) {
                            this.f13240e = 6;
                            return false;
                        }
                    } else if (i12 >= 0) {
                        int i13 = i12 | (i6 << 6);
                        bArr2[i7 + 2] = (byte) i13;
                        bArr2[i7 + 1] = (byte) (i13 >> 8);
                        bArr2[i7] = (byte) (i13 >> 16);
                        i7 += 3;
                        i6 = i13;
                        i8 = 0;
                    } else if (i12 == -2) {
                        bArr2[i7 + 1] = (byte) (i6 >> 2);
                        bArr2[i7] = (byte) (i6 >> 10);
                        i7 += 2;
                        i8 = 5;
                    } else if (i12 != -1) {
                        break;
                    }
                    i8++;
                    i6 = i12;
                } else {
                    if (i12 < 0) {
                        if (i12 != -1) {
                            this.f13240e = 6;
                            return false;
                        }
                    }
                    i8++;
                    i6 = i12;
                }
                i9 = i11;
            }
            if (z) {
                if (i8 != 1) {
                    if (i8 == 2) {
                        bArr2[i7] = (byte) (i6 >> 4);
                        i7++;
                    } else if (i8 == 3) {
                        int i14 = i7 + 1;
                        bArr2[i7] = (byte) (i6 >> 10);
                        i7 = i14 + 1;
                        bArr2[i14] = (byte) (i6 >> 2);
                    }
                    this.f13240e = i8;
                }
                this.f13240e = 6;
                return false;
            }
            this.f13240e = i8;
            this.f13241f = i6;
            this.f13237b = i7;
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c.o.b.a.a.b$c */
    /* loaded from: classes.dex */
    public static class C3192c extends AbstractC3190a {

        /* renamed from: c */
        private static final byte[] f13243c = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        /* renamed from: d */
        private static final byte[] f13244d = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* renamed from: e */
        static final /* synthetic */ boolean f13245e = true;

        /* renamed from: f */
        private final byte[] f13246f;

        /* renamed from: g */
        int f13247g;

        /* renamed from: h */
        private int f13248h;

        /* renamed from: i */
        public final boolean f13249i;

        /* renamed from: j */
        public final boolean f13250j;

        /* renamed from: k */
        public final boolean f13251k;

        /* renamed from: l */
        private final byte[] f13252l;

        public C3192c(int i, byte[] bArr) {
            this.f13236a = bArr;
            boolean z = true;
            this.f13249i = (i & 1) == 0;
            boolean z2 = (i & 2) == 0;
            this.f13250j = z2;
            this.f13251k = (i & 4) == 0 ? false : z;
            this.f13252l = (i & 8) == 0 ? f13243c : f13244d;
            this.f13246f = new byte[2];
            this.f13247g = 0;
            this.f13248h = z2 ? 19 : -1;
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:56)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:30)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:18)
            */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0094  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00e6 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00dd -> B:15:0x008a). Please submit an issue!!! */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean mo10670a(byte[] r18, int r19, int r20, boolean r21) {
            /*
                Method dump skipped, instructions count: 513
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p063c.p254o.p261b.p262a.p263a.C3189b.C3192c.mo10670a(byte[], int, int, boolean):boolean");
        }
    }

    /* renamed from: a */
    public static byte[] m14970a(String str, int i) {
        return m14971b(str.getBytes(), i);
    }

    /* renamed from: b */
    public static byte[] m14971b(byte[] bArr, int i) {
        return m14972c(bArr, 0, bArr.length, i);
    }

    /* renamed from: c */
    public static byte[] m14972c(byte[] bArr, int i, int i2, int i3) {
        C3191b c3191b = new C3191b(i3, new byte[(i2 * 3) / 4]);
        if (c3191b.mo10669a(bArr, i, i2, true)) {
            int i4 = c3191b.f13237b;
            byte[] bArr2 = c3191b.f13236a;
            if (i4 == bArr2.length) {
                return bArr2;
            }
            byte[] bArr3 = new byte[i4];
            System.arraycopy(bArr2, 0, bArr3, 0, i4);
            return bArr3;
        }
        throw new IllegalArgumentException("bad base-64");
    }

    /* renamed from: d */
    public static byte[] m14973d(byte[] bArr, int i) {
        return m14974e(bArr, 0, bArr.length, i);
    }

    @SuppressLint({"Assert"})
    /* renamed from: e */
    public static byte[] m14974e(byte[] bArr, int i, int i2, int i3) {
        C3192c c3192c = new C3192c(i3, null);
        int i4 = (i2 / 3) * 4;
        int i5 = 2;
        if (!c3192c.f13249i) {
            int i6 = i2 % 3;
            if (i6 == 1) {
                i4 += 2;
            } else if (i6 == 2) {
                i4 += 3;
            }
        } else if (i2 % 3 > 0) {
            i4 += 4;
        }
        if (c3192c.f13250j && i2 > 0) {
            int i7 = ((i2 - 1) / 57) + 1;
            if (!c3192c.f13251k) {
                i5 = 1;
            }
            i4 += i7 * i5;
        }
        c3192c.f13236a = new byte[i4];
        c3192c.mo10670a(bArr, i, i2, true);
        if (f13235a || c3192c.f13237b == i4) {
            return c3192c.f13236a;
        }
        throw new AssertionError();
    }

    /* renamed from: f */
    public static String m14975f(byte[] bArr, int i) {
        try {
            return new String(m14973d(bArr, i), "US-ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }
}
