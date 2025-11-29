package org.bouncycastle.jcajce.provider.asymmetric.dh;

import org.bouncycastle.crypto.agreement.MQVBasicAgreement;
import org.bouncycastle.crypto.generators.KDF2BytesGenerator;
import org.bouncycastle.crypto.util.DigestFactory;

public class KeyAgreementSpi$MQVwithSHA256KDF extends KeyAgreementSpi {
    public KeyAgreementSpi$MQVwithSHA256KDF() {
        super("MQVwithSHA256KDF", new MQVBasicAgreement(), new KDF2BytesGenerator(DigestFactory.createSHA256()));
    }
}
