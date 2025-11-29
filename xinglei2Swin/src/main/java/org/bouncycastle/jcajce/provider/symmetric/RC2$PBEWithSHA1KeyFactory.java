package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;

public class RC2$PBEWithSHA1KeyFactory extends PBESecretKeyFactory {
    public RC2$PBEWithSHA1KeyFactory() {
        super("PBEwithSHA1andRC2", PKCSObjectIdentifiers.pbeWithSHA1AndRC2_CBC, true, 0, 1, 64, 64);
    }
}
