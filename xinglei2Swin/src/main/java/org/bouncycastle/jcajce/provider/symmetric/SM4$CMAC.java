package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.SM4Engine;
import org.bouncycastle.crypto.macs.CMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class SM4$CMAC extends BaseMac {
    public SM4$CMAC() {
        super(new CMac(new SM4Engine()));
    }
}
