package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.DESEngine;
import org.bouncycastle.crypto.engines.RFC3211WrapEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;

public class DES$RFC3211 extends BaseWrapCipher {
    public DES$RFC3211() {
        super(new RFC3211WrapEngine(new DESEngine()), 8);
    }
}
