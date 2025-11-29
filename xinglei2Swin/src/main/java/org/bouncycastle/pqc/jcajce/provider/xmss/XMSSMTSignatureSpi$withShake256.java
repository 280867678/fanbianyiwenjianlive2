package org.bouncycastle.pqc.jcajce.provider.xmss;

import org.bouncycastle.crypto.digests.NullDigest;
import org.bouncycastle.pqc.crypto.xmss.XMSSMTSigner;

public class XMSSMTSignatureSpi$withShake256 extends XMSSMTSignatureSpi {
    public XMSSMTSignatureSpi$withShake256() {
        super("XMSSMT-SHAKE256", new NullDigest(), new XMSSMTSigner());
    }
}
