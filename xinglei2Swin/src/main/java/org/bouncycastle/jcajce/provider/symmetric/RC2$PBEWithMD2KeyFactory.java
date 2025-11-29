package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;

public class RC2$PBEWithMD2KeyFactory extends PBESecretKeyFactory {
    public RC2$PBEWithMD2KeyFactory() {
        super("PBEwithMD2andRC2", PKCSObjectIdentifiers.pbeWithMD2AndRC2_CBC, true, 0, 5, 64, 64);
    }
}
