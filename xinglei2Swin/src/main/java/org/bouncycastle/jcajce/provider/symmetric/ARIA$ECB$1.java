package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.engines.ARIAEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;

class ARIA$ECB$1 implements BlockCipherProvider {
    ARIA$ECB$1() {
    }

    public BlockCipher get() {
        return new ARIAEngine();
    }
}
