package com.jess.arms.integration.cache;

import android.app.ActivityManager;
import android.content.Context;

class CacheType$3 implements CacheType {
    private static final int MAX_SIZE = 500;
    private static final float MAX_SIZE_MULTIPLIER = 0.005f;

    public int getCacheTypeId() {
        return 2;
    }

    CacheType$3() {
    }

    public int calculateCacheSize(Context context) {
        context = (int) ((((float) ((ActivityManager) context.getSystemService("activity")).getMemoryClass()) * MAX_SIZE_MULTIPLIER) * 1024.0f);
        return context >= 500 ? 500 : context;
    }
}
