package org.bouncycastle.jcajce.provider.symmetric;

import org.bouncycastle.crypto.macs.SipHash128;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class SipHash128$Mac48 extends BaseMac {
    public SipHash128$Mac48() {
        super(new SipHash128(4, 8));
    }
}
