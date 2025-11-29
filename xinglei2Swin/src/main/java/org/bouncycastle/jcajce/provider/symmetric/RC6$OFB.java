package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.engines.RC6Engine;
import org.bouncycastle.crypto.modes.OFBBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class RC6$OFB extends BaseBlockCipher {
    public RC6$OFB() {
        super(new BufferedBlockCipher(new OFBBlockCipher(new RC6Engine(), 128)), 128);
    }
}
