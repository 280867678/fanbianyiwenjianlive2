package org.bouncycastle.cms.jcajce;

import java.io.InputStream;
import javax.crypto.Cipher;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.jcajce.io.CipherInputStream;
import org.bouncycastle.operator.InputDecryptor;

class JceKeyAgreeEnvelopedRecipient$1 implements InputDecryptor {
    final /* synthetic */ JceKeyAgreeEnvelopedRecipient this$0;
    final /* synthetic */ AlgorithmIdentifier val$contentEncryptionAlgorithm;
    final /* synthetic */ Cipher val$dataCipher;

    JceKeyAgreeEnvelopedRecipient$1(JceKeyAgreeEnvelopedRecipient jceKeyAgreeEnvelopedRecipient, AlgorithmIdentifier algorithmIdentifier, Cipher cipher) {
        this.this$0 = jceKeyAgreeEnvelopedRecipient;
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
