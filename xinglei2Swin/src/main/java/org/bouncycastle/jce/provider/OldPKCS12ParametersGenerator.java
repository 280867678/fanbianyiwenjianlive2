package org.bouncycastle.jce.provider;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.PBEParametersGenerator;
import org.bouncycastle.crypto.digests.MD5Digest;
import org.bouncycastle.crypto.digests.RIPEMD160Digest;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

class OldPKCS12ParametersGenerator extends PBEParametersGenerator {
    public static final int IV_MATERIAL = 2;
    public static final int KEY_MATERIAL = 1;
    public static final int MAC_MATERIAL = 3;
    private Digest digest;
    private int u;
    private int v;

    public OldPKCS12ParametersGenerator(Digest digest) {
        this.digest = digest;
        if (digest instanceof MD5Digest) {
            this.u = 16;
        } else {
            if (!(digest instanceof SHA1Digest)) {
                if (!(digest instanceof RIPEMD160Digest)) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Digest ");
                    stringBuilder.append(digest.getAlgorithmName());
                    stringBuilder.append(" unsupported");
                    throw new IllegalArgumentException(stringBuilder.toString());
                }
            }
            this.u = 20;
        }
        this.v = 64;
    }

    private void adjust(byte[] bArr, int i, byte[] bArr2) {
        int i2 = ((bArr2[bArr2.length - 1] & 255) + (bArr[(bArr2.length + i) - 1] & 255)) + 1;
        bArr[(bArr2.length + i) - 1] = (byte) i2;
        i2 >>>= 8;
        for (int length = bArr2.length - 2; length >= 0; length--) {
            int i3 = i + length;
            i2 += (bArr2[length] & 255) + (bArr[i3] & 255);
            bArr[i3] = (byte) i2;
            i2 >>>= 8;
        }
    }

    private byte[] generateDerivedKey(int i, int i2) {
        Object obj;
        int i3;
        Object obj2;
        byte[] bArr = new byte[this.v];
        Object obj3 = new byte[i2];
        for (int i4 = 0; i4 != bArr.length; i4++) {
            bArr[i4] = (byte) i;
        }
        byte[] bArr2 = this.salt;
        if (bArr2 == null || bArr2.length == 0) {
            obj = new byte[0];
        } else {
            i3 = this.v;
            obj = new byte[(i3 * (((bArr2.length + i3) - 1) / i3))];
            for (i3 = 0; i3 != obj.length; i3++) {
                byte[] bArr3 = this.salt;
                obj[i3] = bArr3[i3 % bArr3.length];
            }
        }
        byte[] bArr4 = this.password;
        if (bArr4 == null || bArr4.length == 0) {
            obj2 = new byte[0];
        } else {
            int i5 = this.v;
            obj2 = new byte[(i5 * (((bArr4.length + i5) - 1) / i5))];
            for (i5 = 0; i5 != obj2.length; i5++) {
                byte[] bArr5 = this.password;
                obj2[i5] = bArr5[i5 % bArr5.length];
            }
        }
        Object obj4 = new byte[(obj.length + obj2.length)];
        System.arraycopy(obj, 0, obj4, 0, obj.length);
        System.arraycopy(obj2, 0, obj4, obj.length, obj2.length);
        bArr2 = new byte[this.v];
        i3 = this.u;
        i2 = ((i2 + i3) - 1) / i3;
        for (i3 = 1; i3 <= i2; i3++) {
            int i6;
            int length;
            Object obj5 = new byte[this.u];
            this.digest.update(bArr, 0, bArr.length);
            this.digest.update(obj4, 0, obj4.length);
            this.digest.doFinal(obj5, 0);
            for (i6 = 1; i6 != this.iterationCount; i6++) {
                this.digest.update(obj5, 0, obj5.length);
                this.digest.doFinal(obj5, 0);
            }
            for (i6 = 0; i6 != bArr2.length; i6++) {
                bArr2[i3] = obj5[i6 % obj5.length];
            }
            i6 = 0;
            while (true) {
                length = obj4.length;
                int i7 = this.v;
                if (i6 == length / i7) {
                    break;
                }
                adjust(obj4, i7 * i6, bArr2);
                i6++;
            }
            i6 = i3 - 1;
            length = this.u;
            if (i3 == i2) {
                System.arraycopy(obj5, 0, obj3, i6 * length, obj3.length - (i6 * length));
            } else {
                System.arraycopy(obj5, 0, obj3, i6 * length, obj5.length);
            }
        }
        return obj3;
    }

    public CipherParameters generateDerivedMacParameters(int i) {
        i /= 8;
        return new KeyParameter(generateDerivedKey(3, i), 0, i);
    }

    public CipherParameters generateDerivedParameters(int i) {
        i /= 8;
        return new KeyParameter(generateDerivedKey(1, i), 0, i);
    }

    public CipherParameters generateDerivedParameters(int i, int i2) {
        i /= 8;
        i2 /= 8;
        byte[] generateDerivedKey = generateDerivedKey(1, i);
        return new ParametersWithIV(new KeyParameter(generateDerivedKey, 0, i), generateDerivedKey(2, i2), 0, i2);
    }
}
