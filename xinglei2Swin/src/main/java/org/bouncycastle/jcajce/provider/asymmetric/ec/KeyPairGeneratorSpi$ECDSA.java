package org.bouncycastle.jcajce.provider.asymmetric.ec;

import org.bouncycastle.jcajce.provider.asymmetric.ec.KeyPairGeneratorSpi.EC;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class KeyPairGeneratorSpi$ECDSA extends EC {
    public KeyPairGeneratorSpi$ECDSA() {
        super("ECDSA", BouncyCastleProvider.CONFIGURATION);
    }
}
