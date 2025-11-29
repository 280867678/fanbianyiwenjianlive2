package org.apache.commons.codec.binary;

import org.apache.commons.codec.binary.BaseNCodec;

/* loaded from: classes3.dex */
public class Base32 extends BaseNCodec {

    /* renamed from: g */
    public static final byte[] f42266g = {13, 10};

    /* renamed from: h */
    public static final byte[] f42267h = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25};

    /* renamed from: i */
    public static final byte[] f42268i = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 50, 51, 52, 53, 54, 55};

    /* renamed from: j */
    public static final byte[] f42269j = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31};

    /* renamed from: k */
    public static final byte[] f42270k = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86};

    /* renamed from: l */
    public final int f42271l;

    /* renamed from: m */
    public final byte[] f42272m;

    /* renamed from: n */
    public final int f42273n;

    /* renamed from: o */
    public final byte[] f42274o;

    /* renamed from: p */
    public final byte[] f42275p;

    public Base32() {
        this(false);
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    /* renamed from: a */
    public void mo2400a(byte[] bArr, int i, int i2, BaseNCodec.Context context) {
        int i3;
        byte b;
        if (!context.f42296f) {
            boolean z = true;
            if (i2 < 0) {
                context.f42296f = true;
            }
            int i4 = 0;
            int i5 = i;
            while (true) {
                if (i4 >= i2) {
                    break;
                }
                i5++;
                byte b2 = bArr[i5];
                if (b2 == this.f42286b) {
                    context.f42296f = z;
                    break;
                }
                byte[] a = m2404a(this.f42271l, context);
                if (b2 >= 0) {
                    byte[] bArr2 = this.f42272m;
                    if (b2 < bArr2.length && (b = bArr2[b2]) >= 0) {
                        int i6 = context.f42298h;
                        int i7 = z ? 1 : 0;
                        int i8 = z ? 1 : 0;
                        context.f42298h = (i6 + i7) % 8;
                        i3 = i4;
                        context.f42292b = (context.f42292b << 5) + b;
                        if (context.f42298h == 0) {
                            int i9 = context.f42294d;
                            context.f42294d = i9 + 1;
                            long j = context.f42292b;
                            a[i9] = (byte) ((j >> 32) & 255);
                            int i10 = context.f42294d;
                            context.f42294d = i10 + 1;
                            a[i10] = (byte) ((j >> 24) & 255);
                            int i11 = context.f42294d;
                            context.f42294d = i11 + 1;
                            a[i11] = (byte) ((j >> 16) & 255);
                            int i12 = context.f42294d;
                            context.f42294d = i12 + 1;
                            a[i12] = (byte) ((j >> 8) & 255);
                            int i13 = context.f42294d;
                            context.f42294d = i13 + 1;
                            a[i13] = (byte) (j & 255);
                        }
                        i4 = i3 + 1;
                        z = true;
                    }
                }
                i3 = i4;
                i4 = i3 + 1;
                z = true;
            }
            if (context.f42296f && context.f42298h >= 2) {
                byte[] a2 = m2404a(this.f42271l, context);
                switch (context.f42298h) {
                    case 2:
                        int i14 = context.f42294d;
                        context.f42294d = i14 + 1;
                        a2[i14] = (byte) ((context.f42292b >> 2) & 255);
                        return;
                    case 3:
                        int i15 = context.f42294d;
                        context.f42294d = i15 + 1;
                        a2[i15] = (byte) ((context.f42292b >> 7) & 255);
                        return;
                    case 4:
                        context.f42292b >>= 4;
                        int i16 = context.f42294d;
                        context.f42294d = i16 + 1;
                        long j2 = context.f42292b;
                        a2[i16] = (byte) ((j2 >> 8) & 255);
                        int i17 = context.f42294d;
                        context.f42294d = i17 + 1;
                        a2[i17] = (byte) (j2 & 255);
                        return;
                    case 5:
                        context.f42292b >>= 1;
                        int i18 = context.f42294d;
                        context.f42294d = i18 + 1;
                        long j3 = context.f42292b;
                        a2[i18] = (byte) ((j3 >> 16) & 255);
                        int i19 = context.f42294d;
                        context.f42294d = i19 + 1;
                        a2[i19] = (byte) ((j3 >> 8) & 255);
                        int i20 = context.f42294d;
                        context.f42294d = i20 + 1;
                        a2[i20] = (byte) (j3 & 255);
                        return;
                    case 6:
                        context.f42292b >>= 6;
                        int i21 = context.f42294d;
                        context.f42294d = i21 + 1;
                        long j4 = context.f42292b;
                        a2[i21] = (byte) ((j4 >> 16) & 255);
                        int i22 = context.f42294d;
                        context.f42294d = i22 + 1;
                        a2[i22] = (byte) ((j4 >> 8) & 255);
                        int i23 = context.f42294d;
                        context.f42294d = i23 + 1;
                        a2[i23] = (byte) (j4 & 255);
                        return;
                    case 7:
                        context.f42292b >>= 3;
                        int i24 = context.f42294d;
                        context.f42294d = i24 + 1;
                        long j5 = context.f42292b;
                        a2[i24] = (byte) ((j5 >> 24) & 255);
                        int i25 = context.f42294d;
                        context.f42294d = i25 + 1;
                        a2[i25] = (byte) ((j5 >> 16) & 255);
                        int i26 = context.f42294d;
                        context.f42294d = i26 + 1;
                        a2[i26] = (byte) ((j5 >> 8) & 255);
                        int i27 = context.f42294d;
                        context.f42294d = i27 + 1;
                        a2[i27] = (byte) (j5 & 255);
                        return;
                    default:
                        throw new IllegalStateException("Impossible modulus " + context.f42298h);
                }
            }
        }
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    /* renamed from: b */
    public void mo2396b(byte[] bArr, int i, int i2, BaseNCodec.Context context) {
        int i3;
        if (!context.f42296f) {
            int i4 = 1;
            if (i2 < 0) {
                context.f42296f = true;
                if (context.f42298h != 0 || this.f42289e != 0) {
                    byte[] a = m2404a(this.f42273n, context);
                    int i5 = context.f42294d;
                    int i6 = context.f42298h;
                    if (i6 != 0) {
                        if (i6 == 1) {
                            context.f42294d = i5 + 1;
                            byte[] bArr2 = this.f42274o;
                            long j = context.f42292b;
                            a[i5] = bArr2[((int) (j >> 3)) & 31];
                            int i7 = context.f42294d;
                            context.f42294d = i7 + 1;
                            a[i7] = bArr2[((int) (j << 2)) & 31];
                            int i8 = context.f42294d;
                            context.f42294d = i8 + 1;
                            byte b = this.f42286b;
                            a[i8] = b;
                            int i9 = context.f42294d;
                            context.f42294d = i9 + 1;
                            a[i9] = b;
                            int i10 = context.f42294d;
                            context.f42294d = i10 + 1;
                            a[i10] = b;
                            int i11 = context.f42294d;
                            context.f42294d = i11 + 1;
                            a[i11] = b;
                            int i12 = context.f42294d;
                            context.f42294d = i12 + 1;
                            a[i12] = b;
                            int i13 = context.f42294d;
                            context.f42294d = i13 + 1;
                            a[i13] = b;
                        } else if (i6 == 2) {
                            context.f42294d = i5 + 1;
                            byte[] bArr3 = this.f42274o;
                            long j2 = context.f42292b;
                            a[i5] = bArr3[((int) (j2 >> 11)) & 31];
                            int i14 = context.f42294d;
                            context.f42294d = i14 + 1;
                            a[i14] = bArr3[((int) (j2 >> 6)) & 31];
                            int i15 = context.f42294d;
                            context.f42294d = i15 + 1;
                            a[i15] = bArr3[((int) (j2 >> 1)) & 31];
                            int i16 = context.f42294d;
                            context.f42294d = i16 + 1;
                            a[i16] = bArr3[((int) (j2 << 4)) & 31];
                            int i17 = context.f42294d;
                            context.f42294d = i17 + 1;
                            byte b2 = this.f42286b;
                            a[i17] = b2;
                            int i18 = context.f42294d;
                            context.f42294d = i18 + 1;
                            a[i18] = b2;
                            int i19 = context.f42294d;
                            context.f42294d = i19 + 1;
                            a[i19] = b2;
                            int i20 = context.f42294d;
                            context.f42294d = i20 + 1;
                            a[i20] = b2;
                        } else if (i6 == 3) {
                            context.f42294d = i5 + 1;
                            byte[] bArr4 = this.f42274o;
                            long j3 = context.f42292b;
                            a[i5] = bArr4[((int) (j3 >> 19)) & 31];
                            int i21 = context.f42294d;
                            context.f42294d = i21 + 1;
                            a[i21] = bArr4[((int) (j3 >> 14)) & 31];
                            int i22 = context.f42294d;
                            context.f42294d = i22 + 1;
                            a[i22] = bArr4[((int) (j3 >> 9)) & 31];
                            int i23 = context.f42294d;
                            context.f42294d = i23 + 1;
                            a[i23] = bArr4[((int) (j3 >> 4)) & 31];
                            int i24 = context.f42294d;
                            context.f42294d = i24 + 1;
                            a[i24] = bArr4[((int) (j3 << 1)) & 31];
                            int i25 = context.f42294d;
                            context.f42294d = i25 + 1;
                            byte b3 = this.f42286b;
                            a[i25] = b3;
                            int i26 = context.f42294d;
                            context.f42294d = i26 + 1;
                            a[i26] = b3;
                            int i27 = context.f42294d;
                            context.f42294d = i27 + 1;
                            a[i27] = b3;
                        } else if (i6 == 4) {
                            context.f42294d = i5 + 1;
                            byte[] bArr5 = this.f42274o;
                            long j4 = context.f42292b;
                            a[i5] = bArr5[((int) (j4 >> 27)) & 31];
                            int i28 = context.f42294d;
                            context.f42294d = i28 + 1;
                            a[i28] = bArr5[((int) (j4 >> 22)) & 31];
                            int i29 = context.f42294d;
                            context.f42294d = i29 + 1;
                            a[i29] = bArr5[((int) (j4 >> 17)) & 31];
                            int i30 = context.f42294d;
                            context.f42294d = i30 + 1;
                            a[i30] = bArr5[((int) (j4 >> 12)) & 31];
                            int i31 = context.f42294d;
                            context.f42294d = i31 + 1;
                            a[i31] = bArr5[((int) (j4 >> 7)) & 31];
                            int i32 = context.f42294d;
                            context.f42294d = i32 + 1;
                            a[i32] = bArr5[((int) (j4 >> 2)) & 31];
                            int i33 = context.f42294d;
                            context.f42294d = i33 + 1;
                            a[i33] = bArr5[((int) (j4 << 3)) & 31];
                            int i34 = context.f42294d;
                            context.f42294d = i34 + 1;
                            a[i34] = this.f42286b;
                        } else {
                            throw new IllegalStateException("Impossible modulus " + context.f42298h);
                        }
                    }
                    int i35 = context.f42297g;
                    int i36 = context.f42294d;
                    context.f42297g = i35 + (i36 - i5);
                    if (this.f42289e > 0 && context.f42297g > 0) {
                        byte[] bArr6 = this.f42275p;
                        System.arraycopy(bArr6, 0, a, i36, bArr6.length);
                        context.f42294d += this.f42275p.length;
                        return;
                    }
                    return;
                }
                return;
            }
            int i37 = i;
            int i38 = 0;
            while (i38 < i2) {
                byte[] a2 = m2404a(this.f42273n, context);
                context.f42298h = (context.f42298h + i4) % 5;
                i37++;
                int i39 = bArr[i37];
                if (i39 < 0) {
                    i39 += 256;
                }
                context.f42292b = (context.f42292b << 8) + i39;
                if (context.f42298h == 0) {
                    int i40 = context.f42294d;
                    context.f42294d = i40 + 1;
                    byte[] bArr7 = this.f42274o;
                    long j5 = context.f42292b;
                    i3 = i38;
                    a2[i40] = bArr7[((int) (j5 >> 35)) & 31];
                    int i41 = context.f42294d;
                    context.f42294d = i41 + 1;
                    a2[i41] = bArr7[((int) (j5 >> 30)) & 31];
                    int i42 = context.f42294d;
                    context.f42294d = i42 + 1;
                    a2[i42] = bArr7[((int) (j5 >> 25)) & 31];
                    int i43 = context.f42294d;
                    context.f42294d = i43 + 1;
                    a2[i43] = bArr7[((int) (j5 >> 20)) & 31];
                    int i44 = context.f42294d;
                    context.f42294d = i44 + 1;
                    a2[i44] = bArr7[((int) (j5 >> 15)) & 31];
                    int i45 = context.f42294d;
                    context.f42294d = i45 + 1;
                    a2[i45] = bArr7[((int) (j5 >> 10)) & 31];
                    int i46 = context.f42294d;
                    context.f42294d = i46 + 1;
                    a2[i46] = bArr7[((int) (j5 >> 5)) & 31];
                    int i47 = context.f42294d;
                    context.f42294d = i47 + 1;
                    a2[i47] = bArr7[((int) j5) & 31];
                    context.f42297g += 8;
                    int i48 = this.f42289e;
                    if (i48 > 0 && i48 <= context.f42297g) {
                        byte[] bArr8 = this.f42275p;
                        System.arraycopy(bArr8, 0, a2, context.f42294d, bArr8.length);
                        context.f42294d += this.f42275p.length;
                        context.f42297g = 0;
                    }
                } else {
                    i3 = i38;
                }
                i38 = i3 + 1;
                i4 = 1;
            }
        }
    }

    public Base32(boolean z) {
        this(0, null, z, (byte) 61);
    }

    public Base32(int i, byte[] bArr, boolean z, byte b) {
        super(5, 8, i, bArr == null ? 0 : bArr.length, b);
        if (z) {
            this.f42274o = f42270k;
            this.f42272m = f42269j;
        } else {
            this.f42274o = f42268i;
            this.f42272m = f42267h;
        }
        if (i <= 0) {
            this.f42273n = 8;
            this.f42275p = null;
        } else if (bArr == null) {
            throw new IllegalArgumentException("lineLength " + i + " > 0, but lineSeparator is null");
        } else if (!m2402a(bArr)) {
            this.f42273n = bArr.length + 8;
            this.f42275p = new byte[bArr.length];
            System.arraycopy(bArr, 0, this.f42275p, 0, bArr.length);
        } else {
            String b2 = StringUtils.m2383b(bArr);
            throw new IllegalArgumentException("lineSeparator must not contain Base32 characters: [" + b2 + "]");
        }
        this.f42271l = this.f42273n - 1;
        if (mo2405a(b) || BaseNCodec.m2399b(b)) {
            throw new IllegalArgumentException("pad must not be in alphabet or whitespace");
        }
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    /* renamed from: a */
    public boolean mo2405a(byte b) {
        if (b >= 0) {
            byte[] bArr = this.f42272m;
            if (b < bArr.length && bArr[b] != -1) {
                return true;
            }
        }
        return false;
    }
}
