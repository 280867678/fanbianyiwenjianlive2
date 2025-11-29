package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.SerpentEngine;
import org.bouncycastle.crypto.macs.GMac;
import org.bouncycastle.crypto.modes.GCMBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Serpent$SerpentGMAC extends BaseMac {
    public Serpent$SerpentGMAC() {
        super(new GMac(new GCMBlockCipher(new SerpentEngine())));
    }
}
