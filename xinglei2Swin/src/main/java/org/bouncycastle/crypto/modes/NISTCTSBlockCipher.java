package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;

public class NISTCTSBlockCipher extends BufferedBlockCipher {
    public static final int CS1 = 1;
    public static final int CS2 = 2;
    public static final int CS3 = 3;
    private final int blockSize;
    private final int type;

    public NISTCTSBlockCipher(int i, BlockCipher blockCipher) {
        this.type = i;
        this.cipher = new CBCBlockCipher(blockCipher);
        this.blockSize = blockCipher.getBlockSize();
    }

    public int doFinal(byte[] bArr, int i) throws DataLengthException, IllegalStateException, InvalidCipherTextException {
        if (this.bufOff + i <= bArr.length) {
            int i2;
            int blockSize = this.cipher.getBlockSize();
            int i3 = this.bufOff;
            int i4 = i3 - blockSize;
            Object obj = new byte[blockSize];
            if (this.forEncryption) {
                if (i3 < blockSize) {
                    throw new DataLengthException("need at least one block of input for NISTCTS");
                } else if (i3 > blockSize) {
                    Object obj2 = new byte[blockSize];
                    int i5 = this.type;
                    if (i5 != 2) {
                        if (i5 != 3) {
                            System.arraycopy(this.buf, 0, obj, 0, blockSize);
                            this.cipher.processBlock(obj, 0, obj, 0);
                            System.arraycopy(obj, 0, bArr, i, i4);
                            System.arraycopy(this.buf, this.bufOff - i4, obj2, 0, i4);
                            this.cipher.processBlock(obj2, 0, obj2, 0);
                            System.arraycopy(obj2, 0, bArr, i + i4, blockSize);
                            i2 = this.bufOff;
                            reset();
                            return i2;
                        }
                    }
                    this.cipher.processBlock(this.buf, 0, obj, 0);
                    System.arraycopy(this.buf, blockSize, obj2, 0, i4);
                    this.cipher.processBlock(obj2, 0, obj2, 0);
                    if (this.type == 2 && i4 == blockSize) {
                        System.arraycopy(obj, 0, bArr, i, blockSize);
                        System.arraycopy(obj2, 0, bArr, i + blockSize, i4);
                    } else {
                        System.arraycopy(obj2, 0, bArr, i, blockSize);
                        System.arraycopy(obj, 0, bArr, i + blockSize, i4);
                    }
                    i2 = this.bufOff;
                    reset();
                    return i2;
                } else {
                    this.cipher.processBlock(this.buf, 0, obj, 0);
                }
            } else if (i3 >= blockSize) {
                Object obj3 = new byte[blockSize];
                if (i3 > blockSize) {
                    int i6 = this.type;
                    if (i6 != 3) {
                        if (i6 != 2 || (this.buf.length - i3) % blockSize == 0) {
                            ((CBCBlockCipher) this.cipher).getUnderlyingCipher().processBlock(this.buf, this.bufOff - blockSize, obj3, 0);
                            System.arraycopy(this.buf, 0, obj, 0, blockSize);
                            if (i4 != blockSize) {
                                System.arraycopy(obj3, i4, obj, i4, blockSize - i4);
                            }
                            this.cipher.processBlock(obj, 0, obj, 0);
                            System.arraycopy(obj, 0, bArr, i, blockSize);
                            for (i3 = 0; i3 != i4; i3++) {
                                obj3[i3] = (byte) (obj3[i3] ^ this.buf[i3]);
                            }
                            System.arraycopy(obj3, 0, bArr, i + blockSize, i4);
                            i2 = this.bufOff;
                            reset();
                            return i2;
                        }
                    }
                    BlockCipher blockCipher = this.cipher;
                    if (blockCipher instanceof CBCBlockCipher) {
                        ((CBCBlockCipher) blockCipher).getUnderlyingCipher().processBlock(this.buf, 0, obj, 0);
                    } else {
                        blockCipher.processBlock(this.buf, 0, obj, 0);
                    }
                    for (i3 = blockSize; i3 != this.bufOff; i3++) {
                        int i7 = i3 - blockSize;
                        obj3[i7] = (byte) (obj[i7] ^ this.buf[i3]);
                    }
                    System.arraycopy(this.buf, blockSize, obj, 0, i4);
                    this.cipher.processBlock(obj, 0, bArr, i);
                    System.arraycopy(obj3, 0, bArr, i + blockSize, i4);
                    i2 = this.bufOff;
                    reset();
                    return i2;
                }
                this.cipher.processBlock(this.buf, 0, obj, 0);
            } else {
                throw new DataLengthException("need at least one block of input for CTS");
            }
            System.arraycopy(obj, 0, bArr, i, blockSize);
            i2 = this.bufOff;
            reset();
            return i2;
        }
        throw new OutputLengthException("output buffer to small in doFinal");
    }

    public int getOutputSize(int i) {
        return i + this.bufOff;
    }

    public int getUpdateOutputSize(int i) {
        i += this.bufOff;
        byte[] bArr = this.buf;
        int length = i % bArr.length;
        return length == 0 ? i - bArr.length : i - length;
    }

    public int processByte(byte b, byte[] bArr, int i) throws DataLengthException, IllegalStateException {
        int processBlock;
        int i2 = this.bufOff;
        byte[] bArr2 = this.buf;
        if (i2 == bArr2.length) {
            processBlock = this.cipher.processBlock(bArr2, 0, bArr, i);
            Object obj = this.buf;
            i2 = this.blockSize;
            System.arraycopy(obj, i2, obj, 0, i2);
            this.bufOff = this.blockSize;
        } else {
            processBlock = 0;
        }
        byte[] bArr3 = this.buf;
        i2 = this.bufOff;
        this.bufOff = i2 + 1;
        bArr3[i2] = b;
        return processBlock;
    }

    public int processBytes(byte[] bArr, int i, int i2, byte[] bArr2, int i3) throws DataLengthException, IllegalStateException {
        if (i2 >= 0) {
            int blockSize = getBlockSize();
            int updateOutputSize = getUpdateOutputSize(i2);
            if (updateOutputSize > 0) {
                if (updateOutputSize + i3 > bArr2.length) {
                    throw new OutputLengthException("output buffer too short");
                }
            }
            Object obj = this.buf;
            int length = obj.length;
            int i4 = this.bufOff;
            length -= i4;
            if (i2 > length) {
                System.arraycopy(bArr, i, obj, i4, length);
                updateOutputSize = this.cipher.processBlock(this.buf, 0, bArr2, i3) + 0;
                Object obj2 = this.buf;
                System.arraycopy(obj2, blockSize, obj2, 0, blockSize);
                this.bufOff = blockSize;
                i2 -= length;
                i += length;
                while (i2 > blockSize) {
                    System.arraycopy(bArr, i, this.buf, this.bufOff, blockSize);
                    updateOutputSize += this.cipher.processBlock(this.buf, 0, bArr2, i3 + updateOutputSize);
                    Object obj3 = this.buf;
                    System.arraycopy(obj3, blockSize, obj3, 0, blockSize);
                    i2 -= blockSize;
                    i += blockSize;
                }
            } else {
                updateOutputSize = 0;
            }
            System.arraycopy(bArr, i, this.buf, this.bufOff, i2);
            this.bufOff += i2;
            return updateOutputSize;
        }
        throw new IllegalArgumentException("Can't have a negative input length!");
    }
}
