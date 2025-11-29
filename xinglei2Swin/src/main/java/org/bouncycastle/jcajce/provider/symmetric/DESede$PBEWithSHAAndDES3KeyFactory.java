package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;

public class DESede$PBEWithSHAAndDES3KeyFactory extends DES$DESPBEKeyFactory {
    public DESede$PBEWithSHAAndDES3KeyFactory() {
        super("PBEwithSHAandDES3Key-CBC", PKCSObjectIdentifiers.pbeWithSHAAnd3_KeyTripleDES_CBC, true, 2, 1, 192, 64);
    }
}
