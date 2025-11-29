package org.bouncycastle.pqc.jcajce.provider.xmss;

import org.bouncycastle.crypto.digests.NullDigest;
import org.bouncycastle.pqc.crypto.xmss.XMSSSigner;

public class XMSSSignatureSpi$withShake128 extends XMSSSignatureSpi {
    public XMSSSignatureSpi$withShake128() {
        super("XMSS-SHAKE128", new NullDigest(), new XMSSSigner());
    }
}
