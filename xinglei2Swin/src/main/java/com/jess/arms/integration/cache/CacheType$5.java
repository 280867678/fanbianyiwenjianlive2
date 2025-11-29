package com.jess.arms.integration.cache;

import android.app.ActivityManager;
import android.content.Context;

class CacheType$5 implements CacheType {
    private static final int MAX_SIZE = 80;
    private static final float MAX_SIZE_MULTIPLIER = 8.0E-4f;

    public int getCacheTypeId() {
        return 4;
    }

    CacheType$5() {
    }

    public int calculateCacheSize(Context context) {
        context = (int) ((((float) ((ActivityManager) context.getSystemService("activity")).getMemoryClass()) * MAX_SIZE_MULTIPLIER) * 1024.0f);
        return context >= 80 ? 80 : context;
    }
}
