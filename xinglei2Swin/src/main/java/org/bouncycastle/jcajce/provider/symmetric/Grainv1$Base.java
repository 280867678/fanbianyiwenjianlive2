package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.engines.Grainv1Engine;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseStreamCipher;

public class Grainv1$Base extends BaseStreamCipher {
    public Grainv1$Base() {
        super(new Grainv1Engine(), 8);
    }
}
