package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.IDEAEngine;
import org.bouncycastle.crypto.macs.CBCBlockCipherMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class IDEA$Mac extends BaseMac {
    public IDEA$Mac() {
        super(new CBCBlockCipherMac(new IDEAEngine()));
    }
}
