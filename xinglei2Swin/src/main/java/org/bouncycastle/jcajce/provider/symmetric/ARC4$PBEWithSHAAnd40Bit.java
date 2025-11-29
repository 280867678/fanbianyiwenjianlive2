package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.RC4Engine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseStreamCipher;

public class ARC4$PBEWithSHAAnd40Bit extends BaseStreamCipher {
    public ARC4$PBEWithSHAAnd40Bit() {
        super(new RC4Engine(), 0, 40, 1);
    }
}
