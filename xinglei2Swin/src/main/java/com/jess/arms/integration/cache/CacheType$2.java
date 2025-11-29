package com.jess.arms.integration.cache;

import android.app.ActivityManager;
import android.content.Context;

class CacheType$2 implements CacheType {
    private static final int MAX_SIZE = 150;
    private static final float MAX_SIZE_MULTIPLIER = 0.002f;

    public int getCacheTypeId() {
        return 1;
    }

    CacheType$2() {
    }

    public int calculateCacheSize(Context context) {
        context = (int) ((((float) ((ActivityManager) context.getSystemService("activity")).getMemoryClass()) * MAX_SIZE_MULTIPLIER) * 1024.0f);
        return context >= 150 ? MAX_SIZE : context;
    }
}
