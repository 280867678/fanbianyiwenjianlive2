package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.engines.CAST6Engine;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;

class CAST6$ECB$1 implements BlockCipherProvider {
    CAST6$ECB$1() {
    }

    public BlockCipher get() {
        return new CAST6Engine();
    }
}
