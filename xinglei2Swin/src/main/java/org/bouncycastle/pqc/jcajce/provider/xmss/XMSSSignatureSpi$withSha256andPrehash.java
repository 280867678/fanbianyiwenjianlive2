package org.bouncycastle.pqc.jcajce.provider.xmss;

import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.pqc.crypto.xmss.XMSSSigner;

public class XMSSSignatureSpi$withSha256andPrehash extends XMSSSignatureSpi {
    public XMSSSignatureSpi$withSha256andPrehash() {
        super("SHA256withXMSS-SHA256", new SHA256Digest(), new XMSSSigner());
    }
}
