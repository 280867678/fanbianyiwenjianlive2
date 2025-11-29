package org.bouncycastle.jcajce.provider.asymmetric.edec;

import org.bouncycastle.jcajce.spec.XDHParameterSpec;

public final class KeyAgreementSpi$X25519 extends KeyAgreementSpi {
    public KeyAgreementSpi$X25519() {
        super(XDHParameterSpec.X25519);
    }
}
