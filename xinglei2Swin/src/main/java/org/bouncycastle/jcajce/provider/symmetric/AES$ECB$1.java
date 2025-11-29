package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;

class AES$ECB$1 implements BlockCipherProvider {
    AES$ECB$1() {
    }

    public BlockCipher get() {
        return new AESEngine();
    }
}
