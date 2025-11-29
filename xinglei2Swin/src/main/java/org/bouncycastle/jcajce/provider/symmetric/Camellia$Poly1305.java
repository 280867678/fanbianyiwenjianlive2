package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.CamelliaEngine;
import org.bouncycastle.crypto.macs.Poly1305;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Camellia$Poly1305 extends BaseMac {
    public Camellia$Poly1305() {
        super(new Poly1305(new CamelliaEngine()));
    }
}
