package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.engines.RC6Engine;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;

class RC6$ECB$1 implements BlockCipherProvider {
    RC6$ECB$1() {
    }

    public BlockCipher get() {
        return new RC6Engine();
    }
}
