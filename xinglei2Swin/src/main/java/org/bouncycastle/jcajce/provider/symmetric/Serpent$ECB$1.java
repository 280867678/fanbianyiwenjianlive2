package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.engines.SerpentEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;

class Serpent$ECB$1 implements BlockCipherProvider {
    Serpent$ECB$1() {
    }

    public BlockCipher get() {
        return new SerpentEngine();
    }
}
