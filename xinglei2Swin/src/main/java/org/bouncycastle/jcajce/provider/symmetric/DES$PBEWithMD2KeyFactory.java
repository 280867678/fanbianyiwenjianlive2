package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;

public class DES$PBEWithMD2KeyFactory extends DES$DESPBEKeyFactory {
    public DES$PBEWithMD2KeyFactory() {
        super("PBEwithMD2andDES", PKCSObjectIdentifiers.pbeWithMD2AndDES_CBC, true, 0, 5, 64, 64);
    }
}
