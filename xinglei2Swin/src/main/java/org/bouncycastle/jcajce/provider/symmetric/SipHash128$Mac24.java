package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.macs.SipHash128;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class SipHash128$Mac24 extends BaseMac {
    public SipHash128$Mac24() {
        super(new SipHash128());
    }
}
