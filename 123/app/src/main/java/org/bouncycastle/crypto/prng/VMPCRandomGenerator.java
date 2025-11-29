package org.bouncycastle.crypto.prng;

import com.facebook.stetho.dumpapp.Framer;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import okio.Utf8;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.math.ec.Tnaf;
import org.bouncycastle.util.Pack;
import org.eclipse.jetty.http.HttpTokens;

/* loaded from: classes3.dex */
public class VMPCRandomGenerator implements RandomGenerator {
    private byte n = 0;
    private byte[] P = {-69, 44, 98, ByteCompanionObject.MAX_VALUE, -75, -86, -44, HttpTokens.CARRIAGE_RETURN, -127, -2, -78, -126, -53, -96, -95, 8, 24, 113, 86, -24, 73, 2, Tnaf.POW_2_WIDTH, -60, -34, TarConstants.LF_DIR, -91, -20, ByteCompanionObject.MIN_VALUE, 18, -72, 105, -38, 47, 117, -52, -94, 9, TarConstants.LF_FIFO, 3, 97, Framer.STDIN_FRAME_PREFIX, -3, -32, -35, 5, 67, -112, -83, -56, -31, -81, 87, -101, TarConstants.LF_GNUTYPE_LONGNAME, -40, 81, -82, 80, -123, 60, 10, -28, -13, -100, 38, 35, TarConstants.LF_GNUTYPE_SPARSE, -55, -125, -105, 70, -79, -103, 100, 49, 119, -43, 29, -42, 120, -67, 94, -80, -118, 34, 56, -8, 104, 43, 42, -59, -45, -9, PSSSigner.TRAILER_IMPLICIT, 111, -33, 4, -27, -107, 62, 37, -122, -90, 11, -113, -15, 36, 14, -41, 64, -77, -49, 126, 6, 21, -102, 77, 28, -93, -37, 50, -110, TarConstants.LF_PAX_EXTENDED_HEADER_UC, 17, 39, -12, 89, -48, 78, 106, 23, 91, -84, -1, 7, -64, 101, 121, -4, -57, -51, 118, 66, 93, -25, HttpTokens.COLON, TarConstants.LF_BLK, 122, TarConstants.LF_NORMAL, 40, 15, 115, 1, -7, -47, -46, 25, -23, -111, -71, 90, -19, 65, 109, -76, -61, -98, -65, 99, -6, 31, TarConstants.LF_CHR, 96, 71, -119, -16, -106, 26, Framer.STDIN_REQUEST_FRAME_PREFIX, -109, 61, TarConstants.LF_CONTIG, TarConstants.LF_GNUTYPE_LONGLINK, -39, -88, -63, 27, -10, 57, -117, -73, 12, HttpTokens.SPACE, -50, -120, 110, -74, 116, -114, -115, 22, 41, -14, -121, -11, -21, 112, -29, -5, 85, -97, -58, 68, 74, 69, 125, -30, 107, 92, 108, 102, -87, -116, -18, -124, 19, -89, 30, -99, -36, TarConstants.LF_PAX_GLOBAL_EXTENDED_HEADER, 72, -70, 46, -26, -92, -85, 124, -108, 0, Framer.ENTER_FRAME_PREFIX, -17, -22, -66, -54, 114, 79, 82, -104, Utf8.REPLACEMENT_BYTE, -62, 20, 123, HttpTokens.SEMI_COLON, 84};
    private byte s = -66;

    @Override // org.bouncycastle.crypto.prng.RandomGenerator
    public void addSeedMaterial(long j) {
        addSeedMaterial(Pack.longToBigEndian(j));
    }

    @Override // org.bouncycastle.crypto.prng.RandomGenerator
    public void addSeedMaterial(byte[] bArr) {
        for (byte b : bArr) {
            byte[] bArr2 = this.P;
            byte b2 = this.s;
            byte b3 = this.n;
            this.s = bArr2[(b2 + bArr2[b3 & UByte.MAX_VALUE] + b) & 255];
            byte b4 = bArr2[b3 & UByte.MAX_VALUE];
            int i = b3 & UByte.MAX_VALUE;
            byte b5 = this.s;
            bArr2[i] = bArr2[b5 & UByte.MAX_VALUE];
            bArr2[b5 & UByte.MAX_VALUE] = b4;
            this.n = (byte) ((b3 + 1) & 255);
        }
    }

    @Override // org.bouncycastle.crypto.prng.RandomGenerator
    public void nextBytes(byte[] bArr) {
        nextBytes(bArr, 0, bArr.length);
    }

    @Override // org.bouncycastle.crypto.prng.RandomGenerator
    public void nextBytes(byte[] bArr, int i, int i2) {
        synchronized (this.P) {
            int i3 = i2 + i;
            while (i != i3) {
                this.s = this.P[(this.s + this.P[this.n & UByte.MAX_VALUE]) & 255];
                bArr[i] = this.P[(this.P[this.P[this.s & UByte.MAX_VALUE] & UByte.MAX_VALUE] + 1) & 255];
                byte b = this.P[this.n & UByte.MAX_VALUE];
                this.P[this.n & UByte.MAX_VALUE] = this.P[this.s & UByte.MAX_VALUE];
                this.P[this.s & UByte.MAX_VALUE] = b;
                this.n = (byte) ((this.n + 1) & 255);
                i++;
            }
        }
    }
}
