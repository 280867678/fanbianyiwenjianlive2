package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.TnepresEngine;
import org.bouncycastle.crypto.macs.GMac;
import org.bouncycastle.crypto.modes.GCMBlockCipher;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Serpent$TSerpentGMAC extends BaseMac {
    public Serpent$TSerpentGMAC() {
        super(new GMac(new GCMBlockCipher(new TnepresEngine())));
    }
}
