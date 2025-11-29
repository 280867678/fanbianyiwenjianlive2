package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;

public class DESede$PBEWithSHAAndDES2KeyFactory extends DES$DESPBEKeyFactory {
    public DESede$PBEWithSHAAndDES2KeyFactory() {
        super("PBEwithSHAandDES2Key-CBC", PKCSObjectIdentifiers.pbeWithSHAAnd2_KeyTripleDES_CBC, true, 2, 1, 128, 64);
    }
}
