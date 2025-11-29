package org.bouncycastle.cms.jcajce;

import java.io.InputStream;
import javax.crypto.Cipher;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.jcajce.io.CipherInputStream;
import org.bouncycastle.operator.InputDecryptor;

class JceKEKEnvelopedRecipient$1 implements InputDecryptor {
    final /* synthetic */ JceKEKEnvelopedRecipient this$0;
    final /* synthetic */ AlgorithmIdentifier val$contentEncryptionAlgorithm;
    final /* synthetic */ Cipher val$dataCipher;

    JceKEKEnvelopedRecipient$1(JceKEKEnvelopedRecipient jceKEKEnvelopedRecipient, AlgorithmIdentifier algorithmIdentifier, Cipher cipher) {
        this.this$0 = jceKEKEnvelopedRecipient;
        this.val$contentEncryptionAlgorithm = algorithmIdentifier;
        this.val$dataCipher = cipher;
    }

    public AlgorithmIdentifier getAlgorithmIdentifier() {
        return this.val$contentEncryptionAlgorithm;
    }

    public InputStream getInputStream(InputStream inputStream) {
        return new CipherInputStream(inputStream, this.val$dataCipher);
    }
}
