package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.RC4Engine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseStreamCipher;

public class ARC4$PBEWithSHAAnd128Bit extends BaseStreamCipher {
    public ARC4$PBEWithSHAAnd128Bit() {
        super(new RC4Engine(), 0, 128, 1);
    }
}
