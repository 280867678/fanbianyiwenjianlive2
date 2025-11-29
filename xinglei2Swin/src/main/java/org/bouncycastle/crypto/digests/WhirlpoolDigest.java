package org.bouncycastle.crypto.digests;

import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import io.agora.rtc.Constants;
import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Memoable;

public final class WhirlpoolDigest implements ExtendedDigest, Memoable {
    private static final int BITCOUNT_ARRAY_SIZE = 32;
    private static final int BYTE_LENGTH = 64;
    private static final long[] C0 = new long[256];
    private static final long[] C1 = new long[256];
    private static final long[] C2 = new long[256];
    private static final long[] C3 = new long[256];
    private static final long[] C4 = new long[256];
    private static final long[] C5 = new long[256];
    private static final long[] C6 = new long[256];
    private static final long[] C7 = new long[256];
    private static final int DIGEST_LENGTH_BYTES = 64;
    private static final short[] EIGHT = new short[32];
    private static final int REDUCTION_POLYNOMIAL = 285;
    private static final int ROUNDS = 10;
    private static final int[] SBOX = new int[]{24, 35, 198, ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, TsExtractor.TS_STREAM_TYPE_E_AC3, 184, 1, 79, 54, 166, ErrorCode.ROM_NOT_ENOUGH, 245, 121, 111, ErrorCode.NEEDDOWNLOAD_6, 82, 96, 188, 155, ErrorCode.NEEDDOWNLOAD_3, 163, 12, 123, 53, 29, 224, 215, 194, 46, 75, 254, 87, 21, 119, 55, ErrorCode.INSTALL_FROM_UNZIP, 159, 240, 74, 218, 88, 201, 41, 10, ErrorCode.NONEEDDOWNLOAD_OTHER_PROCESS_DOWNLOADING, ErrorCode.STARTDOWNLOAD_1, 107, 133, PsExtractor.PRIVATE_STREAM_1, 93, 16, 244, 203, 62, 5, 103, ErrorCode.INCR_ERROR_DETAIL, 39, 65, 139, ErrorCode.STARTDOWNLOAD_8, 125, ErrorCode.NEEDDOWNLOAD_10, 216, 251, ErrorCode.TPATCH_FAIL, 124, 102, ErrorCode.INCRUPDATE_INSTALL_SUCCESS, 23, 71, 158, 202, 45, 191, 7, ErrorCode.NEEDDOWNLOAD_FALSE_3, 90, 131, 51, 99, 2, ErrorCode.NEEDDOWNLOAD_TRUE, 113, 200, 25, 73, 217, ErrorCode.TPATCH_ENABLE_EXCEPTION, ErrorCode.HOST_CONTEXT_IS_NULL, 91, 136, Constants.ERR_PUBLISH_STREAM_INTERNAL_SERVER_ERROR, 38, 50, ErrorCode.NEEDDOWNLOAD_FALSE_6, ErrorCode.DECOUPLE_INSTLL_SUCCESS, 15, ErrorCode.COPY_SRCDIR_ERROR, 128, 190, 205, 52, 72, 255, 122, 144, 95, 32, 104, 26, ErrorCode.NEEDDOWNLOAD_FALSE_4, 180, 84, ErrorCode.NEEDDOWNLOAD_8, 34, 100, ErrorCode.TPATCH_BACKUP_NOT_VALID, 115, 18, 64, 8, 195, ErrorCode.TPATCH_INSTALL_SUCCESS, ErrorCode.RENAME_EXCEPTION, 161, ErrorCode.NEEDDOWNLOAD_2, 61, Constants.ERR_PUBLISH_STREAM_CDN_ERROR, 0, 207, 43, 118, 130, ErrorCode.COPY_TMPDIR_ERROR, 27, 181, ErrorCode.NEEDDOWNLOAD_FALSE_5, 106, 80, 69, 243, 48, ErrorCode.DECOUPLE_TPATCH_FAIL, 63, 85, 162, ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS, 101, 186, 47, 192, ErrorCode.UNLZMA_FAIURE, 28, 253, 77, ErrorCode.NEEDDOWNLOAD_7, 117, 6, TsExtractor.TS_STREAM_TYPE_DTS, 178, ErrorCode.RENAME_SUCCESS, 14, 31, 98, 212, ErrorCode.STARTDOWNLOAD_9, 150, 249, 197, 37, 89, 132, 114, 57, 76, 94, 120, 56, ErrorCode.NEEDDOWNLOAD_1, ErrorCode.DEXOPT_EXCEPTION, 165, ErrorCode.DEXOAT_EXCEPTION, 97, 179, 33, Constants.ERR_PUBLISH_STREAM_FORMAT_NOT_SUPPORTED, 30, 67, 199, 252, 4, 81, Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED, 109, 13, 250, ErrorCode.EXCEED_LZMA_RETRY_NUM, 126, 36, 59, ErrorCode.NEEDDOWNLOAD_FALSE_1, 206, 17, ErrorCode.NEEDDOWNLOAD_4, 78, 183, ErrorCode.DECOUPLE_INCURUPDATE_FAIL, 60, 129, 148, 247, 185, 19, 44, 211, ErrorCode.RENAME_FAIL, 110, 196, 3, 86, 68, 127, ErrorCode.STARTDOWNLOAD_10, 42, 187, 193, 83, ErrorCode.COPY_INSTALL_SUCCESS, 11, 157, 108, 49, 116, 246, 70, ErrorCode.NEEDDOWNLOAD_FALSE_2, 137, 20, 225, 22, 58, 105, 9, 112, 182, 208, ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, 204, 66, Constants.ERR_PUBLISH_STREAM_NUM_REACH_LIMIT, 164, 40, 92, 248, 134};
    private long[] _K;
    private long[] _L;
    private short[] _bitCount;
    private long[] _block;
    private byte[] _buffer;
    private int _bufferPos;
    private long[] _hash;
    private final long[] _rc;
    private long[] _state;

    static {
        EIGHT[31] = (short) 8;
    }

    public WhirlpoolDigest() {
        this._rc = new long[11];
        this._buffer = new byte[64];
        this._bufferPos = 0;
        this._bitCount = new short[32];
        this._hash = new long[8];
        this._K = new long[8];
        this._L = new long[8];
        this._block = new long[8];
        this._state = new long[8];
        for (int i = 0; i < 256; i++) {
            int i2 = SBOX[i];
            int maskWithReductionPolynomial = maskWithReductionPolynomial(i2 << 1);
            int maskWithReductionPolynomial2 = maskWithReductionPolynomial(maskWithReductionPolynomial << 1);
            int i3 = maskWithReductionPolynomial2 ^ i2;
            int maskWithReductionPolynomial3 = maskWithReductionPolynomial(maskWithReductionPolynomial2 << 1);
            int i4 = maskWithReductionPolynomial3 ^ i2;
            int i5 = i2;
            C0[i] = packIntoLong(i2, i5, maskWithReductionPolynomial2, i2, maskWithReductionPolynomial3, i3, maskWithReductionPolynomial, i4);
            int i6 = i2;
            C1[i] = packIntoLong(i4, i5, i6, maskWithReductionPolynomial2, i2, maskWithReductionPolynomial3, i3, maskWithReductionPolynomial);
            int i7 = i2;
            C2[i] = packIntoLong(maskWithReductionPolynomial, i4, i6, i7, maskWithReductionPolynomial2, i2, maskWithReductionPolynomial3, i3);
            int i8 = i2;
            C3[i] = packIntoLong(i3, maskWithReductionPolynomial, i4, i7, i8, maskWithReductionPolynomial2, i2, maskWithReductionPolynomial3);
            int i9 = i2;
            C4[i] = packIntoLong(maskWithReductionPolynomial3, i3, maskWithReductionPolynomial, i4, i8, i9, maskWithReductionPolynomial2, i2);
            int i10 = i2;
            C5[i] = packIntoLong(i2, maskWithReductionPolynomial3, i3, maskWithReductionPolynomial, i4, i9, i10, maskWithReductionPolynomial2);
            int i11 = i2;
            C6[i] = packIntoLong(maskWithReductionPolynomial2, i2, maskWithReductionPolynomial3, i3, maskWithReductionPolynomial, i4, i10, i11);
            C7[i] = packIntoLong(i2, maskWithReductionPolynomial2, i2, maskWithReductionPolynomial3, i3, maskWithReductionPolynomial, i4, i11);
        }
        r9._rc[0] = 0;
        for (int i12 = 1; i12 <= 10; i12++) {
            int i13 = (i12 - 1) * 8;
            r9._rc[i12] = (((((((C0[i13] & -72057594037927936L) ^ (C1[i13 + 1] & 71776119061217280L)) ^ (C2[i13 + 2] & 280375465082880L)) ^ (C3[i13 + 3] & 1095216660480L)) ^ (C4[i13 + 4] & 4278190080L)) ^ (C5[i13 + 5] & 16711680)) ^ (C6[i13 + 6] & 65280)) ^ (C7[i13 + 7] & 255);
        }
    }

    public WhirlpoolDigest(WhirlpoolDigest whirlpoolDigest) {
        this._rc = new long[11];
        this._buffer = new byte[64];
        this._bufferPos = 0;
        this._bitCount = new short[32];
        this._hash = new long[8];
        this._K = new long[8];
        this._L = new long[8];
        this._block = new long[8];
        this._state = new long[8];
        reset(whirlpoolDigest);
    }

    private long bytesToLongFromBuffer(byte[] bArr, int i) {
        return (((long) bArr[i + 7]) & 255) | ((((((((((long) bArr[i + 0]) & 255) << 56) | ((((long) bArr[i + 1]) & 255) << 48)) | ((((long) bArr[i + 2]) & 255) << 40)) | ((((long) bArr[i + 3]) & 255) << 32)) | ((((long) bArr[i + 4]) & 255) << 24)) | ((((long) bArr[i + 5]) & 255) << 16)) | ((((long) bArr[i + 6]) & 255) << 8));
    }

    private void convertLongToByteArray(long j, byte[] bArr, int i) {
        for (int i2 = 0; i2 < 8; i2++) {
            bArr[i + i2] = (byte) ((int) ((j >> (56 - (i2 * 8))) & 255));
        }
    }

    private byte[] copyBitLength() {
        byte[] bArr = new byte[32];
        for (int i = 0; i < bArr.length; i++) {
            bArr[i] = (byte) (this._bitCount[i] & 255);
        }
        return bArr;
    }

    private void finish() {
        Object copyBitLength = copyBitLength();
        byte[] bArr = this._buffer;
        int i = this._bufferPos;
        this._bufferPos = i + 1;
        bArr[i] = (byte) (bArr[i] | 128);
        if (this._bufferPos == bArr.length) {
            processFilledBuffer(bArr, 0);
        }
        if (this._bufferPos > 32) {
            while (this._bufferPos != 0) {
                update((byte) 0);
            }
        }
        while (this._bufferPos <= 32) {
            update((byte) 0);
        }
        System.arraycopy(copyBitLength, 0, this._buffer, 32, copyBitLength.length);
        processFilledBuffer(this._buffer, 0);
    }

    private void increment() {
        int i = 0;
        for (int length = this._bitCount.length - 1; length >= 0; length--) {
            short[] sArr = this._bitCount;
            int i2 = ((sArr[length] & 255) + EIGHT[length]) + i;
            i = i2 >>> 8;
            sArr[length] = (short) (i2 & 255);
        }
    }

    private int maskWithReductionPolynomial(int i) {
        return ((long) i) >= 256 ? i ^ REDUCTION_POLYNOMIAL : i;
    }

    private long packIntoLong(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        return (((((((((long) i2) << 48) ^ (((long) i) << 56)) ^ (((long) i3) << 40)) ^ (((long) i4) << 32)) ^ (((long) i5) << 24)) ^ (((long) i6) << 16)) ^ (((long) i7) << 8)) ^ ((long) i8);
    }

    private void processFilledBuffer(byte[] bArr, int i) {
        for (i = 0; i < this._state.length; i++) {
            this._block[i] = bytesToLongFromBuffer(this._buffer, i * 8);
        }
        processBlock();
        this._bufferPos = 0;
        Arrays.fill(this._buffer, (byte) 0);
    }

    public Memoable copy() {
        return new WhirlpoolDigest(this);
    }

    public int doFinal(byte[] bArr, int i) {
        finish();
        for (int i2 = 0; i2 < 8; i2++) {
            convertLongToByteArray(this._hash[i2], bArr, (i2 * 8) + i);
        }
        reset();
        return getDigestSize();
    }

    public String getAlgorithmName() {
        return "Whirlpool";
    }

    public int getByteLength() {
        return 64;
    }

    public int getDigestSize() {
        return 64;
    }

    protected void processBlock() {
        int i;
        WhirlpoolDigest whirlpoolDigest = this;
        for (i = 0; i < 8; i++) {
            long[] jArr = whirlpoolDigest._state;
            long j = whirlpoolDigest._block[i];
            long[] jArr2 = whirlpoolDigest._K;
            long j2 = whirlpoolDigest._hash[i];
            jArr2[i] = j2;
            jArr[i] = j ^ j2;
        }
        i = 1;
        while (i <= 10) {
            int i2;
            int i3 = 0;
            while (i3 < 8) {
                long[] jArr3 = whirlpoolDigest._L;
                jArr3[i3] = 0;
                long j3 = jArr3[i3];
                long[] jArr4 = C0;
                long[] jArr5 = whirlpoolDigest._K;
                i2 = i;
                jArr3[i3] = jArr4[((int) (jArr5[(i3 + 0) & 7] >>> 56)) & 255] ^ j3;
                jArr3[i3] = jArr3[i3] ^ C1[((int) (jArr5[(i3 - 1) & 7] >>> 48)) & 255];
                jArr3[i3] = jArr3[i3] ^ C2[((int) (jArr5[(i3 - 2) & 7] >>> 40)) & 255];
                jArr3[i3] = jArr3[i3] ^ C3[((int) (jArr5[(i3 - 3) & 7] >>> 32)) & 255];
                jArr3[i3] = jArr3[i3] ^ C4[((int) (jArr5[(i3 - 4) & 7] >>> 24)) & 255];
                jArr3[i3] = jArr3[i3] ^ C5[((int) (jArr5[(i3 - 5) & 7] >>> 16)) & 255];
                jArr3[i3] = jArr3[i3] ^ C6[((int) (jArr5[(i3 - 6) & 7] >>> 8)) & 255];
                jArr3[i3] = jArr3[i3] ^ C7[((int) jArr5[(i3 - 7) & 7]) & 255];
                i3++;
                i = i2;
            }
            i2 = i;
            Object obj = whirlpoolDigest._L;
            Object obj2 = whirlpoolDigest._K;
            System.arraycopy(obj, 0, obj2, 0, obj2.length);
            long[] jArr6 = whirlpoolDigest._K;
            jArr6[0] = jArr6[0] ^ whirlpoolDigest._rc[i2];
            for (int i4 = 0; i4 < 8; i4++) {
                long[] jArr7 = whirlpoolDigest._L;
                jArr7[i4] = whirlpoolDigest._K[i4];
                long j4 = jArr7[i4];
                jArr2 = C0;
                long[] jArr8 = whirlpoolDigest._state;
                jArr7[i4] = j4 ^ jArr2[((int) (jArr8[(i4 + 0) & 7] >>> 56)) & 255];
                jArr7[i4] = jArr7[i4] ^ C1[((int) (jArr8[(i4 - 1) & 7] >>> 48)) & 255];
                jArr7[i4] = jArr7[i4] ^ C2[((int) (jArr8[(i4 - 2) & 7] >>> 40)) & 255];
                jArr7[i4] = jArr7[i4] ^ C3[((int) (jArr8[(i4 - 3) & 7] >>> 32)) & 255];
                jArr7[i4] = jArr7[i4] ^ C4[((int) (jArr8[(i4 - 4) & 7] >>> 24)) & 255];
                jArr7[i4] = jArr7[i4] ^ C5[((int) (jArr8[(i4 - 5) & 7] >>> 16)) & 255];
                jArr7[i4] = jArr7[i4] ^ C6[((int) (jArr8[(i4 - 6) & 7] >>> 8)) & 255];
                jArr7[i4] = jArr7[i4] ^ C7[((int) jArr8[(i4 - 7) & 7]) & 255];
            }
            obj = whirlpoolDigest._L;
            obj2 = whirlpoolDigest._state;
            System.arraycopy(obj, 0, obj2, 0, obj2.length);
            i = i2 + 1;
        }
        for (int i5 = 0; i5 < 8; i5++) {
            jArr6 = whirlpoolDigest._hash;
            jArr6[i5] = jArr6[i5] ^ (whirlpoolDigest._state[i5] ^ whirlpoolDigest._block[i5]);
        }
    }

    public void reset() {
        this._bufferPos = 0;
        Arrays.fill(this._bitCount, (short) 0);
        Arrays.fill(this._buffer, (byte) 0);
        Arrays.fill(this._hash, 0);
        Arrays.fill(this._K, 0);
        Arrays.fill(this._L, 0);
        Arrays.fill(this._block, 0);
        Arrays.fill(this._state, 0);
    }

    public void reset(Memoable memoable) {
        WhirlpoolDigest whirlpoolDigest = (WhirlpoolDigest) memoable;
        Object obj = whirlpoolDigest._rc;
        Object obj2 = this._rc;
        System.arraycopy(obj, 0, obj2, 0, obj2.length);
        obj = whirlpoolDigest._buffer;
        obj2 = this._buffer;
        System.arraycopy(obj, 0, obj2, 0, obj2.length);
        this._bufferPos = whirlpoolDigest._bufferPos;
        obj = whirlpoolDigest._bitCount;
        obj2 = this._bitCount;
        System.arraycopy(obj, 0, obj2, 0, obj2.length);
        obj = whirlpoolDigest._hash;
        obj2 = this._hash;
        System.arraycopy(obj, 0, obj2, 0, obj2.length);
        obj = whirlpoolDigest._K;
        obj2 = this._K;
        System.arraycopy(obj, 0, obj2, 0, obj2.length);
        obj = whirlpoolDigest._L;
        obj2 = this._L;
        System.arraycopy(obj, 0, obj2, 0, obj2.length);
        obj = whirlpoolDigest._block;
        obj2 = this._block;
        System.arraycopy(obj, 0, obj2, 0, obj2.length);
        Object obj3 = whirlpoolDigest._state;
        obj = this._state;
        System.arraycopy(obj3, 0, obj, 0, obj.length);
    }

    public void update(byte b) {
        byte[] bArr = this._buffer;
        int i = this._bufferPos;
        bArr[i] = b;
        this._bufferPos = i + 1;
        if (this._bufferPos == bArr.length) {
            processFilledBuffer(bArr, 0);
        }
        increment();
    }

    public void update(byte[] bArr, int i, int i2) {
        while (i2 > 0) {
            update(bArr[i]);
            i++;
            i2--;
        }
    }
}
