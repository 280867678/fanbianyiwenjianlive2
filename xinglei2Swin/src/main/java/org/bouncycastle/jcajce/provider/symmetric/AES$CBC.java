package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class AES$CBC extends BaseBlockCipher {
    public AES$CBC() {
        super(new CBCBlockCipher(new AESEngine()), 128);
    }
}
