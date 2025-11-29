package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.ARIAWrapPadEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;

public class ARIA$WrapPad extends BaseWrapCipher {
    public ARIA$WrapPad() {
        super(new ARIAWrapPadEngine());
    }
}
