package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.DESEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class DES$CBC extends BaseBlockCipher {
    public DES$CBC() {
        super(new CBCBlockCipher(new DESEngine()), 64);
    }
}
