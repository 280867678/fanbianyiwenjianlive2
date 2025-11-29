package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.TwofishEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class Twofish$PBEWithSHA extends BaseBlockCipher {
    public Twofish$PBEWithSHA() {
        super(new CBCBlockCipher(new TwofishEngine()), 2, 1, 256, 16);
    }
}
