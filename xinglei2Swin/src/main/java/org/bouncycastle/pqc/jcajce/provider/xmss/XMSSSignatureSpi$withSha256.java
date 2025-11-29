package org.bouncycastle.pqc.jcajce.provider.xmss;

import org.bouncycastle.crypto.digests.NullDigest;
import org.bouncycastle.pqc.crypto.xmss.XMSSSigner;

public class XMSSSignatureSpi$withSha256 extends XMSSSignatureSpi {
    public XMSSSignatureSpi$withSha256() {
        super("XMSS-SHA256", new NullDigest(), new XMSSSigner());
    }
}
