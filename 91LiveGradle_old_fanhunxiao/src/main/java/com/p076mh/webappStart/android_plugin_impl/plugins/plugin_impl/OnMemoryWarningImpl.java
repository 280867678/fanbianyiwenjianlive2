package com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import com.gen.p060mh.webapp_extensions.WebApplication;
import com.gen.p060mh.webapps.Plugin;
import com.gen.p060mh.webapps.listener.IWebFragmentController;
import com.gen.p060mh.webapps.utils.Logger;
import com.p076mh.webappStart.android_plugin_impl.callback.JsCallBackKeys;
import com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.OnMemoryWarningImpl */
public class OnMemoryWarningImpl extends BasePluginImpl<String> {
    private final Map hashMap1 = new HashMap();
    private final Map hashMap2 = new HashMap();

    public void action(IWebFragmentController iWebFragmentController, String str, Plugin.PluginCallback pluginCallback) {
        this.hashMap1.clear();
        WebApplication.getInstance().getApplication().registerComponentCallbacks(new ComponentCallbacks2() {
            /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.OnMemoryWarningImpl.ComponentCallbacks2C22681 */

            public void onConfigurationChanged(Configuration configuration) {
            }

            public void onTrimMemory(int i) {
                String str = ((BasePluginImpl) OnMemoryWarningImpl.this).TAG;
                Logger.m1712i(str, "onTrimMemory level: " + i);
                OnMemoryWarningImpl.this.hashMap2.clear();
                OnMemoryWarningImpl.this.hashMap2.put("level", Integer.valueOf(i));
                ((BasePluginImpl) OnMemoryWarningImpl.this).executor.executeEvent(JsCallBackKeys.ON_TRIM_MEMORY, OnMemoryWarningImpl.this.hashMap2, null);
                Logger.m1712i(((BasePluginImpl) OnMemoryWarningImpl.this).TAG, "onTrimMemory call js: ");
            }

            public void onLowMemory() {
                Logger.m1712i(((BasePluginImpl) OnMemoryWarningImpl.this).TAG, "onLowMemory: ");
            }
        });
        responseSuccess(pluginCallback, this.hashMap1);
    }
}
