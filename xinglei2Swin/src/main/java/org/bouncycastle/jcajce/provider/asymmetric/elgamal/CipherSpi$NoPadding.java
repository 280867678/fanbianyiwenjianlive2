package org.bouncycastle.jcajce.provider.asymmetric.elgamal;

import org.bouncycastle.crypto.engines.ElGamalEngine;

public class CipherSpi$NoPadding extends CipherSpi {
    public CipherSpi$NoPadding() {
        super(new ElGamalEngine());
    }
}
