package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.CamelliaWrapEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;

public class Camellia$Wrap extends BaseWrapCipher {
    public Camellia$Wrap() {
        super(new CamelliaWrapEngine());
    }
}
