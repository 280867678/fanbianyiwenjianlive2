package com.p373ta.utdid2.p374a.p375a;

import android.annotation.SuppressLint;
import java.io.UnsupportedEncodingException;

/* renamed from: com.ta.utdid2.a.a.b */
/* loaded from: classes2.dex */
public class C4703b {

    /* renamed from: a */
    public static final /* synthetic */ boolean f33076a = !C4703b.class.desiredAssertionStatus();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.ta.utdid2.a.a.b$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC4704a {

        /* renamed from: a */
        public int f33077a;

        /* renamed from: a */
        public byte[] f33078a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.ta.utdid2.a.a.b$b */
    /* loaded from: classes2.dex */
    public static class C4705b extends AbstractC4704a {

        /* renamed from: a */
        public static final int[] f33079a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* renamed from: b */
        public static final int[] f33080b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

        /* renamed from: c */
        public final int[] f33081c;
        public int state;
        public int value;

        public C4705b(int i, byte[] bArr) {
            ((AbstractC4704a) this).f33078a = bArr;
            this.f33081c = (i & 8) == 0 ? f33079a : f33080b;
            this.state = 0;
            this.value = 0;
        }

        /* renamed from: a */
        public boolean m8314a(byte[] bArr, int i, int i2, boolean z) {
            int i3 = this.state;
            if (i3 == 6) {
                return false;
            }
            int i4 = i2 + i;
            int i5 = this.value;
            byte[] bArr2 = ((AbstractC4704a) this).f33078a;
            int[] iArr = this.f33081c;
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
                                this.state = 6;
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
                                this.state = 6;
                                return false;
                            }
                        }
                        i11 |= i6 << 6;
                    } else if (i8 != 3) {
                        if (i8 != 4) {
                            if (i8 == 5 && i11 != -1) {
                                this.state = 6;
                                return false;
                            }
                        } else if (i11 == -2) {
                            i8++;
                        } else if (i11 != -1) {
                            this.state = 6;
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
                        this.state = 6;
                        return false;
                    }
                    i8++;
                    i6 = i11;
                } else {
                    if (i11 < 0) {
                        if (i11 != -1) {
                            this.state = 6;
                            return false;
                        }
                    }
                    i8++;
                    i6 = i11;
                }
            }
            if (!z) {
                this.state = i8;
                this.value = i6;
                ((AbstractC4704a) this).f33077a = i7;
                return true;
            }
            if (i8 != 0) {
                if (i8 == 1) {
                    this.state = 6;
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
                    this.state = 6;
                    return false;
                }
            }
            this.state = i8;
            ((AbstractC4704a) this).f33077a = i7;
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.ta.utdid2.a.a.b$c */
    /* loaded from: classes2.dex */
    public static class C4706c extends AbstractC4704a {

        /* renamed from: a */
        public static final /* synthetic */ boolean f33082a = !C4703b.class.desiredAssertionStatus();

        /* renamed from: b */
        public static final byte[] f33083b = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

        /* renamed from: c */
        public static final byte[] f33084c = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

        /* renamed from: b */
        public int f33085b;

        /* renamed from: b */
        public final boolean f33086b;

        /* renamed from: c */
        public final boolean f33087c;
        public int count;

        /* renamed from: d */
        public final boolean f33088d;

        /* renamed from: d */
        public final byte[] f33089d;

        /* renamed from: e */
        public final byte[] f33090e;

        public C4706c(int i, byte[] bArr) {
            ((AbstractC4704a) this).f33078a = bArr;
            boolean z = true;
            this.f33086b = (i & 1) == 0;
            this.f33087c = (i & 2) == 0;
            this.f33088d = (i & 4) == 0 ? false : z;
            this.f33090e = (i & 8) == 0 ? f33083b : f33084c;
            this.f33089d = new byte[2];
            this.f33085b = 0;
            this.count = this.f33087c ? 19 : -1;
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
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean m8313a(byte[] r18, int r19, int r20, boolean r21) {
            /*
                Method dump skipped, instructions count: 528
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.p373ta.utdid2.p374a.p375a.C4703b.C4706c.m8313a(byte[], int, int, boolean):boolean");
        }
    }

    public static byte[] decode(String str, int i) {
        return decode(str.getBytes(), i);
    }

    public static byte[] encode(byte[] bArr, int i) {
        return encode(bArr, 0, bArr.length, i);
    }

    public static String encodeToString(byte[] bArr, int i) {
        try {
            return new String(encode(bArr, i), "US-ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    public static byte[] decode(byte[] bArr, int i) {
        return decode(bArr, 0, bArr.length, i);
    }

    @SuppressLint({"Assert"})
    public static byte[] encode(byte[] bArr, int i, int i2, int i3) {
        C4706c cVar = new C4706c(i3, null);
        int i4 = (i2 / 3) * 4;
        int i5 = 2;
        if (!cVar.f33086b) {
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
        if (cVar.f33087c && i2 > 0) {
            int i7 = ((i2 - 1) / 57) + 1;
            if (!cVar.f33088d) {
                i5 = 1;
            }
            i4 += i7 * i5;
        }
        ((AbstractC4704a) cVar).f33078a = new byte[i4];
        cVar.m8313a(bArr, i, i2, true);
        if (f33076a || ((AbstractC4704a) cVar).f33077a == i4) {
            return ((AbstractC4704a) cVar).f33078a;
        }
        throw new AssertionError();
    }

    public static byte[] decode(byte[] bArr, int i, int i2, int i3) {
        C4705b bVar = new C4705b(i3, new byte[(i2 * 3) / 4]);
        if (bVar.m8314a(bArr, i, i2, true)) {
            int i4 = ((AbstractC4704a) bVar).f33077a;
            byte[] bArr2 = ((AbstractC4704a) bVar).f33078a;
            if (i4 == bArr2.length) {
                return bArr2;
            }
            byte[] bArr3 = new byte[i4];
            System.arraycopy(bArr2, 0, bArr3, 0, i4);
            return bArr3;
        }
        throw new IllegalArgumentException("bad base-64");
    }
}
