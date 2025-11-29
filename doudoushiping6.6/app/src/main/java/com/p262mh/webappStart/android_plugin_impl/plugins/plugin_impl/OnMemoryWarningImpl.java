package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import com.gen.p172mh.webapp_extensions.WebApplication;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.gen.p172mh.webapps.utils.Logger;
import com.p262mh.webappStart.android_plugin_impl.callback.JsCallBackKeys;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.OnMemoryWarningImpl */
/* loaded from: classes4.dex */
public class OnMemoryWarningImpl extends BasePluginImpl<String> {
    private final Map hashMap1 = new HashMap();
    private final Map hashMap2 = new HashMap();

    public void action(IWebFragmentController iWebFragmentController, String str, Plugin.AbstractC5681b bVar) {
        this.hashMap1.clear();
        WebApplication.getInstance().getApplication().registerComponentCallbacks(new ComponentCallbacks2() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.OnMemoryWarningImpl.1
            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(Configuration configuration) {
            }

            @Override // android.content.ComponentCallbacks2
            public void onTrimMemory(int i) {
                String str2 = OnMemoryWarningImpl.this.TAG;
                Logger.m51440i(str2, "onTrimMemory level: " + i);
                OnMemoryWarningImpl.this.hashMap2.clear();
                OnMemoryWarningImpl.this.hashMap2.put("level", Integer.valueOf(i));
                OnMemoryWarningImpl.this.executor.executeEvent(JsCallBackKeys.ON_TRIM_MEMORY, OnMemoryWarningImpl.this.hashMap2, null);
                Logger.m51440i(OnMemoryWarningImpl.this.TAG, "onTrimMemory call js: ");
            }

            @Override // android.content.ComponentCallbacks
            public void onLowMemory() {
                Logger.m51440i(OnMemoryWarningImpl.this.TAG, "onLowMemory: ");
            }
        });
        responseSuccess(bVar, this.hashMap1);
    }
}
