package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;

public class ARC4$PBEWithSHAAnd40BitKeyFactory extends PBESecretKeyFactory {
    public ARC4$PBEWithSHAAnd40BitKeyFactory() {
        super("PBEWithSHAAnd128BitRC4", PKCSObjectIdentifiers.pbeWithSHAAnd128BitRC4, true, 2, 1, 40, 0);
    }
}
