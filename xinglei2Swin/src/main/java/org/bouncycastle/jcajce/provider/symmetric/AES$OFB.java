package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.modes.OFBBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class AES$OFB extends BaseBlockCipher {
    public AES$OFB() {
        super(new BufferedBlockCipher(new OFBBlockCipher(new AESEngine(), 128)), 128);
    }
}
