package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.engines.RC6Engine;
import org.bouncycastle.crypto.modes.CFBBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class RC6$CFB extends BaseBlockCipher {
    public RC6$CFB() {
        super(new BufferedBlockCipher(new CFBBlockCipher(new RC6Engine(), 128)), 128);
    }
}
