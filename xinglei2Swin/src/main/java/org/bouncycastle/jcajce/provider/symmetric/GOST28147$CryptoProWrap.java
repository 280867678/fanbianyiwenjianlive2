package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.CryptoProWrapEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;

public class GOST28147$CryptoProWrap extends BaseWrapCipher {
    public GOST28147$CryptoProWrap() {
        super(new CryptoProWrapEngine());
    }
}
