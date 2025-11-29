package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.TEAEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class TEA$ECB extends BaseBlockCipher {
    public TEA$ECB() {
        super(new TEAEngine());
    }
}
