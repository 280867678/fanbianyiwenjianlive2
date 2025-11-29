package org.bouncycastle.jcajce.provider.asymmetric.ec;

import org.bouncycastle.jcajce.provider.asymmetric.ec.KeyPairGeneratorSpi.EC;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class KeyPairGeneratorSpi$ECDH extends EC {
    public KeyPairGeneratorSpi$ECDH() {
        super("ECDH", BouncyCastleProvider.CONFIGURATION);
    }
}
