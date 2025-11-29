package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class AES$AESCCMMAC extends BaseMac {
    public AES$AESCCMMAC() {
        super(new AES$AESCCMMAC$CCMMac(null));
    }
}
