package org.bouncycastle.crypto.engines;

import androidx.core.view.InputDeviceCompat;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.DerivationParameters;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.DigestDerivationFunction;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.params.ISO18033KDFParameters;
import org.bouncycastle.crypto.params.KDFParameters;
import org.bouncycastle.util.Pack;

public class EthereumIESEngine$HandshakeKDFFunction implements DigestDerivationFunction {
    private int counterStart;
    private Digest digest;
    private byte[] iv;
    private byte[] shared;

    public EthereumIESEngine$HandshakeKDFFunction(int i, Digest digest) {
        this.counterStart = i;
        this.digest = digest;
    }

    public int generateBytes(byte[] bArr, int i, int i2) throws DataLengthException, IllegalArgumentException {
        if (bArr.length - i2 >= i) {
            long j = (long) i2;
            int digestSize = this.digest.getDigestSize();
            if (j <= TarConstants.MAXSIZE) {
                long j2 = (long) digestSize;
                int i3 = (int) (((j + j2) - 1) / j2);
                Object obj = new byte[this.digest.getDigestSize()];
                byte[] bArr2 = new byte[4];
                Pack.intToBigEndian(this.counterStart, bArr2, 0);
                int i4 = this.counterStart & InputDeviceCompat.SOURCE_ANY;
                int i5 = i;
                for (i = 0; i < i3; i++) {
                    this.digest.update(bArr2, 0, bArr2.length);
                    Digest digest = this.digest;
                    byte[] bArr3 = this.shared;
                    digest.update(bArr3, 0, bArr3.length);
                    byte[] bArr4 = this.iv;
                    if (bArr4 != null) {
                        this.digest.update(bArr4, 0, bArr4.length);
                    }
                    this.digest.doFinal(obj, 0);
                    if (i2 > digestSize) {
                        System.arraycopy(obj, 0, bArr, i5, digestSize);
                        i5 += digestSize;
                        i2 -= digestSize;
                    } else {
                        System.arraycopy(obj, 0, bArr, i5, i2);
                    }
                    byte b = (byte) (bArr2[3] + 1);
                    bArr2[3] = b;
                    if (b == (byte) 0) {
                        i4 += 256;
                        Pack.intToBigEndian(i4, bArr2, 0);
                    }
                }
                this.digest.reset();
                return (int) j;
            }
            throw new IllegalArgumentException("output length too large");
        }
        throw new OutputLengthException("output buffer too small");
    }

    public Digest getDigest() {
        return this.digest;
    }

    public void init(DerivationParameters derivationParameters) {
        if (derivationParameters instanceof KDFParameters) {
            KDFParameters kDFParameters = (KDFParameters) derivationParameters;
            this.shared = kDFParameters.getSharedSecret();
            this.iv = kDFParameters.getIV();
        } else if (derivationParameters instanceof ISO18033KDFParameters) {
            this.shared = ((ISO18033KDFParameters) derivationParameters).getSeed();
            this.iv = null;
        } else {
            throw new IllegalArgumentException("KDF parameters required for generator");
        }
    }
}
