package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.SEEDEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class SEED$CBC extends BaseBlockCipher {
    public SEED$CBC() {
        super(new CBCBlockCipher(new SEEDEngine()), 128);
    }
}
