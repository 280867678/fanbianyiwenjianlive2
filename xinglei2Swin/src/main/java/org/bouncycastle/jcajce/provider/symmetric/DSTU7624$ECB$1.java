package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.engines.DSTU7624Engine;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;

class DSTU7624$ECB$1 implements BlockCipherProvider {
    DSTU7624$ECB$1() {
    }

    public BlockCipher get() {
        return new DSTU7624Engine(128);
    }
}
