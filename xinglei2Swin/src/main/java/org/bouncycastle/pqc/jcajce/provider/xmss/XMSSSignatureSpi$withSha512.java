package org.bouncycastle.pqc.jcajce.provider.xmss;

import org.bouncycastle.crypto.digests.NullDigest;
import org.bouncycastle.pqc.crypto.xmss.XMSSSigner;

public class XMSSSignatureSpi$withSha512 extends XMSSSignatureSpi {
    public XMSSSignatureSpi$withSha512() {
        super("XMSS-SHA512", new NullDigest(), new XMSSSigner());
    }
}
