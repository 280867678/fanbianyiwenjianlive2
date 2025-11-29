package org.bouncycastle.pqc.jcajce.provider.xmss;

import org.bouncycastle.crypto.digests.SHA512Digest;
import org.bouncycastle.pqc.crypto.xmss.XMSSSigner;

public class XMSSSignatureSpi$withSha512andPrehash extends XMSSSignatureSpi {
    public XMSSSignatureSpi$withSha512andPrehash() {
        super("SHA512withXMSS-SHA512", new SHA512Digest(), new XMSSSigner());
    }
}
