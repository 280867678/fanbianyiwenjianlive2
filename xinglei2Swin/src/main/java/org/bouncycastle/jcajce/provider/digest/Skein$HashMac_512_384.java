package org.bouncycastle.jcajce.provider.digest;

import com.facebook.imagepipeline.memory.BitmapCounterConfig;
import org.bouncycastle.crypto.digests.SkeinDigest;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Skein$HashMac_512_384 extends BaseMac {
    public Skein$HashMac_512_384() {
        super(new HMac(new SkeinDigest(512, BitmapCounterConfig.DEFAULT_MAX_BITMAP_COUNT)));
    }
}
