package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.RC2Engine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseBlockCipher;

public class RC2$PBEWithSHAAnd128BitRC2 extends BaseBlockCipher {
    public RC2$PBEWithSHAAnd128BitRC2() {
        super(new CBCBlockCipher(new RC2Engine()), 2, 1, 128, 8);
    }
}
