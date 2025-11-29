package com.rn.tools;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;

public class RNToolModule extends ReactContextBaseJavaModule {
    private final ReactApplicationContext reactContext;

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNToolManager";
    }

    public RNToolModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.reactContext = reactApplicationContext;
    }

    @ReactMethod
    public void isWifiProxy(Promise promise) {
        try {
            promise.resolve(Boolean.valueOf(AppToolUtil.isWifiProxy(this.reactContext)));
        } catch (Exception e) {
            e.printStackTrace();
            promise.reject(e);
        }
    }
}
