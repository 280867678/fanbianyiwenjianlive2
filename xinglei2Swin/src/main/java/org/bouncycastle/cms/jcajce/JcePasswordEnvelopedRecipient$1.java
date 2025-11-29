package org.bouncycastle.cms.jcajce;

import java.io.InputStream;
import javax.crypto.Cipher;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.jcajce.io.CipherInputStream;
import org.bouncycastle.operator.InputDecryptor;

class JcePasswordEnvelopedRecipient$1 implements InputDecryptor {
    final /* synthetic */ JcePasswordEnvelopedRecipient this$0;
    final /* synthetic */ AlgorithmIdentifier val$contentEncryptionAlgorithm;
    final /* synthetic */ Cipher val$dataCipher;

    JcePasswordEnvelopedRecipient$1(JcePasswordEnvelopedRecipient jcePasswordEnvelopedRecipient, AlgorithmIdentifier algorithmIdentifier, Cipher cipher) {
        this.this$0 = jcePasswordEnvelopedRecipient;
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
