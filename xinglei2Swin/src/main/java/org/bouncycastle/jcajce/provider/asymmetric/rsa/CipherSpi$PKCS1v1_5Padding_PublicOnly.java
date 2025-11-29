package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import org.bouncycastle.crypto.encodings.PKCS1Encoding;
import org.bouncycastle.crypto.engines.RSABlindedEngine;

public class CipherSpi$PKCS1v1_5Padding_PublicOnly extends CipherSpi {
    public CipherSpi$PKCS1v1_5Padding_PublicOnly() {
        super(true, false, new PKCS1Encoding(new RSABlindedEngine()));
    }
}
