package org.bouncycastle.cms.jcajce;

import java.io.InputStream;
import java.io.OutputStream;
import javax.crypto.Cipher;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.jcajce.io.CipherInputStream;
import org.bouncycastle.operator.InputAEADDecryptor;

class JceKeyTransAuthEnvelopedRecipient$1 implements InputAEADDecryptor {
    final /* synthetic */ JceKeyTransAuthEnvelopedRecipient this$0;
    final /* synthetic */ AlgorithmIdentifier val$contentEncryptionAlgorithm;
    final /* synthetic */ Cipher val$dataCipher;

    JceKeyTransAuthEnvelopedRecipient$1(JceKeyTransAuthEnvelopedRecipient jceKeyTransAuthEnvelopedRecipient, AlgorithmIdentifier algorithmIdentifier, Cipher cipher) {
        this.this$0 = jceKeyTransAuthEnvelopedRecipient;
        this.val$contentEncryptionAlgorithm = algorithmIdentifier;
        this.val$dataCipher = cipher;
    }

    public OutputStream getAADStream() {
        return new JceKeyTransAuthEnvelopedRecipient$AADStream(this.val$dataCipher);
    }

    public AlgorithmIdentifier getAlgorithmIdentifier() {
        return this.val$contentEncryptionAlgorithm;
    }

    public InputStream getInputStream(InputStream inputStream) {
        return new CipherInputStream(inputStream, this.val$dataCipher);
    }

    public byte[] getMAC() {
        return new byte[0];
    }
}
