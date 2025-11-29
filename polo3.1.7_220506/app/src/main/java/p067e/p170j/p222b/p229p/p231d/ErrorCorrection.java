package p067e.p170j.p222b.p229p.p231d;

import com.alibaba.fastjson.asm.Opcodes;
import com.bumptech.glide.gifdecoder.GifHeaderParser;
import com.tencent.smtt.sdk.TbsListener;
import io.agora.rtc.Constants;

/* renamed from: e.j.b.p.d.i */
/* loaded from: classes.dex */
public final class ErrorCorrection {

    /* renamed from: a */
    public static final int[] f16766a = {5, 7, 10, 11, 12, 14, 18, 20, 24, 28, 36, 42, 48, 56, 62, 68};

    /* renamed from: b */
    public static final int[][] f16767b = {new int[]{TbsListener.ErrorCode.INCR_ERROR_DETAIL, 48, 15, 111, 62}, new int[]{23, 68, 144, 134, 240, 92, 254}, new int[]{28, 24, Opcodes.INVOKEINTERFACE, 166, TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, 248, 116, 255, 110, 61}, new int[]{175, 138, TbsListener.ErrorCode.UNZIP_DIR_ERROR, 12, 194, TbsListener.ErrorCode.STARTDOWNLOAD_9, 39, 245, 60, 97, 120}, new int[]{41, 153, Opcodes.IFLE, 91, 61, 42, TbsListener.ErrorCode.NEEDDOWNLOAD_3, TbsListener.ErrorCode.COPY_SRCDIR_ERROR, 97, Opcodes.GETSTATIC, 100, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION}, new int[]{Constants.ERR_PUBLISH_STREAM_FORMAT_NOT_SUPPORTED, 97, Opcodes.CHECKCAST, 252, 95, 9, 157, 119, 138, 45, 18, 186, 83, Opcodes.INVOKEINTERFACE}, new int[]{83, 195, 100, 39, 188, 75, 66, 61, TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID, TbsListener.ErrorCode.COPY_SRCDIR_ERROR, 109, Constants.ERR_WATERMARK_READ, 94, 254, 225, 48, 90, 188}, new int[]{15, 195, 244, 9, TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS, 71, TbsListener.ErrorCode.STARTDOWNLOAD_9, 2, 188, 160, 153, TbsListener.ErrorCode.NEEDDOWNLOAD_6, 253, 79, 108, 82, 27, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4, 186, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2}, new int[]{52, 190, 88, TbsListener.ErrorCode.UNZIP_DIR_ERROR, 109, 39, 176, 21, Constants.ERR_PUBLISH_STREAM_NOT_FOUND, 197, 251, TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, Constants.ERR_PUBLISH_STREAM_NOT_FOUND, 21, 5, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2, 254, 124, 12, Opcodes.PUTFIELD, Opcodes.INVOKESTATIC, 96, 50, Opcodes.INSTANCEOF}, new int[]{TbsListener.ErrorCode.EXCEED_COPY_RETRY_NUM, TbsListener.ErrorCode.RENAME_FAIL, 43, 97, 71, 96, 103, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4, 37, 151, TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE, 53, 75, 34, GifHeaderParser.LABEL_GRAPHIC_CONTROL_EXTENSION, 121, 17, 138, 110, TbsListener.ErrorCode.COPY_SRCDIR_ERROR, TbsListener.ErrorCode.NEEDDOWNLOAD_2, 136, 120, 151, TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS, TbsListener.ErrorCode.STARTDOWNLOAD_9, 93, 255}, new int[]{245, 127, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, 218, Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED, 250, 162, Opcodes.PUTFIELD, 102, 120, 84, 179, 220, 251, 80, Opcodes.INVOKEVIRTUAL, TbsListener.ErrorCode.INSTALL_FROM_UNZIP, 18, 2, 4, 68, 33, 101, 137, 95, 119, 115, 44, 175, Opcodes.INVOKESTATIC, 59, 25, 225, 98, 81, 112}, new int[]{77, Opcodes.INSTANCEOF, 137, 31, 19, 38, 22, 153, 247, 105, 122, 2, 245, 133, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, 8, 175, 95, 100, 9, 167, 105, TbsListener.ErrorCode.COPY_TMPDIR_ERROR, 111, 57, 121, 21, 1, 253, 57, 54, 101, 248, TbsListener.ErrorCode.APK_PATH_ERROR, 69, 50, 150, 177, TbsListener.ErrorCode.DEXOAT_EXCEPTION, 5, 9, 5}, new int[]{245, 132, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2, TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, 96, 32, 117, 22, TbsListener.ErrorCode.TPATCH_FAIL, 133, TbsListener.ErrorCode.TPATCH_FAIL, TbsListener.ErrorCode.RENAME_FAIL, TbsListener.ErrorCode.UNZIP_DIR_ERROR, 188, TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, 87, 191, 106, 16, TbsListener.ErrorCode.NEEDDOWNLOAD_8, 118, 23, 37, 90, TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE, TbsListener.ErrorCode.UNZIP_DIR_ERROR, 131, 88, 120, 100, 66, 138, 186, 240, 82, 44, 176, 87, Opcodes.NEW, TbsListener.ErrorCode.NEEDDOWNLOAD_8, 160, 175, 69, TbsListener.ErrorCode.COPY_SRCDIR_ERROR, 92, 253, 225, 19}, new int[]{175, 9, TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, TbsListener.ErrorCode.TPATCH_FAIL, 12, 17, 220, TbsListener.ErrorCode.EXCEED_DEXOPT_RETRY_NUM, 100, 29, 175, TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE, TbsListener.ErrorCode.RENAME_SUCCESS, Opcodes.CHECKCAST, TbsListener.ErrorCode.COPY_EXCEPTION, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL, 150, Opcodes.IF_ICMPEQ, 36, TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, 38, 200, 132, 54, TbsListener.ErrorCode.INCR_ERROR_DETAIL, TbsListener.ErrorCode.NEEDDOWNLOAD_7, 218, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS, 117, TbsListener.ErrorCode.APK_VERSION_ERROR, 29, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 144, TbsListener.ErrorCode.TPATCH_FAIL, 22, 150, TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM, 117, 62, TbsListener.ErrorCode.UNZIP_OTHER_ERROR, TbsListener.ErrorCode.STARTDOWNLOAD_5, 13, 137, 245, 127, 67, 247, 28, Constants.ERR_PUBLISH_STREAM_NOT_FOUND, 43, TbsListener.ErrorCode.APK_VERSION_ERROR, 107, TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS, 53, TbsListener.ErrorCode.NEEDDOWNLOAD_4, 46}, new int[]{TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, 93, 169, 50, 144, TbsListener.ErrorCode.ROM_NOT_ENOUGH, 39, 118, TbsListener.ErrorCode.APK_PATH_ERROR, 188, TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM, 189, TbsListener.ErrorCode.NEEDDOWNLOAD_4, 108, 196, 37, Opcodes.INVOKEINTERFACE, 112, 134, TbsListener.ErrorCode.RENAME_SUCCESS, 245, 63, 197, 190, 250, 106, Opcodes.INVOKEINTERFACE, TbsListener.ErrorCode.INCRUPDATE_INSTALL_SUCCESS, 175, 64, 114, 71, 161, 44, TbsListener.ErrorCode.NEEDDOWNLOAD_8, 6, 27, 218, 51, 63, 87, 10, 40, Constants.ERR_ENCRYPTED_STREAM_NOT_ALLOWED_PUBLISHED, 188, 17, 163, 31, 176, TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE, 4, 107, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 7, 94, 166, TbsListener.ErrorCode.EXCEED_INCR_UPDATE, 124, 86, 47, 11, TbsListener.ErrorCode.APK_INVALID}, new int[]{220, TbsListener.ErrorCode.INCR_ERROR_DETAIL, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3, 89, 251, 149, Opcodes.IF_ICMPEQ, 56, 89, 33, TbsListener.ErrorCode.NEEDDOWNLOAD_8, 244, 154, 36, 73, 127, TbsListener.ErrorCode.COPY_SRCDIR_ERROR, 136, 248, 180, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS, 197, Opcodes.IFLE, 177, 68, 122, 93, TbsListener.ErrorCode.COPY_SRCDIR_ERROR, 15, 160, TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL, TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS, 66, 139, 153, Opcodes.INVOKEINTERFACE, TbsListener.ErrorCode.APK_PATH_ERROR, 167, 179, 25, 220, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 96, TbsListener.ErrorCode.ROM_NOT_ENOUGH, TbsListener.ErrorCode.RENAME_FAIL, 136, TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL, Opcodes.PUTFIELD, TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID, 59, 52, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2, 25, 49, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, TbsListener.ErrorCode.EXCEED_COPY_RETRY_NUM, 189, 64, 54, 108, 153, 132, 63, 96, 103, 82, 186}};

    /* renamed from: c */
    public static final int[] f16768c = new int[256];

    /* renamed from: d */
    public static final int[] f16769d = new int[255];

    static {
        int i = 1;
        for (int i2 = 0; i2 < 255; i2++) {
            f16769d[i2] = i;
            f16768c[i] = i2;
            i <<= 1;
            if (i >= 256) {
                i ^= com.tencent.cos.xml.common.Constants.BUCKET_REDIRECT_STATUS_CODE;
            }
        }
    }

    /* renamed from: a */
    public static String m5662a(String str, SymbolInfo kVar) {
        if (str.length() == kVar.m5646a()) {
            StringBuilder sb = new StringBuilder(kVar.m5646a() + kVar.m5643b());
            sb.append(str);
            int d = kVar.mo5640d();
            if (d == 1) {
                sb.append(m5664a(str, kVar.m5643b()));
            } else {
                sb.setLength(sb.capacity());
                int[] iArr = new int[d];
                int[] iArr2 = new int[d];
                int[] iArr3 = new int[d];
                int i = 0;
                while (i < d) {
                    int i2 = i + 1;
                    iArr[i] = kVar.mo5645a(i2);
                    iArr2[i] = kVar.m5642b(i2);
                    iArr3[i] = 0;
                    if (i > 0) {
                        iArr3[i] = iArr3[i - 1] + iArr[i];
                    }
                    i = i2;
                }
                for (int i3 = 0; i3 < d; i3++) {
                    StringBuilder sb2 = new StringBuilder(iArr[i3]);
                    for (int i4 = i3; i4 < kVar.m5646a(); i4 += d) {
                        sb2.append(str.charAt(i4));
                    }
                    String a = m5664a(sb2.toString(), iArr2[i3]);
                    int i5 = 0;
                    for (int i6 = i3; i6 < iArr2[i3] * d; i6 += d) {
                        i5++;
                        sb.setCharAt(kVar.m5646a() + i6, a.charAt(i5));
                    }
                }
            }
            return sb.toString();
        }
        throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
    }

    /* renamed from: a */
    public static String m5664a(CharSequence charSequence, int i) {
        return m5663a(charSequence, 0, charSequence.length(), i);
    }

    /* renamed from: a */
    public static String m5663a(CharSequence charSequence, int i, int i2, int i3) {
        int i4 = 0;
        while (true) {
            int[] iArr = f16766a;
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
            int[] iArr2 = f16767b[i4];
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
                        int[] iArr3 = f16769d;
                        int[] iArr4 = f16768c;
                        cArr[i7] = (char) (c ^ iArr3[(iArr4[charAt] + iArr4[iArr2[i7]]) % 255]);
                    }
                    i7--;
                }
                if (charAt == 0 || iArr2[0] == 0) {
                    cArr[0] = 0;
                } else {
                    int[] iArr5 = f16769d;
                    int[] iArr6 = f16768c;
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
