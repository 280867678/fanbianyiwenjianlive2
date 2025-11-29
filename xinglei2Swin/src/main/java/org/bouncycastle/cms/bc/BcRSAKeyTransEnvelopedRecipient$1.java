package org.bouncycastle.cms.bc;

import java.io.InputStream;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.StreamCipher;
import org.bouncycastle.crypto.io.CipherInputStream;
import org.bouncycastle.operator.InputDecryptor;

class BcRSAKeyTransEnvelopedRecipient$1 implements InputDecryptor {
    final /* synthetic */ BcRSAKeyTransEnvelopedRecipient this$0;
    final /* synthetic */ AlgorithmIdentifier val$contentEncryptionAlgorithm;
    final /* synthetic */ Object val$dataCipher;

    BcRSAKeyTransEnvelopedRecipient$1(BcRSAKeyTransEnvelopedRecipient bcRSAKeyTransEnvelopedRecipient, AlgorithmIdentifier algorithmIdentifier, Object obj) {
        this.this$0 = bcRSAKeyTransEnvelopedRecipient;
        this.val$contentEncryptionAlgorithm = algorithmIdentifier;
        this.val$dataCipher = obj;
    }

    public AlgorithmIdentifier getAlgorithmIdentifier() {
        return this.val$contentEncryptionAlgorithm;
    }

    public InputStream getInputStream(InputStream inputStream) {
        Object obj = this.val$dataCipher;
        return obj instanceof BufferedBlockCipher ? new CipherInputStream(inputStream, (BufferedBlockCipher) obj) : new CipherInputStream(inputStream, (StreamCipher) obj);
    }
}
