package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.BlowfishEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class Blowfish$CBC extends BaseBlockCipher {
    public Blowfish$CBC() {
        super(new CBCBlockCipher(new BlowfishEngine()), 64);
    }
}
