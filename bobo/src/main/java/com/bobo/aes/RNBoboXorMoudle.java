package com.bobo.aes;

import android.util.Base64;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;

public class RNBoboXorMoudle extends ReactContextBaseJavaModule {
    private final ReactApplicationContext reactContext;

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNBoboXor";
    }

    public RNBoboXorMoudle(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.reactContext = reactApplicationContext;
    }

    @ReactMethod
    public void xOr_encrypt(String str, Promise promise) {
        promise.resolve(new String(Base64.encode(JniUtils.getInstance().xOr(this.reactContext, str.getBytes()), 2)));
    }

    @ReactMethod
    public void xOr_decrypt(String str, Promise promise) {
        promise.resolve(new String(JniUtils.getInstance().xOr(this.reactContext, Base64.decode(str, 2))));
    }

    @ReactMethod
    public void xOr(String str, Promise promise) {
        promise.resolve(new String(JniUtils.getInstance().xOr(this.reactContext, str.getBytes())).trim());
    }
}
