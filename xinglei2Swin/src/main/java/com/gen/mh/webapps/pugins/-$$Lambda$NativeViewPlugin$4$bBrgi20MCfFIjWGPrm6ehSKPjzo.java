package com.gen.mh.webapps.pugins;

import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.ViewInitCallBack;
import java.util.HashMap;

/* compiled from: lambda */
public final /* synthetic */ class -$$Lambda$NativeViewPlugin$4$bBrgi20MCfFIjWGPrm6ehSKPjzo implements ViewInitCallBack {
    private final /* synthetic */ PluginCallback f$0;
    private final /* synthetic */ HashMap f$1;

    public /* synthetic */ -$$Lambda$NativeViewPlugin$4$bBrgi20MCfFIjWGPrm6ehSKPjzo(PluginCallback pluginCallback, HashMap hashMap) {
        this.f$0 = pluginCallback;
        this.f$1 = hashMap;
    }

    public final void onInitSuccess() {
        NativeViewPlugin$4.lambda$run$0(this.f$0, this.f$1);
    }
}
