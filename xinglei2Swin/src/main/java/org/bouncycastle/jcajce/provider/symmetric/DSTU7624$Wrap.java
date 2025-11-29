package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.DSTU7624WrapEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;

public class DSTU7624$Wrap extends BaseWrapCipher {
    public DSTU7624$Wrap() {
        super(new DSTU7624WrapEngine(128));
    }
}
