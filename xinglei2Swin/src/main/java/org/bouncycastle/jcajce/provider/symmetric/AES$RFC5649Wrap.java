package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.engines.RFC5649WrapEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;

public class AES$RFC5649Wrap extends BaseWrapCipher {
    public AES$RFC5649Wrap() {
        super(new RFC5649WrapEngine(new AESEngine()));
    }
}
