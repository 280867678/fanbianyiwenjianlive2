package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.engines.Shacal2Engine;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;

class Shacal2$ECB$1 implements BlockCipherProvider {
    Shacal2$ECB$1() {
    }

    public BlockCipher get() {
        return new Shacal2Engine();
    }
}
