package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.DESEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class DES$ECB extends BaseBlockCipher {
    public DES$ECB() {
        super(new DESEngine());
    }
}
