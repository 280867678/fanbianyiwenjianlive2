package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;

public class OpenPGPCFBBlockCipher implements BlockCipher {
    private byte[] FR;
    private byte[] FRE;
    private byte[] IV;
    private int blockSize;
    private BlockCipher cipher;
    private int count;
    private boolean forEncryption;

    public OpenPGPCFBBlockCipher(BlockCipher blockCipher) {
        this.cipher = blockCipher;
        this.blockSize = blockCipher.getBlockSize();
        int i = this.blockSize;
        this.IV = new byte[i];
        this.FR = new byte[i];
        this.FRE = new byte[i];
    }

    private int decryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) throws DataLengthException, IllegalStateException {
        int i3 = this.blockSize;
        if (i + i3 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i2 + i3 <= bArr2.length) {
            int i4 = this.count;
            int i5 = 2;
            int i6 = 0;
            byte b;
            byte b2;
            if (i4 > i3) {
                b = bArr[i];
                this.FR[i3 - 2] = b;
                bArr2[i2] = encryptByte(b, i3 - 2);
                b2 = bArr[i + 1];
                byte[] bArr3 = this.FR;
                int i7 = this.blockSize;
                bArr3[i7 - 1] = b2;
                bArr2[i2 + 1] = encryptByte(b2, i7 - 1);
                this.cipher.processBlock(this.FR, 0, this.FRE, 0);
                while (i5 < this.blockSize) {
                    b2 = bArr[i + i5];
                    i6 = i5 - 2;
                    this.FR[i6] = b2;
                    bArr2[i2 + i5] = encryptByte(b2, i6);
                    i5++;
                }
            } else {
                int i8;
                if (i4 == 0) {
                    this.cipher.processBlock(this.FR, 0, this.FRE, 0);
                    while (true) {
                        i2 = this.blockSize;
                        if (i6 >= i2) {
                            break;
                        }
                        i3 = i + i6;
                        this.FR[i6] = bArr[i3];
                        bArr2[i6] = encryptByte(bArr[i3], i6);
                        i6++;
                    }
                    i8 = this.count + i2;
                } else if (i4 == i3) {
                    this.cipher.processBlock(this.FR, 0, this.FRE, 0);
                    b2 = bArr[i];
                    b = bArr[i + 1];
                    bArr2[i2] = encryptByte(b2, 0);
                    bArr2[i2 + 1] = encryptByte(b, 1);
                    Object obj = this.FR;
                    System.arraycopy(obj, 2, obj, 0, this.blockSize - 2);
                    byte[] bArr4 = this.FR;
                    int i9 = this.blockSize;
                    bArr4[i9 - 2] = b2;
                    bArr4[i9 - 1] = b;
                    this.cipher.processBlock(bArr4, 0, this.FRE, 0);
                    while (true) {
                        i3 = this.blockSize;
                        if (i5 >= i3) {
                            break;
                        }
                        b2 = bArr[i + i5];
                        i6 = i5 - 2;
                        this.FR[i6] = b2;
                        bArr2[i2 + i5] = encryptByte(b2, i6);
                        i5++;
                    }
                    i8 = this.count + i3;
                }
                this.count = i8;
            }
            return this.blockSize;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    private int encryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) throws DataLengthException, IllegalStateException {
        int i3 = this.blockSize;
        if (i + i3 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i2 + i3 <= bArr2.length) {
            int i4 = this.count;
            int i5 = 2;
            int i6 = 0;
            byte[] bArr3;
            int i7;
            byte encryptByte;
            if (i4 > i3) {
                byte[] bArr4 = this.FR;
                int i8 = i3 - 2;
                byte encryptByte2 = encryptByte(bArr[i], i3 - 2);
                bArr2[i2] = encryptByte2;
                bArr4[i8] = encryptByte2;
                bArr3 = this.FR;
                i4 = this.blockSize;
                i8 = i4 - 1;
                int i9 = i2 + 1;
                byte encryptByte3 = encryptByte(bArr[i + 1], i4 - 1);
                bArr2[i9] = encryptByte3;
                bArr3[i8] = encryptByte3;
                this.cipher.processBlock(this.FR, 0, this.FRE, 0);
                while (i5 < this.blockSize) {
                    bArr3 = this.FR;
                    i4 = i5 - 2;
                    i7 = i2 + i5;
                    encryptByte = encryptByte(bArr[i + i5], i4);
                    bArr2[i7] = encryptByte;
                    bArr3[i4] = encryptByte;
                    i5++;
                }
            } else {
                if (i4 != 0) {
                    if (i4 == i3) {
                        this.cipher.processBlock(this.FR, 0, this.FRE, 0);
                        bArr2[i2] = encryptByte(bArr[i], 0);
                        bArr2[i2 + 1] = encryptByte(bArr[i + 1], 1);
                        Object obj = this.FR;
                        System.arraycopy(obj, 2, obj, 0, this.blockSize - 2);
                        System.arraycopy(bArr2, i2, this.FR, this.blockSize - 2, 2);
                        this.cipher.processBlock(this.FR, 0, this.FRE, 0);
                        while (true) {
                            i3 = this.blockSize;
                            if (i5 >= i3) {
                                break;
                            }
                            bArr3 = this.FR;
                            i4 = i5 - 2;
                            i7 = i2 + i5;
                            encryptByte = encryptByte(bArr[i + i5], i4);
                            bArr2[i7] = encryptByte;
                            bArr3[i4] = encryptByte;
                            i5++;
                        }
                    }
                } else {
                    this.cipher.processBlock(this.FR, 0, this.FRE, 0);
                    while (true) {
                        i3 = this.blockSize;
                        if (i6 >= i3) {
                            break;
                        }
                        bArr3 = this.FR;
                        i4 = i2 + i6;
                        byte encryptByte4 = encryptByte(bArr[i + i6], i6);
                        bArr2[i4] = encryptByte4;
                        bArr3[i6] = encryptByte4;
                        i6++;
                    }
                }
                this.count += i3;
            }
            return this.blockSize;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    private byte encryptByte(byte b, int i) {
        return (byte) (b ^ this.FRE[i]);
    }

    public String getAlgorithmName() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.cipher.getAlgorithmName());
        stringBuilder.append("/OpenPGPCFB");
        return stringBuilder.toString();
    }

    public int getBlockSize() {
        return this.cipher.getBlockSize();
    }

    public BlockCipher getUnderlyingCipher() {
        return this.cipher;
    }

    public void init(boolean z, CipherParameters cipherParameters) throws IllegalArgumentException {
        this.forEncryption = z;
        reset();
        this.cipher.init(true, cipherParameters);
    }

    public int processBlock(byte[] bArr, int i, byte[] bArr2, int i2) throws DataLengthException, IllegalStateException {
        return this.forEncryption ? encryptBlock(bArr, i, bArr2, i2) : decryptBlock(bArr, i, bArr2, i2);
    }

    public void reset() {
        this.count = 0;
        Object obj = this.IV;
        Object obj2 = this.FR;
        System.arraycopy(obj, 0, obj2, 0, obj2.length);
        this.cipher.reset();
    }
}
