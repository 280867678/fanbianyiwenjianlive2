package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.engines.CamelliaEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;

class Camellia$ECB$1 implements BlockCipherProvider {
    Camellia$ECB$1() {
    }

    public BlockCipher get() {
        return new CamelliaEngine();
    }
}
