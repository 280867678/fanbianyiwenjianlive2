package org.bouncycastle.crypto.engines;

import com.facebook.stetho.dumpapp.Framer;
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
import org.bouncycastle.util.encoders.Hex;
import org.eclipse.jetty.http.HttpTokens;

public class ARIAEngine implements BlockCipher {
    protected static final int BLOCK_SIZE = 16;
    private static final byte[][] C = new byte[][]{Hex.decodeStrict("517cc1b727220a94fe13abe8fa9a6ee0"), Hex.decodeStrict("6db14acc9e21c820ff28b1d5ef5de2b0"), Hex.decodeStrict("db92371d2126e9700324977504e8c90e")};
    private static final byte[] SB1_sbox = new byte[]{(byte) 99, (byte) 124, (byte) 119, (byte) 123, (byte) -14, (byte) 107, (byte) 111, (byte) -59, TarConstants.LF_NORMAL, (byte) 1, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) 43, (byte) -2, (byte) -41, (byte) -85, (byte) 118, (byte) -54, (byte) -126, (byte) -55, (byte) 125, (byte) -6, (byte) 89, (byte) 71, (byte) -16, (byte) -83, (byte) -44, (byte) -94, (byte) -81, (byte) -100, (byte) -92, (byte) 114, (byte) -64, (byte) -73, (byte) -3, (byte) -109, (byte) 38, TarConstants.LF_FIFO, Utf8.REPLACEMENT_BYTE, (byte) -9, (byte) -52, TarConstants.LF_BLK, (byte) -91, (byte) -27, (byte) -15, (byte) 113, (byte) -40, (byte) 49, (byte) 21, (byte) 4, (byte) -57, (byte) 35, (byte) -61, (byte) 24, (byte) -106, (byte) 5, (byte) -102, (byte) 7, (byte) 18, ByteCompanionObject.MIN_VALUE, (byte) -30, (byte) -21, (byte) 39, (byte) -78, (byte) 117, (byte) 9, (byte) -125, (byte) 44, (byte) 26, (byte) 27, (byte) 110, (byte) 90, (byte) -96, (byte) 82, HttpTokens.SEMI_COLON, (byte) -42, (byte) -77, (byte) 41, (byte) -29, (byte) 47, (byte) -124, TarConstants.LF_GNUTYPE_SPARSE, (byte) -47, (byte) 0, (byte) -19, HttpTokens.SPACE, (byte) -4, (byte) -79, (byte) 91, (byte) 106, (byte) -53, (byte) -66, (byte) 57, (byte) 74, TarConstants.LF_GNUTYPE_LONGNAME, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) -49, (byte) -48, (byte) -17, (byte) -86, (byte) -5, (byte) 67, (byte) 77, TarConstants.LF_CHR, (byte) -123, (byte) 69, (byte) -7, (byte) 2, ByteCompanionObject.MAX_VALUE, (byte) 80, (byte) 60, (byte) -97, (byte) -88, (byte) 81, (byte) -93, (byte) 64, (byte) -113, (byte) -110, (byte) -99, (byte) 56, (byte) -11, PSSSigner.TRAILER_IMPLICIT, (byte) -74, (byte) -38, Framer.ENTER_FRAME_PREFIX, Tnaf.POW_2_WIDTH, (byte) -1, (byte) -13, (byte) -46, (byte) -51, (byte) 12, (byte) 19, (byte) -20, Framer.STDIN_REQUEST_FRAME_PREFIX, (byte) -105, (byte) 68, (byte) 23, (byte) -60, (byte) -89, (byte) 126, (byte) 61, (byte) 100, (byte) 93, (byte) 25, (byte) 115, (byte) 96, (byte) -127, (byte) 79, (byte) -36, (byte) 34, (byte) 42, (byte) -112, (byte) -120, (byte) 70, (byte) -18, (byte) -72, (byte) 20, (byte) -34, (byte) 94, (byte) 11, (byte) -37, (byte) -32, (byte) 50, HttpTokens.COLON, (byte) 10, (byte) 73, (byte) 6, (byte) 36, (byte) 92, (byte) -62, (byte) -45, (byte) -84, (byte) 98, (byte) -111, (byte) -107, (byte) -28, (byte) 121, (byte) -25, (byte) -56, TarConstants.LF_CONTIG, (byte) 109, (byte) -115, (byte) -43, (byte) 78, (byte) -87, (byte) 108, (byte) 86, (byte) -12, (byte) -22, (byte) 101, (byte) 122, (byte) -82, (byte) 8, (byte) -70, (byte) 120, (byte) 37, (byte) 46, (byte) 28, (byte) -90, (byte) -76, (byte) -58, (byte) -24, (byte) -35, (byte) 116, (byte) 31, TarConstants.LF_GNUTYPE_LONGLINK, (byte) -67, (byte) -117, (byte) -118, (byte) 112, (byte) 62, (byte) -75, (byte) 102, (byte) 72, (byte) 3, (byte) -10, (byte) 14, (byte) 97, TarConstants.LF_DIR, (byte) 87, (byte) -71, (byte) -122, (byte) -63, (byte) 29, (byte) -98, (byte) -31, (byte) -8, (byte) -104, (byte) 17, (byte) 105, (byte) -39, (byte) -114, (byte) -108, (byte) -101, (byte) 30, (byte) -121, (byte) -23, (byte) -50, (byte) 85, (byte) 40, (byte) -33, (byte) -116, (byte) -95, (byte) -119, HttpTokens.CARRIAGE_RETURN, (byte) -65, (byte) -26, (byte) 66, (byte) 104, (byte) 65, (byte) -103, Framer.STDIN_FRAME_PREFIX, (byte) 15, (byte) -80, (byte) 84, (byte) -69, (byte) 22};
    private static final byte[] SB2_sbox = new byte[]{(byte) -30, (byte) 78, (byte) 84, (byte) -4, (byte) -108, (byte) -62, (byte) 74, (byte) -52, (byte) 98, HttpTokens.CARRIAGE_RETURN, (byte) 106, (byte) 70, (byte) 60, (byte) 77, (byte) -117, (byte) -47, (byte) 94, (byte) -6, (byte) 100, (byte) -53, (byte) -76, (byte) -105, (byte) -66, (byte) 43, PSSSigner.TRAILER_IMPLICIT, (byte) 119, (byte) 46, (byte) 3, (byte) -45, (byte) 25, (byte) 89, (byte) -63, (byte) 29, (byte) 6, (byte) 65, (byte) 107, (byte) 85, (byte) -16, (byte) -103, (byte) 105, (byte) -22, (byte) -100, (byte) 24, (byte) -82, (byte) 99, (byte) -33, (byte) -25, (byte) -69, (byte) 0, (byte) 115, (byte) 102, (byte) -5, (byte) -106, TarConstants.LF_GNUTYPE_LONGNAME, (byte) -123, (byte) -28, HttpTokens.COLON, (byte) 9, (byte) 69, (byte) -86, (byte) 15, (byte) -18, Tnaf.POW_2_WIDTH, (byte) -21, Framer.STDIN_FRAME_PREFIX, ByteCompanionObject.MAX_VALUE, (byte) -12, (byte) 41, (byte) -84, (byte) -49, (byte) -83, (byte) -111, (byte) -115, (byte) 120, (byte) -56, (byte) -107, (byte) -7, (byte) 47, (byte) -50, (byte) -51, (byte) 8, (byte) 122, (byte) -120, (byte) 56, (byte) 92, (byte) -125, (byte) 42, (byte) 40, (byte) 71, (byte) -37, (byte) -72, (byte) -57, (byte) -109, (byte) -92, (byte) 18, TarConstants.LF_GNUTYPE_SPARSE, (byte) -1, (byte) -121, (byte) 14, (byte) 49, TarConstants.LF_FIFO, Framer.ENTER_FRAME_PREFIX, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) 72, (byte) 1, (byte) -114, TarConstants.LF_CONTIG, (byte) 116, (byte) 50, (byte) -54, (byte) -23, (byte) -79, (byte) -73, (byte) -85, (byte) 12, (byte) -41, (byte) -60, (byte) 86, (byte) 66, (byte) 38, (byte) 7, (byte) -104, (byte) 96, (byte) -39, (byte) -74, (byte) -71, (byte) 17, (byte) 64, (byte) -20, HttpTokens.SPACE, (byte) -116, (byte) -67, (byte) -96, (byte) -55, (byte) -124, (byte) 4, (byte) 73, (byte) 35, (byte) -15, (byte) 79, (byte) 80, (byte) 31, (byte) 19, (byte) -36, (byte) -40, (byte) -64, (byte) -98, (byte) 87, (byte) -29, (byte) -61, (byte) 123, (byte) 101, HttpTokens.SEMI_COLON, (byte) 2, (byte) -113, (byte) 62, (byte) -24, (byte) 37, (byte) -110, (byte) -27, (byte) 21, (byte) -35, (byte) -3, (byte) 23, (byte) -87, (byte) -65, (byte) -44, (byte) -102, (byte) 126, (byte) -59, (byte) 57, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) -2, (byte) 118, (byte) -99, (byte) 67, (byte) -89, (byte) -31, (byte) -48, (byte) -11, (byte) 104, (byte) -14, (byte) 27, TarConstants.LF_BLK, (byte) 112, (byte) 5, (byte) -93, (byte) -118, (byte) -43, (byte) 121, (byte) -122, (byte) -88, TarConstants.LF_NORMAL, (byte) -58, (byte) 81, TarConstants.LF_GNUTYPE_LONGLINK, (byte) 30, (byte) -90, (byte) 39, (byte) -10, TarConstants.LF_DIR, (byte) -46, (byte) 110, (byte) 36, (byte) 22, (byte) -126, Framer.STDIN_REQUEST_FRAME_PREFIX, (byte) -38, (byte) -26, (byte) 117, (byte) -94, (byte) -17, (byte) 44, (byte) -78, (byte) 28, (byte) -97, (byte) 93, (byte) 111, ByteCompanionObject.MIN_VALUE, (byte) 10, (byte) 114, (byte) 68, (byte) -101, (byte) 108, (byte) -112, (byte) 11, (byte) 91, TarConstants.LF_CHR, (byte) 125, (byte) 90, (byte) 82, (byte) -13, (byte) 97, (byte) -95, (byte) -9, (byte) -80, (byte) -42, Utf8.REPLACEMENT_BYTE, (byte) 124, (byte) 109, (byte) -19, (byte) 20, (byte) -32, (byte) -91, (byte) 61, (byte) 34, (byte) -77, (byte) -8, (byte) -119, (byte) -34, (byte) 113, (byte) 26, (byte) -81, (byte) -70, (byte) -75, (byte) -127};
    private static final byte[] SB3_sbox = new byte[]{(byte) 82, (byte) 9, (byte) 106, (byte) -43, TarConstants.LF_NORMAL, TarConstants.LF_FIFO, (byte) -91, (byte) 56, (byte) -65, (byte) 64, (byte) -93, (byte) -98, (byte) -127, (byte) -13, (byte) -41, (byte) -5, (byte) 124, (byte) -29, (byte) 57, (byte) -126, (byte) -101, (byte) 47, (byte) -1, (byte) -121, TarConstants.LF_BLK, (byte) -114, (byte) 67, (byte) 68, (byte) -60, (byte) -34, (byte) -23, (byte) -53, (byte) 84, (byte) 123, (byte) -108, (byte) 50, (byte) -90, (byte) -62, (byte) 35, (byte) 61, (byte) -18, TarConstants.LF_GNUTYPE_LONGNAME, (byte) -107, (byte) 11, (byte) 66, (byte) -6, (byte) -61, (byte) 78, (byte) 8, (byte) 46, (byte) -95, (byte) 102, (byte) 40, (byte) -39, (byte) 36, (byte) -78, (byte) 118, (byte) 91, (byte) -94, (byte) 73, (byte) 109, (byte) -117, (byte) -47, (byte) 37, (byte) 114, (byte) -8, (byte) -10, (byte) 100, (byte) -122, (byte) 104, (byte) -104, (byte) 22, (byte) -44, (byte) -92, (byte) 92, (byte) -52, (byte) 93, (byte) 101, (byte) -74, (byte) -110, (byte) 108, (byte) 112, (byte) 72, (byte) 80, (byte) -3, (byte) -19, (byte) -71, (byte) -38, (byte) 94, (byte) 21, (byte) 70, (byte) 87, (byte) -89, (byte) -115, (byte) -99, (byte) -124, (byte) -112, (byte) -40, (byte) -85, (byte) 0, (byte) -116, PSSSigner.TRAILER_IMPLICIT, (byte) -45, (byte) 10, (byte) -9, (byte) -28, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) 5, (byte) -72, (byte) -77, (byte) 69, (byte) 6, (byte) -48, (byte) 44, (byte) 30, (byte) -113, (byte) -54, Utf8.REPLACEMENT_BYTE, (byte) 15, (byte) 2, (byte) -63, (byte) -81, (byte) -67, (byte) 3, (byte) 1, (byte) 19, (byte) -118, (byte) 107, HttpTokens.COLON, (byte) -111, (byte) 17, (byte) 65, (byte) 79, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) -36, (byte) -22, (byte) -105, (byte) -14, (byte) -49, (byte) -50, (byte) -16, (byte) -76, (byte) -26, (byte) 115, (byte) -106, (byte) -84, (byte) 116, (byte) 34, (byte) -25, (byte) -83, TarConstants.LF_DIR, (byte) -123, (byte) -30, (byte) -7, TarConstants.LF_CONTIG, (byte) -24, (byte) 28, (byte) 117, (byte) -33, (byte) 110, (byte) 71, (byte) -15, (byte) 26, (byte) 113, (byte) 29, (byte) 41, (byte) -59, (byte) -119, (byte) 111, (byte) -73, (byte) 98, (byte) 14, (byte) -86, (byte) 24, (byte) -66, (byte) 27, (byte) -4, (byte) 86, (byte) 62, TarConstants.LF_GNUTYPE_LONGLINK, (byte) -58, (byte) -46, (byte) 121, HttpTokens.SPACE, (byte) -102, (byte) -37, (byte) -64, (byte) -2, (byte) 120, (byte) -51, (byte) 90, (byte) -12, (byte) 31, (byte) -35, (byte) -88, TarConstants.LF_CHR, (byte) -120, (byte) 7, (byte) -57, (byte) 49, (byte) -79, (byte) 18, Tnaf.POW_2_WIDTH, (byte) 89, (byte) 39, ByteCompanionObject.MIN_VALUE, (byte) -20, Framer.STDIN_REQUEST_FRAME_PREFIX, (byte) 96, (byte) 81, ByteCompanionObject.MAX_VALUE, (byte) -87, (byte) 25, (byte) -75, (byte) 74, HttpTokens.CARRIAGE_RETURN, Framer.STDIN_FRAME_PREFIX, (byte) -27, (byte) 122, (byte) -97, (byte) -109, (byte) -55, (byte) -100, (byte) -17, (byte) -96, (byte) -32, HttpTokens.SEMI_COLON, (byte) 77, (byte) -82, (byte) 42, (byte) -11, (byte) -80, (byte) -56, (byte) -21, (byte) -69, (byte) 60, (byte) -125, TarConstants.LF_GNUTYPE_SPARSE, (byte) -103, (byte) 97, (byte) 23, (byte) 43, (byte) 4, (byte) 126, (byte) -70, (byte) 119, (byte) -42, (byte) 38, (byte) -31, (byte) 105, (byte) 20, (byte) 99, (byte) 85, Framer.ENTER_FRAME_PREFIX, (byte) 12, (byte) 125};
    private static final byte[] SB4_sbox = new byte[]{TarConstants.LF_NORMAL, (byte) 104, (byte) -103, (byte) 27, (byte) -121, (byte) -71, Framer.ENTER_FRAME_PREFIX, (byte) 120, (byte) 80, (byte) 57, (byte) -37, (byte) -31, (byte) 114, (byte) 9, (byte) 98, (byte) 60, (byte) 62, (byte) 126, (byte) 94, (byte) -114, (byte) -15, (byte) -96, (byte) -52, (byte) -93, (byte) 42, (byte) 29, (byte) -5, (byte) -74, (byte) -42, HttpTokens.SPACE, (byte) -60, (byte) -115, (byte) -127, (byte) 101, (byte) -11, (byte) -119, (byte) -53, (byte) -99, (byte) 119, (byte) -58, (byte) 87, (byte) 67, (byte) 86, (byte) 23, (byte) -44, (byte) 64, (byte) 26, (byte) 77, (byte) -64, (byte) 99, (byte) 108, (byte) -29, (byte) -73, (byte) -56, (byte) 100, (byte) 106, TarConstants.LF_GNUTYPE_SPARSE, (byte) -86, (byte) 56, (byte) -104, (byte) 12, (byte) -12, (byte) -101, (byte) -19, ByteCompanionObject.MAX_VALUE, (byte) 34, (byte) 118, (byte) -81, (byte) -35, HttpTokens.COLON, (byte) 11, TarConstants.LF_PAX_EXTENDED_HEADER_UC, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) -120, (byte) 6, (byte) -61, TarConstants.LF_DIR, HttpTokens.CARRIAGE_RETURN, (byte) 1, (byte) -117, (byte) -116, (byte) -62, (byte) -26, Framer.STDIN_REQUEST_FRAME_PREFIX, (byte) 2, (byte) 36, (byte) 117, (byte) -109, (byte) 102, (byte) 30, (byte) -27, (byte) -30, (byte) 84, (byte) -40, Tnaf.POW_2_WIDTH, (byte) -50, (byte) 122, (byte) -24, (byte) 8, (byte) 44, (byte) 18, (byte) -105, (byte) 50, (byte) -85, (byte) -76, (byte) 39, (byte) 10, (byte) 35, (byte) -33, (byte) -17, (byte) -54, (byte) -39, (byte) -72, (byte) -6, (byte) -36, (byte) 49, (byte) 107, (byte) -47, (byte) -83, (byte) 25, (byte) 73, (byte) -67, (byte) 81, (byte) -106, (byte) -18, (byte) -28, (byte) -88, (byte) 65, (byte) -38, (byte) -1, (byte) -51, (byte) 85, (byte) -122, TarConstants.LF_FIFO, (byte) -66, (byte) 97, (byte) 82, (byte) -8, (byte) -69, (byte) 14, (byte) -126, (byte) 72, (byte) 105, (byte) -102, (byte) -32, (byte) 71, (byte) -98, (byte) 92, (byte) 4, TarConstants.LF_GNUTYPE_LONGLINK, TarConstants.LF_BLK, (byte) 21, (byte) 121, (byte) 38, (byte) -89, (byte) -34, (byte) 41, (byte) -82, (byte) -110, (byte) -41, (byte) -124, (byte) -23, (byte) -46, (byte) -70, (byte) 93, (byte) -13, (byte) -59, (byte) -80, (byte) -65, (byte) -92, HttpTokens.SEMI_COLON, (byte) 113, (byte) 68, (byte) 70, (byte) 43, (byte) -4, (byte) -21, (byte) 111, (byte) -43, (byte) -10, (byte) 20, (byte) -2, (byte) 124, (byte) 112, (byte) 90, (byte) 125, (byte) -3, (byte) 47, (byte) 24, (byte) -125, (byte) 22, (byte) -91, (byte) -111, (byte) 31, (byte) 5, (byte) -107, (byte) 116, (byte) -87, (byte) -63, (byte) 91, (byte) 74, (byte) -123, (byte) 109, (byte) 19, (byte) 7, (byte) 79, (byte) 78, (byte) 69, (byte) -78, (byte) 15, (byte) -55, (byte) 28, (byte) -90, PSSSigner.TRAILER_IMPLICIT, (byte) -20, (byte) 115, (byte) -112, (byte) 123, (byte) -49, (byte) 89, (byte) -113, (byte) -95, (byte) -7, Framer.STDIN_FRAME_PREFIX, (byte) -14, (byte) -79, (byte) 0, (byte) -108, TarConstants.LF_CONTIG, (byte) -97, (byte) -48, (byte) 46, (byte) -100, (byte) 110, (byte) 40, Utf8.REPLACEMENT_BYTE, ByteCompanionObject.MIN_VALUE, (byte) -16, (byte) 61, (byte) -45, (byte) 37, (byte) -118, (byte) -75, (byte) -25, (byte) 66, (byte) -77, (byte) -57, (byte) -22, (byte) -9, TarConstants.LF_GNUTYPE_LONGNAME, (byte) 17, TarConstants.LF_CHR, (byte) 3, (byte) -94, (byte) -84, (byte) 96};
    private byte[][] roundKeys;

    protected static void A(byte[] bArr) {
        byte b = bArr[0];
        byte b2 = bArr[1];
        byte b3 = bArr[2];
        byte b4 = bArr[3];
        byte b5 = bArr[4];
        byte b6 = bArr[5];
        byte b7 = bArr[6];
        byte b8 = bArr[7];
        byte b9 = bArr[8];
        byte b10 = bArr[9];
        byte b11 = bArr[10];
        byte b12 = bArr[11];
        byte b13 = bArr[12];
        byte b14 = bArr[13];
        byte b15 = bArr[14];
        byte b16 = bArr[15];
        bArr[0] = (byte) ((((((b4 ^ b5) ^ b7) ^ b9) ^ b10) ^ b14) ^ b15);
        bArr[1] = (byte) ((((((b3 ^ b6) ^ b8) ^ b9) ^ b10) ^ b13) ^ b16);
        bArr[2] = (byte) ((((((b2 ^ b5) ^ b7) ^ b11) ^ b12) ^ b13) ^ b16);
        bArr[3] = (byte) ((((((b ^ b6) ^ b8) ^ b11) ^ b12) ^ b14) ^ b15);
        int i = b ^ b3;
        bArr[4] = (byte) (((((i ^ b6) ^ b9) ^ b12) ^ b15) ^ b16);
        int i2 = b2 ^ b4;
        bArr[5] = (byte) (((((i2 ^ b5) ^ b10) ^ b11) ^ b15) ^ b16);
        bArr[6] = (byte) (((((i ^ b8) ^ b10) ^ b11) ^ b13) ^ b14);
        bArr[7] = (byte) (((((i2 ^ b7) ^ b9) ^ b12) ^ b13) ^ b14);
        i = b ^ b2;
        bArr[8] = (byte) (((((i ^ b5) ^ b8) ^ b11) ^ b14) ^ b16);
        bArr[9] = (byte) (((((i ^ b6) ^ b7) ^ b12) ^ b13) ^ b15);
        i = b3 ^ b4;
        bArr[10] = (byte) (((((i ^ b6) ^ b7) ^ b9) ^ b14) ^ b16);
        bArr[11] = (byte) (((((i ^ b5) ^ b8) ^ b10) ^ b13) ^ b15);
        i = b2 ^ b3;
        bArr[12] = (byte) (((((i ^ b7) ^ b8) ^ b10) ^ b12) ^ b13);
        int i3 = b ^ b4;
        bArr[13] = (byte) (((((i3 ^ b7) ^ b8) ^ b9) ^ b11) ^ b14);
        bArr[14] = (byte) (((((i3 ^ b5) ^ b6) ^ b10) ^ b12) ^ b15);
        bArr[15] = (byte) (((((i ^ b5) ^ b6) ^ b9) ^ b11) ^ b16);
    }

    protected static void FE(byte[] bArr, byte[] bArr2) {
        xor(bArr, bArr2);
        SL2(bArr);
        A(bArr);
    }

    protected static void FO(byte[] bArr, byte[] bArr2) {
        xor(bArr, bArr2);
        SL1(bArr);
        A(bArr);
    }

    protected static byte SB1(byte b) {
        return SB1_sbox[b & 255];
    }

    protected static byte SB2(byte b) {
        return SB2_sbox[b & 255];
    }

    protected static byte SB3(byte b) {
        return SB3_sbox[b & 255];
    }

    protected static byte SB4(byte b) {
        return SB4_sbox[b & 255];
    }

    protected static void SL1(byte[] bArr) {
        bArr[0] = SB1(bArr[0]);
        bArr[1] = SB2(bArr[1]);
        bArr[2] = SB3(bArr[2]);
        bArr[3] = SB4(bArr[3]);
        bArr[4] = SB1(bArr[4]);
        bArr[5] = SB2(bArr[5]);
        bArr[6] = SB3(bArr[6]);
        bArr[7] = SB4(bArr[7]);
        bArr[8] = SB1(bArr[8]);
        bArr[9] = SB2(bArr[9]);
        bArr[10] = SB3(bArr[10]);
        bArr[11] = SB4(bArr[11]);
        bArr[12] = SB1(bArr[12]);
        bArr[13] = SB2(bArr[13]);
        bArr[14] = SB3(bArr[14]);
        bArr[15] = SB4(bArr[15]);
    }

    protected static void SL2(byte[] bArr) {
        bArr[0] = SB3(bArr[0]);
        bArr[1] = SB4(bArr[1]);
        bArr[2] = SB1(bArr[2]);
        bArr[3] = SB2(bArr[3]);
        bArr[4] = SB3(bArr[4]);
        bArr[5] = SB4(bArr[5]);
        bArr[6] = SB1(bArr[6]);
        bArr[7] = SB2(bArr[7]);
        bArr[8] = SB3(bArr[8]);
        bArr[9] = SB4(bArr[9]);
        bArr[10] = SB1(bArr[10]);
        bArr[11] = SB2(bArr[11]);
        bArr[12] = SB3(bArr[12]);
        bArr[13] = SB4(bArr[13]);
        bArr[14] = SB1(bArr[14]);
        bArr[15] = SB2(bArr[15]);
    }

    protected static byte[][] keySchedule(boolean z, byte[] bArr) {
        int length = bArr.length;
        if (length < 16 || length > 32 || (length & 7) != 0) {
            throw new IllegalArgumentException("Key length not 128/192/256 bits.");
        }
        int i = (length >>> 3) - 2;
        byte[][] bArr2 = C;
        byte[] bArr3 = bArr2[i];
        byte[] bArr4 = bArr2[(i + 1) % 3];
        byte[] bArr5 = bArr2[(i + 2) % 3];
        Object obj = new byte[16];
        Object obj2 = new byte[16];
        System.arraycopy(bArr, 0, obj, 0, 16);
        System.arraycopy(bArr, 16, obj2, 0, length - 16);
        Object obj3 = new byte[16];
        Object obj4 = new byte[16];
        Object obj5 = new byte[16];
        Object obj6 = new byte[16];
        System.arraycopy(obj, 0, obj3, 0, 16);
        System.arraycopy(obj3, 0, obj4, 0, 16);
        FO(obj4, bArr3);
        xor(obj4, obj2);
        System.arraycopy(obj4, 0, obj5, 0, 16);
        FE(obj5, bArr4);
        xor(obj5, obj3);
        System.arraycopy(obj5, 0, obj6, 0, 16);
        FO(obj6, bArr5);
        xor(obj6, obj4);
        i = (i * 2) + 12;
        byte[][] bArr6 = (byte[][]) Array.newInstance(byte.class, new int[]{i + 1, 16});
        keyScheduleRound(bArr6[0], obj3, obj4, 19);
        int i2 = 1;
        keyScheduleRound(bArr6[1], obj4, obj5, 19);
        keyScheduleRound(bArr6[2], obj5, obj6, 19);
        keyScheduleRound(bArr6[3], obj6, obj3, 19);
        keyScheduleRound(bArr6[4], obj3, obj4, 31);
        keyScheduleRound(bArr6[5], obj4, obj5, 31);
        keyScheduleRound(bArr6[6], obj5, obj6, 31);
        keyScheduleRound(bArr6[7], obj6, obj3, 31);
        keyScheduleRound(bArr6[8], obj3, obj4, 67);
        keyScheduleRound(bArr6[9], obj4, obj5, 67);
        keyScheduleRound(bArr6[10], obj5, obj6, 67);
        keyScheduleRound(bArr6[11], obj6, obj3, 67);
        keyScheduleRound(bArr6[12], obj3, obj4, 97);
        if (i > 12) {
            keyScheduleRound(bArr6[13], obj4, obj5, 97);
            keyScheduleRound(bArr6[14], obj5, obj6, 97);
            if (i > 14) {
                keyScheduleRound(bArr6[15], obj6, obj3, 97);
                keyScheduleRound(bArr6[16], obj3, obj4, 109);
            }
        }
        if (!z) {
            reverseKeys(bArr6);
            while (i2 < i) {
                A(bArr6[i2]);
                i2++;
            }
        }
        return bArr6;
    }

    protected static void keyScheduleRound(byte[] bArr, byte[] bArr2, byte[] bArr3, int i) {
        int i2 = i >>> 3;
        i &= 7;
        int i3 = 8 - i;
        int i4 = bArr3[15 - i2] & 255;
        int i5 = 0;
        while (i5 < 16) {
            int i6 = bArr3[(i5 - i2) & 15] & 255;
            bArr[i5] = (byte) (((i4 << i3) | (i6 >>> i)) ^ (bArr2[i5] & 255));
            i5++;
            i4 = i6;
        }
    }

    protected static void reverseKeys(byte[][] bArr) {
        int length = bArr.length;
        int i = length / 2;
        length--;
        for (int i2 = 0; i2 < i; i2++) {
            byte[] bArr2 = bArr[i2];
            int i3 = length - i2;
            bArr[i2] = bArr[i3];
            bArr[i3] = bArr2;
        }
    }

    protected static void xor(byte[] bArr, byte[] bArr2) {
        for (int i = 0; i < 16; i++) {
            bArr[i] = (byte) (bArr[i] ^ bArr2[i]);
        }
    }

    public String getAlgorithmName() {
        return "ARIA";
    }

    public int getBlockSize() {
        return 16;
    }

    public void init(boolean z, CipherParameters cipherParameters) throws IllegalArgumentException {
        if (cipherParameters instanceof KeyParameter) {
            this.roundKeys = keySchedule(z, ((KeyParameter) cipherParameters).getKey());
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("invalid parameter passed to ARIA init - ");
        stringBuilder.append(cipherParameters.getClass().getName());
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public int processBlock(byte[] bArr, int i, byte[] bArr2, int i2) throws DataLengthException, IllegalStateException {
        if (this.roundKeys == null) {
            throw new IllegalStateException("ARIA engine not initialised");
        } else if (i > bArr.length - 16) {
            throw new DataLengthException("input buffer too short");
        } else if (i2 <= bArr2.length - 16) {
            int i3;
            Object obj = new byte[16];
            System.arraycopy(bArr, i, obj, 0, 16);
            int length = this.roundKeys.length - 3;
            i = 0;
            while (i < length) {
                int i4 = i + 1;
                FO(obj, this.roundKeys[i]);
                i3 = i4 + 1;
                FE(obj, this.roundKeys[i4]);
                i = i3;
            }
            i3 = i + 1;
            FO(obj, this.roundKeys[i]);
            i = i3 + 1;
            xor(obj, this.roundKeys[i3]);
            SL2(obj);
            xor(obj, this.roundKeys[i]);
            System.arraycopy(obj, 0, bArr2, i2, 16);
            return 16;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public void reset() {
    }
}
