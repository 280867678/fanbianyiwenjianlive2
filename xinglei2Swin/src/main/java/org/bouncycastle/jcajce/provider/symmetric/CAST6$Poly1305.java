package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.CAST6Engine;
import org.bouncycastle.crypto.macs.Poly1305;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class CAST6$Poly1305 extends BaseMac {
    public CAST6$Poly1305() {
        super(new Poly1305(new CAST6Engine()));
    }
}
