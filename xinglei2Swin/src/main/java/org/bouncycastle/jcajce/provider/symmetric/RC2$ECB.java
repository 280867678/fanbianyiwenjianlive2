package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.RC2Engine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class RC2$ECB extends BaseBlockCipher {
    public RC2$ECB() {
        super(new RC2Engine());
    }
}
