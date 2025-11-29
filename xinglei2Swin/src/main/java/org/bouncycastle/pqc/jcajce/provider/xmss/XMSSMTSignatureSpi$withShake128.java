package org.bouncycastle.pqc.jcajce.provider.xmss;

import org.bouncycastle.crypto.digests.NullDigest;
import org.bouncycastle.pqc.crypto.xmss.XMSSMTSigner;

public class XMSSMTSignatureSpi$withShake128 extends XMSSMTSignatureSpi {
    public XMSSMTSignatureSpi$withShake128() {
        super("XMSSMT-SHAKE128", new NullDigest(), new XMSSMTSigner());
    }
}
