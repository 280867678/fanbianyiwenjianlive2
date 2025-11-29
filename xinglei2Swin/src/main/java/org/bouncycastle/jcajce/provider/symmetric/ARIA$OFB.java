package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.engines.ARIAEngine;
import org.bouncycastle.crypto.modes.OFBBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class ARIA$OFB extends BaseBlockCipher {
    public ARIA$OFB() {
        super(new BufferedBlockCipher(new OFBBlockCipher(new ARIAEngine(), 128)), 128);
    }
}
