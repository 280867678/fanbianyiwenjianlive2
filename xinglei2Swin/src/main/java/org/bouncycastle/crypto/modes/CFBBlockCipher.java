package org.bouncycastle.crypto.modes;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.StreamBlockCipher;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.util.Arrays;

public class CFBBlockCipher extends StreamBlockCipher {
    private byte[] IV;
    private int blockSize;
    private int byteCount;
    private byte[] cfbOutV;
    private byte[] cfbV;
    private BlockCipher cipher = null;
    private boolean encrypting;
    private byte[] inBuf;

    public CFBBlockCipher(BlockCipher blockCipher, int i) {
        super(blockCipher);
        if (i > blockCipher.getBlockSize() * 8 || i < 8 || i % 8 != 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("CFB");
            stringBuilder.append(i);
            stringBuilder.append(" not supported");
            throw new IllegalArgumentException(stringBuilder.toString());
        }
        this.cipher = blockCipher;
        this.blockSize = i / 8;
        this.IV = new byte[blockCipher.getBlockSize()];
        this.cfbV = new byte[blockCipher.getBlockSize()];
        this.cfbOutV = new byte[blockCipher.getBlockSize()];
        this.inBuf = new byte[this.blockSize];
    }

    private byte decryptByte(byte b) {
        if (this.byteCount == 0) {
            this.cipher.processBlock(this.cfbV, 0, this.cfbOutV, 0);
        }
        byte[] bArr = this.inBuf;
        int i = this.byteCount;
        bArr[i] = b;
        bArr = this.cfbOutV;
        this.byteCount = i + 1;
        b = (byte) (b ^ bArr[i]);
        int i2 = this.byteCount;
        i = this.blockSize;
        if (i2 == i) {
            this.byteCount = 0;
            Object obj = this.cfbV;
            System.arraycopy(obj, i, obj, 0, obj.length - i);
            obj = this.inBuf;
            Object obj2 = this.cfbV;
            int length = obj2.length;
            int i3 = this.blockSize;
            System.arraycopy(obj, 0, obj2, length - i3, i3);
        }
        return b;
    }

    private byte encryptByte(byte b) {
        if (this.byteCount == 0) {
            this.cipher.processBlock(this.cfbV, 0, this.cfbOutV, 0);
        }
        byte[] bArr = this.cfbOutV;
        int i = this.byteCount;
        b = (byte) (b ^ bArr[i]);
        bArr = this.inBuf;
        this.byteCount = i + 1;
        bArr[i] = b;
        int i2 = this.byteCount;
        i = this.blockSize;
        if (i2 == i) {
            this.byteCount = 0;
            Object obj = this.cfbV;
            System.arraycopy(obj, i, obj, 0, obj.length - i);
            obj = this.inBuf;
            Object obj2 = this.cfbV;
            int length = obj2.length;
            int i3 = this.blockSize;
            System.arraycopy(obj, 0, obj2, length - i3, i3);
        }
        return b;
    }

    protected byte calculateByte(byte b) throws DataLengthException, IllegalStateException {
        return this.encrypting ? encryptByte(b) : decryptByte(b);
    }

    public int decryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) throws DataLengthException, IllegalStateException {
        processBytes(bArr, i, this.blockSize, bArr2, i2);
        return this.blockSize;
    }

    public int encryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) throws DataLengthException, IllegalStateException {
        processBytes(bArr, i, this.blockSize, bArr2, i2);
        return this.blockSize;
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

    public byte[] getCurrentIV() {
        return Arrays.clone(this.cfbV);
    }

    public void init(boolean z, CipherParameters cipherParameters) throws IllegalArgumentException {
        BlockCipher blockCipher;
        this.encrypting = z;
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
        System.arraycopy(obj, 0, this.cfbV, 0, obj.length);
        Arrays.fill(this.inBuf, (byte) 0);
        this.byteCount = 0;
        this.cipher.reset();
    }
}
