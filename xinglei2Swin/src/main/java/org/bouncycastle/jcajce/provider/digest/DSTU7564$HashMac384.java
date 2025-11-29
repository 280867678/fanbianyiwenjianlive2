package org.bouncycastle.jcajce.provider.digest;

import com.facebook.imagepipeline.memory.BitmapCounterConfig;
import org.bouncycastle.crypto.macs.DSTU7564Mac;
import org.bouncycastle.jcajce.provider.symmetric.util.BaseMac;

public class DSTU7564$HashMac384 extends BaseMac {
    public DSTU7564$HashMac384() {
        super(new DSTU7564Mac(BitmapCounterConfig.DEFAULT_MAX_BITMAP_COUNT));
    }
}
