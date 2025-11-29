package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.ARIAEngine;
import org.bouncycastle.crypto.macs.Poly1305;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class ARIA$Poly1305 extends BaseMac {
    public ARIA$Poly1305() {
        super(new Poly1305(new ARIAEngine()));
    }
}
