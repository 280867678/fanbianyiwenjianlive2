package com.github.megatronking.stringfog;

import com.github.megatronking.stringfog.Base64.Coder;

class Base64$Decoder extends Coder {
    private static final int[] DECODE = new int[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    private static final int[] DECODE_WEBSAFE = new int[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    private static final int EQUALS = -2;
    private static final int SKIP = -1;
    private final int[] alphabet;
    private int state;
    private int value;

    private Base64$Decoder(int i, byte[] bArr) {
        this.output = bArr;
        this.alphabet = (i & 8) == 0 ? DECODE : DECODE_WEBSAFE;
        this.state = 0;
        this.value = 0;
    }

    public int maxOutputSize(int i) {
        return ((i * 3) / 4) + 10;
    }

    public boolean process(byte[] bArr, int i, int i2, boolean z) {
        int i3 = this.state;
        if (i3 == 6) {
            return false;
        }
        int i4 = i2 + i;
        int i5 = r0.value;
        byte[] bArr2 = r0.output;
        int[] iArr = r0.alphabet;
        int i6 = i5;
        int i7 = 0;
        i5 = i3;
        i3 = i;
        while (i3 < i4) {
            int i8;
            if (i5 == 0) {
                while (true) {
                    i8 = i3 + 4;
                    if (i8 > i4) {
                        break;
                    }
                    i6 = (((iArr[bArr[i3] & 255] << 18) | (iArr[bArr[i3 + 1] & 255] << 12)) | (iArr[bArr[i3 + 2] & 255] << 6)) | iArr[bArr[i3 + 3] & 255];
                    if (i6 < 0) {
                        break;
                    }
                    bArr2[i7 + 2] = (byte) i6;
                    bArr2[i7 + 1] = (byte) (i6 >> 8);
                    bArr2[i7] = (byte) (i6 >> 16);
                    i7 += 3;
                    i3 = i8;
                }
                if (i3 >= i4) {
                    break;
                }
            }
            i8 = i3 + 1;
            i3 = iArr[bArr[i3] & 255];
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 != 2) {
                        if (i5 != 3) {
                            if (i5 != 4) {
                                if (i5 == 5) {
                                    if (i3 != -1) {
                                        r0.state = 6;
                                    }
                                }
                            } else if (i3 == -2) {
                                i5++;
                            } else if (i3 != -1) {
                                r0.state = 6;
                                return false;
                            }
                        } else if (i3 >= 0) {
                            i3 |= i6 << 6;
                            bArr2[i7 + 2] = (byte) i3;
                            bArr2[i7 + 1] = (byte) (i3 >> 8);
                            bArr2[i7] = (byte) (i3 >> 16);
                            i7 += 3;
                            i6 = i3;
                            i5 = 0;
                        } else if (i3 == -2) {
                            bArr2[i7 + 1] = (byte) (i6 >> 2);
                            bArr2[i7] = (byte) (i6 >> 10);
                            i7 += 2;
                            i5 = 5;
                        } else if (i3 != -1) {
                            r0.state = 6;
                            break;
                        }
                        i3 = i8;
                    } else if (i3 < 0) {
                        if (i3 == -2) {
                            i3 = i7 + 1;
                            bArr2[i7] = (byte) (i6 >> 4);
                            i7 = i3;
                            i5 = 4;
                        } else if (i3 != -1) {
                            r0.state = 6;
                        }
                        i3 = i8;
                    }
                    return false;
                } else if (i3 < 0) {
                    if (i3 != -1) {
                        r0.state = 6;
                        return false;
                    }
                    i3 = i8;
                }
                i3 |= i6 << 6;
            } else if (i3 < 0) {
                if (i3 != -1) {
                    r0.state = 6;
                    return false;
                }
                i3 = i8;
            }
            i5++;
            i6 = i3;
            i3 = i8;
        }
        if (z) {
            if (i5 != 0) {
                if (i5 == 1) {
                    r0.state = 6;
                } else if (i5 == 2) {
                    i3 = i7 + 1;
                    bArr2[i7] = (byte) (i6 >> 4);
                    i7 = i3;
                } else if (i5 == 3) {
                    i3 = i7 + 1;
                    bArr2[i7] = (byte) (i6 >> 10);
                    i7 = i3 + 1;
                    bArr2[i3] = (byte) (i6 >> 2);
                } else if (i5 == 4) {
                    r0.state = 6;
                }
                return false;
            }
            r0.state = i5;
            r0.op = i7;
            return true;
        }
        r0.state = i5;
        r0.value = i6;
        r0.op = i7;
        return true;
    }
}
