package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.engines.NoekeonEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;

class Noekeon$ECB$1 implements BlockCipherProvider {
    Noekeon$ECB$1() {
    }

    public BlockCipher get() {
        return new NoekeonEngine();
    }
}
