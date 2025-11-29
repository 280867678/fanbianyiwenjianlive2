package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.macs.CMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class AES$AESCMAC extends BaseMac {
    public AES$AESCMAC() {
        super(new CMac(new AESEngine()));
    }
}
