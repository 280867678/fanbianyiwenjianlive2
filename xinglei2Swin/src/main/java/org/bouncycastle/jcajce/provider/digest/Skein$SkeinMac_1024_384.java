package org.bouncycastle.jcajce.provider.digest;

import com.facebook.imagepipeline.memory.BitmapCounterConfig;
import org.bouncycastle.crypto.macs.SkeinMac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class Skein$SkeinMac_1024_384 extends BaseMac {
    public Skein$SkeinMac_1024_384() {
        super(new SkeinMac(1024, BitmapCounterConfig.DEFAULT_MAX_BITMAP_COUNT));
    }
}
