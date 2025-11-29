package org.bouncycastle.pqc.jcajce.provider.xmss;

import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.pqc.crypto.xmss.XMSSMTSigner;

public class XMSSMTSignatureSpi$withSha256andPrehash extends XMSSMTSignatureSpi {
    public XMSSMTSignatureSpi$withSha256andPrehash() {
        super("SHA256withXMSSMT-SHA256", new SHA256Digest(), new XMSSMTSigner());
    }
}
