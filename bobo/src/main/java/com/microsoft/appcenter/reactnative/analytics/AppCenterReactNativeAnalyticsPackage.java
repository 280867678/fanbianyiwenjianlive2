package com.microsoft.appcenter.reactnative.analytics;

import android.app.Application;
import com.facebook.react.ReactPackage;
import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AppCenterReactNativeAnalyticsPackage implements ReactPackage {
    private static final String ENABLE_IN_JS = "ENABLE_IN_JS";
    private AppCenterReactNativeAnalyticsModule module;

    public AppCenterReactNativeAnalyticsPackage(Application application, boolean z) {
        this.module = new AppCenterReactNativeAnalyticsModule(application, z);
    }

    public AppCenterReactNativeAnalyticsPackage(Application application, String str) {
        if (str.equals(ENABLE_IN_JS)) {
            this.module = new AppCenterReactNativeAnalyticsModule(application, false);
        } else {
            this.module = new AppCenterReactNativeAnalyticsModule(application, true);
        }
    }

    @Override // com.facebook.react.ReactPackage
    public List<NativeModule> createNativeModules(ReactApplicationContext reactApplicationContext) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.module);
        return arrayList;
    }

    public List<Class<? extends JavaScriptModule>> createJSModules() {
        return Collections.emptyList();
    }

    @Override // com.facebook.react.ReactPackage
    public List<ViewManager> createViewManagers(ReactApplicationContext reactApplicationContext) {
        return Collections.emptyList();
    }
}
