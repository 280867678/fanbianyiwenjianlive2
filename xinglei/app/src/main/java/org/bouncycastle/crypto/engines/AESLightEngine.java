package org.bouncycastle.crypto.engines;

import com.amazonaws.services.s3.internal.crypto.JceEncryptionConstants;
import com.facebook.stetho.dumpapp.Framer;
import com.tencent.smtt.sdk.TbsListener;
import io.agora.rtc.Constants;
import java.lang.reflect.Array;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import okio.Utf8;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.math.ec.Tnaf;
import org.bouncycastle.util.Pack;
import org.eclipse.jetty.http.HttpTokens;

/* loaded from: classes3.dex */
public class AESLightEngine implements BlockCipher {
    private static final int BLOCK_SIZE = 16;
    private static final int m1 = -2139062144;
    private static final int m2 = 2139062143;
    private static final int m3 = 27;
    private static final int m4 = -1061109568;
    private static final int m5 = 1061109567;
    private int C0;
    private int C1;
    private int C2;
    private int C3;
    private int ROUNDS;
    private int[][] WorkingKey = null;
    private boolean forEncryption;
    private static final byte[] S = {99, 124, 119, 123, -14, 107, 111, -59, TarConstants.LF_NORMAL, 1, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, 43, -2, -41, -85, 118, -54, -126, -55, 125, -6, 89, 71, -16, -83, -44, -94, -81, -100, -92, 114, -64, -73, -3, -109, 38, TarConstants.LF_FIFO, Utf8.REPLACEMENT_BYTE, -9, -52, TarConstants.LF_BLK, -91, -27, -15, 113, -40, 49, 21, 4, -57, 35, -61, 24, -106, 5, -102, 7, 18, ByteCompanionObject.MIN_VALUE, -30, -21, 39, -78, 117, 9, -125, 44, 26, 27, 110, 90, -96, 82, HttpTokens.SEMI_COLON, -42, -77, 41, -29, 47, -124, TarConstants.LF_GNUTYPE_SPARSE, -47, 0, -19, HttpTokens.SPACE, -4, -79, 91, 106, -53, -66, 57, 74, TarConstants.LF_GNUTYPE_LONGNAME, TarConstants.LF_PAX_EXTENDED_HEADER_UC, -49, -48, -17, -86, -5, 67, 77, TarConstants.LF_CHR, -123, 69, -7, 2, ByteCompanionObject.MAX_VALUE, 80, 60, -97, -88, 81, -93, 64, -113, -110, -99, 56, -11, PSSSigner.TRAILER_IMPLICIT, -74, -38, Framer.ENTER_FRAME_PREFIX, Tnaf.POW_2_WIDTH, -1, -13, -46, -51, 12, 19, -20, Framer.STDIN_REQUEST_FRAME_PREFIX, -105, 68, 23, -60, -89, 126, 61, 100, 93, 25, 115, 96, -127, 79, -36, 34, 42, -112, -120, 70, -18, -72, 20, -34, 94, 11, -37, -32, 50, HttpTokens.COLON, 10, 73, 6, 36, 92, -62, -45, -84, 98, -111, -107, -28, 121, -25, -56, TarConstants.LF_CONTIG, 109, -115, -43, 78, -87, 108, 86, -12, -22, 101, 122, -82, 8, -70, 120, 37, 46, 28, -90, -76, -58, -24, -35, 116, 31, TarConstants.LF_GNUTYPE_LONGLINK, -67, -117, -118, 112, 62, -75, 102, 72, 3, -10, 14, 97, TarConstants.LF_DIR, 87, -71, -122, -63, 29, -98, -31, -8, -104, 17, 105, -39, -114, -108, -101, 30, -121, -23, -50, 85, 40, -33, -116, -95, -119, HttpTokens.CARRIAGE_RETURN, -65, -26, 66, 104, 65, -103, Framer.STDIN_FRAME_PREFIX, 15, -80, 84, -69, 22};
    private static final byte[] Si = {82, 9, 106, -43, TarConstants.LF_NORMAL, TarConstants.LF_FIFO, -91, 56, -65, 64, -93, -98, -127, -13, -41, -5, 124, -29, 57, -126, -101, 47, -1, -121, TarConstants.LF_BLK, -114, 67, 68, -60, -34, -23, -53, 84, 123, -108, 50, -90, -62, 35, 61, -18, TarConstants.LF_GNUTYPE_LONGNAME, -107, 11, 66, -6, -61, 78, 8, 46, -95, 102, 40, -39, 36, -78, 118, 91, -94, 73, 109, -117, -47, 37, 114, -8, -10, 100, -122, 104, -104, 22, -44, -92, 92, -52, 93, 101, -74, -110, 108, 112, 72, 80, -3, -19, -71, -38, 94, 21, 70, 87, -89, -115, -99, -124, -112, -40, -85, 0, -116, PSSSigner.TRAILER_IMPLICIT, -45, 10, -9, -28, TarConstants.LF_PAX_EXTENDED_HEADER_UC, 5, -72, -77, 69, 6, -48, 44, 30, -113, -54, Utf8.REPLACEMENT_BYTE, 15, 2, -63, -81, -67, 3, 1, 19, -118, 107, HttpTokens.COLON, -111, 17, 65, 79, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, -36, -22, -105, -14, -49, -50, -16, -76, -26, 115, -106, -84, 116, 34, -25, -83, TarConstants.LF_DIR, -123, -30, -7, TarConstants.LF_CONTIG, -24, 28, 117, -33, 110, 71, -15, 26, 113, 29, 41, -59, -119, 111, -73, 98, 14, -86, 24, -66, 27, -4, 86, 62, TarConstants.LF_GNUTYPE_LONGLINK, -58, -46, 121, HttpTokens.SPACE, -102, -37, -64, -2, 120, -51, 90, -12, 31, -35, -88, TarConstants.LF_CHR, -120, 7, -57, 49, -79, 18, Tnaf.POW_2_WIDTH, 89, 39, ByteCompanionObject.MIN_VALUE, -20, Framer.STDIN_REQUEST_FRAME_PREFIX, 96, 81, ByteCompanionObject.MAX_VALUE, -87, 25, -75, 74, HttpTokens.CARRIAGE_RETURN, Framer.STDIN_FRAME_PREFIX, -27, 122, -97, -109, -55, -100, -17, -96, -32, HttpTokens.SEMI_COLON, 77, -82, 42, -11, -80, -56, -21, -69, 60, -125, TarConstants.LF_GNUTYPE_SPARSE, -103, 97, 23, 43, 4, 126, -70, 119, -42, 38, -31, 105, 20, 99, 85, Framer.ENTER_FRAME_PREFIX, 12, 125};
    private static final int[] rcon = {1, 2, 4, 8, 16, 32, 64, 128, 27, 54, 108, 216, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1, 77, Constants.ERR_PUBLISH_STREAM_INTERNAL_SERVER_ERROR, 47, 94, 188, 99, 198, Constants.ERR_PUBLISH_STREAM_CDN_ERROR, 53, 106, 212, 179, 125, 250, TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL, 197, TbsListener.ErrorCode.NEEDDOWNLOAD_6};

    private static int FFmulX(int i) {
        return (((i & m1) >>> 7) * 27) ^ ((m2 & i) << 1);
    }

    private static int FFmulX2(int i) {
        int i2 = i & m4;
        int i3 = i2 ^ (i2 >>> 1);
        return (i3 >>> 5) ^ (((m5 & i) << 2) ^ (i3 >>> 2));
    }

    private void decryptBlock(int[][] iArr) {
        int i = this.C0;
        int i2 = this.ROUNDS;
        int i3 = i ^ iArr[i2][0];
        int i4 = this.C1 ^ iArr[i2][1];
        int i5 = this.C2 ^ iArr[i2][2];
        int i6 = i2 - 1;
        int i7 = iArr[i2][3] ^ this.C3;
        while (true) {
            byte[] bArr = Si;
            int i8 = i3 & 255;
            if (i6 > 1) {
                int inv_mcol = inv_mcol((bArr[(i4 >> 24) & 255] << 24) ^ (((bArr[i8] & UByte.MAX_VALUE) ^ ((bArr[(i7 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(i5 >> 16) & 255] & UByte.MAX_VALUE) << 16))) ^ iArr[i6][0];
                byte[] bArr2 = Si;
                int inv_mcol2 = inv_mcol((bArr2[(i5 >> 24) & 255] << 24) ^ (((bArr2[i4 & 255] & UByte.MAX_VALUE) ^ ((bArr2[(i3 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr2[(i7 >> 16) & 255] & UByte.MAX_VALUE) << 16))) ^ iArr[i6][1];
                byte[] bArr3 = Si;
                int inv_mcol3 = inv_mcol((bArr3[(i7 >> 24) & 255] << 24) ^ (((bArr3[i5 & 255] & UByte.MAX_VALUE) ^ ((bArr3[(i4 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr3[(i3 >> 16) & 255] & UByte.MAX_VALUE) << 16))) ^ iArr[i6][2];
                byte[] bArr4 = Si;
                int i9 = i6 - 1;
                int inv_mcol4 = inv_mcol((bArr4[(i3 >> 24) & 255] << 24) ^ (((bArr4[i7 & 255] & UByte.MAX_VALUE) ^ ((bArr4[(i5 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr4[(i4 >> 16) & 255] & UByte.MAX_VALUE) << 16))) ^ iArr[i6][3];
                byte[] bArr5 = Si;
                i3 = inv_mcol((bArr5[(inv_mcol2 >> 24) & 255] << 24) ^ (((bArr5[inv_mcol & 255] & UByte.MAX_VALUE) ^ ((bArr5[(inv_mcol4 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr5[(inv_mcol3 >> 16) & 255] & UByte.MAX_VALUE) << 16))) ^ iArr[i9][0];
                byte[] bArr6 = Si;
                i4 = inv_mcol((bArr6[(inv_mcol3 >> 24) & 255] << 24) ^ (((bArr6[inv_mcol2 & 255] & UByte.MAX_VALUE) ^ ((bArr6[(inv_mcol >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr6[(inv_mcol4 >> 16) & 255] & UByte.MAX_VALUE) << 16))) ^ iArr[i9][1];
                byte[] bArr7 = Si;
                i5 = inv_mcol((bArr7[(inv_mcol4 >> 24) & 255] << 24) ^ (((bArr7[inv_mcol3 & 255] & UByte.MAX_VALUE) ^ ((bArr7[(inv_mcol2 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr7[(inv_mcol >> 16) & 255] & UByte.MAX_VALUE) << 16))) ^ iArr[i9][2];
                byte[] bArr8 = Si;
                i6 = i9 - 1;
                i7 = iArr[i9][3] ^ inv_mcol((((bArr8[inv_mcol4 & 255] & UByte.MAX_VALUE) ^ ((bArr8[(inv_mcol3 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr8[(inv_mcol2 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr8[(inv_mcol >> 24) & 255] << 24));
            } else {
                int inv_mcol5 = inv_mcol((bArr[(i4 >> 24) & 255] << 24) ^ (((bArr[i8] & UByte.MAX_VALUE) ^ ((bArr[(i7 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(i5 >> 16) & 255] & UByte.MAX_VALUE) << 16))) ^ iArr[i6][0];
                byte[] bArr9 = Si;
                int inv_mcol6 = inv_mcol((bArr9[(i5 >> 24) & 255] << 24) ^ (((bArr9[i4 & 255] & UByte.MAX_VALUE) ^ ((bArr9[(i3 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr9[(i7 >> 16) & 255] & UByte.MAX_VALUE) << 16))) ^ iArr[i6][1];
                byte[] bArr10 = Si;
                int inv_mcol7 = inv_mcol((bArr10[(i7 >> 24) & 255] << 24) ^ (((bArr10[i5 & 255] & UByte.MAX_VALUE) ^ ((bArr10[(i4 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr10[(i3 >> 16) & 255] & UByte.MAX_VALUE) << 16))) ^ iArr[i6][2];
                byte[] bArr11 = Si;
                int inv_mcol8 = inv_mcol((bArr11[(i3 >> 24) & 255] << 24) ^ (((bArr11[i7 & 255] & UByte.MAX_VALUE) ^ ((bArr11[(i5 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr11[(i4 >> 16) & 255] & UByte.MAX_VALUE) << 16))) ^ iArr[i6][3];
                byte[] bArr12 = Si;
                this.C0 = ((((bArr12[inv_mcol5 & 255] & UByte.MAX_VALUE) ^ ((bArr12[(inv_mcol8 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr12[(inv_mcol7 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr12[(inv_mcol6 >> 24) & 255] << 24)) ^ iArr[0][0];
                this.C1 = ((((bArr12[inv_mcol6 & 255] & UByte.MAX_VALUE) ^ ((bArr12[(inv_mcol5 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr12[(inv_mcol8 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr12[(inv_mcol7 >> 24) & 255] << 24)) ^ iArr[0][1];
                this.C2 = ((((bArr12[inv_mcol7 & 255] & UByte.MAX_VALUE) ^ ((bArr12[(inv_mcol6 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr12[(inv_mcol5 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr12[(inv_mcol8 >> 24) & 255] << 24)) ^ iArr[0][2];
                this.C3 = iArr[0][3] ^ ((((bArr12[inv_mcol8 & 255] & UByte.MAX_VALUE) ^ ((bArr12[(inv_mcol7 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr12[(inv_mcol6 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr12[(inv_mcol5 >> 24) & 255] << 24));
                return;
            }
        }
    }

    private void encryptBlock(int[][] iArr) {
        int i = this.C0 ^ iArr[0][0];
        int i2 = this.C1 ^ iArr[0][1];
        int i3 = this.C2 ^ iArr[0][2];
        int i4 = this.C3 ^ iArr[0][3];
        int i5 = 1;
        while (i5 < this.ROUNDS - 1) {
            byte[] bArr = S;
            int mcol = mcol((bArr[(i4 >> 24) & 255] << 24) ^ (((bArr[i & 255] & UByte.MAX_VALUE) ^ ((bArr[(i2 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr[(i3 >> 16) & 255] & UByte.MAX_VALUE) << 16))) ^ iArr[i5][0];
            byte[] bArr2 = S;
            int mcol2 = mcol((bArr2[(i >> 24) & 255] << 24) ^ (((bArr2[i2 & 255] & UByte.MAX_VALUE) ^ ((bArr2[(i3 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr2[(i4 >> 16) & 255] & UByte.MAX_VALUE) << 16))) ^ iArr[i5][1];
            byte[] bArr3 = S;
            int mcol3 = mcol((bArr3[(i2 >> 24) & 255] << 24) ^ (((bArr3[i3 & 255] & UByte.MAX_VALUE) ^ ((bArr3[(i4 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr3[(i >> 16) & 255] & UByte.MAX_VALUE) << 16))) ^ iArr[i5][2];
            byte[] bArr4 = S;
            int mcol4 = mcol(((((bArr4[(i >> 8) & 255] & UByte.MAX_VALUE) << 8) ^ (bArr4[i4 & 255] & UByte.MAX_VALUE)) ^ ((bArr4[(i2 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr4[(i3 >> 24) & 255] << 24));
            int i6 = i5 + 1;
            int i7 = iArr[i5][3] ^ mcol4;
            byte[] bArr5 = S;
            i = mcol((bArr5[(i7 >> 24) & 255] << 24) ^ (((bArr5[mcol & 255] & UByte.MAX_VALUE) ^ ((bArr5[(mcol2 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr5[(mcol3 >> 16) & 255] & UByte.MAX_VALUE) << 16))) ^ iArr[i6][0];
            byte[] bArr6 = S;
            i2 = mcol((bArr6[(mcol >> 24) & 255] << 24) ^ (((bArr6[mcol2 & 255] & UByte.MAX_VALUE) ^ ((bArr6[(mcol3 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr6[(i7 >> 16) & 255] & UByte.MAX_VALUE) << 16))) ^ iArr[i6][1];
            byte[] bArr7 = S;
            i3 = mcol((bArr7[(mcol2 >> 24) & 255] << 24) ^ (((bArr7[mcol3 & 255] & UByte.MAX_VALUE) ^ ((bArr7[(i7 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr7[(mcol >> 16) & 255] & UByte.MAX_VALUE) << 16))) ^ iArr[i6][2];
            byte[] bArr8 = S;
            int mcol5 = mcol((((bArr8[i7 & 255] & UByte.MAX_VALUE) ^ ((bArr8[(mcol >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr8[(mcol2 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr8[(mcol3 >> 24) & 255] << 24));
            i5 = i6 + 1;
            i4 = mcol5 ^ iArr[i6][3];
        }
        byte[] bArr9 = S;
        int mcol6 = mcol((bArr9[(i4 >> 24) & 255] << 24) ^ (((bArr9[i & 255] & UByte.MAX_VALUE) ^ ((bArr9[(i2 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr9[(i3 >> 16) & 255] & UByte.MAX_VALUE) << 16))) ^ iArr[i5][0];
        byte[] bArr10 = S;
        int mcol7 = mcol((bArr10[(i >> 24) & 255] << 24) ^ (((bArr10[i2 & 255] & UByte.MAX_VALUE) ^ ((bArr10[(i3 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr10[(i4 >> 16) & 255] & UByte.MAX_VALUE) << 16))) ^ iArr[i5][1];
        byte[] bArr11 = S;
        int mcol8 = mcol((bArr11[(i2 >> 24) & 255] << 24) ^ (((bArr11[i3 & 255] & UByte.MAX_VALUE) ^ ((bArr11[(i4 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr11[(i >> 16) & 255] & UByte.MAX_VALUE) << 16))) ^ iArr[i5][2];
        byte[] bArr12 = S;
        int mcol9 = mcol(((((bArr12[(i >> 8) & 255] & UByte.MAX_VALUE) << 8) ^ (bArr12[i4 & 255] & UByte.MAX_VALUE)) ^ ((bArr12[(i2 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr12[(i3 >> 24) & 255] << 24));
        int i8 = i5 + 1;
        int i9 = iArr[i5][3] ^ mcol9;
        byte[] bArr13 = S;
        this.C0 = iArr[i8][0] ^ ((((bArr13[mcol6 & 255] & UByte.MAX_VALUE) ^ ((bArr13[(mcol7 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr13[(mcol8 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr13[(i9 >> 24) & 255] << 24));
        this.C1 = ((((bArr13[mcol7 & 255] & UByte.MAX_VALUE) ^ ((bArr13[(mcol8 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr13[(i9 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr13[(mcol6 >> 24) & 255] << 24)) ^ iArr[i8][1];
        this.C2 = ((((bArr13[mcol8 & 255] & UByte.MAX_VALUE) ^ ((bArr13[(i9 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr13[(mcol6 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr13[(mcol7 >> 24) & 255] << 24)) ^ iArr[i8][2];
        this.C3 = iArr[i8][3] ^ ((((bArr13[i9 & 255] & UByte.MAX_VALUE) ^ ((bArr13[(mcol6 >> 8) & 255] & UByte.MAX_VALUE) << 8)) ^ ((bArr13[(mcol7 >> 16) & 255] & UByte.MAX_VALUE) << 16)) ^ (bArr13[(mcol8 >> 24) & 255] << 24));
    }

    private int[][] generateWorkingKey(byte[] bArr, boolean z) {
        int length = bArr.length;
        if (length < 16 || length > 32 || (length & 7) != 0) {
            throw new IllegalArgumentException("Key length not 128/192/256 bits.");
        }
        int i = length >>> 2;
        this.ROUNDS = i + 6;
        int[][] iArr = (int[][]) Array.newInstance(int.class, this.ROUNDS + 1, 4);
        int i2 = 8;
        if (i == 4) {
            int littleEndianToInt = Pack.littleEndianToInt(bArr, 0);
            iArr[0][0] = littleEndianToInt;
            int littleEndianToInt2 = Pack.littleEndianToInt(bArr, 4);
            iArr[0][1] = littleEndianToInt2;
            int littleEndianToInt3 = Pack.littleEndianToInt(bArr, 8);
            iArr[0][2] = littleEndianToInt3;
            int littleEndianToInt4 = Pack.littleEndianToInt(bArr, 12);
            iArr[0][3] = littleEndianToInt4;
            int i3 = littleEndianToInt2;
            int i4 = littleEndianToInt;
            int i5 = littleEndianToInt4;
            for (int i6 = 1; i6 <= 10; i6++) {
                i4 ^= subWord(shift(i5, 8)) ^ rcon[i6 - 1];
                iArr[i6][0] = i4;
                i3 ^= i4;
                iArr[i6][1] = i3;
                littleEndianToInt3 ^= i3;
                iArr[i6][2] = littleEndianToInt3;
                i5 ^= littleEndianToInt3;
                iArr[i6][3] = i5;
            }
        } else if (i == 6) {
            int littleEndianToInt5 = Pack.littleEndianToInt(bArr, 0);
            iArr[0][0] = littleEndianToInt5;
            int littleEndianToInt6 = Pack.littleEndianToInt(bArr, 4);
            iArr[0][1] = littleEndianToInt6;
            int littleEndianToInt7 = Pack.littleEndianToInt(bArr, 8);
            iArr[0][2] = littleEndianToInt7;
            int littleEndianToInt8 = Pack.littleEndianToInt(bArr, 12);
            iArr[0][3] = littleEndianToInt8;
            int littleEndianToInt9 = Pack.littleEndianToInt(bArr, 16);
            int littleEndianToInt10 = Pack.littleEndianToInt(bArr, 20);
            int i7 = littleEndianToInt5;
            int i8 = littleEndianToInt8;
            int i9 = 1;
            int i10 = 1;
            while (true) {
                iArr[i10][0] = littleEndianToInt9;
                iArr[i10][1] = littleEndianToInt10;
                int subWord = subWord(shift(littleEndianToInt10, 8)) ^ i9;
                int i11 = i9 << 1;
                int i12 = i7 ^ subWord;
                iArr[i10][2] = i12;
                int i13 = littleEndianToInt6 ^ i12;
                iArr[i10][3] = i13;
                int i14 = littleEndianToInt7 ^ i13;
                int i15 = i10 + 1;
                iArr[i15][0] = i14;
                int i16 = i8 ^ i14;
                iArr[i15][1] = i16;
                int i17 = littleEndianToInt9 ^ i16;
                iArr[i15][2] = i17;
                int i18 = littleEndianToInt10 ^ i17;
                iArr[i15][3] = i18;
                int subWord2 = subWord(shift(i18, 8)) ^ i11;
                i9 = i11 << 1;
                i7 = i12 ^ subWord2;
                int i19 = i10 + 2;
                iArr[i19][0] = i7;
                littleEndianToInt6 = i13 ^ i7;
                iArr[i19][1] = littleEndianToInt6;
                littleEndianToInt7 = i14 ^ littleEndianToInt6;
                iArr[i19][2] = littleEndianToInt7;
                i8 = i16 ^ littleEndianToInt7;
                iArr[i19][3] = i8;
                i10 += 3;
                if (i10 >= 13) {
                    break;
                }
                littleEndianToInt9 = i17 ^ i8;
                littleEndianToInt10 = i18 ^ littleEndianToInt9;
            }
        } else if (i == 8) {
            int littleEndianToInt11 = Pack.littleEndianToInt(bArr, 0);
            iArr[0][0] = littleEndianToInt11;
            int littleEndianToInt12 = Pack.littleEndianToInt(bArr, 4);
            iArr[0][1] = littleEndianToInt12;
            int littleEndianToInt13 = Pack.littleEndianToInt(bArr, 8);
            iArr[0][2] = littleEndianToInt13;
            int littleEndianToInt14 = Pack.littleEndianToInt(bArr, 12);
            iArr[0][3] = littleEndianToInt14;
            int littleEndianToInt15 = Pack.littleEndianToInt(bArr, 16);
            iArr[1][0] = littleEndianToInt15;
            int littleEndianToInt16 = Pack.littleEndianToInt(bArr, 20);
            iArr[1][1] = littleEndianToInt16;
            int littleEndianToInt17 = Pack.littleEndianToInt(bArr, 24);
            iArr[1][2] = littleEndianToInt17;
            int littleEndianToInt18 = Pack.littleEndianToInt(bArr, 28);
            iArr[1][3] = littleEndianToInt18;
            int i20 = littleEndianToInt17;
            int i21 = 2;
            int i22 = littleEndianToInt16;
            int i23 = littleEndianToInt15;
            int i24 = littleEndianToInt11;
            int i25 = 1;
            while (true) {
                int subWord3 = subWord(shift(littleEndianToInt18, i2)) ^ i25;
                i25 <<= 1;
                i24 ^= subWord3;
                iArr[i21][0] = i24;
                littleEndianToInt12 ^= i24;
                iArr[i21][1] = littleEndianToInt12;
                littleEndianToInt13 ^= littleEndianToInt12;
                iArr[i21][2] = littleEndianToInt13;
                littleEndianToInt14 ^= littleEndianToInt13;
                iArr[i21][3] = littleEndianToInt14;
                int i26 = i21 + 1;
                if (i26 >= 15) {
                    break;
                }
                i23 ^= subWord(littleEndianToInt14);
                iArr[i26][0] = i23;
                i22 ^= i23;
                iArr[i26][1] = i22;
                i20 ^= i22;
                iArr[i26][2] = i20;
                littleEndianToInt18 ^= i20;
                iArr[i26][3] = littleEndianToInt18;
                i21 = i26 + 1;
                i2 = 8;
            }
        } else {
            throw new IllegalStateException("Should never get here");
        }
        if (!z) {
            for (int i27 = 1; i27 < this.ROUNDS; i27++) {
                for (int i28 = 0; i28 < 4; i28++) {
                    iArr[i27][i28] = inv_mcol(iArr[i27][i28]);
                }
            }
        }
        return iArr;
    }

    private static int inv_mcol(int i) {
        int shift = shift(i, 8) ^ i;
        int FFmulX = i ^ FFmulX(shift);
        int FFmulX2 = shift ^ FFmulX2(FFmulX);
        return FFmulX ^ (FFmulX2 ^ shift(FFmulX2, 16));
    }

    private static int mcol(int i) {
        int shift = shift(i, 8);
        int i2 = i ^ shift;
        return FFmulX(i2) ^ (shift ^ shift(i2, 16));
    }

    private void packBlock(byte[] bArr, int i) {
        int i2 = i + 1;
        int i3 = this.C0;
        bArr[i] = (byte) i3;
        int i4 = i2 + 1;
        bArr[i2] = (byte) (i3 >> 8);
        int i5 = i4 + 1;
        bArr[i4] = (byte) (i3 >> 16);
        int i6 = i5 + 1;
        bArr[i5] = (byte) (i3 >> 24);
        int i7 = i6 + 1;
        int i8 = this.C1;
        bArr[i6] = (byte) i8;
        int i9 = i7 + 1;
        bArr[i7] = (byte) (i8 >> 8);
        int i10 = i9 + 1;
        bArr[i9] = (byte) (i8 >> 16);
        int i11 = i10 + 1;
        bArr[i10] = (byte) (i8 >> 24);
        int i12 = i11 + 1;
        int i13 = this.C2;
        bArr[i11] = (byte) i13;
        int i14 = i12 + 1;
        bArr[i12] = (byte) (i13 >> 8);
        int i15 = i14 + 1;
        bArr[i14] = (byte) (i13 >> 16);
        int i16 = i15 + 1;
        bArr[i15] = (byte) (i13 >> 24);
        int i17 = i16 + 1;
        int i18 = this.C3;
        bArr[i16] = (byte) i18;
        int i19 = i17 + 1;
        bArr[i17] = (byte) (i18 >> 8);
        bArr[i19] = (byte) (i18 >> 16);
        bArr[i19 + 1] = (byte) (i18 >> 24);
    }

    private static int shift(int i, int i2) {
        return (i << (-i2)) | (i >>> i2);
    }

    private static int subWord(int i) {
        byte[] bArr = S;
        return (bArr[(i >> 24) & 255] << 24) | (bArr[i & 255] & UByte.MAX_VALUE) | ((bArr[(i >> 8) & 255] & UByte.MAX_VALUE) << 8) | ((bArr[(i >> 16) & 255] & UByte.MAX_VALUE) << 16);
    }

    private void unpackBlock(byte[] bArr, int i) {
        int i2 = i + 1;
        this.C0 = bArr[i] & UByte.MAX_VALUE;
        int i3 = i2 + 1;
        this.C0 |= (bArr[i2] & UByte.MAX_VALUE) << 8;
        int i4 = i3 + 1;
        this.C0 |= (bArr[i3] & UByte.MAX_VALUE) << 16;
        int i5 = i4 + 1;
        this.C0 |= bArr[i4] << 24;
        int i6 = i5 + 1;
        this.C1 = bArr[i5] & UByte.MAX_VALUE;
        int i7 = i6 + 1;
        this.C1 = ((bArr[i6] & UByte.MAX_VALUE) << 8) | this.C1;
        int i8 = i7 + 1;
        this.C1 |= (bArr[i7] & UByte.MAX_VALUE) << 16;
        int i9 = i8 + 1;
        this.C1 |= bArr[i8] << 24;
        int i10 = i9 + 1;
        this.C2 = bArr[i9] & UByte.MAX_VALUE;
        int i11 = i10 + 1;
        this.C2 = ((bArr[i10] & UByte.MAX_VALUE) << 8) | this.C2;
        int i12 = i11 + 1;
        this.C2 |= (bArr[i11] & UByte.MAX_VALUE) << 16;
        int i13 = i12 + 1;
        this.C2 |= bArr[i12] << 24;
        int i14 = i13 + 1;
        this.C3 = bArr[i13] & UByte.MAX_VALUE;
        int i15 = i14 + 1;
        this.C3 = ((bArr[i14] & UByte.MAX_VALUE) << 8) | this.C3;
        this.C3 |= (bArr[i15] & UByte.MAX_VALUE) << 16;
        this.C3 = (bArr[i15 + 1] << 24) | this.C3;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 16;
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            this.WorkingKey = generateWorkingKey(((KeyParameter) cipherParameters).getKey(), z);
            this.forEncryption = z;
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to AES init - " + cipherParameters.getClass().getName());
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        if (this.WorkingKey == null) {
            throw new IllegalStateException("AES engine not initialised");
        } else if (i + 16 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i2 + 16 <= bArr2.length) {
            boolean z = this.forEncryption;
            unpackBlock(bArr, i);
            int[][] iArr = this.WorkingKey;
            if (z) {
                encryptBlock(iArr);
            } else {
                decryptBlock(iArr);
            }
            packBlock(bArr2, i2);
            return 16;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    @Override // org.bouncycastle.crypto.BlockCipher
    public void reset() {
    }
}
