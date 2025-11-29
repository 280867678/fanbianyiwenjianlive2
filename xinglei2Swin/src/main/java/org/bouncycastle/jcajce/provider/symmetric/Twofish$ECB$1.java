package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.engines.TwofishEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;

class Twofish$ECB$1 implements BlockCipherProvider {
    Twofish$ECB$1() {
    }

    public BlockCipher get() {
        return new TwofishEngine();
    }
}
