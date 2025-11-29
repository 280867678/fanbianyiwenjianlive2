package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.modes.CCMBlockCipher;

class AES$AESCCMMAC$CCMMac implements Mac {
    private final CCMBlockCipher ccm;
    private int macLength;

    private AES$AESCCMMAC$CCMMac() {
        this.ccm = new CCMBlockCipher(new AESEngine());
        this.macLength = 8;
    }

    public int doFinal(byte[] bArr, int i) throws DataLengthException, IllegalStateException {
        try {
            return this.ccm.doFinal(bArr, 0);
        } catch (Exception e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("exception on doFinal(): ");
            stringBuilder.append(e.toString());
            throw new IllegalStateException(stringBuilder.toString());
        }
    }

    public String getAlgorithmName() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.ccm.getAlgorithmName());
        stringBuilder.append("Mac");
        return stringBuilder.toString();
    }

    public int getMacSize() {
        return this.macLength;
    }

    public void init(CipherParameters cipherParameters) throws IllegalArgumentException {
        this.ccm.init(true, cipherParameters);
        this.macLength = this.ccm.getMac().length;
    }

    public void reset() {
        this.ccm.reset();
    }

    public void update(byte b) throws IllegalStateException {
        this.ccm.processAADByte(b);
    }

    public void update(byte[] bArr, int i, int i2) throws DataLengthException, IllegalStateException {
        this.ccm.processAADBytes(bArr, i, i2);
    }
}
