package org.bouncycastle.jcajce.provider.asymmetric.elgamal;

import org.bouncycastle.crypto.encodings.PKCS1Encoding;
import org.bouncycastle.crypto.engines.ElGamalEngine;

public class CipherSpi$PKCS1v1_5Padding extends CipherSpi {
    public CipherSpi$PKCS1v1_5Padding() {
        super(new PKCS1Encoding(new ElGamalEngine()));
    }
}
