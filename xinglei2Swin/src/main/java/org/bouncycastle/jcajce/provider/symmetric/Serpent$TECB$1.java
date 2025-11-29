package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.engines.TnepresEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;

class Serpent$TECB$1 implements BlockCipherProvider {
    Serpent$TECB$1() {
    }

    public BlockCipher get() {
        return new TnepresEngine();
    }
}
