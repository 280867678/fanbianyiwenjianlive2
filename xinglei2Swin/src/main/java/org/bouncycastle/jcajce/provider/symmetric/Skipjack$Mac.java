package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.SkipjackEngine;
import org.bouncycastle.crypto.macs.CBCBlockCipherMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Skipjack$Mac extends BaseMac {
    public Skipjack$Mac() {
        super(new CBCBlockCipherMac(new SkipjackEngine()));
    }
}
