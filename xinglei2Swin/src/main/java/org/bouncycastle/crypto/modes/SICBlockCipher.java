package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.SkippingStreamCipher;
import org.bouncycastle.crypto.StreamBlockCipher;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.util.Arrays;
import org.bouncycastle.util.Pack;

public class SICBlockCipher extends StreamBlockCipher implements SkippingStreamCipher {
    private byte[] IV;
    private final int blockSize = this.cipher.getBlockSize();
    private int byteCount;
    private final BlockCipher cipher;
    private byte[] counter;
    private byte[] counterOut;

    public SICBlockCipher(BlockCipher blockCipher) {
        super(blockCipher);
        this.cipher = blockCipher;
        int i = this.blockSize;
        this.IV = new byte[i];
        this.counter = new byte[i];
        this.counterOut = new byte[i];
        this.byteCount = 0;
    }

    private void adjustCounter(long j) {
        int i;
        int i2 = 5;
        long j2 = 0;
        long j3;
        long j4;
        if (j >= 0) {
            j2 = (((long) this.byteCount) + j) / ((long) this.blockSize);
            j3 = j2;
            if (j2 > 255) {
                while (i2 >= 1) {
                    j4 = 1 << (i2 * 8);
                    while (j3 >= j4) {
                        incrementCounterAt(i2);
                        j3 -= j4;
                    }
                    i2--;
                }
            }
            incrementCounter((int) j3);
            i = (int) ((j + ((long) this.byteCount)) - (((long) this.blockSize) * j2));
        } else {
            j4 = ((-j) - ((long) this.byteCount)) / ((long) this.blockSize);
            j3 = j4;
            if (j4 > 255) {
                while (i2 >= 1) {
                    long j5 = 1 << (i2 * 8);
                    while (j3 > j5) {
                        decrementCounterAt(i2);
                        j3 -= j5;
                    }
                    i2--;
                }
            }
            while (j2 != j3) {
                decrementCounterAt(0);
                j2++;
            }
            int i3 = (int) ((((long) this.byteCount) + j) + (((long) this.blockSize) * j4));
            if (i3 >= 0) {
                this.byteCount = 0;
                return;
            } else {
                decrementCounterAt(0);
                i = this.blockSize + i3;
            }
        }
        this.byteCount = i;
    }

    private void checkCounter() {
        if (this.IV.length < this.blockSize) {
            int i = 0;
            while (true) {
                byte[] bArr = this.IV;
                if (i == bArr.length) {
                    return;
                }
                if (this.counter[i] == bArr[i]) {
                    i++;
                } else {
                    throw new IllegalStateException("Counter in CTR/SIC mode out of range.");
                }
            }
        }
    }

    private void decrementCounterAt(int i) {
        int length = this.counter.length - i;
        byte b;
        do {
            length--;
            if (length >= 0) {
                byte[] bArr = this.counter;
                b = (byte) (bArr[length] - 1);
                bArr[length] = b;
            } else {
                return;
            }
        } while (b == (byte) -1);
    }

    private void incrementCounter(int i) {
        byte[] bArr = this.counter;
        byte b = bArr[bArr.length - 1];
        int length = bArr.length - 1;
        bArr[length] = (byte) (bArr[length] + i);
        if (b != (byte) 0 && bArr[bArr.length - 1] < b) {
            incrementCounterAt(1);
        }
    }

    private void incrementCounterAt(int i) {
        int length = this.counter.length - i;
        byte b;
        do {
            length--;
            if (length >= 0) {
                byte[] bArr = this.counter;
                b = (byte) (bArr[length] + 1);
                bArr[length] = b;
            } else {
                return;
            }
        } while (b == (byte) 0);
    }

    protected byte calculateByte(byte b) throws DataLengthException, IllegalStateException {
        int i = this.byteCount;
        if (i == 0) {
            this.cipher.processBlock(this.counter, 0, this.counterOut, 0);
            byte[] bArr = this.counterOut;
            int i2 = this.byteCount;
            this.byteCount = i2 + 1;
            return (byte) (b ^ bArr[i2]);
        }
        byte[] bArr2 = this.counterOut;
        this.byteCount = i + 1;
        b = (byte) (b ^ bArr2[i]);
        if (this.byteCount == this.counter.length) {
            this.byteCount = 0;
            incrementCounterAt(0);
            checkCounter();
        }
        return b;
    }

    public String getAlgorithmName() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.cipher.getAlgorithmName());
        stringBuilder.append("/SIC");
        return stringBuilder.toString();
    }

    public int getBlockSize() {
        return this.cipher.getBlockSize();
    }

    public long getPosition() {
        Object obj = this.counter;
        Object obj2 = new byte[obj.length];
        System.arraycopy(obj, 0, obj2, 0, obj2.length);
        int length = obj2.length - 1;
        while (length >= 1) {
            byte[] bArr = this.IV;
            int i = length < bArr.length ? (obj2[length] & 255) - (bArr[length] & 255) : obj2[length] & 255;
            if (i < 0) {
                int i2 = length - 1;
                obj2[i2] = (byte) (obj2[i2] - 1);
                i += 256;
            }
            obj2[length] = (byte) i;
            length--;
        }
        return (Pack.bigEndianToLong(obj2, obj2.length - 8) * ((long) this.blockSize)) + ((long) this.byteCount);
    }

    public void init(boolean z, CipherParameters cipherParameters) throws IllegalArgumentException {
        if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            this.IV = Arrays.clone(parametersWithIV.getIV());
            int i = this.blockSize;
            String str = " bytes.";
            StringBuilder stringBuilder;
            if (i >= this.IV.length) {
                int i2 = 8;
                if (8 > i / 2) {
                    i2 = i / 2;
                }
                if (this.blockSize - this.IV.length <= i2) {
                    if (parametersWithIV.getParameters() != null) {
                        this.cipher.init(true, parametersWithIV.getParameters());
                    }
                    reset();
                    return;
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("CTR/SIC mode requires IV of at least: ");
                stringBuilder.append(this.blockSize - i2);
                stringBuilder.append(str);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append("CTR/SIC mode requires IV no greater than: ");
            stringBuilder.append(this.blockSize);
            stringBuilder.append(str);
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        throw new IllegalArgumentException("CTR/SIC mode requires ParametersWithIV");
    }

    public int processBlock(byte[] bArr, int i, byte[] bArr2, int i2) throws DataLengthException, IllegalStateException {
        processBytes(bArr, i, this.blockSize, bArr2, i2);
        return this.blockSize;
    }

    public void reset() {
        Arrays.fill(this.counter, (byte) 0);
        Object obj = this.IV;
        System.arraycopy(obj, 0, this.counter, 0, obj.length);
        this.cipher.reset();
        this.byteCount = 0;
    }

    public long seekTo(long j) {
        reset();
        return skip(j);
    }

    public long skip(long j) {
        adjustCounter(j);
        checkCounter();
        this.cipher.processBlock(this.counter, 0, this.counterOut, 0);
        return j;
    }
}
