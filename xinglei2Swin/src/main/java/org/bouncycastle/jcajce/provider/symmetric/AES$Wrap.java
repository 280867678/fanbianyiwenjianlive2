package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.AESWrapEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;

public class AES$Wrap extends BaseWrapCipher {
    public AES$Wrap() {
        super(new AESWrapEngine());
    }
}
