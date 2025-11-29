package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.engines.RFC3211WrapEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;

public class AES$RFC3211Wrap extends BaseWrapCipher {
    public AES$RFC3211Wrap() {
        super(new RFC3211WrapEngine(new AESEngine()), 16);
    }
}
