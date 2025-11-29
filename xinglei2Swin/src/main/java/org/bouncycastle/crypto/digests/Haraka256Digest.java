package org.bouncycastle.crypto.digests;

import com.facebook.stetho.dumpapp.Framer;
import java.lang.reflect.Array;
import kotlin.jvm.internal.ByteCompanionObject;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.math.ec.Tnaf;
import org.bouncycastle.util.Arrays;
import org.eclipse.jetty.http.HttpTokens;

public class Haraka256Digest extends HarakaBase {
    private static final byte[][] RC = new byte[][]{new byte[]{(byte) 6, (byte) -124, (byte) 112, TarConstants.LF_GNUTYPE_LONGNAME, (byte) -26, HttpTokens.SPACE, (byte) -64, (byte) 10, (byte) -78, (byte) -59, (byte) -2, (byte) -16, (byte) 117, (byte) -127, (byte) 123, (byte) -99}, new byte[]{(byte) -117, (byte) 102, (byte) -76, (byte) -31, (byte) -120, (byte) -13, (byte) -96, (byte) 107, (byte) 100, (byte) 15, (byte) 107, (byte) -92, (byte) 47, (byte) 8, (byte) -9, (byte) 23}, new byte[]{TarConstants.LF_BLK, (byte) 2, (byte) -34, Framer.STDIN_FRAME_PREFIX, TarConstants.LF_GNUTYPE_SPARSE, (byte) -14, (byte) -124, (byte) -104, (byte) -49, (byte) 2, (byte) -99, (byte) 96, (byte) -97, (byte) 2, (byte) -111, (byte) 20}, new byte[]{(byte) 14, (byte) -42, (byte) -22, (byte) -26, (byte) 46, (byte) 123, (byte) 79, (byte) 8, (byte) -69, (byte) -13, PSSSigner.TRAILER_IMPLICIT, (byte) -81, (byte) -3, (byte) 91, (byte) 79, (byte) 121}, new byte[]{(byte) -53, (byte) -49, (byte) -80, (byte) -53, (byte) 72, (byte) 114, (byte) 68, (byte) -117, (byte) 121, (byte) -18, (byte) -51, (byte) 28, (byte) -66, (byte) 57, (byte) 112, (byte) 68}, new byte[]{(byte) 126, (byte) -22, (byte) -51, (byte) -18, (byte) 110, (byte) -112, (byte) 50, (byte) -73, (byte) -115, TarConstants.LF_GNUTYPE_SPARSE, TarConstants.LF_DIR, (byte) -19, (byte) 43, (byte) -118, (byte) 5, (byte) 123}, new byte[]{TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, (byte) -62, (byte) -113, (byte) 67, (byte) 94, (byte) 46, (byte) 124, (byte) -48, (byte) -30, (byte) 65, (byte) 39, (byte) 97, (byte) -38, (byte) 79, (byte) -17, (byte) 27}, new byte[]{(byte) 41, (byte) 36, (byte) -39, (byte) -80, (byte) -81, (byte) -54, (byte) -52, (byte) 7, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, Framer.STDIN_REQUEST_FRAME_PREFIX, (byte) -3, (byte) -30, (byte) 31, (byte) -57, (byte) 11, HttpTokens.SEMI_COLON}, new byte[]{(byte) -85, (byte) 77, (byte) 99, (byte) -15, (byte) -26, (byte) -122, ByteCompanionObject.MAX_VALUE, (byte) -23, (byte) -20, (byte) -37, (byte) -113, (byte) -54, (byte) -71, (byte) -44, (byte) 101, (byte) -18}, new byte[]{(byte) 28, TarConstants.LF_NORMAL, (byte) -65, (byte) -124, (byte) -44, (byte) -73, (byte) -51, (byte) 100, (byte) 91, (byte) 42, (byte) 64, (byte) 79, (byte) -83, (byte) 3, (byte) 126, TarConstants.LF_CHR}, new byte[]{(byte) -78, (byte) -52, (byte) 11, (byte) -71, (byte) -108, (byte) 23, (byte) 35, (byte) -65, (byte) 105, (byte) 2, (byte) -117, (byte) 46, (byte) -115, (byte) -10, (byte) -104, (byte) 0}, new byte[]{(byte) -6, (byte) 4, (byte) 120, (byte) -90, (byte) -34, (byte) 111, (byte) 85, (byte) 114, (byte) 74, (byte) -86, (byte) -98, (byte) -56, (byte) 92, (byte) -99, Framer.STDIN_FRAME_PREFIX, (byte) -118}, new byte[]{(byte) -33, (byte) -76, (byte) -97, (byte) 43, (byte) 107, (byte) 119, (byte) 42, (byte) 18, (byte) 14, (byte) -6, (byte) 79, (byte) 46, (byte) 41, (byte) 18, (byte) -97, (byte) -44}, new byte[]{(byte) 30, (byte) -95, (byte) 3, (byte) 68, (byte) -12, (byte) 73, (byte) -94, TarConstants.LF_FIFO, (byte) 50, (byte) -42, (byte) 17, (byte) -82, (byte) -69, (byte) 106, (byte) 18, (byte) -18}, new byte[]{(byte) -81, (byte) 4, (byte) 73, (byte) -120, TarConstants.LF_GNUTYPE_LONGLINK, (byte) 5, (byte) 0, (byte) -124, Framer.STDIN_REQUEST_FRAME_PREFIX, (byte) -106, (byte) 0, (byte) -55, (byte) -100, (byte) -88, (byte) -20, (byte) -90}, new byte[]{Framer.ENTER_FRAME_PREFIX, (byte) 2, (byte) 94, (byte) -40, (byte) -99, (byte) 25, (byte) -100, (byte) 79, (byte) 120, (byte) -94, (byte) -57, (byte) -29, (byte) 39, (byte) -27, (byte) -109, (byte) -20}, new byte[]{(byte) -65, HttpTokens.COLON, (byte) -86, (byte) -8, (byte) -89, (byte) 89, (byte) -55, (byte) -73, (byte) -71, (byte) 40, (byte) 46, (byte) -51, (byte) -126, (byte) -44, (byte) 1, (byte) 115}, new byte[]{(byte) 98, (byte) 96, (byte) 112, HttpTokens.CARRIAGE_RETURN, (byte) 97, (byte) -122, (byte) -80, (byte) 23, TarConstants.LF_CONTIG, (byte) -14, (byte) -17, (byte) -39, Tnaf.POW_2_WIDTH, TarConstants.LF_NORMAL, (byte) 125, (byte) 107}, new byte[]{(byte) 90, (byte) -54, (byte) 69, (byte) -62, Framer.ENTER_FRAME_PREFIX, TarConstants.LF_NORMAL, (byte) 4, (byte) 67, (byte) -127, (byte) -62, (byte) -111, TarConstants.LF_GNUTYPE_SPARSE, (byte) -10, (byte) -4, (byte) -102, (byte) -58}, new byte[]{(byte) -110, (byte) 35, (byte) -105, (byte) 60, (byte) 34, (byte) 107, (byte) 104, (byte) -69, (byte) 44, (byte) -81, (byte) -110, (byte) -24, TarConstants.LF_FIFO, (byte) -47, (byte) -108, HttpTokens.COLON}};
    private final byte[] buffer;
    private int off;

    public Haraka256Digest() {
        this.buffer = new byte[32];
    }

    public Haraka256Digest(Haraka256Digest haraka256Digest) {
        this.buffer = Arrays.clone(haraka256Digest.buffer);
        this.off = haraka256Digest.off;
    }

    private int haraka256256(byte[] bArr, byte[] bArr2, int i) {
        Class cls = byte.class;
        byte[][] bArr3 = (byte[][]) Array.newInstance(cls, new int[]{2, 16});
        byte[][] bArr4 = (byte[][]) Array.newInstance(cls, new int[]{2, 16});
        System.arraycopy(bArr, 0, bArr3[0], 0, 16);
        System.arraycopy(bArr, 16, bArr3[1], 0, 16);
        bArr3[0] = HarakaBase.aesEnc(bArr3[0], RC[0]);
        bArr3[1] = HarakaBase.aesEnc(bArr3[1], RC[1]);
        bArr3[0] = HarakaBase.aesEnc(bArr3[0], RC[2]);
        bArr3[1] = HarakaBase.aesEnc(bArr3[1], RC[3]);
        mix256(bArr3, bArr4);
        bArr3[0] = HarakaBase.aesEnc(bArr4[0], RC[4]);
        bArr3[1] = HarakaBase.aesEnc(bArr4[1], RC[5]);
        bArr3[0] = HarakaBase.aesEnc(bArr3[0], RC[6]);
        bArr3[1] = HarakaBase.aesEnc(bArr3[1], RC[7]);
        mix256(bArr3, bArr4);
        bArr3[0] = HarakaBase.aesEnc(bArr4[0], RC[8]);
        bArr3[1] = HarakaBase.aesEnc(bArr4[1], RC[9]);
        bArr3[0] = HarakaBase.aesEnc(bArr3[0], RC[10]);
        bArr3[1] = HarakaBase.aesEnc(bArr3[1], RC[11]);
        mix256(bArr3, bArr4);
        bArr3[0] = HarakaBase.aesEnc(bArr4[0], RC[12]);
        bArr3[1] = HarakaBase.aesEnc(bArr4[1], RC[13]);
        bArr3[0] = HarakaBase.aesEnc(bArr3[0], RC[14]);
        bArr3[1] = HarakaBase.aesEnc(bArr3[1], RC[15]);
        mix256(bArr3, bArr4);
        bArr3[0] = HarakaBase.aesEnc(bArr4[0], RC[16]);
        bArr3[1] = HarakaBase.aesEnc(bArr4[1], RC[17]);
        bArr3[0] = HarakaBase.aesEnc(bArr3[0], RC[18]);
        bArr3[1] = HarakaBase.aesEnc(bArr3[1], RC[19]);
        mix256(bArr3, bArr4);
        bArr3[0] = HarakaBase.xor(bArr4[0], bArr, 0);
        bArr3[1] = HarakaBase.xor(bArr4[1], bArr, 16);
        System.arraycopy(bArr3[0], 0, bArr2, i, 16);
        System.arraycopy(bArr3[1], 0, bArr2, i + 16, 16);
        return 32;
    }

    private void mix256(byte[][] bArr, byte[][] bArr2) {
        System.arraycopy(bArr[0], 0, bArr2[0], 0, 4);
        System.arraycopy(bArr[1], 0, bArr2[0], 4, 4);
        System.arraycopy(bArr[0], 4, bArr2[0], 8, 4);
        System.arraycopy(bArr[1], 4, bArr2[0], 12, 4);
        System.arraycopy(bArr[0], 8, bArr2[1], 0, 4);
        System.arraycopy(bArr[1], 8, bArr2[1], 4, 4);
        System.arraycopy(bArr[0], 12, bArr2[1], 8, 4);
        System.arraycopy(bArr[1], 12, bArr2[1], 12, 4);
    }

    public int doFinal(byte[] bArr, int i) {
        if (this.off != 32) {
            throw new IllegalStateException("input must be exactly 32 bytes");
        } else if (bArr.length - i >= 32) {
            int haraka256256 = haraka256256(this.buffer, bArr, i);
            reset();
            return haraka256256;
        } else {
            throw new IllegalArgumentException("output too short to receive digest");
        }
    }

    public String getAlgorithmName() {
        return "Haraka-256";
    }

    public void reset() {
        this.off = 0;
        Arrays.clear(this.buffer);
    }

    public void update(byte b) {
        int i = this.off;
        if (i + 1 <= 32) {
            byte[] bArr = this.buffer;
            this.off = i + 1;
            bArr[i] = b;
            return;
        }
        throw new IllegalArgumentException("total input cannot be more than 32 bytes");
    }

    public void update(byte[] bArr, int i, int i2) {
        int i3 = this.off;
        if (i3 + i2 <= 32) {
            System.arraycopy(bArr, i, this.buffer, i3, i2);
            this.off += i2;
            return;
        }
        throw new IllegalArgumentException("total input cannot be more than 32 bytes");
    }
}
