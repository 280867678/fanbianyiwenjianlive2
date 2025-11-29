package org.bouncycastle.jcajce.provider.asymmetric.ec;

import org.bouncycastle.crypto.agreement.ECDHBasicAgreement;
import org.bouncycastle.crypto.digests.RIPEMD160Digest;
import org.bouncycastle.crypto.generators.KDF2BytesGenerator;

public class KeyAgreementSpi$ECKAEGwithRIPEMD160KDF extends KeyAgreementSpi {
    public KeyAgreementSpi$ECKAEGwithRIPEMD160KDF() {
        super("ECKAEGwithRIPEMD160KDF", new ECDHBasicAgreement(), new KDF2BytesGenerator(new RIPEMD160Digest()));
    }
}
