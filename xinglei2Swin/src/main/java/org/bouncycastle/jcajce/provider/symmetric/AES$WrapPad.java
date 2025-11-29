package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.AESWrapPadEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;

public class AES$WrapPad extends BaseWrapCipher {
    public AES$WrapPad() {
        super(new AESWrapPadEngine());
    }
}
