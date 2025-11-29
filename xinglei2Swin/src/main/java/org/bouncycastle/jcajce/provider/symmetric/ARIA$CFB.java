package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.engines.ARIAEngine;
import org.bouncycastle.crypto.modes.CFBBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class ARIA$CFB extends BaseBlockCipher {
    public ARIA$CFB() {
        super(new BufferedBlockCipher(new CFBBlockCipher(new ARIAEngine(), 128)), 128);
    }
}
