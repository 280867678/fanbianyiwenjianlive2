package org.apache.commons.codec.binary;

import org.apache.commons.codec.binary.BaseNCodec;

/* loaded from: classes3.dex */
public class Base64 extends BaseNCodec {

    /* renamed from: g */
    public static final byte[] f42276g = {13, 10};

    /* renamed from: h */
    public static final byte[] f42277h = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* renamed from: i */
    public static final byte[] f42278i = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    /* renamed from: j */
    public static final byte[] f42279j = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51};

    /* renamed from: k */
    public final byte[] f42280k;

    /* renamed from: l */
    public final byte[] f42281l;

    /* renamed from: m */
    public final byte[] f42282m;

    /* renamed from: n */
    public final int f42283n;

    /* renamed from: o */
    public final int f42284o;

    public Base64() {
        this(0);
    }

    /* renamed from: e */
    public static byte[] m2408e(byte[] bArr) {
        return new Base64().m2397b(bArr);
    }

    /* renamed from: f */
    public static byte[] m2407f(byte[] bArr) {
        return m2411a(bArr, false);
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    /* renamed from: a */
    public void mo2400a(byte[] bArr, int i, int i2, BaseNCodec.Context context) {
        byte b;
        if (!context.f42296f) {
            if (i2 < 0) {
                context.f42296f = true;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                byte[] a = m2404a(this.f42283n, context);
                i++;
                byte b2 = bArr[i];
                if (b2 == this.f42286b) {
                    context.f42296f = true;
                    break;
                }
                if (b2 >= 0) {
                    byte[] bArr2 = f42279j;
                    if (b2 < bArr2.length && (b = bArr2[b2]) >= 0) {
                        context.f42298h = (context.f42298h + 1) % 4;
                        context.f42291a = (context.f42291a << 6) + b;
                        if (context.f42298h == 0) {
                            int i4 = context.f42294d;
                            context.f42294d = i4 + 1;
                            int i5 = context.f42291a;
                            a[i4] = (byte) ((i5 >> 16) & 255);
                            int i6 = context.f42294d;
                            context.f42294d = i6 + 1;
                            a[i6] = (byte) ((i5 >> 8) & 255);
                            int i7 = context.f42294d;
                            context.f42294d = i7 + 1;
                            a[i7] = (byte) (i5 & 255);
                        }
                    }
                }
                i3++;
            }
            if (context.f42296f && context.f42298h != 0) {
                byte[] a2 = m2404a(this.f42283n, context);
                int i8 = context.f42298h;
                if (i8 == 1) {
                    return;
                }
                if (i8 == 2) {
                    context.f42291a >>= 4;
                    int i9 = context.f42294d;
                    context.f42294d = i9 + 1;
                    a2[i9] = (byte) (context.f42291a & 255);
                } else if (i8 == 3) {
                    context.f42291a >>= 2;
                    int i10 = context.f42294d;
                    context.f42294d = i10 + 1;
                    int i11 = context.f42291a;
                    a2[i10] = (byte) ((i11 >> 8) & 255);
                    int i12 = context.f42294d;
                    context.f42294d = i12 + 1;
                    a2[i12] = (byte) (i11 & 255);
                } else {
                    throw new IllegalStateException("Impossible modulus " + context.f42298h);
                }
            }
        }
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    /* renamed from: b */
    public void mo2396b(byte[] bArr, int i, int i2, BaseNCodec.Context context) {
        if (!context.f42296f) {
            if (i2 < 0) {
                context.f42296f = true;
                if (!(context.f42298h == 0 && this.f42289e == 0)) {
                    byte[] a = m2404a(this.f42284o, context);
                    int i3 = context.f42294d;
                    int i4 = context.f42298h;
                    if (i4 != 0) {
                        if (i4 == 1) {
                            context.f42294d = i3 + 1;
                            byte[] bArr2 = this.f42280k;
                            int i5 = context.f42291a;
                            a[i3] = bArr2[(i5 >> 2) & 63];
                            int i6 = context.f42294d;
                            context.f42294d = i6 + 1;
                            a[i6] = bArr2[(i5 << 4) & 63];
                            if (bArr2 == f42277h) {
                                int i7 = context.f42294d;
                                context.f42294d = i7 + 1;
                                byte b = this.f42286b;
                                a[i7] = b;
                                int i8 = context.f42294d;
                                context.f42294d = i8 + 1;
                                a[i8] = b;
                            }
                        } else if (i4 == 2) {
                            context.f42294d = i3 + 1;
                            byte[] bArr3 = this.f42280k;
                            int i9 = context.f42291a;
                            a[i3] = bArr3[(i9 >> 10) & 63];
                            int i10 = context.f42294d;
                            context.f42294d = i10 + 1;
                            a[i10] = bArr3[(i9 >> 4) & 63];
                            int i11 = context.f42294d;
                            context.f42294d = i11 + 1;
                            a[i11] = bArr3[(i9 << 2) & 63];
                            if (bArr3 == f42277h) {
                                int i12 = context.f42294d;
                                context.f42294d = i12 + 1;
                                a[i12] = this.f42286b;
                            }
                        } else {
                            throw new IllegalStateException("Impossible modulus " + context.f42298h);
                        }
                    }
                    int i13 = context.f42297g;
                    int i14 = context.f42294d;
                    context.f42297g = i13 + (i14 - i3);
                    if (this.f42289e > 0 && context.f42297g > 0) {
                        byte[] bArr4 = this.f42282m;
                        System.arraycopy(bArr4, 0, a, i14, bArr4.length);
                        context.f42294d += this.f42282m.length;
                        return;
                    }
                    return;
                }
                return;
            }
            int i15 = i;
            for (int i16 = 0; i16 < i2; i16++) {
                byte[] a2 = m2404a(this.f42284o, context);
                context.f42298h = (context.f42298h + 1) % 3;
                i15++;
                int i17 = bArr[i15];
                if (i17 < 0) {
                    i17 += 256;
                }
                context.f42291a = (context.f42291a << 8) + i17;
                if (context.f42298h == 0) {
                    int i18 = context.f42294d;
                    context.f42294d = i18 + 1;
                    byte[] bArr5 = this.f42280k;
                    int i19 = context.f42291a;
                    a2[i18] = bArr5[(i19 >> 18) & 63];
                    int i20 = context.f42294d;
                    context.f42294d = i20 + 1;
                    a2[i20] = bArr5[(i19 >> 12) & 63];
                    int i21 = context.f42294d;
                    context.f42294d = i21 + 1;
                    a2[i21] = bArr5[(i19 >> 6) & 63];
                    int i22 = context.f42294d;
                    context.f42294d = i22 + 1;
                    a2[i22] = bArr5[i19 & 63];
                    context.f42297g += 4;
                    int i23 = this.f42289e;
                    if (i23 > 0 && i23 <= context.f42297g) {
                        byte[] bArr6 = this.f42282m;
                        System.arraycopy(bArr6, 0, a2, context.f42294d, bArr6.length);
                        context.f42294d += this.f42282m.length;
                        context.f42297g = 0;
                    }
                }
            }
        }
    }

    public Base64(boolean z) {
        this(76, f42276g, z);
    }

    public Base64(int i) {
        this(i, f42276g);
    }

    public Base64(int i, byte[] bArr) {
        this(i, bArr, false);
    }

    public Base64(int i, byte[] bArr, boolean z) {
        super(3, 4, i, bArr == null ? 0 : bArr.length);
        this.f42281l = f42279j;
        if (bArr == null) {
            this.f42284o = 4;
            this.f42282m = null;
        } else if (m2402a(bArr)) {
            String b = StringUtils.m2383b(bArr);
            throw new IllegalArgumentException("lineSeparator must not contain base64 characters: [" + b + "]");
        } else if (i > 0) {
            this.f42284o = bArr.length + 4;
            this.f42282m = new byte[bArr.length];
            System.arraycopy(bArr, 0, this.f42282m, 0, bArr.length);
        } else {
            this.f42284o = 4;
            this.f42282m = null;
        }
        this.f42283n = this.f42284o - 1;
        this.f42280k = z ? f42278i : f42277h;
    }

    /* renamed from: a */
    public static byte[] m2411a(byte[] bArr, boolean z) {
        return m2410a(bArr, z, false);
    }

    /* renamed from: a */
    public static byte[] m2410a(byte[] bArr, boolean z, boolean z2) {
        return m2409a(bArr, z, z2, Integer.MAX_VALUE);
    }

    /* renamed from: a */
    public static byte[] m2409a(byte[] bArr, boolean z, boolean z2, int i) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        Base64 base64 = z ? new Base64(z2) : new Base64(0, f42276g, z2);
        long d = base64.m2392d(bArr);
        if (d <= i) {
            return base64.m2394c(bArr);
        }
        throw new IllegalArgumentException("Input array too big, the output array would be bigger (" + d + ") than the specified maximum size of " + i);
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    /* renamed from: a */
    public boolean mo2405a(byte b) {
        if (b >= 0) {
            byte[] bArr = this.f42281l;
            if (b < bArr.length && bArr[b] != -1) {
                return true;
            }
        }
        return false;
    }
}
