package com.jess.arms.integration.cache;

import android.app.ActivityManager;
import android.content.Context;

class CacheType$1 implements CacheType {
    private static final int MAX_SIZE = 150;
    private static final float MAX_SIZE_MULTIPLIER = 0.002f;

    public int getCacheTypeId() {
        return 0;
    }

    CacheType$1() {
    }

    public int calculateCacheSize(Context context) {
        context = (int) ((((float) ((ActivityManager) context.getSystemService("activity")).getMemoryClass()) * MAX_SIZE_MULTIPLIER) * 1024.0f);
        return context >= 150 ? MAX_SIZE : context;
    }
}
