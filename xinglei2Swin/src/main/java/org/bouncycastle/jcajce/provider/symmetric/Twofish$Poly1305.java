package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.TwofishEngine;
import org.bouncycastle.crypto.macs.Poly1305;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Twofish$Poly1305 extends BaseMac {
    public Twofish$Poly1305() {
        super(new Poly1305(new TwofishEngine()));
    }
}
