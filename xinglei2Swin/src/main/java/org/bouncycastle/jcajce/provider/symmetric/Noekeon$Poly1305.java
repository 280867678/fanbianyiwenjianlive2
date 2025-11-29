package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.NoekeonEngine;
import org.bouncycastle.crypto.macs.Poly1305;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Noekeon$Poly1305 extends BaseMac {
    public Noekeon$Poly1305() {
        super(new Poly1305(new NoekeonEngine()));
    }
}
