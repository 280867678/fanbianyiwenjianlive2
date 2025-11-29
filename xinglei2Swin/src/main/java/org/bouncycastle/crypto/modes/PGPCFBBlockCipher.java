package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.ParametersWithIV;

public class PGPCFBBlockCipher implements BlockCipher {
    private byte[] FR;
    private byte[] FRE;
    private byte[] IV;
    private int blockSize;
    private BlockCipher cipher;
    private int count;
    private boolean forEncryption;
    private boolean inlineIv;
    private byte[] tmp;

    public PGPCFBBlockCipher(BlockCipher blockCipher, boolean z) {
        this.cipher = blockCipher;
        this.inlineIv = z;
        this.blockSize = blockCipher.getBlockSize();
        int i = this.blockSize;
        this.IV = new byte[i];
        this.FR = new byte[i];
        this.FRE = new byte[i];
        this.tmp = new byte[i];
    }

    private int decryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) throws DataLengthException, IllegalStateException {
        int i3 = this.blockSize;
        if (i + i3 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i3 + i2 <= bArr2.length) {
            int i4 = 0;
            this.cipher.processBlock(this.FR, 0, this.FRE, 0);
            for (i3 = 0; i3 < this.blockSize; i3++) {
                bArr2[i2 + i3] = encryptByte(bArr[i + i3], i3);
            }
            while (true) {
                int i5 = this.blockSize;
                if (i4 >= i5) {
                    return i5;
                }
                this.FR[i4] = bArr[i + i4];
                i4++;
            }
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    private int decryptBlockWithIV(byte[] bArr, int i, byte[] bArr2, int i2) throws DataLengthException, IllegalStateException {
        int i3 = this.blockSize;
        if (i + i3 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i2 + i3 <= bArr2.length) {
            int i4 = this.count;
            if (i4 == 0) {
                for (int i5 = 0; i5 < this.blockSize; i5++) {
                    this.FR[i5] = bArr[i + i5];
                }
                this.cipher.processBlock(this.FR, 0, this.FRE, 0);
                this.count += this.blockSize;
                return 0;
            } else if (i4 == i3) {
                System.arraycopy(bArr, i, this.tmp, 0, i3);
                Object obj = this.FR;
                System.arraycopy(obj, 2, obj, 0, this.blockSize - 2);
                bArr = this.FR;
                i = this.blockSize;
                i3 = i - 2;
                byte[] bArr3 = this.tmp;
                bArr[i3] = bArr3[0];
                bArr[i - 1] = bArr3[1];
                this.cipher.processBlock(bArr, 0, this.FRE, 0);
                r7 = 0;
                while (true) {
                    i = this.blockSize;
                    if (r7 < i - 2) {
                        bArr2[i2 + r7] = encryptByte(this.tmp[r7 + 2], r7);
                        r7++;
                    } else {
                        System.arraycopy(this.tmp, 2, this.FR, 0, i - 2);
                        this.count += 2;
                        return this.blockSize - 2;
                    }
                }
            } else {
                if (i4 >= i3 + 2) {
                    System.arraycopy(bArr, i, this.tmp, 0, i3);
                    bArr2[i2 + 0] = encryptByte(this.tmp[0], this.blockSize - 2);
                    bArr2[i2 + 1] = encryptByte(this.tmp[1], this.blockSize - 1);
                    System.arraycopy(this.tmp, 0, this.FR, this.blockSize - 2, 2);
                    this.cipher.processBlock(this.FR, 0, this.FRE, 0);
                    r7 = 0;
                    while (true) {
                        i = this.blockSize;
                        if (r7 >= i - 2) {
                            break;
                        }
                        bArr2[(i2 + r7) + 2] = encryptByte(this.tmp[r7 + 2], r7);
                        r7++;
                    }
                    System.arraycopy(this.tmp, 2, this.FR, 0, i - 2);
                }
                return this.blockSize;
            }
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    private int encryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) throws DataLengthException, IllegalStateException {
        int i3 = this.blockSize;
        if (i + i3 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i3 + i2 <= bArr2.length) {
            int i4 = 0;
            this.cipher.processBlock(this.FR, 0, this.FRE, 0);
            for (i3 = 0; i3 < this.blockSize; i3++) {
                bArr2[i2 + i3] = encryptByte(bArr[i + i3], i3);
            }
            while (true) {
                int i5 = this.blockSize;
                if (i4 >= i5) {
                    return i5;
                }
                this.FR[i4] = bArr2[i2 + i4];
                i4++;
            }
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    private int encryptBlockWithIV(byte[] bArr, int i, byte[] bArr2, int i2) throws DataLengthException, IllegalStateException {
        int i3 = this.blockSize;
        if (i + i3 <= bArr.length) {
            int i4 = this.count;
            String str = "output buffer too short";
            if (i4 != 0) {
                if (i4 >= i3 + 2) {
                    if (i3 + i2 <= bArr2.length) {
                        this.cipher.processBlock(this.FR, 0, this.FRE, 0);
                        i3 = 0;
                        while (true) {
                            i4 = this.blockSize;
                            if (i3 >= i4) {
                                break;
                            }
                            bArr2[i2 + i3] = encryptByte(bArr[i + i3], i3);
                            i3++;
                        }
                        System.arraycopy(bArr2, i2, this.FR, 0, i4);
                    } else {
                        throw new OutputLengthException(str);
                    }
                }
                return this.blockSize;
            } else if (((i3 * 2) + i2) + 2 <= bArr2.length) {
                this.cipher.processBlock(this.FR, 0, this.FRE, 0);
                i3 = 0;
                while (true) {
                    i4 = this.blockSize;
                    if (i3 >= i4) {
                        break;
                    }
                    bArr2[i2 + i3] = encryptByte(this.IV[i3], i3);
                    i3++;
                }
                System.arraycopy(bArr2, i2, this.FR, 0, i4);
                this.cipher.processBlock(this.FR, 0, this.FRE, 0);
                i3 = this.blockSize;
                bArr2[i2 + i3] = encryptByte(this.IV[i3 - 2], 0);
                i3 = this.blockSize;
                bArr2[(i2 + i3) + 1] = encryptByte(this.IV[i3 - 1], 1);
                System.arraycopy(bArr2, i2 + 2, this.FR, 0, this.blockSize);
                this.cipher.processBlock(this.FR, 0, this.FRE, 0);
                i3 = 0;
                while (true) {
                    i4 = this.blockSize;
                    if (i3 < i4) {
                        bArr2[((i4 + i2) + 2) + i3] = encryptByte(bArr[i + i3], i3);
                        i3++;
                    } else {
                        System.arraycopy(bArr2, (i2 + i4) + 2, this.FR, 0, i4);
                        int i5 = this.count;
                        i = this.blockSize;
                        this.count = i5 + ((i * 2) + 2);
                        return (i * 2) + 2;
                    }
                }
            } else {
                throw new OutputLengthException(str);
            }
        }
        throw new DataLengthException("input buffer too short");
    }

    private byte encryptByte(byte b, int i) {
        return (byte) (b ^ this.FRE[i]);
    }

    public String getAlgorithmName() {
        StringBuilder stringBuilder;
        String str;
        if (this.inlineIv) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(this.cipher.getAlgorithmName());
            str = "/PGPCFBwithIV";
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(this.cipher.getAlgorithmName());
            str = "/PGPCFB";
        }
        stringBuilder.append(str);
        return stringBuilder.toString();
    }

    public int getBlockSize() {
        return this.cipher.getBlockSize();
    }

    public BlockCipher getUnderlyingCipher() {
        return this.cipher;
    }

    public void init(boolean z, CipherParameters cipherParameters) throws IllegalArgumentException {
        BlockCipher blockCipher;
        this.forEncryption = z;
        if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            Object iv = parametersWithIV.getIV();
            int length = iv.length;
            Object obj = this.IV;
            if (length < obj.length) {
                System.arraycopy(iv, 0, obj, obj.length - iv.length, iv.length);
                length = 0;
                while (true) {
                    byte[] bArr = this.IV;
                    if (length >= bArr.length - iv.length) {
                        break;
                    }
                    bArr[length] = (byte) 0;
                    length++;
                }
            } else {
                System.arraycopy(iv, 0, obj, 0, obj.length);
            }
            reset();
            blockCipher = this.cipher;
            cipherParameters = parametersWithIV.getParameters();
        } else {
            reset();
            blockCipher = this.cipher;
        }
        blockCipher.init(true, cipherParameters);
    }

    public int processBlock(byte[] bArr, int i, byte[] bArr2, int i2) throws DataLengthException, IllegalStateException {
        if (this.inlineIv) {
            return this.forEncryption ? encryptBlockWithIV(bArr, i, bArr2, i2) : decryptBlockWithIV(bArr, i, bArr2, i2);
        }
        return this.forEncryption ? encryptBlock(bArr, i, bArr2, i2) : decryptBlock(bArr, i, bArr2, i2);
    }

    public void reset() {
        this.count = 0;
        int i = 0;
        while (true) {
            byte[] bArr = this.FR;
            if (i != bArr.length) {
                if (this.inlineIv) {
                    bArr[i] = (byte) 0;
                } else {
                    bArr[i] = this.IV[i];
                }
                i++;
            } else {
                this.cipher.reset();
                return;
            }
        }
    }
}
