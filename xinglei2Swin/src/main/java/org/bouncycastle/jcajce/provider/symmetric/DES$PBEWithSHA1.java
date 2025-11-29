package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.DESEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class DES$PBEWithSHA1 extends BaseBlockCipher {
    public DES$PBEWithSHA1() {
        super(new CBCBlockCipher(new DESEngine()), 0, 1, 64, 8);
    }
}
