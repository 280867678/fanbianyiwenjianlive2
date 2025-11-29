package org.bouncycastle.crypto.engines;

import com.facebook.stetho.dumpapp.Framer;
import kotlin.jvm.internal.ByteCompanionObject;
import okio.Utf8;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.StreamCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.util.Memoable;
import org.eclipse.jetty.http.HttpTokens;

public class Zuc128CoreEngine implements StreamCipher, Memoable {
    private static final short[] EK_d = new short[]{(short) 17623, (short) 9916, (short) 25195, (short) 4958, (short) 22409, (short) 13794, (short) 28981, (short) 2479, (short) 19832, (short) 12051, (short) 27588, (short) 6897, (short) 24102, (short) 15437, (short) 30874, (short) 18348};
    private static final byte[] S0 = new byte[]{(byte) 62, (byte) 114, (byte) 91, (byte) 71, (byte) -54, (byte) -32, (byte) 0, TarConstants.LF_CHR, (byte) 4, (byte) -47, (byte) 84, (byte) -104, (byte) 9, (byte) -71, (byte) 109, (byte) -53, (byte) 123, (byte) 27, (byte) -7, (byte) 50, (byte) -81, (byte) -99, (byte) 106, (byte) -91, (byte) -72, Framer.STDIN_FRAME_PREFIX, (byte) -4, (byte) 29, (byte) 8, TarConstants.LF_GNUTYPE_SPARSE, (byte) 3, (byte) -112, (byte) 77, (byte) 78, (byte) -124, (byte) -103, (byte) -28, (byte) -50, (byte) -39, (byte) -111, (byte) -35, (byte) -74, (byte) -123, (byte) 72, (byte) -117, (byte) 41, (byte) 110, (byte) -84, (byte) -51, (byte) -63, (byte) -8, (byte) 30, (byte) 115, (byte) 67, (byte) 105, (byte) -58, (byte) -75, (byte) -67, (byte) -3, (byte) 57, (byte) 99, HttpTokens.SPACE, (byte) -44, (byte) 56, (byte) 118, (byte) 125, (byte) -78, (byte) -89, (byte) -49, (byte) -19, (byte) 87, (byte) -59, (byte) -13, (byte) 44, (byte) -69, (byte) 20, Framer.ENTER_FRAME_PREFIX, (byte) 6, (byte) 85, (byte) -101, (byte) -29, (byte) -17, (byte) 94, (byte) 49, (byte) 79, ByteCompanionObject.MAX_VALUE, (byte) 90, (byte) -92, HttpTokens.CARRIAGE_RETURN, (byte) -126, (byte) 81, (byte) 73, Framer.STDIN_REQUEST_FRAME_PREFIX, (byte) -70, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) 28, (byte) 74, (byte) 22, (byte) -43, (byte) 23, (byte) -88, (byte) -110, (byte) 36, (byte) 31, (byte) -116, (byte) -1, (byte) -40, (byte) -82, (byte) 46, (byte) 1, (byte) -45, (byte) -83, HttpTokens.SEMI_COLON, TarConstants.LF_GNUTYPE_LONGLINK, (byte) -38, (byte) 70, (byte) -21, (byte) -55, (byte) -34, (byte) -102, (byte) -113, (byte) -121, (byte) -41, HttpTokens.COLON, ByteCompanionObject.MIN_VALUE, (byte) 111, (byte) 47, (byte) -56, (byte) -79, (byte) -76, TarConstants.LF_CONTIG, (byte) -9, (byte) 10, (byte) 34, (byte) 19, (byte) 40, (byte) 124, (byte) -52, (byte) 60, (byte) -119, (byte) -57, (byte) -61, (byte) -106, (byte) 86, (byte) 7, (byte) -65, (byte) 126, (byte) -16, (byte) 11, (byte) 43, (byte) -105, (byte) 82, TarConstants.LF_DIR, (byte) 65, (byte) 121, (byte) 97, (byte) -90, TarConstants.LF_GNUTYPE_LONGNAME, Tnaf.POW_2_WIDTH, (byte) -2, PSSSigner.TRAILER_IMPLICIT, (byte) 38, (byte) -107, (byte) -120, (byte) -118, (byte) -80, (byte) -93, (byte) -5, (byte) -64, (byte) 24, (byte) -108, (byte) -14, (byte) -31, (byte) -27, (byte) -23, (byte) 93, (byte) -48, (byte) -36, (byte) 17, (byte) 102, (byte) 100, (byte) 92, (byte) -20, (byte) 89, (byte) 66, (byte) 117, (byte) 18, (byte) -11, (byte) 116, (byte) -100, (byte) -86, (byte) 35, (byte) 14, (byte) -122, (byte) -85, (byte) -66, (byte) 42, (byte) 2, (byte) -25, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) -26, (byte) 68, (byte) -94, (byte) 108, (byte) -62, (byte) -109, (byte) -97, (byte) -15, (byte) -10, (byte) -6, TarConstants.LF_FIFO, (byte) -46, (byte) 80, (byte) 104, (byte) -98, (byte) 98, (byte) 113, (byte) 21, (byte) 61, (byte) -42, (byte) 64, (byte) -60, (byte) -30, (byte) 15, (byte) -114, (byte) -125, (byte) 119, (byte) 107, (byte) 37, (byte) 5, Utf8.REPLACEMENT_BYTE, (byte) 12, TarConstants.LF_NORMAL, (byte) -22, (byte) 112, (byte) -73, (byte) -95, (byte) -24, (byte) -87, (byte) 101, (byte) -115, (byte) 39, (byte) 26, (byte) -37, (byte) -127, (byte) -77, (byte) -96, (byte) -12, (byte) 69, (byte) 122, (byte) 25, (byte) -33, (byte) -18, (byte) 120, TarConstants.LF_BLK, (byte) 96};
    private static final byte[] S1 = new byte[]{(byte) 85, (byte) -62, (byte) 99, (byte) 113, HttpTokens.SEMI_COLON, (byte) -56, (byte) 71, (byte) -122, (byte) -97, (byte) 60, (byte) -38, (byte) 91, (byte) 41, (byte) -86, (byte) -3, (byte) 119, (byte) -116, (byte) -59, (byte) -108, (byte) 12, (byte) -90, (byte) 26, (byte) 19, (byte) 0, (byte) -29, (byte) -88, (byte) 22, (byte) 114, (byte) 64, (byte) -7, (byte) -8, (byte) 66, (byte) 68, (byte) 38, (byte) 104, (byte) -106, (byte) -127, (byte) -39, (byte) 69, (byte) 62, Tnaf.POW_2_WIDTH, (byte) 118, (byte) -58, (byte) -89, (byte) -117, (byte) 57, (byte) 67, (byte) -31, HttpTokens.COLON, (byte) -75, (byte) 86, (byte) 42, (byte) -64, (byte) 109, (byte) -77, (byte) 5, (byte) 34, (byte) 102, (byte) -65, (byte) -36, (byte) 11, (byte) -6, (byte) 98, (byte) 72, (byte) -35, HttpTokens.SPACE, (byte) 17, (byte) 6, TarConstants.LF_FIFO, (byte) -55, (byte) -63, (byte) -49, (byte) -10, (byte) 39, (byte) 82, (byte) -69, (byte) 105, (byte) -11, (byte) -44, (byte) -121, ByteCompanionObject.MAX_VALUE, (byte) -124, TarConstants.LF_GNUTYPE_LONGNAME, (byte) -46, (byte) -100, (byte) 87, (byte) -92, PSSSigner.TRAILER_IMPLICIT, (byte) 79, (byte) -102, (byte) -33, (byte) -2, (byte) -42, (byte) -115, (byte) 122, (byte) -21, (byte) 43, TarConstants.LF_GNUTYPE_SPARSE, (byte) -40, (byte) 92, (byte) -95, (byte) 20, (byte) 23, (byte) -5, (byte) 35, (byte) -43, (byte) 125, TarConstants.LF_NORMAL, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) 115, (byte) 8, (byte) 9, (byte) -18, (byte) -73, (byte) 112, Utf8.REPLACEMENT_BYTE, (byte) 97, (byte) -78, (byte) 25, (byte) -114, (byte) 78, (byte) -27, TarConstants.LF_GNUTYPE_LONGLINK, (byte) -109, (byte) -113, (byte) 93, (byte) -37, (byte) -87, (byte) -83, (byte) -15, (byte) -82, (byte) 46, (byte) -53, HttpTokens.CARRIAGE_RETURN, (byte) -4, (byte) -12, Framer.STDIN_FRAME_PREFIX, (byte) 70, (byte) 110, (byte) 29, (byte) -105, (byte) -24, (byte) -47, (byte) -23, (byte) 77, TarConstants.LF_CONTIG, (byte) -91, (byte) 117, (byte) 94, (byte) -125, (byte) -98, (byte) -85, (byte) -126, (byte) -99, (byte) -71, (byte) 28, (byte) -32, (byte) -51, (byte) 73, (byte) -119, (byte) 1, (byte) -74, (byte) -67, TarConstants.LF_PAX_EXTENDED_HEADER_UC, (byte) 36, (byte) -94, Framer.STDIN_REQUEST_FRAME_PREFIX, (byte) 56, (byte) 120, (byte) -103, (byte) 21, (byte) -112, (byte) 80, (byte) -72, (byte) -107, (byte) -28, (byte) -48, (byte) -111, (byte) -57, (byte) -50, (byte) -19, (byte) 15, (byte) -76, (byte) 111, (byte) -96, (byte) -52, (byte) -16, (byte) 2, (byte) 74, (byte) 121, (byte) -61, (byte) -34, (byte) -93, (byte) -17, (byte) -22, (byte) 81, (byte) -26, (byte) 107, (byte) 24, (byte) -20, (byte) 27, (byte) 44, ByteCompanionObject.MIN_VALUE, (byte) -9, (byte) 116, (byte) -25, (byte) -1, Framer.ENTER_FRAME_PREFIX, (byte) 90, (byte) 106, (byte) 84, (byte) 30, (byte) 65, (byte) 49, (byte) -110, TarConstants.LF_DIR, (byte) -60, TarConstants.LF_CHR, (byte) 7, (byte) 10, (byte) -70, (byte) 126, (byte) 14, TarConstants.LF_BLK, (byte) -120, (byte) -79, (byte) -104, (byte) 124, (byte) -13, (byte) 61, (byte) 96, (byte) 108, (byte) 123, (byte) -54, (byte) -45, (byte) 31, (byte) 50, (byte) 101, (byte) 4, (byte) 40, (byte) 100, (byte) -66, (byte) -123, (byte) -101, (byte) 47, (byte) 89, (byte) -118, (byte) -41, (byte) -80, (byte) 37, (byte) -84, (byte) -81, (byte) 18, (byte) 3, (byte) -30, (byte) -14};
    private final int[] BRC;
    private final int[] F;
    private final int[] LFSR;
    private final byte[] keyStream;
    private int theIndex;
    private int theIterations;
    private Zuc128CoreEngine theResetState;

    protected Zuc128CoreEngine() {
        this.LFSR = new int[16];
        this.F = new int[2];
        this.BRC = new int[4];
        this.keyStream = new byte[4];
    }

    protected Zuc128CoreEngine(Zuc128CoreEngine zuc128CoreEngine) {
        this.LFSR = new int[16];
        this.F = new int[2];
        this.BRC = new int[4];
        this.keyStream = new byte[4];
        reset(zuc128CoreEngine);
    }

    private int AddM(int i, int i2) {
        i += i2;
        return (Integer.MAX_VALUE & i) + (i >>> 31);
    }

    private void BitReorganization() {
        int[] iArr = this.BRC;
        int[] iArr2 = this.LFSR;
        iArr[0] = ((iArr2[15] & 2147450880) << 1) | (iArr2[14] & 65535);
        iArr[1] = ((iArr2[11] & 65535) << 16) | (iArr2[9] >>> 15);
        iArr[2] = ((iArr2[7] & 65535) << 16) | (iArr2[5] >>> 15);
        iArr[3] = (iArr2[0] >>> 15) | ((iArr2[2] & 65535) << 16);
    }

    private static int L1(int i) {
        return ROT(i, 24) ^ (((ROT(i, 2) ^ i) ^ ROT(i, 10)) ^ ROT(i, 18));
    }

    private static int L2(int i) {
        return ROT(i, 30) ^ (((ROT(i, 8) ^ i) ^ ROT(i, 14)) ^ ROT(i, 22));
    }

    private void LFSRWithInitialisationMode(int i) {
        int[] iArr = this.LFSR;
        i = AddM(AddM(AddM(AddM(AddM(AddM(iArr[0], MulByPow2(iArr[0], 8)), MulByPow2(this.LFSR[4], 20)), MulByPow2(this.LFSR[10], 21)), MulByPow2(this.LFSR[13], 17)), MulByPow2(this.LFSR[15], 15)), i);
        iArr = this.LFSR;
        iArr[0] = iArr[1];
        iArr[1] = iArr[2];
        iArr[2] = iArr[3];
        iArr[3] = iArr[4];
        iArr[4] = iArr[5];
        iArr[5] = iArr[6];
        iArr[6] = iArr[7];
        iArr[7] = iArr[8];
        iArr[8] = iArr[9];
        iArr[9] = iArr[10];
        iArr[10] = iArr[11];
        iArr[11] = iArr[12];
        iArr[12] = iArr[13];
        iArr[13] = iArr[14];
        iArr[14] = iArr[15];
        iArr[15] = i;
    }

    private void LFSRWithWorkMode() {
        int[] iArr = this.LFSR;
        int AddM = AddM(AddM(AddM(AddM(AddM(iArr[0], MulByPow2(iArr[0], 8)), MulByPow2(this.LFSR[4], 20)), MulByPow2(this.LFSR[10], 21)), MulByPow2(this.LFSR[13], 17)), MulByPow2(this.LFSR[15], 15));
        int[] iArr2 = this.LFSR;
        iArr2[0] = iArr2[1];
        iArr2[1] = iArr2[2];
        iArr2[2] = iArr2[3];
        iArr2[3] = iArr2[4];
        iArr2[4] = iArr2[5];
        iArr2[5] = iArr2[6];
        iArr2[6] = iArr2[7];
        iArr2[7] = iArr2[8];
        iArr2[8] = iArr2[9];
        iArr2[9] = iArr2[10];
        iArr2[10] = iArr2[11];
        iArr2[11] = iArr2[12];
        iArr2[12] = iArr2[13];
        iArr2[13] = iArr2[14];
        iArr2[14] = iArr2[15];
        iArr2[15] = AddM;
    }

    private static int MAKEU31(byte b, short s, byte b2) {
        return (((b & 255) << 23) | ((s & 65535) << 8)) | (b2 & 255);
    }

    private static int MAKEU32(byte b, byte b2, byte b3, byte b4) {
        return ((((b & 255) << 24) | ((b2 & 255) << 16)) | ((b3 & 255) << 8)) | (b4 & 255);
    }

    private static int MulByPow2(int i, int i2) {
        return ((i >>> (31 - i2)) | (i << i2)) & Integer.MAX_VALUE;
    }

    static int ROT(int i, int i2) {
        return (i >>> (32 - i2)) | (i << i2);
    }

    public static void encode32be(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) (i >> 24);
        bArr[i2 + 1] = (byte) (i >> 16);
        bArr[i2 + 2] = (byte) (i >> 8);
        bArr[i2 + 3] = (byte) i;
    }

    private void makeKeyStream() {
        encode32be(makeKeyStreamWord(), this.keyStream, 0);
    }

    private void setKeyAndIV(byte[] bArr, byte[] bArr2) {
        setKeyAndIV(this.LFSR, bArr, bArr2);
        int[] iArr = this.F;
        iArr[0] = 0;
        iArr[1] = 0;
        int i = 32;
        while (true) {
            BitReorganization();
            if (i > 0) {
                LFSRWithInitialisationMode(F() >>> 1);
                i--;
            } else {
                F();
                LFSRWithWorkMode();
                return;
            }
        }
    }

    int F() {
        int[] iArr = this.BRC;
        int i = iArr[0];
        int[] iArr2 = this.F;
        i = (i ^ iArr2[0]) + iArr2[1];
        int i2 = iArr2[0] + iArr[1];
        int i3 = iArr[2] ^ iArr2[1];
        int L1 = L1((i2 << 16) | (i3 >>> 16));
        i3 = L2((i3 << 16) | (i2 >>> 16));
        int[] iArr3 = this.F;
        byte[] bArr = S0;
        byte b = bArr[L1 >>> 24];
        byte[] bArr2 = S1;
        iArr3[0] = MAKEU32(b, bArr2[(L1 >>> 16) & 255], bArr[(L1 >>> 8) & 255], bArr2[L1 & 255]);
        int[] iArr4 = this.F;
        byte[] bArr3 = S0;
        byte b2 = bArr3[i3 >>> 24];
        bArr = S1;
        iArr4[1] = MAKEU32(b2, bArr[(i3 >>> 16) & 255], bArr3[(i3 >>> 8) & 255], bArr[i3 & 255]);
        return i;
    }

    public Memoable copy() {
        return new Zuc128CoreEngine(this);
    }

    public String getAlgorithmName() {
        return "Zuc-128";
    }

    protected int getMaxIterations() {
        return 2047;
    }

    public void init(boolean z, CipherParameters cipherParameters) {
        byte[] iv;
        byte[] bArr = null;
        if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            iv = parametersWithIV.getIV();
            cipherParameters = parametersWithIV.getParameters();
        } else {
            iv = null;
        }
        if (cipherParameters instanceof KeyParameter) {
            bArr = ((KeyParameter) cipherParameters).getKey();
        }
        this.theIndex = 0;
        this.theIterations = 0;
        setKeyAndIV(bArr, iv);
        this.theResetState = (Zuc128CoreEngine) copy();
    }

    protected int makeKeyStreamWord() {
        int i = this.theIterations;
        this.theIterations = i + 1;
        if (i < getMaxIterations()) {
            BitReorganization();
            i = F() ^ this.BRC[3];
            LFSRWithWorkMode();
            return i;
        }
        throw new IllegalStateException("Too much data processed by singleKey/IV");
    }

    public int processBytes(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        if (this.theResetState == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(getAlgorithmName());
            stringBuilder.append(" not initialised");
            throw new IllegalStateException(stringBuilder.toString());
        } else if (i + i2 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i3 + i2 <= bArr2.length) {
            for (int i4 = 0; i4 < i2; i4++) {
                bArr2[i4 + i3] = returnByte(bArr[i4 + i]);
            }
            return i2;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public void reset() {
        Memoable memoable = this.theResetState;
        if (memoable != null) {
            reset(memoable);
        }
    }

    public void reset(Memoable memoable) {
        Zuc128CoreEngine zuc128CoreEngine = (Zuc128CoreEngine) memoable;
        Object obj = zuc128CoreEngine.LFSR;
        Object obj2 = this.LFSR;
        System.arraycopy(obj, 0, obj2, 0, obj2.length);
        obj = zuc128CoreEngine.F;
        obj2 = this.F;
        System.arraycopy(obj, 0, obj2, 0, obj2.length);
        obj = zuc128CoreEngine.BRC;
        obj2 = this.BRC;
        System.arraycopy(obj, 0, obj2, 0, obj2.length);
        obj = zuc128CoreEngine.keyStream;
        obj2 = this.keyStream;
        System.arraycopy(obj, 0, obj2, 0, obj2.length);
        this.theIndex = zuc128CoreEngine.theIndex;
        this.theIterations = zuc128CoreEngine.theIterations;
        this.theResetState = zuc128CoreEngine;
    }

    public byte returnByte(byte b) {
        if (this.theIndex == 0) {
            makeKeyStream();
        }
        byte[] bArr = this.keyStream;
        int i = this.theIndex;
        b = (byte) (b ^ bArr[i]);
        this.theIndex = (i + 1) % 4;
        return b;
    }

    protected void setKeyAndIV(int[] iArr, byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length != 16) {
            throw new IllegalArgumentException("A key of 16 bytes is needed");
        } else if (bArr2 == null || bArr2.length != 16) {
            throw new IllegalArgumentException("An IV of 16 bytes is needed");
        } else {
            this.LFSR[0] = MAKEU31(bArr[0], EK_d[0], bArr2[0]);
            this.LFSR[1] = MAKEU31(bArr[1], EK_d[1], bArr2[1]);
            this.LFSR[2] = MAKEU31(bArr[2], EK_d[2], bArr2[2]);
            this.LFSR[3] = MAKEU31(bArr[3], EK_d[3], bArr2[3]);
            this.LFSR[4] = MAKEU31(bArr[4], EK_d[4], bArr2[4]);
            this.LFSR[5] = MAKEU31(bArr[5], EK_d[5], bArr2[5]);
            this.LFSR[6] = MAKEU31(bArr[6], EK_d[6], bArr2[6]);
            this.LFSR[7] = MAKEU31(bArr[7], EK_d[7], bArr2[7]);
            this.LFSR[8] = MAKEU31(bArr[8], EK_d[8], bArr2[8]);
            this.LFSR[9] = MAKEU31(bArr[9], EK_d[9], bArr2[9]);
            this.LFSR[10] = MAKEU31(bArr[10], EK_d[10], bArr2[10]);
            this.LFSR[11] = MAKEU31(bArr[11], EK_d[11], bArr2[11]);
            this.LFSR[12] = MAKEU31(bArr[12], EK_d[12], bArr2[12]);
            this.LFSR[13] = MAKEU31(bArr[13], EK_d[13], bArr2[13]);
            this.LFSR[14] = MAKEU31(bArr[14], EK_d[14], bArr2[14]);
            this.LFSR[15] = MAKEU31(bArr[15], EK_d[15], bArr2[15]);
        }
    }
}
