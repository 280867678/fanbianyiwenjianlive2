package org.bouncycastle.crypto.macs;

import androidx.core.view.MotionEventCompat;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.crypto.params.ParametersWithSBox;
import org.eclipse.jetty.http.HttpTokens;

public class GOST28147Mac implements Mac {
    private byte[] S = new byte[]{(byte) 9, (byte) 6, (byte) 3, (byte) 2, (byte) 8, (byte) 11, (byte) 1, (byte) 7, (byte) 10, (byte) 4, (byte) 14, (byte) 15, (byte) 12, (byte) 0, HttpTokens.CARRIAGE_RETURN, (byte) 5, (byte) 3, (byte) 7, (byte) 14, (byte) 9, (byte) 8, (byte) 10, (byte) 15, (byte) 0, (byte) 5, (byte) 2, (byte) 6, (byte) 12, (byte) 11, (byte) 4, HttpTokens.CARRIAGE_RETURN, (byte) 1, (byte) 14, (byte) 4, (byte) 6, (byte) 2, (byte) 11, (byte) 3, HttpTokens.CARRIAGE_RETURN, (byte) 8, (byte) 12, (byte) 15, (byte) 5, (byte) 10, (byte) 0, (byte) 7, (byte) 1, (byte) 9, (byte) 14, (byte) 7, (byte) 10, (byte) 12, HttpTokens.CARRIAGE_RETURN, (byte) 1, (byte) 3, (byte) 9, (byte) 0, (byte) 2, (byte) 11, (byte) 4, (byte) 15, (byte) 8, (byte) 5, (byte) 6, (byte) 11, (byte) 5, (byte) 1, (byte) 9, (byte) 8, HttpTokens.CARRIAGE_RETURN, (byte) 15, (byte) 0, (byte) 14, (byte) 4, (byte) 2, (byte) 3, (byte) 12, (byte) 7, (byte) 10, (byte) 6, (byte) 3, (byte) 10, HttpTokens.CARRIAGE_RETURN, (byte) 12, (byte) 1, (byte) 2, (byte) 0, (byte) 11, (byte) 7, (byte) 5, (byte) 9, (byte) 4, (byte) 8, (byte) 15, (byte) 14, (byte) 6, (byte) 1, HttpTokens.CARRIAGE_RETURN, (byte) 2, (byte) 9, (byte) 7, (byte) 10, (byte) 6, (byte) 0, (byte) 8, (byte) 12, (byte) 4, (byte) 5, (byte) 15, (byte) 3, (byte) 11, (byte) 14, (byte) 11, (byte) 10, (byte) 15, (byte) 5, (byte) 0, (byte) 12, (byte) 14, (byte) 8, (byte) 6, (byte) 2, (byte) 3, (byte) 9, (byte) 1, (byte) 7, HttpTokens.CARRIAGE_RETURN, (byte) 4};
    private int blockSize = 8;
    private byte[] buf;
    private int bufOff;
    private boolean firstStep = true;
    private byte[] mac;
    private byte[] macIV = null;
    private int macSize = 4;
    private int[] workingKey = null;

    public GOST28147Mac() {
        int i = this.blockSize;
        this.mac = new byte[i];
        this.buf = new byte[i];
        this.bufOff = 0;
    }

    private byte[] CM5func(byte[] bArr, int i, byte[] bArr2) {
        Object obj = new byte[(bArr.length - i)];
        int i2 = 0;
        System.arraycopy(bArr, i, obj, 0, bArr2.length);
        while (i2 != bArr2.length) {
            obj[i2] = (byte) (obj[i2] ^ bArr2[i2]);
            i2++;
        }
        return obj;
    }

    private int bytesToint(byte[] bArr, int i) {
        return ((((bArr[i + 3] << 24) & -16777216) + ((bArr[i + 2] << 16) & 16711680)) + ((bArr[i + 1] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK)) + (bArr[i] & 255);
    }

    private int[] generateWorkingKey(byte[] bArr) {
        if (bArr.length == 32) {
            int[] iArr = new int[8];
            for (int i = 0; i != 8; i++) {
                iArr[i] = bytesToint(bArr, i * 4);
            }
            return iArr;
        }
        throw new IllegalArgumentException("Key length invalid. Key needs to be 32 byte - 256 bit!!!");
    }

    private void gost28147MacFunc(int[] iArr, byte[] bArr, int i, byte[] bArr2, int i2) {
        int bytesToint = bytesToint(bArr, i);
        int bytesToint2 = bytesToint(bArr, i + 4);
        int i3 = 0;
        while (i3 < 2) {
            int i4 = bytesToint2;
            bytesToint2 = bytesToint;
            bytesToint = 0;
            while (bytesToint < 8) {
                bytesToint++;
                int gost28147_mainStep = i4 ^ gost28147_mainStep(bytesToint2, iArr[bytesToint]);
                i4 = bytesToint2;
                bytesToint2 = gost28147_mainStep;
            }
            i3++;
            bytesToint = bytesToint2;
            bytesToint2 = i4;
        }
        intTobytes(bytesToint, bArr2, i2);
        intTobytes(bytesToint2, bArr2, i2 + 4);
    }

    private int gost28147_mainStep(int i, int i2) {
        i2 += i;
        byte[] bArr = this.S;
        int i3 = (((((((bArr[((i2 >> 0) & 15) + 0] << 0) + (bArr[((i2 >> 4) & 15) + 16] << 4)) + (bArr[((i2 >> 8) & 15) + 32] << 8)) + (bArr[((i2 >> 12) & 15) + 48] << 12)) + (bArr[((i2 >> 16) & 15) + 64] << 16)) + (bArr[((i2 >> 20) & 15) + 80] << 20)) + (bArr[((i2 >> 24) & 15) + 96] << 24)) + (bArr[((i2 >> 28) & 15) + 112] << 28);
        return (i3 << 11) | (i3 >>> 21);
    }

    private void intTobytes(int i, byte[] bArr, int i2) {
        bArr[i2 + 3] = (byte) (i >>> 24);
        bArr[i2 + 2] = (byte) (i >>> 16);
        bArr[i2 + 1] = (byte) (i >>> 8);
        bArr[i2] = (byte) i;
    }

    private void recursiveInit(CipherParameters cipherParameters) throws IllegalArgumentException {
        if (cipherParameters != null) {
            CipherParameters cipherParameters2 = null;
            if (cipherParameters instanceof ParametersWithSBox) {
                ParametersWithSBox parametersWithSBox = (ParametersWithSBox) cipherParameters;
                System.arraycopy(parametersWithSBox.getSBox(), 0, this.S, 0, parametersWithSBox.getSBox().length);
                cipherParameters2 = parametersWithSBox.getParameters();
            } else if (cipherParameters instanceof KeyParameter) {
                this.workingKey = generateWorkingKey(((KeyParameter) cipherParameters).getKey());
            } else if (cipherParameters instanceof ParametersWithIV) {
                ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
                Object iv = parametersWithIV.getIV();
                Object obj = this.mac;
                System.arraycopy(iv, 0, obj, 0, obj.length);
                this.macIV = parametersWithIV.getIV();
                cipherParameters2 = parametersWithIV.getParameters();
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("invalid parameter passed to GOST28147 init - ");
                stringBuilder.append(cipherParameters.getClass().getName());
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            recursiveInit(cipherParameters2);
        }
    }

    public int doFinal(byte[] bArr, int i) throws DataLengthException, IllegalStateException {
        while (true) {
            int i2 = this.bufOff;
            if (i2 >= this.blockSize) {
                break;
            }
            this.buf[i2] = (byte) 0;
            this.bufOff = i2 + 1;
        }
        Object obj = this.buf;
        Object obj2 = new byte[obj.length];
        System.arraycopy(obj, 0, obj2, 0, this.mac.length);
        if (this.firstStep) {
            this.firstStep = false;
        } else {
            obj2 = CM5func(this.buf, 0, this.mac);
        }
        gost28147MacFunc(this.workingKey, obj2, 0, this.mac, 0);
        obj = this.mac;
        int length = obj.length / 2;
        int i3 = this.macSize;
        System.arraycopy(obj, length - i3, bArr, i, i3);
        reset();
        return this.macSize;
    }

    public String getAlgorithmName() {
        return "GOST28147Mac";
    }

    public int getMacSize() {
        return this.macSize;
    }

    public void init(CipherParameters cipherParameters) throws IllegalArgumentException {
        reset();
        this.buf = new byte[this.blockSize];
        this.macIV = null;
        recursiveInit(cipherParameters);
    }

    public void reset() {
        int i = 0;
        while (true) {
            byte[] bArr = this.buf;
            if (i < bArr.length) {
                bArr[i] = (byte) 0;
                i++;
            } else {
                this.bufOff = 0;
                this.firstStep = true;
                return;
            }
        }
    }

    public void update(byte b) throws IllegalStateException {
        int i = this.bufOff;
        Object obj = this.buf;
        if (i == obj.length) {
            Object obj2 = new byte[obj.length];
            System.arraycopy(obj, 0, obj2, 0, this.mac.length);
            if (this.firstStep) {
                this.firstStep = false;
                byte[] bArr = this.macIV;
                if (bArr != null) {
                    obj2 = CM5func(this.buf, 0, bArr);
                }
            } else {
                obj2 = CM5func(this.buf, 0, this.mac);
            }
            gost28147MacFunc(this.workingKey, obj2, 0, this.mac, 0);
            this.bufOff = 0;
        }
        byte[] bArr2 = this.buf;
        int i2 = this.bufOff;
        this.bufOff = i2 + 1;
        bArr2[i2] = b;
    }

    public void update(byte[] bArr, int i, int i2) throws DataLengthException, IllegalStateException {
        if (i2 >= 0) {
            int i3 = this.blockSize;
            int i4 = this.bufOff;
            i3 -= i4;
            if (i2 > i3) {
                System.arraycopy(bArr, i, this.buf, i4, i3);
                Object obj = this.buf;
                Object obj2 = new byte[obj.length];
                System.arraycopy(obj, 0, obj2, 0, this.mac.length);
                if (this.firstStep) {
                    this.firstStep = false;
                    byte[] bArr2 = this.macIV;
                    if (bArr2 != null) {
                        obj2 = CM5func(this.buf, 0, bArr2);
                    }
                } else {
                    obj2 = CM5func(this.buf, 0, this.mac);
                }
                gost28147MacFunc(this.workingKey, obj2, 0, this.mac, 0);
                this.bufOff = 0;
                while (true) {
                    i2 -= i3;
                    i += i3;
                    if (i2 <= this.blockSize) {
                        break;
                    }
                    gost28147MacFunc(this.workingKey, CM5func(bArr, i, this.mac), 0, this.mac, 0);
                    i3 = this.blockSize;
                }
            }
            System.arraycopy(bArr, i, this.buf, this.bufOff, i2);
            this.bufOff += i2;
            return;
        }
        throw new IllegalArgumentException("Can't have a negative input length!");
    }
}
