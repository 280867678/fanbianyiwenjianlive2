package org.bouncycastle.jcajce.provider.keystore.pkcs12;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.jcajce.util.BCJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;

public class PKCS12KeyStoreSpi$BCPKCS12KeyStore3DES extends PKCS12KeyStoreSpi {
    public PKCS12KeyStoreSpi$BCPKCS12KeyStore3DES() {
        JcaJceHelper bCJcaJceHelper = new BCJcaJceHelper();
        ASN1ObjectIdentifier aSN1ObjectIdentifier = PKCSObjectIdentifiers.pbeWithSHAAnd3_KeyTripleDES_CBC;
        super(bCJcaJceHelper, aSN1ObjectIdentifier, aSN1ObjectIdentifier);
    }
}
