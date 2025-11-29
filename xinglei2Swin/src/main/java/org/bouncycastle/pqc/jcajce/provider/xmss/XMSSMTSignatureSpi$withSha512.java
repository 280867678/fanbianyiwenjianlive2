package org.bouncycastle.pqc.jcajce.provider.xmss;

import org.bouncycastle.crypto.digests.NullDigest;
import org.bouncycastle.pqc.crypto.xmss.XMSSMTSigner;

public class XMSSMTSignatureSpi$withSha512 extends XMSSMTSignatureSpi {
    public XMSSMTSignatureSpi$withSha512() {
        super("XMSSMT-SHA512", new NullDigest(), new XMSSMTSigner());
    }
}
