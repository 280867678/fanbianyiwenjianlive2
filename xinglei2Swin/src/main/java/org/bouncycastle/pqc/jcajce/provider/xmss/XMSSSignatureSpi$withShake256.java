package org.bouncycastle.pqc.jcajce.provider.xmss;

import org.bouncycastle.crypto.digests.NullDigest;
import org.bouncycastle.pqc.crypto.xmss.XMSSSigner;

public class XMSSSignatureSpi$withShake256 extends XMSSSignatureSpi {
    public XMSSSignatureSpi$withShake256() {
        super("XMSS-SHAKE256", new NullDigest(), new XMSSSigner());
    }
}
