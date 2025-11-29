package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.Shacal2Engine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class Shacal2$CBC extends BaseBlockCipher {
    public Shacal2$CBC() {
        super(new CBCBlockCipher(new Shacal2Engine()), 256);
    }
}
