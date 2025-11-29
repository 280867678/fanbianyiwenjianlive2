package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.ARIAEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class ARIA$CBC extends BaseBlockCipher {
    public ARIA$CBC() {
        super(new CBCBlockCipher(new ARIAEngine()), 128);
    }
}
