package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.modes.CFBBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class AES$CFB extends BaseBlockCipher {
    public AES$CFB() {
        super(new BufferedBlockCipher(new CFBBlockCipher(new AESEngine(), 128)), 128);
    }
}
