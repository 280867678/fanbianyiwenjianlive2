package org.bouncycastle.jcajce.provider.asymmetric.ec;

import org.bouncycastle.jcajce.provider.asymmetric.ec.KeyPairGeneratorSpi.EC;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class KeyPairGeneratorSpi$ECDHC extends EC {
    public KeyPairGeneratorSpi$ECDHC() {
        super("ECDHC", BouncyCastleProvider.CONFIGURATION);
    }
}
