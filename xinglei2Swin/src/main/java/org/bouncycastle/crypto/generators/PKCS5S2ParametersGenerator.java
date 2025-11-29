package org.bouncycastle.crypto.generators;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.PBEParametersGenerator;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.crypto.util.DigestFactory;

public class PKCS5S2ParametersGenerator extends PBEParametersGenerator {
    private Mac hMac;
    private byte[] state;

    public PKCS5S2ParametersGenerator() {
        this(DigestFactory.createSHA1());
    }

    public PKCS5S2ParametersGenerator(Digest digest) {
        this.hMac = new HMac(digest);
        this.state = new byte[this.hMac.getMacSize()];
    }

    private void F(byte[] bArr, int i, byte[] bArr2, byte[] bArr3, int i2) {
        if (i != 0) {
            if (bArr != null) {
                this.hMac.update(bArr, 0, bArr.length);
            }
            this.hMac.update(bArr2, 0, bArr2.length);
            this.hMac.doFinal(this.state, 0);
            Object obj = this.state;
            System.arraycopy(obj, 0, bArr3, i2, obj.length);
            for (int i3 = 1; i3 < i; i3++) {
                Mac mac = this.hMac;
                byte[] bArr4 = this.state;
                mac.update(bArr4, 0, bArr4.length);
                this.hMac.doFinal(this.state, 0);
                int i4 = 0;
                while (true) {
                    bArr4 = this.state;
                    if (i4 == bArr4.length) {
                        break;
                    }
                    int i5 = i2 + i4;
                    bArr3[i5] = (byte) (bArr4[i4] ^ bArr3[i5]);
                    i4++;
                }
            }
            return;
        }
        throw new IllegalArgumentException("iteration count must be at least 1.");
    }

    private byte[] generateDerivedKey(int i) {
        int macSize = this.hMac.getMacSize();
        i = ((i + macSize) - 1) / macSize;
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[(i * macSize)];
        this.hMac.init(new KeyParameter(this.password));
        int i2 = 0;
        for (int i3 = 1; i3 <= i; i3++) {
            int i4 = 3;
            while (true) {
                byte b = (byte) (bArr[i4] + 1);
                bArr[i4] = b;
                if (b != (byte) 0) {
                    break;
                }
                i4--;
            }
            F(this.salt, this.iterationCount, bArr, bArr2, i2);
            i2 += macSize;
        }
        return bArr2;
    }

    public CipherParameters generateDerivedMacParameters(int i) {
        return generateDerivedParameters(i);
    }

    public CipherParameters generateDerivedParameters(int i) {
        i /= 8;
        return new KeyParameter(generateDerivedKey(i), 0, i);
    }

    public CipherParameters generateDerivedParameters(int i, int i2) {
        i /= 8;
        i2 /= 8;
        byte[] generateDerivedKey = generateDerivedKey(i + i2);
        return new ParametersWithIV(new KeyParameter(generateDerivedKey, 0, i), generateDerivedKey, i, i2);
    }
}
