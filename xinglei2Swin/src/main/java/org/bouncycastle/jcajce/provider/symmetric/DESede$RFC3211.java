package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.DESedeEngine;
import org.bouncycastle.crypto.engines.RFC3211WrapEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;

public class DESede$RFC3211 extends BaseWrapCipher {
    public DESede$RFC3211() {
        super(new RFC3211WrapEngine(new DESedeEngine()), 8);
    }
}
