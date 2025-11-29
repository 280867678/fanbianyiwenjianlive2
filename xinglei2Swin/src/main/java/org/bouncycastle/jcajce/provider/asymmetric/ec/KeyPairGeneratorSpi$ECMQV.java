package org.bouncycastle.jcajce.provider.asymmetric.ec;

import org.bouncycastle.jcajce.provider.asymmetric.ec.KeyPairGeneratorSpi.EC;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class KeyPairGeneratorSpi$ECMQV extends EC {
    public KeyPairGeneratorSpi$ECMQV() {
        super("ECMQV", BouncyCastleProvider.CONFIGURATION);
    }
}
