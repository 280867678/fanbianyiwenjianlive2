package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.engines.GOST28147Engine;
import org.bouncycastle.crypto.modes.GCFBBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class GOST28147$GCFB extends BaseBlockCipher {
    public GOST28147$GCFB() {
        super(new BufferedBlockCipher(new GCFBBlockCipher(new GOST28147Engine())), 64);
    }
}
