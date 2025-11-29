package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.RC4Engine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseStreamCipher;

public class ARC4$Base extends BaseStreamCipher {
    public ARC4$Base() {
        super(new RC4Engine(), 0);
    }
}
