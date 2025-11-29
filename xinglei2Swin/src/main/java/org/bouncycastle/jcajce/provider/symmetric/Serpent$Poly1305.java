package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.SerpentEngine;
import org.bouncycastle.crypto.macs.Poly1305;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Serpent$Poly1305 extends BaseMac {
    public Serpent$Poly1305() {
        super(new Poly1305(new SerpentEngine()));
    }
}
