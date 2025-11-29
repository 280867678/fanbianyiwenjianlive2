package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.RC2Engine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class RC2$PBEWithSHA1AndRC2 extends BaseBlockCipher {
    public RC2$PBEWithSHA1AndRC2() {
        super(new CBCBlockCipher(new RC2Engine()), 0, 1, 64, 8);
    }
}
