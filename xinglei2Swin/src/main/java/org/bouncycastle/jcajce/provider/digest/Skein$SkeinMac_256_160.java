package org.bouncycastle.jcajce.provider.digest;

import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import org.bouncycastle.crypto.macs.SkeinMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Skein$SkeinMac_256_160 extends BaseMac {
    public Skein$SkeinMac_256_160() {
        super(new SkeinMac(256, ErrorCode.STARTDOWNLOAD_1));
    }
}
