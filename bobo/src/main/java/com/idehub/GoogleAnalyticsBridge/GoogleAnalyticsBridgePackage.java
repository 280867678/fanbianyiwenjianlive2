package com.idehub.GoogleAnalyticsBridge;

import com.facebook.react.ReactPackage;
import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import com.google.android.gms.tagmanager.ContainerHolder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class GoogleAnalyticsBridgePackage implements ReactPackage {
    private ContainerHolder _containerHolder;
    private String _trackingId;

    public GoogleAnalyticsBridgePackage(ContainerHolder containerHolder, String str) {
        this._containerHolder = null;
        this._containerHolder = containerHolder;
        this._trackingId = str;
    }

    public GoogleAnalyticsBridgePackage(String str) {
        this(null, str);
    }

    public GoogleAnalyticsBridgePackage() {
        this(null, null);
    }

    @Override // com.facebook.react.ReactPackage
    public List<NativeModule> createNativeModules(ReactApplicationContext reactApplicationContext) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new GoogleAnalyticsBridge(reactApplicationContext, this._trackingId));
        arrayList.add(new GoogleTagManagerBridge(reactApplicationContext, this._containerHolder));
        return arrayList;
    }

    public List<Class<? extends JavaScriptModule>> createJSModules() {
        return Collections.emptyList();
    }

    @Override // com.facebook.react.ReactPackage
    public List<ViewManager> createViewManagers(ReactApplicationContext reactApplicationContext) {
        return Arrays.asList(new ViewManager[0]);
    }
}
