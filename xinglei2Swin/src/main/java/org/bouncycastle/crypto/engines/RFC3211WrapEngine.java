package org.bouncycastle.crypto.engines;

import java.security.SecureRandom;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.CryptoServicesRegistrar;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.Wrapper;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.util.Arrays;

public class RFC3211WrapEngine implements Wrapper {
    private CBCBlockCipher engine;
    private boolean forWrapping;
    private ParametersWithIV param;
    private SecureRandom rand;

    public RFC3211WrapEngine(BlockCipher blockCipher) {
        this.engine = new CBCBlockCipher(blockCipher);
    }

    public String getAlgorithmName() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.engine.getUnderlyingCipher().getAlgorithmName());
        stringBuilder.append("/RFC3211Wrap");
        return stringBuilder.toString();
    }

    public void init(boolean z, CipherParameters cipherParameters) {
        this.forWrapping = z;
        String str = "RFC3211Wrap requires an IV";
        if (cipherParameters instanceof ParametersWithRandom) {
            ParametersWithRandom parametersWithRandom = (ParametersWithRandom) cipherParameters;
            this.rand = parametersWithRandom.getRandom();
            if (parametersWithRandom.getParameters() instanceof ParametersWithIV) {
                this.param = (ParametersWithIV) parametersWithRandom.getParameters();
                return;
            }
            throw new IllegalArgumentException(str);
        }
        if (z) {
            this.rand = CryptoServicesRegistrar.getSecureRandom();
        }
        if (cipherParameters instanceof ParametersWithIV) {
            this.param = (ParametersWithIV) cipherParameters;
            return;
        }
        throw new IllegalArgumentException(str);
    }

    public byte[] unwrap(byte[] bArr, int i, int i2) throws InvalidCipherTextException {
        if (this.forWrapping) {
            throw new IllegalStateException("not set for unwrapping");
        }
        int blockSize = this.engine.getBlockSize();
        if (i2 >= blockSize * 2) {
            int i3;
            byte[] bArr2 = new byte[i2];
            Object obj = new byte[blockSize];
            System.arraycopy(bArr, i, bArr2, 0, i2);
            System.arraycopy(bArr, i, obj, 0, obj.length);
            this.engine.init(false, new ParametersWithIV(this.param.getParameters(), obj));
            for (i3 = blockSize; i3 < bArr2.length; i3 += blockSize) {
                this.engine.processBlock(bArr2, i3, bArr2, i3);
            }
            System.arraycopy(bArr2, bArr2.length - obj.length, obj, 0, obj.length);
            this.engine.init(false, new ParametersWithIV(this.param.getParameters(), obj));
            this.engine.processBlock(bArr2, 0, bArr2, 0);
            this.engine.init(false, this.param);
            for (i3 = 0; i3 < bArr2.length; i3 += blockSize) {
                this.engine.processBlock(bArr2, i3, bArr2, i3);
            }
            blockSize = 1;
            i3 = (bArr2[0] & 255) > bArr2.length - 4 ? 1 : 0;
            Object obj2 = new byte[(i3 != 0 ? bArr2.length - 4 : bArr2[0] & 255)];
            System.arraycopy(bArr2, 4, obj2, 0, obj2.length);
            i2 = 0;
            int i4 = 0;
            while (i2 != 3) {
                int i5 = i2 + 1;
                i4 |= bArr2[i2 + 4] ^ ((byte) (bArr2[i5] ^ -1));
                i2 = i5;
            }
            Arrays.clear(bArr2);
            if (i4 == 0) {
                blockSize = 0;
            }
            if ((i3 | blockSize) == 0) {
                return obj2;
            }
            throw new InvalidCipherTextException("wrapped key corrupted");
        }
        throw new InvalidCipherTextException("input too short");
    }

    public byte[] wrap(byte[] bArr, int i, int i2) {
        if (!this.forWrapping) {
            throw new IllegalStateException("not set for wrapping");
        } else if (i2 > 255 || i2 < 0) {
            throw new IllegalArgumentException("input must be from 0 to 255 bytes");
        } else {
            this.engine.init(true, this.param);
            int blockSize = this.engine.getBlockSize();
            int i3 = i2 + 4;
            int i4 = blockSize * 2;
            if (i3 >= i4) {
                i4 = i3 % blockSize == 0 ? i3 : ((i3 / blockSize) + 1) * blockSize;
            }
            Object obj = new byte[i4];
            int i5 = 0;
            obj[0] = (byte) i2;
            System.arraycopy(bArr, i, obj, 4, i2);
            Object obj2 = new byte[(obj.length - i3)];
            this.rand.nextBytes(obj2);
            System.arraycopy(obj2, 0, obj, i3, obj2.length);
            obj[1] = (byte) (obj[4] ^ -1);
            obj[2] = (byte) (obj[5] ^ -1);
            obj[3] = (byte) (obj[6] ^ -1);
            for (int i6 = 0; i6 < obj.length; i6 += blockSize) {
                this.engine.processBlock(obj, i6, obj, i6);
            }
            while (i5 < obj.length) {
                this.engine.processBlock(obj, i5, obj, i5);
                i5 += blockSize;
            }
            return obj;
        }
    }
}
