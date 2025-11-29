package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import com.gen.mh.webapp_extensions.WebApplication;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.callback.JsCallBackKeys;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import java.util.HashMap;
import java.util.Map;

public class OnMemoryWarningImpl extends BasePluginImpl<String> {
    private final Map hashMap1 = new HashMap();
    private final Map hashMap2 = new HashMap();

    public void action(IWebFragmentController iWebFragmentController, String str, Plugin.PluginCallback pluginCallback) {
        this.hashMap1.clear();
        WebApplication.getInstance().getApplication().registerComponentCallbacks(new ComponentCallbacks2() {
            /* class com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.OnMemoryWarningImpl.AnonymousClass1 */

            public void onConfigurationChanged(Configuration configuration) {
            }

            public void onTrimMemory(int i) {
                String str = OnMemoryWarningImpl.this.TAG;
                Logger.i(str, "onTrimMemory level: " + i);
                OnMemoryWarningImpl.this.hashMap2.clear();
                OnMemoryWarningImpl.this.hashMap2.put("level", Integer.valueOf(i));
                OnMemoryWarningImpl.this.executor.executeEvent(JsCallBackKeys.ON_TRIM_MEMORY, OnMemoryWarningImpl.this.hashMap2, null);
                Logger.i(OnMemoryWarningImpl.this.TAG, "onTrimMemory call js: ");
            }

            public void onLowMemory() {
                Logger.i(OnMemoryWarningImpl.this.TAG, "onLowMemory: ");
            }
        });
        responseSuccess(pluginCallback, this.hashMap1);
    }
}
