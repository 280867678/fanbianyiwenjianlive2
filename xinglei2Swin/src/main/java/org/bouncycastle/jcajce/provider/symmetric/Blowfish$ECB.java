package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.BlowfishEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class Blowfish$ECB extends BaseBlockCipher {
    public Blowfish$ECB() {
        super(new BlowfishEngine());
    }
}
