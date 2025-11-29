package org.bouncycastle.crypto.engines;

import org.bouncycastle.asn1.cmc.BodyPartID;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.MaxBytesExceededException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.SkippingStreamCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.util.Integers;
import org.bouncycastle.util.Pack;
import org.bouncycastle.util.Strings;

public class Salsa20Engine implements SkippingStreamCipher {
    public static final int DEFAULT_ROUNDS = 20;
    private static final int STATE_SIZE = 16;
    private static final int[] TAU_SIGMA = Pack.littleEndianToInt(Strings.toByteArray("expand 16-byte kexpand 32-byte k"), 0, 8);
    protected static final byte[] sigma = Strings.toByteArray("expand 32-byte k");
    protected static final byte[] tau = Strings.toByteArray("expand 16-byte k");
    private int cW0;
    private int cW1;
    private int cW2;
    protected int[] engineState;
    private int index;
    private boolean initialised;
    private byte[] keyStream;
    protected int rounds;
    protected int[] x;

    public Salsa20Engine() {
        this(20);
    }

    public Salsa20Engine(int i) {
        this.index = 0;
        this.engineState = new int[16];
        this.x = new int[16];
        this.keyStream = new byte[64];
        this.initialised = false;
        if (i <= 0 || (i & 1) != 0) {
            throw new IllegalArgumentException("'rounds' must be a positive, even number");
        }
        this.rounds = i;
    }

    private boolean limitExceeded() {
        boolean z = true;
        int i = this.cW0 + 1;
        this.cW0 = i;
        if (i == 0) {
            i = this.cW1 + 1;
            this.cW1 = i;
            if (i == 0) {
                i = this.cW2 + 1;
                this.cW2 = i;
                if ((i & 32) == 0) {
                    z = false;
                }
                return z;
            }
        }
        return false;
    }

    private boolean limitExceeded(int i) {
        this.cW0 += i;
        int i2 = this.cW0;
        if (i2 < i && i2 >= 0) {
            boolean z = true;
            i = this.cW1 + 1;
            this.cW1 = i;
            if (i == 0) {
                i = this.cW2 + 1;
                this.cW2 = i;
                if ((i & 32) == 0) {
                    z = false;
                }
                return z;
            }
        }
        return false;
    }

    private void resetLimitCounter() {
        this.cW0 = 0;
        this.cW1 = 0;
        this.cW2 = 0;
    }

    public static void salsaCore(int i, int[] iArr, int[] iArr2) {
        int[] iArr3 = iArr;
        int[] iArr4 = iArr2;
        if (iArr3.length != 16) {
            throw new IllegalArgumentException();
        } else if (iArr4.length != 16) {
            throw new IllegalArgumentException();
        } else if (i % 2 == 0) {
            int i2 = iArr3[0];
            int i3 = iArr3[1];
            int i4 = iArr3[2];
            int i5 = iArr3[3];
            int i6 = iArr3[4];
            int i7 = iArr3[5];
            int i8 = iArr3[6];
            int i9 = 7;
            int i10 = iArr3[7];
            int i11 = iArr3[8];
            int i12 = 9;
            int i13 = iArr3[9];
            int i14 = iArr3[10];
            int i15 = iArr3[11];
            int i16 = iArr3[12];
            int i17 = 13;
            int i18 = iArr3[13];
            int i19 = iArr3[14];
            int i20 = iArr3[15];
            int i21 = i19;
            i19 = i18;
            i18 = i16;
            i16 = i15;
            i15 = i14;
            i14 = i13;
            i13 = i11;
            i11 = i10;
            i10 = i8;
            i8 = i7;
            i7 = i6;
            i6 = i5;
            i5 = i4;
            i4 = i3;
            i3 = i2;
            i2 = i;
            while (i2 > 0) {
                int rotateLeft = Integers.rotateLeft(i3 + i18, i9) ^ i7;
                i7 = i13 ^ Integers.rotateLeft(rotateLeft + i3, i12);
                int rotateLeft2 = i18 ^ Integers.rotateLeft(i7 + rotateLeft, i17);
                int rotateLeft3 = Integers.rotateLeft(rotateLeft2 + i7, 18) ^ i3;
                i3 = i14 ^ Integers.rotateLeft(i8 + i4, i9);
                i9 = i19 ^ Integers.rotateLeft(i3 + i8, i12);
                i4 ^= Integers.rotateLeft(i9 + i3, i17);
                i12 = Integers.rotateLeft(i4 + i9, 18) ^ i8;
                int rotateLeft4 = i21 ^ Integers.rotateLeft(i15 + i10, 7);
                i5 ^= Integers.rotateLeft(rotateLeft4 + i15, 9);
                i17 = i10 ^ Integers.rotateLeft(i5 + rotateLeft4, 13);
                int rotateLeft5 = i15 ^ Integers.rotateLeft(i17 + i5, 18);
                int rotateLeft6 = i6 ^ Integers.rotateLeft(i20 + i16, 7);
                i6 = i11 ^ Integers.rotateLeft(rotateLeft6 + i20, 9);
                int i22 = i2;
                i2 = i16 ^ Integers.rotateLeft(i6 + rotateLeft6, 13);
                i13 = i9;
                i9 = i20 ^ Integers.rotateLeft(i2 + i6, 18);
                i18 = rotateLeft2;
                i4 ^= Integers.rotateLeft(rotateLeft3 + rotateLeft6, 7);
                i5 ^= Integers.rotateLeft(i4 + rotateLeft3, 9);
                rotateLeft6 ^= Integers.rotateLeft(i5 + i4, 13);
                i10 = i17 ^ Integers.rotateLeft(i12 + rotateLeft, 7);
                i11 = i6 ^ Integers.rotateLeft(i10 + i12, 9);
                rotateLeft2 = Integers.rotateLeft(i11 + i10, 13) ^ rotateLeft;
                i8 = i12 ^ Integers.rotateLeft(rotateLeft2 + i11, 18);
                i16 = i2 ^ Integers.rotateLeft(rotateLeft5 + i3, 7);
                i2 = Integers.rotateLeft(i16 + rotateLeft5, 9) ^ i7;
                i14 = i3 ^ Integers.rotateLeft(i2 + i16, 13);
                i15 = rotateLeft5 ^ Integers.rotateLeft(i14 + i2, 18);
                i18 ^= Integers.rotateLeft(i9 + rotateLeft4, 7);
                i19 = i13 ^ Integers.rotateLeft(i18 + i9, 9);
                i21 = rotateLeft4 ^ Integers.rotateLeft(i19 + i18, 13);
                i20 = i9 ^ Integers.rotateLeft(i21 + i19, 18);
                i6 = rotateLeft6;
                i13 = i2;
                i3 = rotateLeft3 ^ Integers.rotateLeft(rotateLeft6 + i5, 18);
                i7 = rotateLeft2;
                i17 = 13;
                i12 = 9;
                i9 = 7;
                iArr3 = iArr;
                i2 = i22 - 2;
                iArr4 = iArr2;
            }
            iArr2[0] = i3 + iArr[0];
            iArr2[1] = i4 + iArr[1];
            iArr2[2] = i5 + iArr[2];
            iArr2[3] = i6 + iArr[3];
            iArr2[4] = i7 + iArr[4];
            iArr2[5] = i8 + iArr[5];
            iArr2[6] = i10 + iArr[6];
            iArr2[7] = i11 + iArr[7];
            iArr2[8] = i13 + iArr[8];
            iArr2[9] = i14 + iArr[9];
            iArr2[10] = i15 + iArr[10];
            iArr2[11] = i16 + iArr[11];
            iArr2[12] = i18 + iArr[12];
            iArr2[13] = i19 + iArr[13];
            iArr2[14] = i21 + iArr[14];
            iArr2[15] = i20 + iArr[15];
        } else {
            throw new IllegalArgumentException("Number of rounds must be even");
        }
    }

    protected void advanceCounter() {
        int[] iArr = this.engineState;
        int i = iArr[8] + 1;
        iArr[8] = i;
        if (i == 0) {
            iArr[9] = iArr[9] + 1;
        }
    }

    protected void advanceCounter(long j) {
        int[] iArr;
        int i = (int) (j >>> 32);
        int i2 = (int) j;
        if (i > 0) {
            iArr = this.engineState;
            iArr[9] = iArr[9] + i;
        }
        iArr = this.engineState;
        int i3 = iArr[8];
        iArr[8] = iArr[8] + i2;
        if (i3 != 0 && iArr[8] < i3) {
            iArr[9] = iArr[9] + 1;
        }
    }

    protected void generateKeyStream(byte[] bArr) {
        salsaCore(this.rounds, this.engineState, this.x);
        Pack.intToLittleEndian(this.x, bArr, 0);
    }

    public String getAlgorithmName() {
        String str = "Salsa20";
        if (this.rounds == 20) {
            return str;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append("/");
        stringBuilder.append(this.rounds);
        return stringBuilder.toString();
    }

    protected long getCounter() {
        int[] iArr = this.engineState;
        return (((long) iArr[9]) << 32) | (((long) iArr[8]) & BodyPartID.bodyIdMax);
    }

    protected int getNonceSize() {
        return 8;
    }

    public long getPosition() {
        return (getCounter() * 64) + ((long) this.index);
    }

    public void init(boolean z, CipherParameters cipherParameters) {
        StringBuilder stringBuilder;
        if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            byte[] iv = parametersWithIV.getIV();
            if (iv == null || iv.length != getNonceSize()) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(getAlgorithmName());
                stringBuilder.append(" requires exactly ");
                stringBuilder.append(getNonceSize());
                stringBuilder.append(" bytes of IV");
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            cipherParameters = parametersWithIV.getParameters();
            if (cipherParameters == null) {
                if (this.initialised) {
                    setKey(null, iv);
                } else {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(getAlgorithmName());
                    stringBuilder.append(" KeyParameter can not be null for first initialisation");
                    throw new IllegalStateException(stringBuilder.toString());
                }
            } else if (cipherParameters instanceof KeyParameter) {
                setKey(((KeyParameter) cipherParameters).getKey(), iv);
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append(getAlgorithmName());
                stringBuilder.append(" Init parameters must contain a KeyParameter (or null for re-init)");
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            reset();
            this.initialised = true;
            return;
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(getAlgorithmName());
        stringBuilder.append(" Init parameters must include an IV");
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    protected void packTauOrSigma(int i, int[] iArr, int i2) {
        i = (i - 16) / 4;
        int[] iArr2 = TAU_SIGMA;
        iArr[i2] = iArr2[i];
        iArr[i2 + 1] = iArr2[i + 1];
        iArr[i2 + 2] = iArr2[i + 2];
        iArr[i2 + 3] = iArr2[i + 3];
    }

    public int processBytes(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        if (!this.initialised) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(getAlgorithmName());
            stringBuilder.append(" not initialised");
            throw new IllegalStateException(stringBuilder.toString());
        } else if (i + i2 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i3 + i2 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        } else if (limitExceeded(i2)) {
            throw new MaxBytesExceededException("2^70 byte limit per IV would be exceeded; Change IV");
        } else {
            for (int i4 = 0; i4 < i2; i4++) {
                int i5 = i4 + i3;
                byte[] bArr3 = this.keyStream;
                int i6 = this.index;
                bArr2[i5] = (byte) (bArr3[i6] ^ bArr[i4 + i]);
                this.index = (i6 + 1) & 63;
                if (this.index == 0) {
                    advanceCounter();
                    generateKeyStream(this.keyStream);
                }
            }
            return i2;
        }
    }

    public void reset() {
        this.index = 0;
        resetLimitCounter();
        resetCounter();
        generateKeyStream(this.keyStream);
    }

    protected void resetCounter() {
        int[] iArr = this.engineState;
        iArr[9] = 0;
        iArr[8] = 0;
    }

    protected void retreatCounter() {
        int[] iArr = this.engineState;
        if (iArr[8] == 0) {
            if (iArr[9] == 0) {
                throw new IllegalStateException("attempt to reduce counter past zero.");
            }
        }
        iArr = this.engineState;
        int i = iArr[8] - 1;
        iArr[8] = i;
        if (i == -1) {
            iArr[9] = iArr[9] - 1;
        }
    }

    protected void retreatCounter(long j) {
        int i = (int) (j >>> 32);
        int i2 = (int) j;
        String str = "attempt to reduce counter past zero.";
        if (i != 0) {
            int[] iArr = this.engineState;
            if ((((long) iArr[9]) & BodyPartID.bodyIdMax) >= (((long) i) & BodyPartID.bodyIdMax)) {
                iArr[9] = iArr[9] - i;
            } else {
                throw new IllegalStateException(str);
            }
        }
        int[] iArr2 = this.engineState;
        if ((((long) iArr2[8]) & BodyPartID.bodyIdMax) >= (BodyPartID.bodyIdMax & ((long) i2))) {
            iArr2[8] = iArr2[8] - i2;
        } else if (iArr2[9] != 0) {
            iArr2[9] = iArr2[9] - 1;
            iArr2[8] = iArr2[8] - i2;
        } else {
            throw new IllegalStateException(str);
        }
    }

    public byte returnByte(byte b) {
        if (limitExceeded()) {
            throw new MaxBytesExceededException("2^70 byte limit per IV; Change IV");
        }
        byte[] bArr = this.keyStream;
        int i = this.index;
        b = (byte) (b ^ bArr[i]);
        this.index = (i + 1) & 63;
        if (this.index == 0) {
            advanceCounter();
            generateKeyStream(this.keyStream);
        }
        return b;
    }

    public long seekTo(long j) {
        reset();
        return skip(j);
    }

    protected void setKey(byte[] bArr, byte[] bArr2) {
        if (bArr != null) {
            if (bArr.length != 16) {
                if (bArr.length != 32) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(getAlgorithmName());
                    stringBuilder.append(" requires 128 bit or 256 bit key");
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
            }
            int length = (bArr.length - 16) / 4;
            int[] iArr = this.engineState;
            int[] iArr2 = TAU_SIGMA;
            iArr[0] = iArr2[length];
            iArr[5] = iArr2[length + 1];
            iArr[10] = iArr2[length + 2];
            iArr[15] = iArr2[length + 3];
            Pack.littleEndianToInt(bArr, 0, iArr, 1, 4);
            Pack.littleEndianToInt(bArr, bArr.length - 16, this.engineState, 11, 4);
        }
        Pack.littleEndianToInt(bArr2, 0, this.engineState, 6, 2);
    }

    public long skip(long j) {
        long j2 = 0;
        if (j >= 0) {
            if (j >= 64) {
                j2 = j / 64;
                advanceCounter(j2);
                j2 = j - (j2 * 64);
            } else {
                j2 = j;
            }
            int i = this.index;
            this.index = (((int) j2) + i) & 63;
            if (this.index < i) {
                advanceCounter();
            }
        } else {
            long j3 = -j;
            if (j3 >= 64) {
                long j4 = j3 / 64;
                retreatCounter(j4);
                j3 -= j4 * 64;
            }
            while (j2 < j3) {
                if (this.index == 0) {
                    retreatCounter();
                }
                this.index = (this.index - 1) & 63;
                j2++;
            }
        }
        generateKeyStream(this.keyStream);
        return j;
    }
}
