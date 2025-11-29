package org.bouncycastle.pqc.jcajce.provider.xmss;

import org.bouncycastle.crypto.digests.NullDigest;
import org.bouncycastle.pqc.crypto.xmss.XMSSMTSigner;

public class XMSSMTSignatureSpi$generic extends XMSSMTSignatureSpi {
    public XMSSMTSignatureSpi$generic() {
        super("XMSSMT", new NullDigest(), new XMSSMTSigner());
    }
}
