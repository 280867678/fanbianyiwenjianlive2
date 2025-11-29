package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import org.bouncycastle.crypto.encodings.ISO9796d1Encoding;
import org.bouncycastle.crypto.engines.RSABlindedEngine;

public class CipherSpi$ISO9796d1Padding extends CipherSpi {
    public CipherSpi$ISO9796d1Padding() {
        super(new ISO9796d1Encoding(new RSABlindedEngine()));
    }
}
