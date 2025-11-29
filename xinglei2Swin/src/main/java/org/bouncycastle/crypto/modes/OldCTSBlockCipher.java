package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;

public class OldCTSBlockCipher extends BufferedBlockCipher {
    private int blockSize;

    public OldCTSBlockCipher(BlockCipher blockCipher) {
        if ((blockCipher instanceof OFBBlockCipher) || (blockCipher instanceof CFBBlockCipher)) {
            throw new IllegalArgumentException("CTSBlockCipher can only accept ECB, or CBC ciphers");
        }
        this.cipher = blockCipher;
        this.blockSize = blockCipher.getBlockSize();
        this.buf = new byte[(this.blockSize * 2)];
        this.bufOff = 0;
    }

    public int doFinal(byte[] bArr, int i) throws DataLengthException, IllegalStateException, InvalidCipherTextException {
        if (this.bufOff + i <= bArr.length) {
            int blockSize = this.cipher.getBlockSize();
            int i2 = this.bufOff - blockSize;
            Object obj = new byte[blockSize];
            if (this.forEncryption) {
                this.cipher.processBlock(this.buf, 0, obj, 0);
                int i3 = this.bufOff;
                if (i3 >= blockSize) {
                    byte[] bArr2;
                    while (true) {
                        bArr2 = this.buf;
                        if (i3 == bArr2.length) {
                            break;
                        }
                        bArr2[i3] = obj[i3 - blockSize];
                        i3++;
                    }
                    for (i3 = blockSize; i3 != this.bufOff; i3++) {
                        bArr2 = this.buf;
                        bArr2[i3] = (byte) (bArr2[i3] ^ obj[i3 - blockSize]);
                    }
                    BlockCipher blockCipher = this.cipher;
                    if (blockCipher instanceof CBCBlockCipher) {
                        ((CBCBlockCipher) blockCipher).getUnderlyingCipher().processBlock(this.buf, blockSize, bArr, i);
                    } else {
                        blockCipher.processBlock(this.buf, blockSize, bArr, i);
                    }
                    System.arraycopy(obj, 0, bArr, i + blockSize, i2);
                } else {
                    throw new DataLengthException("need at least one block of input for CTS");
                }
            }
            Object obj2 = new byte[blockSize];
            BlockCipher blockCipher2 = this.cipher;
            if (blockCipher2 instanceof CBCBlockCipher) {
                ((CBCBlockCipher) blockCipher2).getUnderlyingCipher().processBlock(this.buf, 0, obj, 0);
            } else {
                blockCipher2.processBlock(this.buf, 0, obj, 0);
            }
            for (int i4 = blockSize; i4 != this.bufOff; i4++) {
                int i5 = i4 - blockSize;
                obj2[i5] = (byte) (obj[i5] ^ this.buf[i4]);
            }
            System.arraycopy(this.buf, blockSize, obj, 0, i2);
            this.cipher.processBlock(obj, 0, bArr, i);
            System.arraycopy(obj2, 0, bArr, i + blockSize, i2);
            int i6 = this.bufOff;
            reset();
            return i6;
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
