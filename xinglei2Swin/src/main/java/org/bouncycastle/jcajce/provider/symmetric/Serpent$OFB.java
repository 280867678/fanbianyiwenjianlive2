package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.engines.SerpentEngine;
import org.bouncycastle.crypto.modes.OFBBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class Serpent$OFB extends BaseBlockCipher {
    public Serpent$OFB() {
        super(new BufferedBlockCipher(new OFBBlockCipher(new SerpentEngine(), 128)), 128);
    }
}
