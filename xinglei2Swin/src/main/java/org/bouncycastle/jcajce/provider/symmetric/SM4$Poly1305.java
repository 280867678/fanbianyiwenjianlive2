package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.SM4Engine;
import org.bouncycastle.crypto.macs.Poly1305;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class SM4$Poly1305 extends BaseMac {
    public SM4$Poly1305() {
        super(new Poly1305(new SM4Engine()));
    }
}
