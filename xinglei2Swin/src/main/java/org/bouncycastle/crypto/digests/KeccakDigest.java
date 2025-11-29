package org.bouncycastle.crypto.digests;

import com.facebook.imagepipeline.memory.BitmapCounterConfig;
import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Pack;
import org.bouncycastle.util.encoders.Hex;

public class KeccakDigest implements ExtendedDigest {
    private static long[] KeccakRoundConstants = new long[]{1, 32898, -9223372036854742902L, -9223372034707259392L, 32907, 2147483649L, -9223372034707259263L, -9223372036854743031L, 138, 136, 2147516425L, 2147483658L, 2147516555L, -9223372036854775669L, -9223372036854742903L, -9223372036854743037L, -9223372036854743038L, -9223372036854775680L, 32778, -9223372034707292150L, -9223372034707259263L, -9223372036854742912L, 2147483649L, -9223372034707259384L};
    protected int bitsInQueue;
    protected byte[] dataQueue;
    protected int fixedOutputLength;
    protected int rate;
    protected boolean squeezing;
    protected long[] state;

    public KeccakDigest() {
        this(288);
    }

    public KeccakDigest(int i) {
        this.state = new long[25];
        this.dataQueue = new byte[192];
        init(i);
    }

    public KeccakDigest(KeccakDigest keccakDigest) {
        this.state = new long[25];
        this.dataQueue = new byte[192];
        Object obj = keccakDigest.state;
        System.arraycopy(obj, 0, this.state, 0, obj.length);
        obj = keccakDigest.dataQueue;
        System.arraycopy(obj, 0, this.dataQueue, 0, obj.length);
        this.rate = keccakDigest.rate;
        this.bitsInQueue = keccakDigest.bitsInQueue;
        this.fixedOutputLength = keccakDigest.fixedOutputLength;
        this.squeezing = keccakDigest.squeezing;
    }

    private void KeccakAbsorb(byte[] bArr, int i) {
        int i2 = this.rate >>> 6;
        for (int i3 = 0; i3 < i2; i3++) {
            long[] jArr = this.state;
            jArr[i3] = jArr[i3] ^ Pack.littleEndianToLong(bArr, i);
            i += 8;
        }
        Hex.toHexString(dumpState()).toLowerCase();
        KeccakPermutation();
    }

    private void KeccakExtract() {
        KeccakPermutation();
        dumpState();
        Pack.longToLittleEndian(this.state, 0, this.rate >>> 6, this.dataQueue, 0);
        this.bitsInQueue = this.rate;
    }

    private void KeccakPermutation() {
        long[] jArr = this.state;
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = jArr[4];
        long j6 = jArr[5];
        long j7 = jArr[6];
        long j8 = jArr[7];
        long j9 = jArr[8];
        long j10 = jArr[9];
        long j11 = jArr[10];
        long j12 = jArr[11];
        long j13 = jArr[12];
        long j14 = jArr[13];
        long j15 = jArr[14];
        long j16 = jArr[15];
        long j17 = jArr[16];
        long j18 = jArr[17];
        long j19 = jArr[18];
        long j20 = jArr[19];
        long j21 = jArr[20];
        long j22 = jArr[21];
        long j23 = jArr[22];
        long j24 = jArr[23];
        long j25 = jArr[24];
        long j26 = j24;
        j24 = j23;
        j23 = j22;
        j22 = j21;
        j21 = j20;
        j20 = j19;
        j19 = j18;
        j18 = j17;
        j17 = j16;
        j16 = j15;
        j15 = j14;
        j14 = j13;
        j13 = j12;
        j12 = j11;
        j11 = j10;
        j10 = j9;
        j9 = j8;
        j8 = j7;
        j7 = j6;
        j6 = j5;
        j5 = j4;
        j4 = j3;
        j3 = j2;
        j2 = j;
        int i = 0;
        while (i < 24) {
            long j27 = (((j2 ^ j7) ^ j12) ^ j17) ^ j22;
            long j28 = (((j3 ^ j8) ^ j13) ^ j18) ^ j23;
            long j29 = (((j4 ^ j9) ^ j14) ^ j19) ^ j24;
            long j30 = (((j5 ^ j10) ^ j15) ^ j20) ^ j26;
            long j31 = (((j6 ^ j11) ^ j16) ^ j21) ^ j25;
            long j32 = ((j28 << 1) | (j28 >>> -1)) ^ j31;
            long j33 = ((j29 << 1) | (j29 >>> -1)) ^ j27;
            j28 = ((j30 << 1) | (j30 >>> -1)) ^ j28;
            j29 = ((j31 << 1) | (j31 >>> -1)) ^ j29;
            j27 = ((j27 << 1) | (j27 >>> -1)) ^ j30;
            j2 ^= j32;
            j7 ^= j32;
            j12 ^= j32;
            j17 ^= j32;
            j22 ^= j32;
            j3 ^= j33;
            j8 ^= j33;
            j13 ^= j33;
            j18 ^= j33;
            j23 ^= j33;
            j4 ^= j28;
            j9 ^= j28;
            j14 ^= j28;
            j19 ^= j28;
            j24 ^= j28;
            j5 ^= j29;
            j10 ^= j29;
            j15 ^= j29;
            j20 ^= j29;
            j26 ^= j29;
            j6 ^= j27;
            j11 ^= j27;
            j16 ^= j27;
            j21 ^= j27;
            j25 ^= j27;
            j3 = (j3 << 1) | (j3 >>> 63);
            j8 = (j8 << 44) | (j8 >>> 20);
            j11 = (j11 << 20) | (j11 >>> 44);
            j24 = (j24 << 61) | (j24 >>> 3);
            j16 = (j16 << 39) | (j16 >>> 25);
            j22 = (j22 << 18) | (j22 >>> 46);
            j4 = (j4 << 62) | (j4 >>> 2);
            j14 = (j14 << 43) | (j14 >>> 21);
            j15 = (j15 << 25) | (j15 >>> 39);
            j21 = (j21 << 8) | (j21 >>> 56);
            j26 = (j26 << 56) | (j26 >>> 8);
            j17 = (j17 << 41) | (j17 >>> 23);
            j6 = (j6 << 27) | (j6 >>> 37);
            j25 = (j25 << 14) | (j25 >>> 50);
            j23 = (j23 << 2) | (j23 >>> 62);
            j10 = (j10 << 55) | (j10 >>> 9);
            j18 = (j18 << 45) | (j18 >>> 19);
            j7 = (j7 << 36) | (j7 >>> 28);
            j5 = (j5 << 28) | (j5 >>> 36);
            j20 = (j20 << 21) | (j20 >>> 43);
            j19 = (j19 << 15) | (j19 >>> 49);
            j13 = (j13 << 10) | (j13 >>> 54);
            j9 = (j9 << 6) | (j9 >>> 58);
            j12 = (j12 << 3) | (j12 >>> 61);
            j28 = j2 ^ ((j8 ^ -1) & j14);
            j29 = j8 ^ ((j14 ^ -1) & j20);
            j14 ^= (j20 ^ -1) & j25;
            j20 ^= (j25 ^ -1) & j2;
            j2 = j25 ^ ((j2 ^ -1) & j8);
            j8 = j5 ^ ((j11 ^ -1) & j12);
            j25 = j11 ^ ((j12 ^ -1) & j18);
            j12 ^= (j18 ^ -1) & j24;
            j18 ^= (j24 ^ -1) & j5;
            j11 = j24 ^ ((j5 ^ -1) & j11);
            j5 = ((j9 ^ -1) & j15) ^ j3;
            j24 = j9 ^ ((j15 ^ -1) & j21);
            j15 ^= (j21 ^ -1) & j22;
            j21 ^= (j22 ^ -1) & j3;
            j3 = j22 ^ ((j3 ^ -1) & j9);
            j9 = j6 ^ ((j7 ^ -1) & j13);
            j22 = j7 ^ ((j13 ^ -1) & j19);
            j13 ^= (j19 ^ -1) & j26;
            j19 ^= (j26 ^ -1) & j6;
            j6 = j26 ^ ((j6 ^ -1) & j7);
            j7 = j4 ^ ((j10 ^ -1) & j16);
            j26 = j10 ^ ((j16 ^ -1) & j17);
            j16 ^= (j17 ^ -1) & j23;
            j17 ^= (j23 ^ -1) & j4;
            j4 = j23 ^ ((j4 ^ -1) & j10);
            i++;
            j23 = j26;
            j26 = j17;
            j17 = j9;
            j9 = j12;
            j12 = j5;
            j5 = j20;
            j20 = j19;
            j19 = j13;
            j13 = j24;
            j24 = j16;
            j16 = j3;
            j3 = j29;
            long j34 = j8;
            j8 = j25;
            j25 = j4;
            j4 = j14;
            j14 = j15;
            j15 = j21;
            j21 = j6;
            j6 = j2;
            j2 = j28 ^ KeccakRoundConstants[i];
            j10 = j18;
            j18 = j22;
            j22 = j7;
            j7 = j34;
        }
        jArr[0] = j2;
        jArr[1] = j3;
        jArr[2] = j4;
        jArr[3] = j5;
        jArr[4] = j6;
        jArr[5] = j7;
        jArr[6] = j8;
        jArr[7] = j9;
        jArr[8] = j10;
        jArr[9] = j11;
        jArr[10] = j12;
        jArr[11] = j13;
        jArr[12] = j14;
        jArr[13] = j15;
        jArr[14] = j16;
        jArr[15] = j17;
        jArr[16] = j18;
        jArr[17] = j19;
        jArr[18] = j20;
        jArr[19] = j21;
        jArr[20] = j22;
        jArr[21] = j23;
        jArr[22] = j24;
        jArr[23] = j26;
        jArr[24] = j25;
    }

    private void init(int i) {
        if (!(i == 128 || i == 224 || i == 256 || i == 288 || i == BitmapCounterConfig.DEFAULT_MAX_BITMAP_COUNT)) {
            if (i != 512) {
                throw new IllegalArgumentException("bitLength must be one of 128, 224, 256, 288, 384, or 512.");
            }
        }
        initSponge(1600 - (i << 1));
    }

    private void initSponge(int i) {
        if (i <= 0 || i >= 1600 || i % 64 != 0) {
            throw new IllegalStateException("invalid rate value");
        }
        this.rate = i;
        int i2 = 0;
        while (true) {
            long[] jArr = this.state;
            if (i2 < jArr.length) {
                jArr[i2] = 0;
                i2++;
            } else {
                Arrays.fill(this.dataQueue, (byte) 0);
                this.bitsInQueue = 0;
                this.squeezing = false;
                this.fixedOutputLength = (1600 - i) / 2;
                return;
            }
        }
    }

    private void padAndSwitchToSqueezingPhase() {
        long[] jArr;
        byte[] bArr = this.dataQueue;
        int i = this.bitsInQueue;
        int i2 = i >>> 3;
        bArr[i2] = (byte) (bArr[i2] | ((byte) (1 << (i & 7))));
        i++;
        this.bitsInQueue = i;
        if (i == this.rate) {
            KeccakAbsorb(bArr, 0);
        } else {
            int i3 = this.bitsInQueue;
            i = i3 >>> 6;
            i3 &= 63;
            int i4 = 0;
            for (i2 = 0; i2 < i; i2++) {
                long[] jArr2 = this.state;
                jArr2[i2] = jArr2[i2] ^ Pack.littleEndianToLong(this.dataQueue, i4);
                i4 += 8;
            }
            dumpState();
            if (i3 > 0) {
                long j = (1 << i3) - 1;
                jArr = this.state;
                jArr[i] = jArr[i] ^ (j & Pack.littleEndianToLong(this.dataQueue, i4));
            }
        }
        jArr = this.state;
        i = (this.rate - 1) >>> 6;
        jArr[i] = jArr[i] ^ Long.MIN_VALUE;
        this.bitsInQueue = 0;
        this.squeezing = true;
    }

    protected void absorb(byte b) {
        int i = this.bitsInQueue;
        if (i % 8 != 0) {
            throw new IllegalStateException("attempt to absorb with odd length queue");
        } else if (this.squeezing) {
            throw new IllegalStateException("attempt to absorb while squeezing");
        } else {
            byte[] bArr = this.dataQueue;
            bArr[i >>> 3] = b;
            i += 8;
            this.bitsInQueue = i;
            if (i == this.rate) {
                KeccakAbsorb(bArr, 0);
                this.bitsInQueue = 0;
            }
        }
    }

    protected void absorb(byte[] bArr, int i, int i2) {
        int i3 = this.bitsInQueue;
        if (i3 % 8 != 0) {
            throw new IllegalStateException("attempt to absorb with odd length queue");
        } else if (this.squeezing) {
            throw new IllegalStateException("attempt to absorb while squeezing");
        } else {
            int i4;
            i3 >>>= 3;
            int i5 = this.rate >>> 3;
            int i6 = i5 - i3;
            if (i2 < i6) {
                System.arraycopy(bArr, i, this.dataQueue, i3, i2);
                i4 = this.bitsInQueue + (i2 << 3);
            } else {
                if (i3 > 0) {
                    System.arraycopy(bArr, i, this.dataQueue, i3, i6);
                    i3 = i6 + 0;
                    KeccakAbsorb(this.dataQueue, 0);
                } else {
                    i3 = 0;
                }
                while (true) {
                    i6 = i2 - i3;
                    if (i6 < i5) {
                        break;
                    }
                    KeccakAbsorb(bArr, i + i3);
                    i3 += i5;
                }
                System.arraycopy(bArr, i + i3, this.dataQueue, 0, i6);
                i4 = i6 << 3;
            }
            this.bitsInQueue = i4;
        }
    }

    protected void absorbBits(int i, int i2) {
        if (i2 < 1 || i2 > 7) {
            throw new IllegalArgumentException("'bits' must be in the range 1 to 7");
        }
        int i3 = this.bitsInQueue;
        if (i3 % 8 != 0) {
            throw new IllegalStateException("attempt to absorb with odd length queue");
        } else if (this.squeezing) {
            throw new IllegalStateException("attempt to absorb while squeezing");
        } else {
            this.dataQueue[i3 >>> 3] = (byte) (i & ((1 << i2) - 1));
            this.bitsInQueue = i3 + i2;
        }
    }

    public int doFinal(byte[] bArr, int i) {
        squeeze(bArr, i, (long) this.fixedOutputLength);
        reset();
        return getDigestSize();
    }

    protected int doFinal(byte[] bArr, int i, byte b, int i2) {
        if (i2 > 0) {
            absorbBits(b, i2);
        }
        squeeze(bArr, i, (long) this.fixedOutputLength);
        reset();
        return getDigestSize();
    }

    protected byte[] dumpState() {
        byte[] bArr = new byte[(this.state.length * 8)];
        int i = 0;
        int i2 = 0;
        while (true) {
            long[] jArr = this.state;
            if (i == jArr.length) {
                return bArr;
            }
            Pack.longToLittleEndian(jArr[i], bArr, i2);
            i2 += 8;
            i++;
        }
    }

    public String getAlgorithmName() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Keccak-");
        stringBuilder.append(this.fixedOutputLength);
        return stringBuilder.toString();
    }

    public int getByteLength() {
        return this.rate / 8;
    }

    public int getDigestSize() {
        return this.fixedOutputLength / 8;
    }

    public void reset() {
        init(this.fixedOutputLength);
    }

    protected void squeeze(byte[] bArr, int i, long j) {
        if (!this.squeezing) {
            padAndSwitchToSqueezingPhase();
        }
        dumpState();
        long j2 = 0;
        if (j % 8 == 0) {
            while (j2 < j) {
                if (this.bitsInQueue == 0) {
                    KeccakExtract();
                }
                int min = (int) Math.min((long) this.bitsInQueue, j - j2);
                System.arraycopy(this.dataQueue, (this.rate - this.bitsInQueue) / 8, bArr, ((int) (j2 / 8)) + i, min / 8);
                this.bitsInQueue -= min;
                j2 += (long) min;
            }
            dumpState();
            return;
        }
        throw new IllegalStateException("outputLength not a multiple of 8");
    }

    public void update(byte b) {
        absorb(b);
    }

    public void update(byte[] bArr, int i, int i2) {
        absorb(bArr, i, i2);
    }
}
