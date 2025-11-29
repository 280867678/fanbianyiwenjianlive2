package com.api.ipfslib;

import android.text.TextUtils;
import com.api.ipfslib.IpfsApi;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableMap;

public class RNIpfsManagerModule extends ReactContextBaseJavaModule implements LifecycleEventListener {
    private boolean isInitSuccess = false;
    private final ReactApplicationContext reactContext;

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNIpfsManager";
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
    }

    @ReactMethod
    public void setIpfsStatusCallback(String str) {
    }

    public RNIpfsManagerModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.reactContext = reactApplicationContext;
        this.reactContext.addLifecycleEventListener(this);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        IpfsApi.getSingleton().release();
    }

    @ReactMethod
    public void initIpfsSDK(String str, String str2, final Promise promise) {
        try {
            IpfsApi.getSingleton().initSdk(this.reactContext, str, str2, new IpfsApi.OnInitListener() {
                /* class com.api.ipfslib.RNIpfsManagerModule.AnonymousClass1 */

                @Override // com.api.ipfslib.IpfsApi.OnInitListener
                public void onSuccess() {
                    RNIpfsManagerModule.this.isInitSuccess = true;
                    promise.resolve(true);
                }

                @Override // com.api.ipfslib.IpfsApi.OnInitListener
                public void onFail() {
                    RNIpfsManagerModule.this.isInitSuccess = false;
                    promise.resolve(false);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            promise.reject(e);
        }
    }

    @ReactMethod
    public void isInitSuccess(Promise promise) {
        promise.resolve(Boolean.valueOf(this.isInitSuccess));
    }

    @ReactMethod
    public void isProxyUrlMode(String str, Promise promise) {
        try {
            promise.resolve(Boolean.valueOf(IpfsApi.getSingleton().isProxyWorkMode(str)));
        } catch (Exception e) {
            e.printStackTrace();
            promise.resolve(false);
        }
    }

    @ReactMethod
    public void getWorkMode(String str, Promise promise) {
        promise.resolve(Integer.valueOf(IpfsApi.getSingleton().getWorkMode(str)));
    }

    @ReactMethod
    public void getVodResourceUrl(String str, final String str2, int i, final Promise promise) {
        if (!IpfsApi.getSingleton().isCdnEnable()) {
            IpfsApi.getSingleton().setCdnAutoEnable(true);
        }
        try {
            IpfsApi.getSingleton().getVodResourceUrl(str, str2, i, new IpfsApi.OnIPFSResultCallback() {
                /* class com.api.ipfslib.RNIpfsManagerModule.AnonymousClass2 */

                @Override // com.api.ipfslib.IpfsApi.OnIPFSResultCallback
                public void onSuccess(String str) {
                    WritableMap createMap = Arguments.createMap();
                    if (IpfsApi.getSingleton().isProxyWorkMode(str)) {
                        createMap.putBoolean("isProxy", true);
                        createMap.putString("url", str);
                        promise.resolve(createMap);
                        return;
                    }
                    onFail(str);
                }

                @Override // com.api.ipfslib.IpfsApi.OnIPFSResultCallback
                public void onFail(String str) {
                    WritableMap createMap = Arguments.createMap();
                    if (TextUtils.isEmpty(str)) {
                        str = str2;
                    }
                    createMap.putBoolean("isProxy", false);
                    createMap.putString("url", str);
                    promise.resolve(createMap);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            promise.reject(e);
        }
    }

    @ReactMethod
    public void stop(String str, Promise promise) {
        try {
            IpfsApi.getSingleton().stop(str);
            promise.resolve(true);
        } catch (Exception e) {
            e.printStackTrace();
            promise.resolve(false);
        }
    }

    @ReactMethod
    public void stopAll(Promise promise) {
        try {
            IpfsApi.getSingleton().stopAll();
            promise.resolve(true);
        } catch (Exception e) {
            e.printStackTrace();
            promise.resolve(false);
        }
    }

    @ReactMethod
    public void release() {
        IpfsApi.getSingleton().release();
    }
}
