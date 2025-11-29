package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.ARIAEngine;
import org.bouncycastle.crypto.engines.RFC3211WrapEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;

public class ARIA$RFC3211Wrap extends BaseWrapCipher {
    public ARIA$RFC3211Wrap() {
        super(new RFC3211WrapEngine(new ARIAEngine()), 16);
    }
}
