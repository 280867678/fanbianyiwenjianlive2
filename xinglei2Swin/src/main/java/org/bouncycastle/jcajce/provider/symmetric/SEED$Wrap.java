package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.SEEDWrapEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;

public class SEED$Wrap extends BaseWrapCipher {
    public SEED$Wrap() {
        super(new SEEDWrapEngine());
    }
}
