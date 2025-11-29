package com.microsoft.appcenter.reactnative.appcenter;

import android.app.Application;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.microsoft.appcenter.AppCenter;
import com.microsoft.appcenter.reactnative.shared.AppCenterReactNativeShared;
import com.microsoft.appcenter.utils.AppCenterLog;
import com.microsoft.appcenter.utils.async.AppCenterConsumer;
import java.util.UUID;

public class AppCenterReactNativeModule extends BaseJavaModule {
    private final Application mApplication;

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "AppCenterReactNative";
    }

    public AppCenterReactNativeModule(Application application) {
        this.mApplication = application;
        AppCenterReactNativeShared.configureAppCenter(application);
    }

    @ReactMethod
    public void startFromLibrary(ReadableMap readableMap) {
        String string = readableMap.getString("bindingType");
        try {
            AppCenter.startFromLibrary(this.mApplication, Class.forName(string));
        } catch (ClassNotFoundException e) {
            AppCenterLog.error("AppCenter", "Unable to resolve App Center module", e);
        }
    }

    @ReactMethod
    public void setEnabled(boolean z, final Promise promise) {
        AppCenter.setEnabled(z).thenAccept(new AppCenterConsumer<Void>() {
            /* class com.microsoft.appcenter.reactnative.appcenter.AppCenterReactNativeModule.AnonymousClass1 */

            public void accept(Void r2) {
                promise.resolve(r2);
            }
        });
    }

    @ReactMethod
    public void isEnabled(final Promise promise) {
        AppCenter.isEnabled().thenAccept(new AppCenterConsumer<Boolean>() {
            /* class com.microsoft.appcenter.reactnative.appcenter.AppCenterReactNativeModule.AnonymousClass2 */

            public void accept(Boolean bool) {
                promise.resolve(bool);
            }
        });
    }

    @ReactMethod
    public void setLogLevel(int i) {
        AppCenter.setLogLevel(i);
    }

    @ReactMethod
    public void getLogLevel(Promise promise) {
        promise.resolve(Integer.valueOf(AppCenter.getLogLevel()));
    }

    @ReactMethod
    public void getInstallId(final Promise promise) {
        AppCenter.getInstallId().thenAccept(new AppCenterConsumer<UUID>() {
            /* class com.microsoft.appcenter.reactnative.appcenter.AppCenterReactNativeModule.AnonymousClass3 */

            public void accept(UUID uuid) {
                promise.resolve(uuid == null ? null : uuid.toString());
            }
        });
    }

    @ReactMethod
    public void setUserId(String str) {
        AppCenter.setUserId(str);
    }

    @ReactMethod
    public void setCustomProperties(ReadableMap readableMap) {
        AppCenter.setCustomProperties(ReactNativeUtils.toCustomProperties(readableMap));
    }
}
