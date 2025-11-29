package org.bouncycastle.crypto.digests;

import com.facebook.stetho.dumpapp.Framer;
import java.lang.reflect.Array;
import kotlin.jvm.internal.ByteCompanionObject;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.math.ec.Tnaf;
import org.bouncycastle.util.Arrays;
import org.eclipse.jetty.http.HttpTokens;

/* loaded from: classes4.dex */
public class Haraka256Digest extends HarakaBase {
    private static final byte[][] RC = {new byte[]{6, -124, 112, TarConstants.LF_GNUTYPE_LONGNAME, -26, HttpTokens.SPACE, -64, 10, -78, -59, -2, -16, 117, -127, 123, -99}, new byte[]{-117, 102, -76, -31, -120, -13, -96, 107, 100, 15, 107, -92, 47, 8, -9, 23}, new byte[]{TarConstants.LF_BLK, 2, -34, Framer.STDIN_FRAME_PREFIX, TarConstants.LF_GNUTYPE_SPARSE, -14, -124, -104, -49, 2, -99, 96, -97, 2, -111, 20}, new byte[]{14, -42, -22, -26, 46, 123, 79, 8, -69, -13, PSSSigner.TRAILER_IMPLICIT, -81, -3, 91, 79, 121}, new byte[]{-53, -49, -80, -53, 72, 114, 68, -117, 121, -18, -51, 28, -66, 57, 112, 68}, new byte[]{126, -22, -51, -18, 110, -112, 50, -73, -115, TarConstants.LF_GNUTYPE_SPARSE, TarConstants.LF_DIR, -19, 43, -118, 5, 123}, new byte[]{TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, -62, -113, 67, 94, 46, 124, -48, -30, 65, 39, 97, -38, 79, -17, 27}, new byte[]{41, 36, -39, -80, -81, -54, -52, 7, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, Framer.STDIN_REQUEST_FRAME_PREFIX, -3, -30, 31, -57, 11, HttpTokens.SEMI_COLON}, new byte[]{-85, 77, 99, -15, -26, -122, ByteCompanionObject.MAX_VALUE, -23, -20, -37, -113, -54, -71, -44, 101, -18}, new byte[]{28, TarConstants.LF_NORMAL, -65, -124, -44, -73, -51, 100, 91, 42, 64, 79, -83, 3, 126, TarConstants.LF_CHR}, new byte[]{-78, -52, 11, -71, -108, 23, 35, -65, 105, 2, -117, 46, -115, -10, -104, 0}, new byte[]{-6, 4, 120, -90, -34, 111, 85, 114, 74, -86, -98, -56, 92, -99, Framer.STDIN_FRAME_PREFIX, -118}, new byte[]{-33, -76, -97, 43, 107, 119, 42, 18, 14, -6, 79, 46, 41, 18, -97, -44}, new byte[]{30, -95, 3, 68, -12, 73, -94, TarConstants.LF_FIFO, 50, -42, 17, -82, -69, 106, 18, -18}, new byte[]{-81, 4, 73, -120, TarConstants.LF_GNUTYPE_LONGLINK, 5, 0, -124, Framer.STDIN_REQUEST_FRAME_PREFIX, -106, 0, -55, -100, -88, -20, -90}, new byte[]{Framer.ENTER_FRAME_PREFIX, 2, 94, -40, -99, 25, -100, 79, 120, -94, -57, -29, 39, -27, -109, -20}, new byte[]{-65, HttpTokens.COLON, -86, -8, -89, 89, -55, -73, -71, 40, 46, -51, -126, -44, 1, 115}, new byte[]{98, 96, 112, HttpTokens.CARRIAGE_RETURN, 97, -122, -80, 23, TarConstants.LF_CONTIG, -14, -17, -39, Tnaf.POW_2_WIDTH, TarConstants.LF_NORMAL, 125, 107}, new byte[]{90, -54, 69, -62, Framer.ENTER_FRAME_PREFIX, TarConstants.LF_NORMAL, 4, 67, -127, -62, -111, TarConstants.LF_GNUTYPE_SPARSE, -10, -4, -102, -58}, new byte[]{-110, 35, -105, 60, 34, 107, 104, -69, 44, -81, -110, -24, TarConstants.LF_FIFO, -47, -108, HttpTokens.COLON}};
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
        byte[][] bArr3 = (byte[][]) Array.newInstance(byte.class, 2, 16);
        byte[][] bArr4 = (byte[][]) Array.newInstance(byte.class, 2, 16);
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

    @Override // org.bouncycastle.crypto.Digest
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

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return "Haraka-256";
    }

    @Override // org.bouncycastle.crypto.Digest
    public void reset() {
        this.off = 0;
        Arrays.clear(this.buffer);
    }

    @Override // org.bouncycastle.crypto.Digest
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

    @Override // org.bouncycastle.crypto.Digest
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
