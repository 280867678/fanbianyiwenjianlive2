package com.google.zxing.datamatrix.encoder;

import com.tencent.smtt.sdk.TbsListener;
import com.tencent.tinker.android.p396dx.instruction.Opcodes;

/* renamed from: com.google.zxing.datamatrix.encoder.i */
/* loaded from: classes4.dex */
public final class C7095i {

    /* renamed from: c */
    private static final int f23335c = 301;

    /* renamed from: a */
    private static final int[] f23333a = {5, 7, 10, 11, 12, 14, 18, 20, 24, 28, 36, 42, 48, 56, 62, 68};

    /* renamed from: b */
    private static final int[][] f23334b = {new int[]{228, 48, 15, 111, 62}, new int[]{23, 68, 144, 134, 240, 92, 254}, new int[]{28, 24, Opcodes.SHR_INT_2ADDR, 166, 223, 248, 116, 255, 110, 61}, new int[]{175, 138, 205, 12, Opcodes.XOR_LONG_2ADDR, 168, 39, 245, 60, 97, 120}, new int[]{41, 153, Opcodes.DIV_LONG, 91, 61, 42, 142, 213, 97, Opcodes.MUL_INT_2ADDR, 100, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION}, new int[]{156, 97, 192, 252, 95, 9, Opcodes.MUL_LONG, 119, 138, 45, 18, Opcodes.USHR_INT_2ADDR, 83, Opcodes.SHR_INT_2ADDR}, new int[]{83, Opcodes.SHL_LONG_2ADDR, 100, 39, Opcodes.SUB_LONG_2ADDR, 75, 66, 61, TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID, 213, 109, 129, 94, 254, 225, 48, 90, Opcodes.SUB_LONG_2ADDR}, new int[]{15, Opcodes.SHL_LONG_2ADDR, 244, 9, TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS, 71, 168, 2, Opcodes.SUB_LONG_2ADDR, 160, 153, 145, 253, 79, 108, 82, 27, 174, Opcodes.USHR_INT_2ADDR, 172}, new int[]{52, Opcodes.DIV_LONG_2ADDR, 88, 205, 109, 39, 176, 21, 155, Opcodes.USHR_LONG_2ADDR, 251, 223, 155, 21, 5, 172, 254, 124, 12, Opcodes.AND_INT_2ADDR, Opcodes.SHL_INT_2ADDR, 96, 50, Opcodes.OR_LONG_2ADDR}, new int[]{211, TbsListener.ErrorCode.RENAME_FAIL, 43, 97, 71, 96, 103, 174, 37, 151, 170, 53, 75, 34, 249, 121, 17, 138, 110, 213, 141, Opcodes.FLOAT_TO_LONG, 120, 151, TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS, 168, 93, 255}, new int[]{245, 127, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, 218, 130, 250, 162, Opcodes.AND_INT_2ADDR, 102, 120, 84, Opcodes.DIV_INT_2ADDR, 220, 251, 80, Opcodes.OR_INT_2ADDR, TbsListener.ErrorCode.INSTALL_FROM_UNZIP, 18, 2, 4, 68, 33, 101, Opcodes.FLOAT_TO_DOUBLE, 95, 119, 115, 44, 175, Opcodes.SHL_INT_2ADDR, 59, 25, 225, 98, 81, 112}, new int[]{77, Opcodes.OR_LONG_2ADDR, Opcodes.FLOAT_TO_DOUBLE, 31, 19, 38, 22, 153, 247, 105, 122, 2, 245, Opcodes.LONG_TO_FLOAT, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, 8, 175, 95, 100, 9, 167, 105, 214, 111, 57, 121, 21, 1, 253, 57, 54, 101, 248, 202, 69, 50, 150, 177, 226, 5, 9, 5}, new int[]{245, Opcodes.LONG_TO_INT, 172, 223, 96, 32, 117, 22, TbsListener.ErrorCode.TPATCH_FAIL, Opcodes.LONG_TO_FLOAT, TbsListener.ErrorCode.TPATCH_FAIL, TbsListener.ErrorCode.RENAME_FAIL, 205, Opcodes.SUB_LONG_2ADDR, TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, 87, Opcodes.REM_LONG_2ADDR, 106, 16, 147, 118, 23, 37, 90, 170, 205, Opcodes.INT_TO_DOUBLE, 88, 120, 100, 66, 138, Opcodes.USHR_INT_2ADDR, 240, 82, 44, 176, 87, Opcodes.ADD_LONG_2ADDR, 147, 160, 175, 69, 213, 92, 253, 225, 19}, new int[]{175, 9, 223, TbsListener.ErrorCode.TPATCH_FAIL, 12, 17, 220, 208, 100, 29, 175, 170, TbsListener.ErrorCode.RENAME_SUCCESS, 192, 215, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL, 150, Opcodes.REM_LONG, 36, 223, 38, 200, Opcodes.LONG_TO_INT, 54, 228, 146, 218, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS, 117, 203, 29, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 144, TbsListener.ErrorCode.TPATCH_FAIL, 22, 150, 201, 117, 62, 207, 164, 13, Opcodes.FLOAT_TO_DOUBLE, 245, 127, 67, 247, 28, 155, 43, 203, 107, TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS, 53, 143, 46}, new int[]{TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, 93, 169, 50, 144, 210, 39, 118, 202, Opcodes.SUB_LONG_2ADDR, 201, 189, 143, 108, Opcodes.SHR_LONG_2ADDR, 37, Opcodes.SHR_INT_2ADDR, 112, 134, TbsListener.ErrorCode.RENAME_SUCCESS, 245, 63, Opcodes.USHR_LONG_2ADDR, Opcodes.DIV_LONG_2ADDR, 250, 106, Opcodes.SHR_INT_2ADDR, 221, 175, 64, 114, 71, 161, 44, 147, 6, 27, 218, 51, 63, 87, 10, 40, 130, Opcodes.SUB_LONG_2ADDR, 17, 163, 31, 176, 170, 4, 107, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 7, 94, 166, 224, 124, 86, 47, 11, 204}, new int[]{220, 228, 173, 89, 251, 149, Opcodes.REM_LONG, 56, 89, 33, 147, 244, 154, 36, 73, 127, 213, Opcodes.FLOAT_TO_LONG, 248, 180, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS, Opcodes.USHR_LONG_2ADDR, Opcodes.DIV_LONG, 177, 68, 122, 93, 213, 15, 160, 227, TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS, 66, Opcodes.DOUBLE_TO_LONG, 153, Opcodes.SHR_INT_2ADDR, 202, 167, Opcodes.DIV_INT_2ADDR, 25, 220, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 96, 210, TbsListener.ErrorCode.RENAME_FAIL, Opcodes.FLOAT_TO_LONG, 223, TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL, Opcodes.AND_INT_2ADDR, TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID, 59, 52, 172, 25, 49, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 211, 189, 64, 54, 108, 153, Opcodes.LONG_TO_INT, 63, 96, 103, 82, Opcodes.USHR_INT_2ADDR}};

    /* renamed from: d */
    private static final int[] f23336d = new int[256];

    /* renamed from: e */
    private static final int[] f23337e = new int[255];

    static {
        int i = 1;
        for (int i2 = 0; i2 < 255; i2++) {
            f23337e[i2] = i;
            f23336d[i] = i2;
            i <<= 1;
            if (i >= 256) {
                i ^= 301;
            }
        }
    }

    private C7095i() {
    }

    /* renamed from: a */
    public static String m46608a(String str, C7097k kVar) {
        if (str.length() == kVar.m46577g()) {
            StringBuilder sb = new StringBuilder(kVar.m46577g() + kVar.m46576h());
            sb.append(str);
            int a = kVar.mo46591a();
            if (a == 1) {
                sb.append(m46610a(str, kVar.m46576h()));
            } else {
                sb.setLength(sb.capacity());
                int[] iArr = new int[a];
                int[] iArr2 = new int[a];
                int i = 0;
                while (i < a) {
                    int i2 = i + 1;
                    iArr[i] = kVar.mo46590a(i2);
                    iArr2[i] = kVar.m46581c(i2);
                    i = i2;
                }
                for (int i3 = 0; i3 < a; i3++) {
                    StringBuilder sb2 = new StringBuilder(iArr[i3]);
                    for (int i4 = i3; i4 < kVar.m46577g(); i4 += a) {
                        sb2.append(str.charAt(i4));
                    }
                    String a2 = m46610a(sb2.toString(), iArr2[i3]);
                    int i5 = 0;
                    for (int i6 = i3; i6 < iArr2[i3] * a; i6 += a) {
                        i5++;
                        sb.setCharAt(kVar.m46577g() + i6, a2.charAt(i5));
                    }
                }
            }
            return sb.toString();
        }
        throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
    }

    /* renamed from: a */
    private static String m46610a(CharSequence charSequence, int i) {
        return m46609a(charSequence, 0, charSequence.length(), i);
    }

    /* renamed from: a */
    private static String m46609a(CharSequence charSequence, int i, int i2, int i3) {
        int i4 = 0;
        while (true) {
            int[] iArr = f23333a;
            if (i4 >= iArr.length) {
                i4 = -1;
                break;
            } else if (iArr[i4] == i3) {
                break;
            } else {
                i4++;
            }
        }
        if (i4 >= 0) {
            int[] iArr2 = f23334b[i4];
            char[] cArr = new char[i3];
            for (int i5 = 0; i5 < i3; i5++) {
                cArr[i5] = 0;
            }
            for (int i6 = i; i6 < i + i2; i6++) {
                int i7 = i3 - 1;
                int charAt = cArr[i7] ^ charSequence.charAt(i6);
                while (i7 > 0) {
                    if (charAt == 0 || iArr2[i7] == 0) {
                        cArr[i7] = cArr[i7 - 1];
                    } else {
                        char c = cArr[i7 - 1];
                        int[] iArr3 = f23337e;
                        int[] iArr4 = f23336d;
                        cArr[i7] = (char) (c ^ iArr3[(iArr4[charAt] + iArr4[iArr2[i7]]) % 255]);
                    }
                    i7--;
                }
                if (charAt == 0 || iArr2[0] == 0) {
                    cArr[0] = 0;
                } else {
                    int[] iArr5 = f23337e;
                    int[] iArr6 = f23336d;
                    cArr[0] = (char) iArr5[(iArr6[charAt] + iArr6[iArr2[0]]) % 255];
                }
            }
            char[] cArr2 = new char[i3];
            for (int i8 = 0; i8 < i3; i8++) {
                cArr2[i8] = cArr[(i3 - i8) - 1];
            }
            return String.valueOf(cArr2);
        }
        throw new IllegalArgumentException("Illegal number of error correction codewords specified: ".concat(String.valueOf(i3)));
    }
}
