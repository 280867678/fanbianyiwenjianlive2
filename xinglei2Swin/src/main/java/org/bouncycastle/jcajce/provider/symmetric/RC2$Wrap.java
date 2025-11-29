package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.RC2WrapEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;

public class RC2$Wrap extends BaseWrapCipher {
    public RC2$Wrap() {
        super(new RC2WrapEngine());
    }
}
