package com.eg.android.AlipayGphone.a17a0c4424e01.cache;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;

public class CacheClearModule extends ReactContextBaseJavaModule {
    static ReactApplicationContext RCTContext;

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "CacheManager";
    }

    public CacheClearModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        RCTContext = reactApplicationContext;
    }

    @ReactMethod
    public void getCacheSize(Promise promise) {
        promise.resolve(GlideCacheUtil.getInstance().getFormatSize((double) (GlideCacheUtil.getInstance().getCacheSize(RCTContext) + VideoCacheUtil.getInstance().getCacheSize(RCTContext))));
    }

    @ReactMethod
    public void clearCacheSize(Promise promise) {
        GlideCacheUtil.getInstance().clearImageAllCache(RCTContext);
        VideoCacheUtil.getInstance().clearVideoAllCache(RCTContext);
    }
}
