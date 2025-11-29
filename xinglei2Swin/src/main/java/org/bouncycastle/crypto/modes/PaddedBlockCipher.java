package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;

public class PaddedBlockCipher extends BufferedBlockCipher {
    public PaddedBlockCipher(BlockCipher blockCipher) {
        this.cipher = blockCipher;
        this.buf = new byte[blockCipher.getBlockSize()];
    }

    public int doFinal(byte[] bArr, int i) throws DataLengthException, IllegalStateException, InvalidCipherTextException {
        int i2;
        int blockSize = this.cipher.getBlockSize();
        int i3;
        if (this.forEncryption) {
            if (this.bufOff != blockSize) {
                i2 = 0;
            } else if ((blockSize * 2) + i <= bArr.length) {
                i2 = this.cipher.processBlock(this.buf, 0, bArr, i);
                this.bufOff = 0;
            } else {
                throw new OutputLengthException("output buffer too short");
            }
            byte b = (byte) (blockSize - this.bufOff);
            while (true) {
                i3 = this.bufOff;
                if (i3 >= blockSize) {
                    break;
                }
                this.buf[i3] = b;
                this.bufOff = i3 + 1;
            }
            i2 += this.cipher.processBlock(this.buf, 0, bArr, i + i2);
        } else if (this.bufOff == blockSize) {
            BlockCipher blockCipher = this.cipher;
            byte[] bArr2 = this.buf;
            i2 = blockCipher.processBlock(bArr2, 0, bArr2, 0);
            this.bufOff = 0;
            Object obj = this.buf;
            i3 = obj[blockSize - 1] & 255;
            if (i3 <= blockSize) {
                i2 -= i3;
                System.arraycopy(obj, 0, bArr, i, i2);
            } else {
                throw new InvalidCipherTextException("pad block corrupted");
            }
        } else {
            throw new DataLengthException("last block incomplete in decryption");
        }
        reset();
        return i2;
    }

    public int getOutputSize(int i) {
        i += this.bufOff;
        byte[] bArr = this.buf;
        int length = i % bArr.length;
        if (length != 0) {
            i -= length;
        } else if (!this.forEncryption) {
            return i;
        }
        return i + bArr.length;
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
            this.bufOff = 0;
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
            int i5 = 0;
            if (i2 > length) {
                System.arraycopy(bArr, i, obj, i4, length);
                updateOutputSize = this.cipher.processBlock(this.buf, 0, bArr2, i3) + 0;
                this.bufOff = 0;
                i2 -= length;
                i += length;
                i5 = updateOutputSize;
                while (i2 > this.buf.length) {
                    i5 += this.cipher.processBlock(bArr, i, bArr2, i3 + i5);
                    i2 -= blockSize;
                    i += blockSize;
                }
            }
            System.arraycopy(bArr, i, this.buf, this.bufOff, i2);
            this.bufOff += i2;
            return i5;
        }
        throw new IllegalArgumentException("Can't have a negative input length!");
    }
}
