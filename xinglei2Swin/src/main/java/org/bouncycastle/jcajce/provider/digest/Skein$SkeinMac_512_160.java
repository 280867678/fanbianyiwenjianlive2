package org.bouncycastle.jcajce.provider.digest;

import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import org.bouncycastle.crypto.macs.SkeinMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Skein$SkeinMac_512_160 extends BaseMac {
    public Skein$SkeinMac_512_160() {
        super(new SkeinMac(512, ErrorCode.STARTDOWNLOAD_1));
    }
}
