package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.RC6Engine;
import org.bouncycastle.crypto.macs.Poly1305;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class RC6$Poly1305 extends BaseMac {
    public RC6$Poly1305() {
        super(new Poly1305(new RC6Engine()));
    }
}
