package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.CamelliaEngine;
import org.bouncycastle.crypto.engines.RFC3211WrapEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;

public class Camellia$RFC3211Wrap extends BaseWrapCipher {
    public Camellia$RFC3211Wrap() {
        super(new RFC3211WrapEngine(new CamelliaEngine()), 16);
    }
}
