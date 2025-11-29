package org.bouncycastle.jcajce.provider.asymmetric.rsa;

import javax.crypto.spec.OAEPParameterSpec;

public class CipherSpi$OAEPPadding extends CipherSpi {
    public CipherSpi$OAEPPadding() {
        super(OAEPParameterSpec.DEFAULT);
    }
}
