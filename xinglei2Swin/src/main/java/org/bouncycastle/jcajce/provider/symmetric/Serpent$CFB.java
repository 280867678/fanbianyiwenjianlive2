package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.engines.SerpentEngine;
import org.bouncycastle.crypto.modes.CFBBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class Serpent$CFB extends BaseBlockCipher {
    public Serpent$CFB() {
        super(new BufferedBlockCipher(new CFBBlockCipher(new SerpentEngine(), 128)), 128);
    }
}
