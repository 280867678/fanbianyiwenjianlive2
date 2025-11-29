package org.bouncycastle.jcajce.provider.keystore.pkcs12;

import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.jcajce.util.DefaultJcaJceHelper;
import org.bouncycastle.jcajce.util.JcaJceHelper;

public class PKCS12KeyStoreSpi$DefPKCS12KeyStore3DES extends PKCS12KeyStoreSpi {
    public PKCS12KeyStoreSpi$DefPKCS12KeyStore3DES() {
        JcaJceHelper defaultJcaJceHelper = new DefaultJcaJceHelper();
        ASN1ObjectIdentifier aSN1ObjectIdentifier = PKCSObjectIdentifiers.pbeWithSHAAnd3_KeyTripleDES_CBC;
        super(defaultJcaJceHelper, aSN1ObjectIdentifier, aSN1ObjectIdentifier);
    }
}
