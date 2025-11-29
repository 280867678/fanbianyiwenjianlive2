package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.engines.SM4Engine;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;

class SM4$ECB$1 implements BlockCipherProvider {
    SM4$ECB$1() {
    }

    public BlockCipher get() {
        return new SM4Engine();
    }
}
