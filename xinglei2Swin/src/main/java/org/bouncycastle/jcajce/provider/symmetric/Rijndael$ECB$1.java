package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.engines.RijndaelEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BlockCipherProvider;

class Rijndael$ECB$1 implements BlockCipherProvider {
    Rijndael$ECB$1() {
    }

    public BlockCipher get() {
        return new RijndaelEngine();
    }
}
