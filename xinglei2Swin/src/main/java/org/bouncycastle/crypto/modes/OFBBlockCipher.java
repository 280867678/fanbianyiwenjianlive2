package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.StreamBlockCipher;
import org.bouncycastle.crypto.params.ParametersWithIV;

public class OFBBlockCipher extends StreamBlockCipher {
    private byte[] IV;
    private final int blockSize;
    private int byteCount;
    private final BlockCipher cipher;
    private byte[] ofbOutV;
    private byte[] ofbV;

    public OFBBlockCipher(BlockCipher blockCipher, int i) {
        super(blockCipher);
        if (i > blockCipher.getBlockSize() * 8 || i < 8 || i % 8 != 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("0FB");
            stringBuilder.append(i);
            stringBuilder.append(" not supported");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        this.cipher = blockCipher;
        this.blockSize = i / 8;
        this.IV = new byte[blockCipher.getBlockSize()];
        this.ofbV = new byte[blockCipher.getBlockSize()];
        this.ofbOutV = new byte[blockCipher.getBlockSize()];
    }

    protected byte calculateByte(byte b) throws DataLengthException, IllegalStateException {
        if (this.byteCount == 0) {
            this.cipher.processBlock(this.ofbV, 0, this.ofbOutV, 0);
        }
        byte[] bArr = this.ofbOutV;
        int i = this.byteCount;
        this.byteCount = i + 1;
        b = (byte) (b ^ bArr[i]);
        int i2 = this.byteCount;
        i = this.blockSize;
        if (i2 == i) {
            this.byteCount = 0;
            Object obj = this.ofbV;
            System.arraycopy(obj, i, obj, 0, obj.length - i);
            obj = this.ofbOutV;
            Object obj2 = this.ofbV;
            int length = obj2.length;
            int i3 = this.blockSize;
            System.arraycopy(obj, 0, obj2, length - i3, i3);
        }
        return b;
    }

    public String getAlgorithmName() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.cipher.getAlgorithmName());
        stringBuilder.append("/OFB");
        stringBuilder.append(this.blockSize * 8);
        return stringBuilder.toString();
    }

    public int getBlockSize() {
        return this.blockSize;
    }

    public void init(boolean z, CipherParameters cipherParameters) throws IllegalArgumentException {
        BlockCipher blockCipher;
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
            if (parametersWithIV.getParameters() != null) {
                blockCipher = this.cipher;
                cipherParameters = parametersWithIV.getParameters();
            } else {
                return;
            }
        }
        reset();
        if (cipherParameters != null) {
            blockCipher = this.cipher;
        } else {
            return;
        }
        blockCipher.init(true, cipherParameters);
    }

    public int processBlock(byte[] bArr, int i, byte[] bArr2, int i2) throws DataLengthException, IllegalStateException {
        processBytes(bArr, i, this.blockSize, bArr2, i2);
        return this.blockSize;
    }

    public void reset() {
        Object obj = this.IV;
        System.arraycopy(obj, 0, this.ofbV, 0, obj.length);
        this.byteCount = 0;
        this.cipher.reset();
    }
}
