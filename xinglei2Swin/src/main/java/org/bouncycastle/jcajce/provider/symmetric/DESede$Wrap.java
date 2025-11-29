package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.DESedeWrapEngine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseWrapCipher;

public class DESede$Wrap extends BaseWrapCipher {
    public DESede$Wrap() {
        super(new DESedeWrapEngine());
    }
}
