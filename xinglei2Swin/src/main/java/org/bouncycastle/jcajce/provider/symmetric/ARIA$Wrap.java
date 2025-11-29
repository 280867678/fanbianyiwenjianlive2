package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.ARIAWrapEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;

public class ARIA$Wrap extends BaseWrapCipher {
    public ARIA$Wrap() {
        super(new ARIAWrapEngine());
    }
}
