package org.bouncycastle.jcajce.provider.keystore.pkcs12;

import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.jcajce.util.DefaultJcaJceHelper;

public class PKCS12KeyStoreSpi$DefPKCS12KeyStore extends PKCS12KeyStoreSpi {
    public PKCS12KeyStoreSpi$DefPKCS12KeyStore() {
        super(new DefaultJcaJceHelper(), PKCSObjectIdentifiers.pbeWithSHAAnd3_KeyTripleDES_CBC, PKCSObjectIdentifiers.pbeWithSHAAnd40BitRC2_CBC);
    }
}
