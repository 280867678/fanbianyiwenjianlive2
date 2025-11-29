package org.bouncycastle.cms.jcajce;

import java.io.IOException;
import java.io.OutputStream;
import javax.crypto.Cipher;

class JceKeyTransAuthEnvelopedRecipient$AADStream extends OutputStream {
    private Cipher cipher;
    private byte[] oneByte = new byte[1];

    public JceKeyTransAuthEnvelopedRecipient$AADStream(Cipher cipher) {
        this.cipher = cipher;
    }

    public void write(int i) throws IOException {
        byte[] bArr = this.oneByte;
        bArr[0] = (byte) i;
        this.cipher.updateAAD(bArr);
    }

    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.cipher.updateAAD(bArr, i, i2);
    }
}
