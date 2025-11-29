package org.bouncycastle.jcajce.provider.symmetric.util;

import javax.crypto.BadPaddingException;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.modes.CTSBlockCipher;
import org.bouncycastle.crypto.paddings.BlockCipherPadding;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;

class BaseBlockCipher$BufferedGenericBlockCipher implements BaseBlockCipher$GenericBlockCipher {
    private BufferedBlockCipher cipher;

    BaseBlockCipher$BufferedGenericBlockCipher(BlockCipher blockCipher) {
        this.cipher = new PaddedBufferedBlockCipher(blockCipher);
    }

    BaseBlockCipher$BufferedGenericBlockCipher(BlockCipher blockCipher, BlockCipherPadding blockCipherPadding) {
        this.cipher = new PaddedBufferedBlockCipher(blockCipher, blockCipherPadding);
    }

    BaseBlockCipher$BufferedGenericBlockCipher(BufferedBlockCipher bufferedBlockCipher) {
        this.cipher = bufferedBlockCipher;
    }

    public int doFinal(byte[] bArr, int i) throws IllegalStateException, BadPaddingException {
        try {
            return this.cipher.doFinal(bArr, i);
        } catch (Exception e) {
            throw new BadPaddingException(e.getMessage());
        }
    }

    public String getAlgorithmName() {
        return this.cipher.getUnderlyingCipher().getAlgorithmName();
    }

    public int getOutputSize(int i) {
        return this.cipher.getOutputSize(i);
    }

    public BlockCipher getUnderlyingCipher() {
        return this.cipher.getUnderlyingCipher();
    }

    public int getUpdateOutputSize(int i) {
        return this.cipher.getUpdateOutputSize(i);
    }

    public void init(boolean z, CipherParameters cipherParameters) throws IllegalArgumentException {
        this.cipher.init(z, cipherParameters);
    }

    public int processByte(byte b, byte[] bArr, int i) throws DataLengthException {
        return this.cipher.processByte(b, bArr, i);
    }

    public int processBytes(byte[] bArr, int i, int i2, byte[] bArr2, int i3) throws DataLengthException {
        return this.cipher.processBytes(bArr, i, i2, bArr2, i3);
    }

    public void updateAAD(byte[] bArr, int i, int i2) {
        throw new UnsupportedOperationException("AAD is not supported in the current mode.");
    }

    public boolean wrapOnNoPadding() {
        return (this.cipher instanceof CTSBlockCipher) ^ 1;
    }
}
