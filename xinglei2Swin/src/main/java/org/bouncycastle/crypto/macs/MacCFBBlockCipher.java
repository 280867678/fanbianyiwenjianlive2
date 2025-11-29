package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.ParametersWithIV;

class MacCFBBlockCipher {
    private byte[] IV;
    private int blockSize;
    private byte[] cfbOutV;
    private byte[] cfbV;
    private BlockCipher cipher = null;

    public MacCFBBlockCipher(BlockCipher blockCipher, int i) {
        this.cipher = blockCipher;
        this.blockSize = i / 8;
        this.IV = new byte[blockCipher.getBlockSize()];
        this.cfbV = new byte[blockCipher.getBlockSize()];
        this.cfbOutV = new byte[blockCipher.getBlockSize()];
    }

    public String getAlgorithmName() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.cipher.getAlgorithmName());
        stringBuilder.append("/CFB");
        stringBuilder.append(this.blockSize * 8);
        return stringBuilder.toString();
    }

    public int getBlockSize() {
        return this.blockSize;
    }

    void getMacBlock(byte[] bArr) {
        this.cipher.processBlock(this.cfbV, 0, bArr, 0);
    }

    public void init(CipherParameters cipherParameters) throws IllegalArgumentException {
        BlockCipher blockCipher;
        if (cipherParameters instanceof ParametersWithIV) {
            ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
            Object iv = parametersWithIV.getIV();
            int length = iv.length;
            Object obj = this.IV;
            if (length < obj.length) {
                System.arraycopy(iv, 0, obj, obj.length - iv.length, iv.length);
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
        int i3 = this.blockSize;
        if (i + i3 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i3 + i2 <= bArr2.length) {
            this.cipher.processBlock(this.cfbV, 0, this.cfbOutV, 0);
            i3 = 0;
            while (true) {
                int i4 = this.blockSize;
                if (i3 < i4) {
                    bArr2[i2 + i3] = (byte) (this.cfbOutV[i3] ^ bArr[i + i3]);
                    i3++;
                } else {
                    Object obj = this.cfbV;
                    System.arraycopy(obj, i4, obj, 0, obj.length - i4);
                    obj = this.cfbV;
                    i = obj.length;
                    i3 = this.blockSize;
                    System.arraycopy(bArr2, i2, obj, i - i3, i3);
                    return this.blockSize;
                }
            }
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public void reset() {
        Object obj = this.IV;
        System.arraycopy(obj, 0, this.cfbV, 0, obj.length);
        this.cipher.reset();
    }
}
