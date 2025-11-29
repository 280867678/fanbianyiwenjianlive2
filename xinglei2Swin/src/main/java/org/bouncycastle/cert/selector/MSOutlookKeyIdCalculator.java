package org.bouncycastle.cert.selector;

import kotlin.jvm.internal.ByteCompanionObject;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;
import org.bouncycastle.util.Pack;

class MSOutlookKeyIdCalculator {

    private static abstract class GeneralDigest {
        private static final int BYTE_LENGTH = 64;
        private long byteCount;
        private byte[] xBuf;
        private int xBufOff;

        protected GeneralDigest() {
            this.xBuf = new byte[4];
            this.xBufOff = 0;
        }

        protected GeneralDigest(GeneralDigest generalDigest) {
            this.xBuf = new byte[generalDigest.xBuf.length];
            copyIn(generalDigest);
        }

        protected void copyIn(GeneralDigest generalDigest) {
            Object obj = generalDigest.xBuf;
            System.arraycopy(obj, 0, this.xBuf, 0, obj.length);
            this.xBufOff = generalDigest.xBufOff;
            this.byteCount = generalDigest.byteCount;
        }

        public void finish() {
            long j = this.byteCount << 3;
            byte b = ByteCompanionObject.MIN_VALUE;
            while (true) {
                update(b);
                if (this.xBufOff != 0) {
                    b = (byte) 0;
                } else {
                    processLength(j);
                    processBlock();
                    return;
                }
            }
        }

        protected abstract void processBlock();

        protected abstract void processLength(long j);

        protected abstract void processWord(byte[] bArr, int i);

        public void reset() {
            this.byteCount = 0;
            this.xBufOff = 0;
            int i = 0;
            while (true) {
                byte[] bArr = this.xBuf;
                if (i < bArr.length) {
                    bArr[i] = (byte) 0;
                    i++;
                } else {
                    return;
                }
            }
        }

        public void update(byte b) {
            byte[] bArr = this.xBuf;
            int i = this.xBufOff;
            this.xBufOff = i + 1;
            bArr[i] = b;
            if (this.xBufOff == bArr.length) {
                processWord(bArr, 0);
                this.xBufOff = 0;
            }
            this.byteCount++;
        }

        public void update(byte[] bArr, int i, int i2) {
            while (this.xBufOff != 0 && i2 > 0) {
                update(bArr[i]);
                i++;
                i2--;
            }
            while (i2 > this.xBuf.length) {
                processWord(bArr, i);
                byte[] bArr2 = this.xBuf;
                i += bArr2.length;
                i2 -= bArr2.length;
                this.byteCount += (long) bArr2.length;
            }
            while (i2 > 0) {
                update(bArr[i]);
                i++;
                i2--;
            }
        }
    }

    private static class SHA1Digest extends GeneralDigest {
        private static final int DIGEST_LENGTH = 20;
        private static final int Y1 = 1518500249;
        private static final int Y2 = 1859775393;
        private static final int Y3 = -1894007588;
        private static final int Y4 = -899497514;
        private int H1;
        private int H2;
        private int H3;
        private int H4;
        private int H5;
        private int[] X = new int[80];
        private int xOff;

        public SHA1Digest() {
            reset();
        }

        private int f(int i, int i2, int i3) {
            return ((i ^ -1) & i3) | (i2 & i);
        }

        private int g(int i, int i2, int i3) {
            return ((i & i3) | (i & i2)) | (i2 & i3);
        }

        private int h(int i, int i2, int i3) {
            return (i ^ i2) ^ i3;
        }

        public int doFinal(byte[] bArr, int i) {
            finish();
            Pack.intToBigEndian(this.H1, bArr, i);
            Pack.intToBigEndian(this.H2, bArr, i + 4);
            Pack.intToBigEndian(this.H3, bArr, i + 8);
            Pack.intToBigEndian(this.H4, bArr, i + 12);
            Pack.intToBigEndian(this.H5, bArr, i + 16);
            reset();
            return 20;
        }

        public String getAlgorithmName() {
            return McElieceCCA2KeyGenParameterSpec.SHA1;
        }

        public int getDigestSize() {
            return 20;
        }

        protected void processBlock() {
            int i;
            int i2;
            for (i = 16; i < 80; i++) {
                int[] iArr = this.X;
                i2 = ((iArr[i - 3] ^ iArr[i - 8]) ^ iArr[i - 14]) ^ iArr[i - 16];
                iArr[i] = (i2 >>> 31) | (i2 << 1);
            }
            i = this.H1;
            int i3 = this.H2;
            i2 = this.H3;
            int i4 = this.H4;
            int i5 = this.H5;
            int i6 = i4;
            int i7 = 0;
            i4 = i2;
            i2 = i3;
            i3 = i;
            i = 0;
            while (i < 4) {
                int i8 = i7 + 1;
                i5 += ((((i3 << 5) | (i3 >>> 27)) + f(i2, i4, i6)) + this.X[i7]) + Y1;
                i2 = (i2 >>> 2) | (i2 << 30);
                int i9 = i8 + 1;
                i6 += ((((i5 << 5) | (i5 >>> 27)) + f(i3, i2, i4)) + this.X[i8]) + Y1;
                i3 = (i3 >>> 2) | (i3 << 30);
                i8 = i9 + 1;
                i4 += ((((i6 << 5) | (i6 >>> 27)) + f(i5, i3, i2)) + this.X[i9]) + Y1;
                i5 = (i5 >>> 2) | (i5 << 30);
                i9 = i8 + 1;
                i2 += ((((i4 << 5) | (i4 >>> 27)) + f(i6, i5, i3)) + this.X[i8]) + Y1;
                i6 = (i6 >>> 2) | (i6 << 30);
                i3 += ((((i2 << 5) | (i2 >>> 27)) + f(i4, i6, i5)) + this.X[i9]) + Y1;
                i4 = (i4 >>> 2) | (i4 << 30);
                i++;
                i7 = i9 + 1;
            }
            i = 0;
            while (i < 4) {
                i9 = i7 + 1;
                i5 += ((((i3 << 5) | (i3 >>> 27)) + h(i2, i4, i6)) + this.X[i7]) + Y2;
                i2 = (i2 >>> 2) | (i2 << 30);
                int i10 = i9 + 1;
                i6 += ((((i5 << 5) | (i5 >>> 27)) + h(i3, i2, i4)) + this.X[i9]) + Y2;
                i3 = (i3 >>> 2) | (i3 << 30);
                i9 = i10 + 1;
                i4 += ((((i6 << 5) | (i6 >>> 27)) + h(i5, i3, i2)) + this.X[i10]) + Y2;
                i5 = (i5 >>> 2) | (i5 << 30);
                i10 = i9 + 1;
                i2 += ((((i4 << 5) | (i4 >>> 27)) + h(i6, i5, i3)) + this.X[i9]) + Y2;
                i6 = (i6 >>> 2) | (i6 << 30);
                i3 += ((((i2 << 5) | (i2 >>> 27)) + h(i4, i6, i5)) + this.X[i10]) + Y2;
                i4 = (i4 >>> 2) | (i4 << 30);
                i++;
                i7 = i10 + 1;
            }
            i = 0;
            while (i < 4) {
                i9 = i7 + 1;
                i5 += ((((i3 << 5) | (i3 >>> 27)) + g(i2, i4, i6)) + this.X[i7]) + Y3;
                i2 = (i2 >>> 2) | (i2 << 30);
                i10 = i9 + 1;
                i6 += ((((i5 << 5) | (i5 >>> 27)) + g(i3, i2, i4)) + this.X[i9]) + Y3;
                i3 = (i3 >>> 2) | (i3 << 30);
                i9 = i10 + 1;
                i4 += ((((i6 << 5) | (i6 >>> 27)) + g(i5, i3, i2)) + this.X[i10]) + Y3;
                i5 = (i5 >>> 2) | (i5 << 30);
                i10 = i9 + 1;
                i2 += ((((i4 << 5) | (i4 >>> 27)) + g(i6, i5, i3)) + this.X[i9]) + Y3;
                i6 = (i6 >>> 2) | (i6 << 30);
                i3 += ((((i2 << 5) | (i2 >>> 27)) + g(i4, i6, i5)) + this.X[i10]) + Y3;
                i4 = (i4 >>> 2) | (i4 << 30);
                i++;
                i7 = i10 + 1;
            }
            i = 0;
            while (i <= 3) {
                i8 = i7 + 1;
                i5 += ((((i3 << 5) | (i3 >>> 27)) + h(i2, i4, i6)) + this.X[i7]) + Y4;
                i2 = (i2 >>> 2) | (i2 << 30);
                i9 = i8 + 1;
                i6 += ((((i5 << 5) | (i5 >>> 27)) + h(i3, i2, i4)) + this.X[i8]) + Y4;
                i3 = (i3 >>> 2) | (i3 << 30);
                i8 = i9 + 1;
                i4 += ((((i6 << 5) | (i6 >>> 27)) + h(i5, i3, i2)) + this.X[i9]) + Y4;
                i5 = (i5 >>> 2) | (i5 << 30);
                i9 = i8 + 1;
                i2 += ((((i4 << 5) | (i4 >>> 27)) + h(i6, i5, i3)) + this.X[i8]) + Y4;
                i6 = (i6 >>> 2) | (i6 << 30);
                i3 += ((((i2 << 5) | (i2 >>> 27)) + h(i4, i6, i5)) + this.X[i9]) + Y4;
                i4 = (i4 >>> 2) | (i4 << 30);
                i++;
                i7 = i9 + 1;
            }
            this.H1 += i3;
            this.H2 += i2;
            this.H3 += i4;
            this.H4 += i6;
            this.H5 += i5;
            this.xOff = 0;
            for (i = 0; i < 16; i++) {
                this.X[i] = 0;
            }
        }

        protected void processLength(long j) {
            if (this.xOff > 14) {
                processBlock();
            }
            int[] iArr = this.X;
            iArr[14] = (int) (j >>> 32);
            iArr[15] = (int) (j & -1);
        }

        protected void processWord(byte[] bArr, int i) {
            i++;
            i++;
            int i2 = (bArr[i + 1] & 255) | (((bArr[i] << 24) | ((bArr[i] & 255) << 16)) | ((bArr[i] & 255) << 8));
            int[] iArr = this.X;
            int i3 = this.xOff;
            iArr[i3] = i2;
            i3++;
            this.xOff = i3;
            if (i3 == 16) {
                processBlock();
            }
        }

        public void reset() {
            super.reset();
            this.H1 = 1732584193;
            this.H2 = -271733879;
            this.H3 = -1732584194;
            this.H4 = 271733878;
            this.H5 = -1009589776;
            this.xOff = 0;
            int i = 0;
            while (true) {
                int[] iArr = this.X;
                if (i != iArr.length) {
                    iArr[i] = 0;
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    MSOutlookKeyIdCalculator() {
    }

    static byte[] calculateKeyId(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new org.bouncycastle.cert.selector.MSOutlookKeyIdCalculator$SHA1Digest;
        r0.<init>();
        r1 = r0.getDigestSize();
        r1 = new byte[r1];
        r2 = 0;
        r3 = "DER";	 Catch:{ IOException -> 0x001a }
        r4 = r4.getEncoded(r3);	 Catch:{ IOException -> 0x001a }
        r3 = r4.length;
        r0.update(r4, r2, r3);
        r0.doFinal(r1, r2);
        return r1;
    L_0x001a:
        r4 = new byte[r2];
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.cert.selector.MSOutlookKeyIdCalculator.calculateKeyId(org.bouncycastle.asn1.x509.SubjectPublicKeyInfo):byte[]");
    }
}
