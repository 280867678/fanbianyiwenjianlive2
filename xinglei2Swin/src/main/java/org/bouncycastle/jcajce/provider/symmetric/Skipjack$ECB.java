package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.SkipjackEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class Skipjack$ECB extends BaseBlockCipher {
    public Skipjack$ECB() {
        super(new SkipjackEngine());
    }
}
