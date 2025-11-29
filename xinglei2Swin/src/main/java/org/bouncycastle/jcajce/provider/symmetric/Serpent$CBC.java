package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.SerpentEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class Serpent$CBC extends BaseBlockCipher {
    public Serpent$CBC() {
        super(new CBCBlockCipher(new SerpentEngine()), 128);
    }
}
