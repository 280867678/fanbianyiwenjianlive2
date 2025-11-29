package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.net.Uri;
import android.util.Log;
import com.example.screenhotlibrary.AbstractC4648b;
import com.example.screenhotlibrary.C4649c;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.p262mh.webappStart.android_plugin_impl.callback.JsCallBackKeys;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;
import java.io.File;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.UserCaptureScreenImpl */
/* loaded from: classes4.dex */
public class UserCaptureScreenImpl extends BasePairSharePluginImpl {
    private String preViousPath = null;

    public UserCaptureScreenImpl(Boolean bool) {
        super(bool.booleanValue());
    }

    @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl
    public void action(IWebFragmentController iWebFragmentController, Object obj, Plugin.AbstractC5681b bVar) {
        if (this.isOn) {
            C4649c.m55189a(iWebFragmentController.getContext()).m55188a(new AbstractC4648b() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.UserCaptureScreenImpl.1
                @Override // com.example.screenhotlibrary.AbstractC4648b
                public void onScreenHotSuccess(String str, long j) {
                    if (!str.equals(UserCaptureScreenImpl.this.preViousPath)) {
                        String str2 = UserCaptureScreenImpl.this.TAG;
                        Log.e(str2, "screen shot path: " + str);
                        String str3 = UserCaptureScreenImpl.this.TAG;
                        Log.e(str3, "screen shot uri: " + Uri.fromFile(new File(str)));
                        UserCaptureScreenImpl.this.executor.executeEvent(JsCallBackKeys.ON_USER_CAPTURE_SCREEN, null, null);
                        UserCaptureScreenImpl.this.preViousPath = str;
                    }
                }
            });
        } else {
            C4649c.m55189a(iWebFragmentController.getContext()).m55190a();
        }
        responseSuccess(bVar);
    }
}
