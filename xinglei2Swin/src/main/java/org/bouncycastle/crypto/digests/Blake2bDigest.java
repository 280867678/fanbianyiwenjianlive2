package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Longs;
import org.bouncycastle.util.Pack;
import org.eclipse.jetty.http.HttpTokens;

public class Blake2bDigest implements ExtendedDigest {
    private static final int BLOCK_LENGTH_BYTES = 128;
    private static int ROUNDS = 12;
    private static final long[] blake2b_IV = new long[]{7640891576956012808L, -4942790177534073029L, 4354685564936845355L, -6534734903238641935L, 5840696475078001361L, -7276294671716946913L, 2270897969802886507L, 6620516959819538809L};
    private static final byte[][] blake2b_sigma = new byte[][]{new byte[]{(byte) 0, (byte) 1, (byte) 2, (byte) 3, (byte) 4, (byte) 5, (byte) 6, (byte) 7, (byte) 8, (byte) 9, (byte) 10, (byte) 11, (byte) 12, HttpTokens.CARRIAGE_RETURN, (byte) 14, (byte) 15}, new byte[]{(byte) 14, (byte) 10, (byte) 4, (byte) 8, (byte) 9, (byte) 15, HttpTokens.CARRIAGE_RETURN, (byte) 6, (byte) 1, (byte) 12, (byte) 0, (byte) 2, (byte) 11, (byte) 7, (byte) 5, (byte) 3}, new byte[]{(byte) 11, (byte) 8, (byte) 12, (byte) 0, (byte) 5, (byte) 2, (byte) 15, HttpTokens.CARRIAGE_RETURN, (byte) 10, (byte) 14, (byte) 3, (byte) 6, (byte) 7, (byte) 1, (byte) 9, (byte) 4}, new byte[]{(byte) 7, (byte) 9, (byte) 3, (byte) 1, HttpTokens.CARRIAGE_RETURN, (byte) 12, (byte) 11, (byte) 14, (byte) 2, (byte) 6, (byte) 5, (byte) 10, (byte) 4, (byte) 0, (byte) 15, (byte) 8}, new byte[]{(byte) 9, (byte) 0, (byte) 5, (byte) 7, (byte) 2, (byte) 4, (byte) 10, (byte) 15, (byte) 14, (byte) 1, (byte) 11, (byte) 12, (byte) 6, (byte) 8, (byte) 3, HttpTokens.CARRIAGE_RETURN}, new byte[]{(byte) 2, (byte) 12, (byte) 6, (byte) 10, (byte) 0, (byte) 11, (byte) 8, (byte) 3, (byte) 4, HttpTokens.CARRIAGE_RETURN, (byte) 7, (byte) 5, (byte) 15, (byte) 14, (byte) 1, (byte) 9}, new byte[]{(byte) 12, (byte) 5, (byte) 1, (byte) 15, (byte) 14, HttpTokens.CARRIAGE_RETURN, (byte) 4, (byte) 10, (byte) 0, (byte) 7, (byte) 6, (byte) 3, (byte) 9, (byte) 2, (byte) 8, (byte) 11}, new byte[]{HttpTokens.CARRIAGE_RETURN, (byte) 11, (byte) 7, (byte) 14, (byte) 12, (byte) 1, (byte) 3, (byte) 9, (byte) 5, (byte) 0, (byte) 15, (byte) 4, (byte) 8, (byte) 6, (byte) 2, (byte) 10}, new byte[]{(byte) 6, (byte) 15, (byte) 14, (byte) 9, (byte) 11, (byte) 3, (byte) 0, (byte) 8, (byte) 12, (byte) 2, HttpTokens.CARRIAGE_RETURN, (byte) 7, (byte) 1, (byte) 4, (byte) 10, (byte) 5}, new byte[]{(byte) 10, (byte) 2, (byte) 8, (byte) 4, (byte) 7, (byte) 6, (byte) 1, (byte) 5, (byte) 15, (byte) 11, (byte) 9, (byte) 14, (byte) 3, (byte) 12, HttpTokens.CARRIAGE_RETURN, (byte) 0}, new byte[]{(byte) 0, (byte) 1, (byte) 2, (byte) 3, (byte) 4, (byte) 5, (byte) 6, (byte) 7, (byte) 8, (byte) 9, (byte) 10, (byte) 11, (byte) 12, HttpTokens.CARRIAGE_RETURN, (byte) 14, (byte) 15}, new byte[]{(byte) 14, (byte) 10, (byte) 4, (byte) 8, (byte) 9, (byte) 15, HttpTokens.CARRIAGE_RETURN, (byte) 6, (byte) 1, (byte) 12, (byte) 0, (byte) 2, (byte) 11, (byte) 7, (byte) 5, (byte) 3}};
    private byte[] buffer;
    private int bufferPos;
    private long[] chainValue;
    private int digestLength;
    private long f0;
    private long[] internalState;
    private byte[] key;
    private int keyLength;
    private byte[] personalization;
    private byte[] salt;
    private long t0;
    private long t1;

    public Blake2bDigest() {
        this(512);
    }

    public Blake2bDigest(int i) {
        this.digestLength = 64;
        this.keyLength = 0;
        this.salt = null;
        this.personalization = null;
        this.key = null;
        this.buffer = null;
        this.bufferPos = 0;
        this.internalState = new long[16];
        this.chainValue = null;
        this.t0 = 0;
        this.t1 = 0;
        this.f0 = 0;
        if (i < 8 || i > 512 || i % 8 != 0) {
            throw new IllegalArgumentException("BLAKE2b digest bit length must be a multiple of 8 and not greater than 512");
        }
        this.buffer = new byte[128];
        this.keyLength = 0;
        this.digestLength = i / 8;
        init();
    }

    public Blake2bDigest(Blake2bDigest blake2bDigest) {
        this.digestLength = 64;
        this.keyLength = 0;
        this.salt = null;
        this.personalization = null;
        this.key = null;
        this.buffer = null;
        this.bufferPos = 0;
        this.internalState = new long[16];
        this.chainValue = null;
        this.t0 = 0;
        this.t1 = 0;
        this.f0 = 0;
        this.bufferPos = blake2bDigest.bufferPos;
        this.buffer = Arrays.clone(blake2bDigest.buffer);
        this.keyLength = blake2bDigest.keyLength;
        this.key = Arrays.clone(blake2bDigest.key);
        this.digestLength = blake2bDigest.digestLength;
        this.chainValue = Arrays.clone(blake2bDigest.chainValue);
        this.personalization = Arrays.clone(blake2bDigest.personalization);
        this.salt = Arrays.clone(blake2bDigest.salt);
        this.t0 = blake2bDigest.t0;
        this.t1 = blake2bDigest.t1;
        this.f0 = blake2bDigest.f0;
    }

    public Blake2bDigest(byte[] bArr) {
        this.digestLength = 64;
        this.keyLength = 0;
        this.salt = null;
        this.personalization = null;
        this.key = null;
        this.buffer = null;
        this.bufferPos = 0;
        this.internalState = new long[16];
        this.chainValue = null;
        this.t0 = 0;
        this.t1 = 0;
        this.f0 = 0;
        this.buffer = new byte[128];
        if (bArr != null) {
            this.key = new byte[bArr.length];
            System.arraycopy(bArr, 0, this.key, 0, bArr.length);
            if (bArr.length <= 64) {
                this.keyLength = bArr.length;
                System.arraycopy(bArr, 0, this.buffer, 0, bArr.length);
                this.bufferPos = 128;
            } else {
                throw new IllegalArgumentException("Keys > 64 are not supported");
            }
        }
        this.digestLength = 64;
        init();
    }

    public Blake2bDigest(byte[] bArr, int i, byte[] bArr2, byte[] bArr3) {
        this.digestLength = 64;
        this.keyLength = 0;
        this.salt = null;
        this.personalization = null;
        this.key = null;
        this.buffer = null;
        this.bufferPos = 0;
        this.internalState = new long[16];
        this.chainValue = null;
        this.t0 = 0;
        this.t1 = 0;
        this.f0 = 0;
        this.buffer = new byte[128];
        if (i < 1 || i > 64) {
            throw new IllegalArgumentException("Invalid digest length (required: 1 - 64)");
        }
        this.digestLength = i;
        if (bArr2 != null) {
            if (bArr2.length == 16) {
                this.salt = new byte[16];
                System.arraycopy(bArr2, 0, this.salt, 0, bArr2.length);
            } else {
                throw new IllegalArgumentException("salt length must be exactly 16 bytes");
            }
        }
        if (bArr3 != null) {
            if (bArr3.length == 16) {
                this.personalization = new byte[16];
                System.arraycopy(bArr3, 0, this.personalization, 0, bArr3.length);
            } else {
                throw new IllegalArgumentException("personalization length must be exactly 16 bytes");
            }
        }
        if (bArr != null) {
            this.key = new byte[bArr.length];
            System.arraycopy(bArr, 0, this.key, 0, bArr.length);
            if (bArr.length <= 64) {
                this.keyLength = bArr.length;
                System.arraycopy(bArr, 0, this.buffer, 0, bArr.length);
                this.bufferPos = 128;
            } else {
                throw new IllegalArgumentException("Keys > 64 are not supported");
            }
        }
        init();
    }

    private void G(long j, long j2, int i, int i2, int i3, int i4) {
        long[] jArr = this.internalState;
        jArr[i] = (jArr[i] + jArr[i2]) + j;
        jArr[i4] = Longs.rotateRight(jArr[i4] ^ jArr[i], 32);
        long[] jArr2 = this.internalState;
        jArr2[i3] = jArr2[i3] + jArr2[i4];
        jArr2[i2] = Longs.rotateRight(jArr2[i2] ^ jArr2[i3], 24);
        jArr2 = this.internalState;
        jArr2[i] = (jArr2[i] + jArr2[i2]) + j2;
        jArr2[i4] = Longs.rotateRight(jArr2[i4] ^ jArr2[i], 16);
        jArr2 = this.internalState;
        jArr2[i3] = jArr2[i3] + jArr2[i4];
        jArr2[i2] = Longs.rotateRight(jArr2[i2] ^ jArr2[i3], 63);
    }

    private void compress(byte[] bArr, int i) {
        initializeInternalState();
        long[] jArr = new long[16];
        int i2 = 0;
        for (int i3 = 0; i3 < 16; i3++) {
            jArr[i3] = Pack.littleEndianToLong(bArr, (i3 * 8) + i);
        }
        for (int i4 = 0; i4 < ROUNDS; i4++) {
            byte[][] bArr2 = blake2b_sigma;
            G(jArr[bArr2[i4][0]], jArr[bArr2[i4][1]], 0, 4, 8, 12);
            bArr2 = blake2b_sigma;
            G(jArr[bArr2[i4][2]], jArr[bArr2[i4][3]], 1, 5, 9, 13);
            bArr2 = blake2b_sigma;
            G(jArr[bArr2[i4][4]], jArr[bArr2[i4][5]], 2, 6, 10, 14);
            bArr2 = blake2b_sigma;
            G(jArr[bArr2[i4][6]], jArr[bArr2[i4][7]], 3, 7, 11, 15);
            bArr2 = blake2b_sigma;
            G(jArr[bArr2[i4][8]], jArr[bArr2[i4][9]], 0, 5, 10, 15);
            bArr2 = blake2b_sigma;
            G(jArr[bArr2[i4][10]], jArr[bArr2[i4][11]], 1, 6, 11, 12);
            bArr2 = blake2b_sigma;
            G(jArr[bArr2[i4][12]], jArr[bArr2[i4][13]], 2, 7, 8, 13);
            bArr2 = blake2b_sigma;
            G(jArr[bArr2[i4][14]], jArr[bArr2[i4][15]], 3, 4, 9, 14);
        }
        while (true) {
            long[] jArr2 = this.chainValue;
            if (i2 < jArr2.length) {
                long j = jArr2[i2];
                long[] jArr3 = this.internalState;
                jArr2[i2] = (j ^ jArr3[i2]) ^ jArr3[i2 + 8];
                i2++;
            } else {
                return;
            }
        }
    }

    private void init() {
        if (this.chainValue == null) {
            this.chainValue = new long[8];
            long[] jArr = this.chainValue;
            long[] jArr2 = blake2b_IV;
            jArr[0] = jArr2[0] ^ ((long) ((this.digestLength | (this.keyLength << 8)) | 16842752));
            jArr[1] = jArr2[1];
            jArr[2] = jArr2[2];
            jArr[3] = jArr2[3];
            jArr[4] = jArr2[4];
            jArr[5] = jArr2[5];
            byte[] bArr = this.salt;
            if (bArr != null) {
                jArr[4] = jArr[4] ^ Pack.littleEndianToLong(bArr, 0);
                jArr = this.chainValue;
                jArr[5] = jArr[5] ^ Pack.littleEndianToLong(this.salt, 8);
            }
            jArr = this.chainValue;
            jArr2 = blake2b_IV;
            jArr[6] = jArr2[6];
            jArr[7] = jArr2[7];
            bArr = this.personalization;
            if (bArr != null) {
                jArr[6] = Pack.littleEndianToLong(bArr, 0) ^ jArr[6];
                jArr = this.chainValue;
                jArr[7] = jArr[7] ^ Pack.littleEndianToLong(this.personalization, 8);
            }
        }
    }

    private void initializeInternalState() {
        Object obj = this.chainValue;
        System.arraycopy(obj, 0, this.internalState, 0, obj.length);
        System.arraycopy(blake2b_IV, 0, this.internalState, this.chainValue.length, 4);
        long[] jArr = this.internalState;
        long j = this.t0;
        long[] jArr2 = blake2b_IV;
        jArr[12] = j ^ jArr2[4];
        jArr[13] = this.t1 ^ jArr2[5];
        jArr[14] = this.f0 ^ jArr2[6];
        jArr[15] = jArr2[7];
    }

    public void clearKey() {
        byte[] bArr = this.key;
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
            Arrays.fill(this.buffer, (byte) 0);
        }
    }

    public void clearSalt() {
        byte[] bArr = this.salt;
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
        }
    }

    public int doFinal(byte[] bArr, int i) {
        this.f0 = -1;
        long j = this.t0;
        int i2 = this.bufferPos;
        this.t0 = j + ((long) i2);
        if (i2 > 0 && this.t0 == 0) {
            this.t1++;
        }
        compress(this.buffer, 0);
        Arrays.fill(this.buffer, (byte) 0);
        Arrays.fill(this.internalState, 0);
        i2 = 0;
        while (true) {
            long[] jArr = this.chainValue;
            if (i2 >= jArr.length) {
                break;
            }
            int i3 = i2 * 8;
            if (i3 >= this.digestLength) {
                break;
            }
            Object longToLittleEndian = Pack.longToLittleEndian(jArr[i2]);
            int i4 = this.digestLength;
            if (i3 < i4 - 8) {
                System.arraycopy(longToLittleEndian, 0, bArr, i3 + i, 8);
            } else {
                System.arraycopy(longToLittleEndian, 0, bArr, i + i3, i4 - i3);
            }
            i2++;
        }
        Arrays.fill(this.chainValue, 0);
        reset();
        return this.digestLength;
    }

    public String getAlgorithmName() {
        return "BLAKE2b";
    }

    public int getByteLength() {
        return 128;
    }

    public int getDigestSize() {
        return this.digestLength;
    }

    public void reset() {
        this.bufferPos = 0;
        this.f0 = 0;
        this.t0 = 0;
        this.t1 = 0;
        this.chainValue = null;
        Arrays.fill(this.buffer, (byte) 0);
        Object obj = this.key;
        if (obj != null) {
            System.arraycopy(obj, 0, this.buffer, 0, obj.length);
            this.bufferPos = 128;
        }
        init();
    }

    public void update(byte b) {
        int i = this.bufferPos;
        if (128 - i == 0) {
            this.t0 += 128;
            if (this.t0 == 0) {
                this.t1++;
            }
            compress(this.buffer, 0);
            Arrays.fill(this.buffer, (byte) 0);
            this.buffer[0] = b;
            this.bufferPos = 1;
            return;
        }
        this.buffer[i] = b;
        this.bufferPos = i + 1;
    }

    public void update(byte[] bArr, int i, int i2) {
        if (bArr != null) {
            if (i2 != 0) {
                int i3 = this.bufferPos;
                int i4;
                if (i3 != 0) {
                    i4 = 128 - i3;
                    if (i4 < i2) {
                        System.arraycopy(bArr, i, this.buffer, i3, i4);
                        this.t0 += 128;
                        if (this.t0 == 0) {
                            this.t1++;
                        }
                        compress(this.buffer, 0);
                        this.bufferPos = 0;
                        Arrays.fill(this.buffer, (byte) 0);
                        i2 += i;
                        i3 = i2 - 128;
                        i += i4;
                        while (i < i3) {
                            this.t0 += 128;
                            if (this.t0 == 0) {
                                this.t1++;
                            }
                            compress(bArr, i);
                            i += 128;
                        }
                        i2 -= i;
                        System.arraycopy(bArr, i, this.buffer, 0, i2);
                    } else {
                        System.arraycopy(bArr, i, this.buffer, i3, i2);
                    }
                } else {
                    i4 = 0;
                    i2 += i;
                    i3 = i2 - 128;
                    i += i4;
                    while (i < i3) {
                        this.t0 += 128;
                        if (this.t0 == 0) {
                            this.t1++;
                        }
                        compress(bArr, i);
                        i += 128;
                    }
                    i2 -= i;
                    System.arraycopy(bArr, i, this.buffer, 0, i2);
                }
                this.bufferPos += i2;
            }
        }
    }
}
