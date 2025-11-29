package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.KeyParameter;

public class DESedeEngine extends DESEngine {
    protected static final int BLOCK_SIZE = 8;
    private boolean forEncryption;
    private int[] workingKey1 = null;
    private int[] workingKey2 = null;
    private int[] workingKey3 = null;

    public String getAlgorithmName() {
        return "DESede";
    }

    public int getBlockSize() {
        return 8;
    }

    public void init(boolean z, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            Object key = ((KeyParameter) cipherParameters).getKey();
            if (key.length != 24) {
                if (key.length != 16) {
                    throw new IllegalArgumentException("key size must be 16 or 24 bytes.");
                }
            }
            this.forEncryption = z;
            Object obj = new byte[8];
            System.arraycopy(key, 0, obj, 0, obj.length);
            this.workingKey1 = generateWorkingKey(z, obj);
            obj = new byte[8];
            System.arraycopy(key, 8, obj, 0, obj.length);
            this.workingKey2 = generateWorkingKey(z ^ 1, obj);
            if (key.length == 24) {
                Object obj2 = new byte[8];
                System.arraycopy(key, 16, obj2, 0, obj2.length);
                this.workingKey3 = generateWorkingKey(z, obj2);
                return;
            }
            this.workingKey3 = this.workingKey1;
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("invalid parameter passed to DESede init - ");
        stringBuilder.append(cipherParameters.getClass().getName());
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public int processBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        int[] iArr = this.workingKey1;
        if (iArr == null) {
            throw new IllegalStateException("DESede engine not initialised");
        } else if (i + 8 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i2 + 8 <= bArr2.length) {
            byte[] bArr3 = new byte[8];
            byte[] bArr4;
            byte[] bArr5;
            if (this.forEncryption) {
                bArr4 = bArr3;
                desFunc(iArr, bArr, i, bArr4, 0);
                bArr5 = bArr3;
                desFunc(this.workingKey2, bArr5, 0, bArr4, 0);
                desFunc(this.workingKey3, bArr5, 0, bArr2, i2);
            } else {
                bArr4 = bArr3;
                desFunc(this.workingKey3, bArr, i, bArr4, 0);
                bArr5 = bArr3;
                desFunc(this.workingKey2, bArr5, 0, bArr4, 0);
                desFunc(this.workingKey1, bArr5, 0, bArr2, i2);
            }
            return 8;
        } else {
            throw new OutputLengthException("output buffer too short");
        }
    }

    public void reset() {
    }
}
