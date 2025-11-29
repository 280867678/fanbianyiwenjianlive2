package org.bouncycastle.jcajce.provider.digest;

import com.facebook.imagepipeline.memory.BitmapCounterConfig;

public class SHA3$HashMac384 extends SHA3$HashMacSHA3 {
    public SHA3$HashMac384() {
        super(BitmapCounterConfig.DEFAULT_MAX_BITMAP_COUNT);
    }
}
