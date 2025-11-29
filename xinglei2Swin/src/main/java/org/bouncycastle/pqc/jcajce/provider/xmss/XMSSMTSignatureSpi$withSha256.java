package org.bouncycastle.pqc.jcajce.provider.xmss;

import org.bouncycastle.crypto.digests.NullDigest;
import org.bouncycastle.pqc.crypto.xmss.XMSSMTSigner;

public class XMSSMTSignatureSpi$withSha256 extends XMSSMTSignatureSpi {
    public XMSSMTSignatureSpi$withSha256() {
        super("XMSSMT-SHA256", new NullDigest(), new XMSSMTSigner());
    }
}
