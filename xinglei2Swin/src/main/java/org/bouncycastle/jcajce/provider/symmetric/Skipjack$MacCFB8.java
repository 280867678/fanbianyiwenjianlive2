package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.SkipjackEngine;
import org.bouncycastle.crypto.macs.CFBBlockCipherMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Skipjack$MacCFB8 extends BaseMac {
    public Skipjack$MacCFB8() {
        super(new CFBBlockCipherMac(new SkipjackEngine()));
    }
}
