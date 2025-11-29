package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.CamelliaEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class Camellia$CBC extends BaseBlockCipher {
    public Camellia$CBC() {
        super(new CBCBlockCipher(new CamelliaEngine()), 128);
    }
}
