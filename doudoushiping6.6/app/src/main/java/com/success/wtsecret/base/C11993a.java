package com.success.wtsecret.base;

import com.google.android.exoplayer2.C6011c;
import java.io.UnsupportedEncodingException;

/* renamed from: com.success.wtsecret.base.a */
/* loaded from: classes3.dex */
public class C11993a {

    /* renamed from: a */
    public static final int f40736a = 0;

    /* renamed from: b */
    public static final int f40737b = 1;

    /* renamed from: c */
    public static final int f40738c = 2;

    /* renamed from: d */
    public static final int f40739d = 4;

    /* renamed from: e */
    public static final int f40740e = 8;

    /* renamed from: f */
    public static final int f40741f = 16;

    /* renamed from: g */
    static final /* synthetic */ boolean f40742g = !C11993a.class.desiredAssertionStatus();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.success.wtsecret.base.a$a */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC11994a {

        /* renamed from: a */
        public byte[] f40743a;

        /* renamed from: b */
        public int f40744b;

        /* renamed from: a */
        public abstract int mo31844a(int i);

        /* renamed from: a */
        public abstract boolean mo31843a(byte[] bArr, int i, int i2, boolean z);

        AbstractC11994a() {
        }
    }

    /* renamed from: a */
    public static byte[] m31851a(String str, int i) {
        return m31850a(str.getBytes(), i);
    }

    /* renamed from: a */
    public static byte[] m31850a(byte[] bArr, int i) {
        return m31849a(bArr, 0, bArr.length, i);
    }

    /* renamed from: a */
    public static byte[] m31849a(byte[] bArr, int i, int i2, int i3) {
        C11995b bVar = new C11995b(i3, new byte[(i2 * 3) / 4]);
        if (!bVar.mo31843a(bArr, i, i2, true)) {
            throw new IllegalArgumentException("bad base-64");
        } else if (bVar.f40744b == bVar.f40743a.length) {
            return bVar.f40743a;
        } else {
            byte[] bArr2 = new byte[bVar.f40744b];
            System.arraycopy(bVar.f40743a, 0, bArr2, 0, bVar.f40744b);
            return bArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.success.wtsecret.base.a$b */
    /* loaded from: classes3.dex */
    public static class C11995b extends AbstractC11994a {

        /* renamed from: c */
        private static final int[] f40745c = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* renamed from: d */
        private static final int[] f40746d = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* renamed from: e */
        private static final int f40747e = -1;

        /* renamed from: f */
        private static final int f40748f = -2;

        /* renamed from: g */
        private int f40749g;

        /* renamed from: h */
        private int f40750h;

        /* renamed from: i */
        private final int[] f40751i;

        public C11995b(int i, byte[] bArr) {
            this.f40743a = bArr;
            this.f40751i = (i & 8) == 0 ? f40745c : f40746d;
            this.f40749g = 0;
            this.f40750h = 0;
        }

        @Override // com.success.wtsecret.base.C11993a.AbstractC11994a
        /* renamed from: a */
        public int mo31844a(int i) {
            return ((i * 3) / 4) + 10;
        }

        @Override // com.success.wtsecret.base.C11993a.AbstractC11994a
        /* renamed from: a */
        public boolean mo31843a(byte[] bArr, int i, int i2, boolean z) {
            int i3 = this.f40749g;
            if (i3 == 6) {
                return false;
            }
            int i4 = i2 + i;
            int i5 = this.f40750h;
            byte[] bArr2 = this.f40743a;
            int[] iArr = this.f40751i;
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
                i9++;
                int i11 = iArr[bArr[i9] & 255];
                if (i8 != 0) {
                    if (i8 == 1) {
                        if (i11 < 0) {
                            if (i11 != -1) {
                                this.f40749g = 6;
                                return false;
                            }
                        }
                        i11 |= i6 << 6;
                    } else if (i8 == 2) {
                        if (i11 < 0) {
                            if (i11 == -2) {
                                i7++;
                                bArr2[i7] = (byte) (i6 >> 4);
                                i8 = 4;
                            } else if (i11 != -1) {
                                this.f40749g = 6;
                                return false;
                            }
                        }
                        i11 |= i6 << 6;
                    } else if (i8 != 3) {
                        if (i8 != 4) {
                            if (i8 == 5 && i11 != -1) {
                                this.f40749g = 6;
                                return false;
                            }
                        } else if (i11 == -2) {
                            i8++;
                        } else if (i11 != -1) {
                            this.f40749g = 6;
                            return false;
                        }
                    } else if (i11 >= 0) {
                        int i12 = i11 | (i6 << 6);
                        bArr2[i7 + 2] = (byte) i12;
                        bArr2[i7 + 1] = (byte) (i12 >> 8);
                        bArr2[i7] = (byte) (i12 >> 16);
                        i7 += 3;
                        i6 = i12;
                        i8 = 0;
                    } else if (i11 == -2) {
                        bArr2[i7 + 1] = (byte) (i6 >> 2);
                        bArr2[i7] = (byte) (i6 >> 10);
                        i7 += 2;
                        i8 = 5;
                    } else if (i11 != -1) {
                        this.f40749g = 6;
                        return false;
                    }
                    i8++;
                    i6 = i11;
                } else {
                    if (i11 < 0) {
                        if (i11 != -1) {
                            this.f40749g = 6;
                            return false;
                        }
                    }
                    i8++;
                    i6 = i11;
                }
            }
            if (!z) {
                this.f40749g = i8;
                this.f40750h = i6;
                this.f40744b = i7;
                return true;
            }
            if (i8 != 0) {
                if (i8 == 1) {
                    this.f40749g = 6;
                    return false;
                } else if (i8 == 2) {
                    i7++;
                    bArr2[i7] = (byte) (i6 >> 4);
                } else if (i8 == 3) {
                    int i13 = i7 + 1;
                    bArr2[i7] = (byte) (i6 >> 10);
                    i7 = i13 + 1;
                    bArr2[i13] = (byte) (i6 >> 2);
                } else if (i8 == 4) {
                    this.f40749g = 6;
                    return false;
                }
            }
            this.f40749g = i8;
            this.f40744b = i7;
            return true;
        }
    }

    /* renamed from: b */
    public static String m31848b(byte[] bArr, int i) {
        try {
            return new String(m31846c(bArr, i), C6011c.f17781i);
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: b */
    public static String m31847b(byte[] bArr, int i, int i2, int i3) {
        try {
            return new String(m31845c(bArr, i, i2, i3), C6011c.f17781i);
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: c */
    public static byte[] m31846c(byte[] bArr, int i) {
        return m31845c(bArr, 0, bArr.length, i);
    }

    /* renamed from: c */
    public static byte[] m31845c(byte[] bArr, int i, int i2, int i3) {
        C11996c cVar = new C11996c(i3, null);
        int i4 = (i2 / 3) * 4;
        int i5 = 2;
        if (!cVar.f40757e) {
            int i6 = i2 % 3;
            if (i6 != 0) {
                if (i6 == 1) {
                    i4 += 2;
                } else if (i6 == 2) {
                    i4 += 3;
                }
            }
        } else if (i2 % 3 > 0) {
            i4 += 4;
        }
        if (cVar.f40758f && i2 > 0) {
            int i7 = ((i2 - 1) / 57) + 1;
            if (!cVar.f40759g) {
                i5 = 1;
            }
            i4 += i7 * i5;
        }
        cVar.f40743a = new byte[i4];
        cVar.mo31843a(bArr, i, i2, true);
        if (f40742g || cVar.f40744b == i4) {
            return cVar.f40743a;
        }
        throw new AssertionError();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.success.wtsecret.base.a$c */
    /* loaded from: classes3.dex */
    public static class C11996c extends AbstractC11994a {

        /* renamed from: c */
        public static final int f40752c = 19;

        /* renamed from: h */
        static final /* synthetic */ boolean f40753h = !C11993a.class.desiredAssertionStatus();

        /* renamed from: i */
        private static final byte[] f40754i = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        /* renamed from: j */
        private static final byte[] f40755j = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* renamed from: d */
        int f40756d;

        /* renamed from: e */
        public final boolean f40757e;

        /* renamed from: f */
        public final boolean f40758f;

        /* renamed from: g */
        public final boolean f40759g;

        /* renamed from: k */
        private final byte[] f40760k;

        /* renamed from: l */
        private int f40761l;

        /* renamed from: m */
        private final byte[] f40762m;

        public C11996c(int i, byte[] bArr) {
            this.f40743a = bArr;
            boolean z = true;
            this.f40757e = (i & 1) == 0;
            this.f40758f = (i & 2) == 0;
            this.f40759g = (i & 4) == 0 ? false : z;
            this.f40762m = (i & 8) == 0 ? f40754i : f40755j;
            this.f40760k = new byte[2];
            this.f40756d = 0;
            this.f40761l = this.f40758f ? 19 : -1;
        }

        @Override // com.success.wtsecret.base.C11993a.AbstractC11994a
        /* renamed from: a */
        public int mo31844a(int i) {
            return ((i * 8) / 5) + 10;
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:56)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:30)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:18)
            */
        /* JADX WARN: Removed duplicated region for block: B:101:0x00e9 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0097  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00e1 -> B:22:0x008d). Please submit an issue!!! */
        @Override // com.success.wtsecret.base.C11993a.AbstractC11994a
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean mo31843a(byte[] r18, int r19, int r20, boolean r21) {
            /*
                Method dump skipped, instructions count: 528
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.success.wtsecret.base.C11993a.C11996c.mo31843a(byte[], int, int, boolean):boolean");
        }
    }

    private C11993a() {
    }
}
