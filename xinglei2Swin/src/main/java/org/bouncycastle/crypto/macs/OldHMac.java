package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.params.KeyParameter;

public class OldHMac implements Mac {
    private static final int BLOCK_LENGTH = 64;
    private static final byte IPAD = (byte) 54;
    private static final byte OPAD = (byte) 92;
    private Digest digest;
    private int digestSize;
    private byte[] inputPad = new byte[64];
    private byte[] outputPad = new byte[64];

    public OldHMac(Digest digest) {
        this.digest = digest;
        this.digestSize = digest.getDigestSize();
    }

    public int doFinal(byte[] bArr, int i) {
        byte[] bArr2 = new byte[this.digestSize];
        this.digest.doFinal(bArr2, 0);
        Digest digest = this.digest;
        byte[] bArr3 = this.outputPad;
        digest.update(bArr3, 0, bArr3.length);
        this.digest.update(bArr2, 0, bArr2.length);
        int doFinal = this.digest.doFinal(bArr, i);
        reset();
        return doFinal;
    }

    public String getAlgorithmName() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.digest.getAlgorithmName());
        stringBuilder.append("/HMAC");
        return stringBuilder.toString();
    }

    public int getMacSize() {
        return this.digestSize;
    }

    public Digest getUnderlyingDigest() {
        return this.digest;
    }

    public void init(CipherParameters cipherParameters) {
        int length;
        byte[] bArr;
        this.digest.reset();
        Object key = ((KeyParameter) cipherParameters).getKey();
        if (key.length <= 64) {
            System.arraycopy(key, 0, this.inputPad, 0, key.length);
            length = key.length;
            while (true) {
                bArr = this.inputPad;
                if (length >= bArr.length) {
                    break;
                }
                bArr[length] = (byte) 0;
                length++;
            }
        } else {
            this.digest.update(key, 0, key.length);
            this.digest.doFinal(this.inputPad, 0);
            length = this.digestSize;
            while (true) {
                bArr = this.inputPad;
                if (length >= bArr.length) {
                    break;
                }
                bArr[length] = (byte) 0;
                length++;
            }
        }
        key = this.inputPad;
        this.outputPad = new byte[key.length];
        System.arraycopy(key, 0, this.outputPad, 0, key.length);
        length = 0;
        while (true) {
            bArr = this.inputPad;
            if (length >= bArr.length) {
                break;
            }
            bArr[length] = (byte) (bArr[length] ^ 54);
            length++;
        }
        length = 0;
        while (true) {
            bArr = this.outputPad;
            if (length < bArr.length) {
                bArr[length] = (byte) (bArr[length] ^ 92);
                length++;
            } else {
                Digest digest = this.digest;
                bArr = this.inputPad;
                digest.update(bArr, 0, bArr.length);
                return;
            }
        }
    }

    public void reset() {
        this.digest.reset();
        Digest digest = this.digest;
        byte[] bArr = this.inputPad;
        digest.update(bArr, 0, bArr.length);
    }

    public void update(byte b) {
        this.digest.update(b);
    }

    public void update(byte[] bArr, int i, int i2) {
        this.digest.update(bArr, i, i2);
    }
}
