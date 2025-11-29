package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.callback.JsCallBackKeys;

class OnMemoryWarningImpl$1 implements ComponentCallbacks2 {
    final /* synthetic */ OnMemoryWarningImpl this$0;

    public void onConfigurationChanged(Configuration configuration) {
    }

    OnMemoryWarningImpl$1(OnMemoryWarningImpl onMemoryWarningImpl) {
        this.this$0 = onMemoryWarningImpl;
    }

    public void onTrimMemory(int i) {
        String access$000 = OnMemoryWarningImpl.access$000(this.this$0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onTrimMemory level: ");
        stringBuilder.append(i);
        Logger.i(access$000, stringBuilder.toString());
        OnMemoryWarningImpl.access$100(this.this$0).clear();
        OnMemoryWarningImpl.access$100(this.this$0).put("level", Integer.valueOf(i));
        OnMemoryWarningImpl.access$200(this.this$0).executeEvent(JsCallBackKeys.ON_TRIM_MEMORY, OnMemoryWarningImpl.access$100(this.this$0), null);
        Logger.i(OnMemoryWarningImpl.access$300(this.this$0), "onTrimMemory call js: ");
    }

    public void onLowMemory() {
        Logger.i(OnMemoryWarningImpl.access$400(this.this$0), "onLowMemory: ");
    }
}
