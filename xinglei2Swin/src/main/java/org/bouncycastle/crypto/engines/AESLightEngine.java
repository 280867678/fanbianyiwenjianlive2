package org.bouncycastle.crypto.engines;

import com.amazonaws.services.s3.internal.crypto.JceEncryptionConstants;
import com.facebook.stetho.dumpapp.Framer;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import io.agora.rtc.Constants;
import java.lang.reflect.Array;
import kotlin.jvm.internal.ByteCompanionObject;
import okio.Utf8;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.util.Pack;
import org.eclipse.jetty.http.HttpTokens;

public class AESLightEngine implements BlockCipher {
    private static final int BLOCK_SIZE = 16;
    private static final byte[] S = new byte[]{(byte) 99, (byte) 124, (byte) 119, (byte) 123, (byte) -14, (byte) 107, (byte) 111, (byte) -59, TarConstants.LF_NORMAL, (byte) 1, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) 43, (byte) -2, (byte) -41, (byte) -85, (byte) 118, (byte) -54, (byte) -126, (byte) -55, (byte) 125, (byte) -6, (byte) 89, (byte) 71, (byte) -16, (byte) -83, (byte) -44, (byte) -94, (byte) -81, (byte) -100, (byte) -92, (byte) 114, (byte) -64, (byte) -73, (byte) -3, (byte) -109, (byte) 38, TarConstants.LF_FIFO, Utf8.REPLACEMENT_BYTE, (byte) -9, (byte) -52, TarConstants.LF_BLK, (byte) -91, (byte) -27, (byte) -15, (byte) 113, (byte) -40, (byte) 49, (byte) 21, (byte) 4, (byte) -57, (byte) 35, (byte) -61, (byte) 24, (byte) -106, (byte) 5, (byte) -102, (byte) 7, (byte) 18, ByteCompanionObject.MIN_VALUE, (byte) -30, (byte) -21, (byte) 39, (byte) -78, (byte) 117, (byte) 9, (byte) -125, (byte) 44, (byte) 26, (byte) 27, (byte) 110, (byte) 90, (byte) -96, (byte) 82, HttpTokens.SEMI_COLON, (byte) -42, (byte) -77, (byte) 41, (byte) -29, (byte) 47, (byte) -124, TarConstants.LF_GNUTYPE_SPARSE, (byte) -47, (byte) 0, (byte) -19, HttpTokens.SPACE, (byte) -4, (byte) -79, (byte) 91, (byte) 106, (byte) -53, (byte) -66, (byte) 57, (byte) 74, TarConstants.LF_GNUTYPE_LONGNAME, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) -49, (byte) -48, (byte) -17, (byte) -86, (byte) -5, (byte) 67, (byte) 77, TarConstants.LF_CHR, (byte) -123, (byte) 69, (byte) -7, (byte) 2, ByteCompanionObject.MAX_VALUE, (byte) 80, (byte) 60, (byte) -97, (byte) -88, (byte) 81, (byte) -93, (byte) 64, (byte) -113, (byte) -110, (byte) -99, (byte) 56, (byte) -11, PSSSigner.TRAILER_IMPLICIT, (byte) -74, (byte) -38, Framer.ENTER_FRAME_PREFIX, Tnaf.POW_2_WIDTH, (byte) -1, (byte) -13, (byte) -46, (byte) -51, (byte) 12, (byte) 19, (byte) -20, Framer.STDIN_REQUEST_FRAME_PREFIX, (byte) -105, (byte) 68, (byte) 23, (byte) -60, (byte) -89, (byte) 126, (byte) 61, (byte) 100, (byte) 93, (byte) 25, (byte) 115, (byte) 96, (byte) -127, (byte) 79, (byte) -36, (byte) 34, (byte) 42, (byte) -112, (byte) -120, (byte) 70, (byte) -18, (byte) -72, (byte) 20, (byte) -34, (byte) 94, (byte) 11, (byte) -37, (byte) -32, (byte) 50, HttpTokens.COLON, (byte) 10, (byte) 73, (byte) 6, (byte) 36, (byte) 92, (byte) -62, (byte) -45, (byte) -84, (byte) 98, (byte) -111, (byte) -107, (byte) -28, (byte) 121, (byte) -25, (byte) -56, TarConstants.LF_CONTIG, (byte) 109, (byte) -115, (byte) -43, (byte) 78, (byte) -87, (byte) 108, (byte) 86, (byte) -12, (byte) -22, (byte) 101, (byte) 122, (byte) -82, (byte) 8, (byte) -70, (byte) 120, (byte) 37, (byte) 46, (byte) 28, (byte) -90, (byte) -76, (byte) -58, (byte) -24, (byte) -35, (byte) 116, (byte) 31, TarConstants.LF_GNUTYPE_LONGLINK, (byte) -67, (byte) -117, (byte) -118, (byte) 112, (byte) 62, (byte) -75, (byte) 102, (byte) 72, (byte) 3, (byte) -10, (byte) 14, (byte) 97, TarConstants.LF_DIR, (byte) 87, (byte) -71, (byte) -122, (byte) -63, (byte) 29, (byte) -98, (byte) -31, (byte) -8, (byte) -104, (byte) 17, (byte) 105, (byte) -39, (byte) -114, (byte) -108, (byte) -101, (byte) 30, (byte) -121, (byte) -23, (byte) -50, (byte) 85, (byte) 40, (byte) -33, (byte) -116, (byte) -95, (byte) -119, HttpTokens.CARRIAGE_RETURN, (byte) -65, (byte) -26, (byte) 66, (byte) 104, (byte) 65, (byte) -103, Framer.STDIN_FRAME_PREFIX, (byte) 15, (byte) -80, (byte) 84, (byte) -69, (byte) 22};
    private static final byte[] Si = new byte[]{(byte) 82, (byte) 9, (byte) 106, (byte) -43, TarConstants.LF_NORMAL, TarConstants.LF_FIFO, (byte) -91, (byte) 56, (byte) -65, (byte) 64, (byte) -93, (byte) -98, (byte) -127, (byte) -13, (byte) -41, (byte) -5, (byte) 124, (byte) -29, (byte) 57, (byte) -126, (byte) -101, (byte) 47, (byte) -1, (byte) -121, TarConstants.LF_BLK, (byte) -114, (byte) 67, (byte) 68, (byte) -60, (byte) -34, (byte) -23, (byte) -53, (byte) 84, (byte) 123, (byte) -108, (byte) 50, (byte) -90, (byte) -62, (byte) 35, (byte) 61, (byte) -18, TarConstants.LF_GNUTYPE_LONGNAME, (byte) -107, (byte) 11, (byte) 66, (byte) -6, (byte) -61, (byte) 78, (byte) 8, (byte) 46, (byte) -95, (byte) 102, (byte) 40, (byte) -39, (byte) 36, (byte) -78, (byte) 118, (byte) 91, (byte) -94, (byte) 73, (byte) 109, (byte) -117, (byte) -47, (byte) 37, (byte) 114, (byte) -8, (byte) -10, (byte) 100, (byte) -122, (byte) 104, (byte) -104, (byte) 22, (byte) -44, (byte) -92, (byte) 92, (byte) -52, (byte) 93, (byte) 101, (byte) -74, (byte) -110, (byte) 108, (byte) 112, (byte) 72, (byte) 80, (byte) -3, (byte) -19, (byte) -71, (byte) -38, (byte) 94, (byte) 21, (byte) 70, (byte) 87, (byte) -89, (byte) -115, (byte) -99, (byte) -124, (byte) -112, (byte) -40, (byte) -85, (byte) 0, (byte) -116, PSSSigner.TRAILER_IMPLICIT, (byte) -45, (byte) 10, (byte) -9, (byte) -28, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) 5, (byte) -72, (byte) -77, (byte) 69, (byte) 6, (byte) -48, (byte) 44, (byte) 30, (byte) -113, (byte) -54, Utf8.REPLACEMENT_BYTE, (byte) 15, (byte) 2, (byte) -63, (byte) -81, (byte) -67, (byte) 3, (byte) 1, (byte) 19, (byte) -118, (byte) 107, HttpTokens.COLON, (byte) -111, (byte) 17, (byte) 65, (byte) 79, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) -36, (byte) -22, (byte) -105, (byte) -14, (byte) -49, (byte) -50, (byte) -16, (byte) -76, (byte) -26, (byte) 115, (byte) -106, (byte) -84, (byte) 116, (byte) 34, (byte) -25, (byte) -83, TarConstants.LF_DIR, (byte) -123, (byte) -30, (byte) -7, TarConstants.LF_CONTIG, (byte) -24, (byte) 28, (byte) 117, (byte) -33, (byte) 110, (byte) 71, (byte) -15, (byte) 26, (byte) 113, (byte) 29, (byte) 41, (byte) -59, (byte) -119, (byte) 111, (byte) -73, (byte) 98, (byte) 14, (byte) -86, (byte) 24, (byte) -66, (byte) 27, (byte) -4, (byte) 86, (byte) 62, TarConstants.LF_GNUTYPE_LONGLINK, (byte) -58, (byte) -46, (byte) 121, HttpTokens.SPACE, (byte) -102, (byte) -37, (byte) -64, (byte) -2, (byte) 120, (byte) -51, (byte) 90, (byte) -12, (byte) 31, (byte) -35, (byte) -88, TarConstants.LF_CHR, (byte) -120, (byte) 7, (byte) -57, (byte) 49, (byte) -79, (byte) 18, Tnaf.POW_2_WIDTH, (byte) 89, (byte) 39, ByteCompanionObject.MIN_VALUE, (byte) -20, Framer.STDIN_REQUEST_FRAME_PREFIX, (byte) 96, (byte) 81, ByteCompanionObject.MAX_VALUE, (byte) -87, (byte) 25, (byte) -75, (byte) 74, HttpTokens.CARRIAGE_RETURN, Framer.STDIN_FRAME_PREFIX, (byte) -27, (byte) 122, (byte) -97, (byte) -109, (byte) -55, (byte) -100, (byte) -17, (byte) -96, (byte) -32, HttpTokens.SEMI_COLON, (byte) 77, (byte) -82, (byte) 42, (byte) -11, (byte) -80, (byte) -56, (byte) -21, (byte) -69, (byte) 60, (byte) -125, TarConstants.LF_GNUTYPE_SPARSE, (byte) -103, (byte) 97, (byte) 23, (byte) 43, (byte) 4, (byte) 126, (byte) -70, (byte) 119, (byte) -42, (byte) 38, (byte) -31, (byte) 105, (byte) 20, (byte) 99, (byte) 85, Framer.ENTER_FRAME_PREFIX, (byte) 12, (byte) 125};
    private static final int m1 = -2139062144;
    private static final int m2 = 2139062143;
    private static final int m3 = 27;
    private static final int m4 = -1061109568;
    private static final int m5 = 1061109567;
    private static final int[] rcon = new int[]{1, 2, 4, 8, 16, 32, 64, 128, 27, 54, 108, 216, ErrorCode.NEEDDOWNLOAD_FALSE_1, 77, Constants.ERR_PUBLISH_STREAM_INTERNAL_SERVER_ERROR, 47, 94, 188, 99, 198, Constants.ERR_PUBLISH_STREAM_CDN_ERROR, 53, 106, 212, 179, 125, 250, ErrorCode.DECOUPLE_TPATCH_FAIL, 197, ErrorCode.NEEDDOWNLOAD_6};
    private int C0;
    private int C1;
    private int C2;
    private int C3;
    private int ROUNDS;
    private int[][] WorkingKey = null;
    private boolean forEncryption;

    private static int FFmulX(int i) {
        return (((i & m1) >>> 7) * 27) ^ ((m2 & i) << 1);
    }

    private static int FFmulX2(int i) {
        i &= m4;
        i ^= i >>> 1;
        return (i >>> 5) ^ (((m5 & i) << 2) ^ (i >>> 2));
    }

    private void decryptBlock(int[][] iArr) {
        int i = this.C0;
        int i2 = this.ROUNDS;
        i ^= iArr[i2][0];
        int i3 = this.C1 ^ iArr[i2][1];
        int i4 = this.C2 ^ iArr[i2][2];
        int i5 = i2 - 1;
        i2 = iArr[i2][3] ^ this.C3;
        while (true) {
            byte[] bArr = Si;
            int i6 = i & 255;
            int inv_mcol;
            byte[] bArr2;
            byte[] bArr3;
            int inv_mcol2;
            byte[] bArr4;
            if (i5 > 1) {
                inv_mcol = inv_mcol((bArr[(i3 >> 24) & 255] << 24) ^ (((bArr[i6] & 255) ^ ((bArr[(i2 >> 8) & 255] & 255) << 8)) ^ ((bArr[(i4 >> 16) & 255] & 255) << 16))) ^ iArr[i5][0];
                bArr2 = Si;
                i6 = inv_mcol((bArr2[(i4 >> 24) & 255] << 24) ^ (((bArr2[i3 & 255] & 255) ^ ((bArr2[(i >> 8) & 255] & 255) << 8)) ^ ((bArr2[(i2 >> 16) & 255] & 255) << 16))) ^ iArr[i5][1];
                bArr3 = Si;
                inv_mcol2 = inv_mcol((bArr3[(i2 >> 24) & 255] << 24) ^ (((bArr3[i4 & 255] & 255) ^ ((bArr3[(i3 >> 8) & 255] & 255) << 8)) ^ ((bArr3[(i >> 16) & 255] & 255) << 16))) ^ iArr[i5][2];
                bArr4 = Si;
                i2 = ((bArr4[i2 & 255] & 255) ^ ((bArr4[(i4 >> 8) & 255] & 255) << 8)) ^ ((bArr4[(i3 >> 16) & 255] & 255) << 16);
                i2 = i5 - 1;
                i = inv_mcol((bArr4[(i >> 24) & 255] << 24) ^ i2) ^ iArr[i5][3];
                byte[] bArr5 = Si;
                i3 = inv_mcol((bArr5[(i6 >> 24) & 255] << 24) ^ (((bArr5[inv_mcol & 255] & 255) ^ ((bArr5[(i >> 8) & 255] & 255) << 8)) ^ ((bArr5[(inv_mcol2 >> 16) & 255] & 255) << 16))) ^ iArr[i2][0];
                byte[] bArr6 = Si;
                i4 = inv_mcol((bArr6[(inv_mcol2 >> 24) & 255] << 24) ^ (((bArr6[i6 & 255] & 255) ^ ((bArr6[(inv_mcol >> 8) & 255] & 255) << 8)) ^ ((bArr6[(i >> 16) & 255] & 255) << 16))) ^ iArr[i2][1];
                byte[] bArr7 = Si;
                i5 = inv_mcol((bArr7[(i >> 24) & 255] << 24) ^ (((bArr7[inv_mcol2 & 255] & 255) ^ ((bArr7[(i6 >> 8) & 255] & 255) << 8)) ^ ((bArr7[(inv_mcol >> 16) & 255] & 255) << 16))) ^ iArr[i2][2];
                bArr4 = Si;
                i = inv_mcol((((bArr4[i & 255] & 255) ^ ((bArr4[(inv_mcol2 >> 8) & 255] & 255) << 8)) ^ ((bArr4[(i6 >> 16) & 255] & 255) << 16)) ^ (bArr4[(inv_mcol >> 24) & 255] << 24));
                inv_mcol = i2 - 1;
                i2 = iArr[i2][3] ^ i;
                i = i3;
                i3 = i4;
                i4 = i5;
                i5 = inv_mcol;
            } else {
                inv_mcol = inv_mcol((bArr[(i3 >> 24) & 255] << 24) ^ (((bArr[i6] & 255) ^ ((bArr[(i2 >> 8) & 255] & 255) << 8)) ^ ((bArr[(i4 >> 16) & 255] & 255) << 16))) ^ iArr[i5][0];
                bArr2 = Si;
                i6 = inv_mcol((bArr2[(i4 >> 24) & 255] << 24) ^ (((bArr2[i3 & 255] & 255) ^ ((bArr2[(i >> 8) & 255] & 255) << 8)) ^ ((bArr2[(i2 >> 16) & 255] & 255) << 16))) ^ iArr[i5][1];
                bArr3 = Si;
                inv_mcol2 = inv_mcol((bArr3[(i2 >> 24) & 255] << 24) ^ (((bArr3[i4 & 255] & 255) ^ ((bArr3[(i3 >> 8) & 255] & 255) << 8)) ^ ((bArr3[(i >> 16) & 255] & 255) << 16))) ^ iArr[i5][2];
                bArr4 = Si;
                i = inv_mcol((bArr4[(i >> 24) & 255] << 24) ^ (((bArr4[i2 & 255] & 255) ^ ((bArr4[(i4 >> 8) & 255] & 255) << 8)) ^ ((bArr4[(i3 >> 16) & 255] & 255) << 16))) ^ iArr[i5][3];
                byte[] bArr8 = Si;
                this.C0 = ((((bArr8[inv_mcol & 255] & 255) ^ ((bArr8[(i >> 8) & 255] & 255) << 8)) ^ ((bArr8[(inv_mcol2 >> 16) & 255] & 255) << 16)) ^ (bArr8[(i6 >> 24) & 255] << 24)) ^ iArr[0][0];
                this.C1 = ((((bArr8[i6 & 255] & 255) ^ ((bArr8[(inv_mcol >> 8) & 255] & 255) << 8)) ^ ((bArr8[(i >> 16) & 255] & 255) << 16)) ^ (bArr8[(inv_mcol2 >> 24) & 255] << 24)) ^ iArr[0][1];
                this.C2 = ((((bArr8[inv_mcol2 & 255] & 255) ^ ((bArr8[(i6 >> 8) & 255] & 255) << 8)) ^ ((bArr8[(inv_mcol >> 16) & 255] & 255) << 16)) ^ (bArr8[(i >> 24) & 255] << 24)) ^ iArr[0][2];
                this.C3 = iArr[0][3] ^ ((((bArr8[i & 255] & 255) ^ ((bArr8[(inv_mcol2 >> 8) & 255] & 255) << 8)) ^ ((bArr8[(i6 >> 16) & 255] & 255) << 16)) ^ (bArr8[(inv_mcol >> 24) & 255] << 24));
                return;
            }
        }
    }

    private void encryptBlock(int[][] iArr) {
        byte[] bArr;
        int mcol;
        byte[] bArr2;
        int mcol2;
        byte[] bArr3;
        int mcol3;
        byte[] bArr4;
        byte[] bArr5;
        int i = this.C3 ^ iArr[0][3];
        int i2 = this.C2 ^ iArr[0][2];
        int i3 = this.C1 ^ iArr[0][1];
        int i4 = this.C0 ^ iArr[0][0];
        int i5 = 1;
        while (i5 < this.ROUNDS - 1) {
            bArr = S;
            mcol = mcol((bArr[(i >> 24) & 255] << 24) ^ (((bArr[i4 & 255] & 255) ^ ((bArr[(i3 >> 8) & 255] & 255) << 8)) ^ ((bArr[(i2 >> 16) & 255] & 255) << 16))) ^ iArr[i5][0];
            bArr2 = S;
            mcol2 = mcol((bArr2[(i4 >> 24) & 255] << 24) ^ (((bArr2[i3 & 255] & 255) ^ ((bArr2[(i2 >> 8) & 255] & 255) << 8)) ^ ((bArr2[(i >> 16) & 255] & 255) << 16))) ^ iArr[i5][1];
            bArr3 = S;
            mcol3 = mcol((bArr3[(i3 >> 24) & 255] << 24) ^ (((bArr3[i2 & 255] & 255) ^ ((bArr3[(i >> 8) & 255] & 255) << 8)) ^ ((bArr3[(i4 >> 16) & 255] & 255) << 16))) ^ iArr[i5][2];
            bArr4 = S;
            i4 = mcol(((((bArr4[(i4 >> 8) & 255] & 255) << 8) ^ (bArr4[i & 255] & 255)) ^ ((bArr4[(i3 >> 16) & 255] & 255) << 16)) ^ (bArr4[(i2 >> 24) & 255] << 24));
            i3 = i5 + 1;
            i5 = iArr[i5][3] ^ i4;
            bArr5 = S;
            i4 = mcol((bArr5[(i5 >> 24) & 255] << 24) ^ (((bArr5[mcol & 255] & 255) ^ ((bArr5[(mcol2 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(mcol3 >> 16) & 255] & 255) << 16))) ^ iArr[i3][0];
            byte[] bArr6 = S;
            i2 = mcol((bArr6[(mcol >> 24) & 255] << 24) ^ (((bArr6[mcol2 & 255] & 255) ^ ((bArr6[(mcol3 >> 8) & 255] & 255) << 8)) ^ ((bArr6[(i5 >> 16) & 255] & 255) << 16))) ^ iArr[i3][1];
            byte[] bArr7 = S;
            i = mcol((bArr7[(mcol2 >> 24) & 255] << 24) ^ (((bArr7[mcol3 & 255] & 255) ^ ((bArr7[(i5 >> 8) & 255] & 255) << 8)) ^ ((bArr7[(mcol >> 16) & 255] & 255) << 16))) ^ iArr[i3][2];
            bArr4 = S;
            mcol = i3 + 1;
            i5 = mcol((((bArr4[i5 & 255] & 255) ^ ((bArr4[(mcol >> 8) & 255] & 255) << 8)) ^ ((bArr4[(mcol2 >> 16) & 255] & 255) << 16)) ^ (bArr4[(mcol3 >> 24) & 255] << 24)) ^ iArr[i3][3];
            i3 = i2;
            i2 = i;
            i = i5;
            i5 = mcol;
        }
        bArr = S;
        mcol = mcol((bArr[(i >> 24) & 255] << 24) ^ (((bArr[i4 & 255] & 255) ^ ((bArr[(i3 >> 8) & 255] & 255) << 8)) ^ ((bArr[(i2 >> 16) & 255] & 255) << 16))) ^ iArr[i5][0];
        bArr2 = S;
        mcol2 = mcol((bArr2[(i4 >> 24) & 255] << 24) ^ (((bArr2[i3 & 255] & 255) ^ ((bArr2[(i2 >> 8) & 255] & 255) << 8)) ^ ((bArr2[(i >> 16) & 255] & 255) << 16))) ^ iArr[i5][1];
        bArr3 = S;
        mcol3 = mcol((bArr3[(i3 >> 24) & 255] << 24) ^ (((bArr3[i2 & 255] & 255) ^ ((bArr3[(i >> 8) & 255] & 255) << 8)) ^ ((bArr3[(i4 >> 16) & 255] & 255) << 16))) ^ iArr[i5][2];
        bArr4 = S;
        i4 = mcol(((((bArr4[(i4 >> 8) & 255] & 255) << 8) ^ (bArr4[i & 255] & 255)) ^ ((bArr4[(i3 >> 16) & 255] & 255) << 16)) ^ (bArr4[(i2 >> 24) & 255] << 24));
        i3 = i5 + 1;
        i5 = iArr[i5][3] ^ i4;
        bArr5 = S;
        this.C0 = iArr[i3][0] ^ ((((bArr5[mcol & 255] & 255) ^ ((bArr5[(mcol2 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(mcol3 >> 16) & 255] & 255) << 16)) ^ (bArr5[(i5 >> 24) & 255] << 24));
        this.C1 = ((((bArr5[mcol2 & 255] & 255) ^ ((bArr5[(mcol3 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(i5 >> 16) & 255] & 255) << 16)) ^ (bArr5[(mcol >> 24) & 255] << 24)) ^ iArr[i3][1];
        this.C2 = ((((bArr5[mcol3 & 255] & 255) ^ ((bArr5[(i5 >> 8) & 255] & 255) << 8)) ^ ((bArr5[(mcol >> 16) & 255] & 255) << 16)) ^ (bArr5[(mcol2 >> 24) & 255] << 24)) ^ iArr[i3][2];
        this.C3 = iArr[i3][3] ^ ((((bArr5[i5 & 255] & 255) ^ ((bArr5[(mcol >> 8) & 255] & 255) << 8)) ^ ((bArr5[(mcol2 >> 16) & 255] & 255) << 16)) ^ (bArr5[(mcol3 >> 24) & 255] << 24));
    }

    private int[][] generateWorkingKey(byte[] bArr, boolean z) {
        AESLightEngine aESLightEngine = this;
        byte[] bArr2 = bArr;
        int length = bArr2.length;
        if (length < 16 || length > 32 || (length & 7) != 0) {
            throw new IllegalArgumentException("Key length not 128/192/256 bits.");
        }
        int littleEndianToInt;
        length >>>= 2;
        aESLightEngine.ROUNDS = length + 6;
        int i = 1;
        int[][] iArr = (int[][]) Array.newInstance(int.class, new int[]{aESLightEngine.ROUNDS + 1, 4});
        int i2 = 8;
        int littleEndianToInt2;
        int i3;
        if (length == 4) {
            length = Pack.littleEndianToInt(bArr2, 0);
            iArr[0][0] = length;
            littleEndianToInt2 = Pack.littleEndianToInt(bArr2, 4);
            iArr[0][1] = littleEndianToInt2;
            i2 = Pack.littleEndianToInt(bArr2, 8);
            iArr[0][2] = i2;
            littleEndianToInt = Pack.littleEndianToInt(bArr2, 12);
            iArr[0][3] = littleEndianToInt;
            i3 = littleEndianToInt2;
            littleEndianToInt2 = length;
            length = littleEndianToInt;
            for (littleEndianToInt = 1; littleEndianToInt <= 10; littleEndianToInt++) {
                littleEndianToInt2 ^= subWord(shift(length, 8)) ^ rcon[littleEndianToInt - 1];
                iArr[littleEndianToInt][0] = littleEndianToInt2;
                i3 ^= littleEndianToInt2;
                iArr[littleEndianToInt][1] = i3;
                i2 ^= i3;
                iArr[littleEndianToInt][2] = i2;
                length ^= i2;
                iArr[littleEndianToInt][3] = length;
            }
        } else if (length == 6) {
            length = Pack.littleEndianToInt(bArr2, 0);
            iArr[0][0] = length;
            i2 = Pack.littleEndianToInt(bArr2, 4);
            iArr[0][1] = i2;
            r13 = Pack.littleEndianToInt(bArr2, 8);
            iArr[0][2] = r13;
            littleEndianToInt2 = Pack.littleEndianToInt(bArr2, 12);
            iArr[0][3] = littleEndianToInt2;
            r3 = Pack.littleEndianToInt(bArr2, 16);
            i3 = length;
            r12 = littleEndianToInt2;
            littleEndianToInt2 = 1;
            length = Pack.littleEndianToInt(bArr2, 20);
            littleEndianToInt = 1;
            while (true) {
                iArr[littleEndianToInt][0] = r3;
                iArr[littleEndianToInt][1] = length;
                r14 = subWord(shift(length, 8)) ^ littleEndianToInt2;
                littleEndianToInt2 <<= 1;
                i3 ^= r14;
                iArr[littleEndianToInt][2] = i3;
                i2 ^= i3;
                iArr[littleEndianToInt][3] = i2;
                r13 ^= i2;
                r14 = littleEndianToInt + 1;
                iArr[r14][0] = r13;
                r12 ^= r13;
                iArr[r14][1] = r12;
                r3 ^= r12;
                iArr[r14][2] = r3;
                length ^= r3;
                iArr[r14][3] = length;
                r14 = subWord(shift(length, 8)) ^ littleEndianToInt2;
                littleEndianToInt2 <<= 1;
                i3 ^= r14;
                r14 = littleEndianToInt + 2;
                iArr[r14][0] = i3;
                i2 ^= i3;
                iArr[r14][1] = i2;
                r13 ^= i2;
                iArr[r14][2] = r13;
                r12 ^= r13;
                iArr[r14][3] = r12;
                littleEndianToInt += 3;
                if (littleEndianToInt >= 13) {
                    break;
                }
                r3 ^= r12;
                length ^= r3;
            }
        } else if (length == 8) {
            length = Pack.littleEndianToInt(bArr2, 0);
            iArr[0][0] = length;
            r13 = Pack.littleEndianToInt(bArr2, 4);
            iArr[0][1] = r13;
            r14 = Pack.littleEndianToInt(bArr2, 8);
            iArr[0][2] = r14;
            i3 = Pack.littleEndianToInt(bArr2, 12);
            iArr[0][3] = i3;
            r3 = Pack.littleEndianToInt(bArr2, 16);
            iArr[1][0] = r3;
            r12 = Pack.littleEndianToInt(bArr2, 20);
            iArr[1][1] = r12;
            int littleEndianToInt3 = Pack.littleEndianToInt(bArr2, 24);
            iArr[1][2] = littleEndianToInt3;
            littleEndianToInt = Pack.littleEndianToInt(bArr2, 28);
            iArr[1][3] = littleEndianToInt;
            int i4 = littleEndianToInt3;
            littleEndianToInt2 = 2;
            littleEndianToInt3 = r12;
            r12 = r3;
            r3 = length;
            length = 1;
            while (true) {
                int subWord = subWord(shift(littleEndianToInt, i2)) ^ length;
                length <<= 1;
                r3 ^= subWord;
                iArr[littleEndianToInt2][0] = r3;
                r13 ^= r3;
                iArr[littleEndianToInt2][1] = r13;
                r14 ^= r13;
                iArr[littleEndianToInt2][2] = r14;
                i3 ^= r14;
                iArr[littleEndianToInt2][3] = i3;
                littleEndianToInt2++;
                if (littleEndianToInt2 >= 15) {
                    break;
                }
                r12 ^= subWord(i3);
                iArr[littleEndianToInt2][0] = r12;
                littleEndianToInt3 ^= r12;
                iArr[littleEndianToInt2][1] = littleEndianToInt3;
                i4 ^= littleEndianToInt3;
                iArr[littleEndianToInt2][2] = i4;
                littleEndianToInt ^= i4;
                iArr[littleEndianToInt2][3] = littleEndianToInt;
                littleEndianToInt2++;
                i2 = 8;
            }
        } else {
            throw new IllegalStateException("Should never get here");
        }
        if (!z) {
            while (i < aESLightEngine.ROUNDS) {
                for (littleEndianToInt = 0; littleEndianToInt < 4; littleEndianToInt++) {
                    iArr[i][littleEndianToInt] = inv_mcol(iArr[i][littleEndianToInt]);
                }
                i++;
            }
        }
        return iArr;
    }

    private static int inv_mcol(int i) {
        int shift = shift(i, 8) ^ i;
        i ^= FFmulX(shift);
        shift ^= FFmulX2(i);
        return i ^ (shift ^ shift(shift, 16));
    }

    private static int mcol(int i) {
        int shift = shift(i, 8);
        i ^= shift;
        return FFmulX(i) ^ (shift ^ shift(i, 16));
    }

    private void packBlock(byte[] bArr, int i) {
        int i2 = i + 1;
        int i3 = this.C0;
        bArr[i] = (byte) i3;
        i = i2 + 1;
        bArr[i2] = (byte) (i3 >> 8);
        i2 = i + 1;
        bArr[i] = (byte) (i3 >> 16);
        i = i2 + 1;
        bArr[i2] = (byte) (i3 >> 24);
        i2 = i + 1;
        i3 = this.C1;
        bArr[i] = (byte) i3;
        i = i2 + 1;
        bArr[i2] = (byte) (i3 >> 8);
        i2 = i + 1;
        bArr[i] = (byte) (i3 >> 16);
        i = i2 + 1;
        bArr[i2] = (byte) (i3 >> 24);
        i2 = i + 1;
        i3 = this.C2;
        bArr[i] = (byte) i3;
        i = i2 + 1;
        bArr[i2] = (byte) (i3 >> 8);
        i2 = i + 1;
        bArr[i] = (byte) (i3 >> 16);
        i = i2 + 1;
        bArr[i2] = (byte) (i3 >> 24);
        i2 = i + 1;
        i3 = this.C3;
        bArr[i] = (byte) i3;
        i = i2 + 1;
        bArr[i2] = (byte) (i3 >> 8);
        i2 = i + 1;
        bArr[i] = (byte) (i3 >> 16);
        bArr[i2] = (byte) (i3 >> 24);
    }

    private static int shift(int i, int i2) {
        return (i << (-i2)) | (i >>> i2);
    }

    private static int subWord(int i) {
        byte[] bArr = S;
        return (bArr[(i >> 24) & 255] << 24) | (((bArr[i & 255] & 255) | ((bArr[(i >> 8) & 255] & 255) << 8)) | ((bArr[(i >> 16) & 255] & 255) << 16));
    }

    private void unpackBlock(byte[] bArr, int i) {
        int i2 = i + 1;
        this.C0 = bArr[i] & 255;
        int i3 = i2 + 1;
        this.C0 |= (bArr[i2] & 255) << 8;
        i2 = i3 + 1;
        this.C0 |= (bArr[i3] & 255) << 16;
        i3 = i2 + 1;
        this.C0 |= bArr[i2] << 24;
        i = i3 + 1;
        this.C1 = bArr[i3] & 255;
        i3 = i + 1;
        this.C1 = ((bArr[i] & 255) << 8) | this.C1;
        i2 = i3 + 1;
        this.C1 |= (bArr[i3] & 255) << 16;
        i3 = i2 + 1;
        this.C1 |= bArr[i2] << 24;
        i = i3 + 1;
        this.C2 = bArr[i3] & 255;
        i3 = i + 1;
        this.C2 = ((bArr[i] & 255) << 8) | this.C2;
        i2 = i3 + 1;
        this.C2 |= (bArr[i3] & 255) << 16;
        i3 = i2 + 1;
        this.C2 |= bArr[i2] << 24;
        i = i3 + 1;
        this.C3 = bArr[i3] & 255;
        i3 = i + 1;
        this.C3 = ((bArr[i] & 255) << 8) | this.C3;
        i2 = i3 + 1;
        this.C3 |= (bArr[i3] & 255) << 16;
        this.C3 = (bArr[i2] << 24) | this.C3;
    }

    public String getAlgorithmName() {
        return JceEncryptionConstants.SYMMETRIC_KEY_ALGORITHM;
    }

    public int getBlockSize() {
        return 16;
    }

    public void init(boolean z, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            this.WorkingKey = generateWorkingKey(((KeyParameter) cipherParameters).getKey(), z);
            this.forEncryption = z;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("invalid parameter passed to AES init - ");
        stringBuilder.append(cipherParameters.getClass().getName());
        throw new IllegalArgumentException(stringBuilder.toString());
    }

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

    public void reset() {
    }
}
