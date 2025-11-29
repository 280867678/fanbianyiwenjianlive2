package org.bouncycastle.jcajce.provider.digest;

import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import org.bouncycastle.crypto.digests.SkeinDigest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Skein$HashMac_512_160 extends BaseMac {
    public Skein$HashMac_512_160() {
        super(new HMac(new SkeinDigest(512, ErrorCode.STARTDOWNLOAD_1)));
    }
}
