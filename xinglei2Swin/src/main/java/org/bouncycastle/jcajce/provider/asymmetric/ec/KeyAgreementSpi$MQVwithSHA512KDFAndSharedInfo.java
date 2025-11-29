package org.bouncycastle.jcajce.provider.asymmetric.ec;

import org.bouncycastle.crypto.agreement.ECMQVBasicAgreement;
import org.bouncycastle.crypto.generators.KDF2BytesGenerator;
import org.bouncycastle.crypto.util.DigestFactory;

public class KeyAgreementSpi$MQVwithSHA512KDFAndSharedInfo extends KeyAgreementSpi {
    public KeyAgreementSpi$MQVwithSHA512KDFAndSharedInfo() {
        super("ECMQVwithSHA512KDF", new ECMQVBasicAgreement(), new KDF2BytesGenerator(DigestFactory.createSHA512()));
    }
}
