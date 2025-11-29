package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;

public class DES$PBEWithMD5KeyFactory extends DES$DESPBEKeyFactory {
    public DES$PBEWithMD5KeyFactory() {
        super("PBEwithMD5andDES", PKCSObjectIdentifiers.pbeWithMD5AndDES_CBC, true, 0, 0, 64, 64);
    }
}
