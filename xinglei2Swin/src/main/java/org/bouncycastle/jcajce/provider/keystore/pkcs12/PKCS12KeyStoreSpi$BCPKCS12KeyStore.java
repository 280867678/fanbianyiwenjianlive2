package org.bouncycastle.jcajce.provider.keystore.pkcs12;

import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.jcajce.util.BCJcaJceHelper;

public class PKCS12KeyStoreSpi$BCPKCS12KeyStore extends PKCS12KeyStoreSpi {
    public PKCS12KeyStoreSpi$BCPKCS12KeyStore() {
        super(new BCJcaJceHelper(), PKCSObjectIdentifiers.pbeWithSHAAnd3_KeyTripleDES_CBC, PKCSObjectIdentifiers.pbeWithSHAAnd40BitRC2_CBC);
    }
}
