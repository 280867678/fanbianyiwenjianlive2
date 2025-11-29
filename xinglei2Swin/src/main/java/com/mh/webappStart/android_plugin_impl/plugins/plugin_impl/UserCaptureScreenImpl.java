package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.net.Uri;
import android.util.Log;
import com.example.screenhotlibrary.ScreenHotListener;
import com.example.screenhotlibrary.XRScreenHot;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.callback.JsCallBackKeys;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;
import java.io.File;

public class UserCaptureScreenImpl extends BasePairSharePluginImpl {
    private String preViousPath = null;

    public UserCaptureScreenImpl(Boolean bool) {
        super(bool.booleanValue());
    }

    public void action(IWebFragmentController iWebFragmentController, Object obj, PluginCallback pluginCallback) {
        if (this.isOn != null) {
            XRScreenHot.with(iWebFragmentController.getContext()).start(new ScreenHotListener() {
                public void onScreenHotSuccess(String str, long j) {
                    if (str.equals(UserCaptureScreenImpl.this.preViousPath) == null) {
                        j = UserCaptureScreenImpl.this.TAG;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("screen shot path: ");
                        stringBuilder.append(str);
                        Log.e(j, stringBuilder.toString());
                        j = UserCaptureScreenImpl.this.TAG;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("screen shot uri: ");
                        stringBuilder.append(Uri.fromFile(new File(str)));
                        Log.e(j, stringBuilder.toString());
                        UserCaptureScreenImpl.this.executor.executeEvent(JsCallBackKeys.ON_USER_CAPTURE_SCREEN, null, null);
                        UserCaptureScreenImpl.this.preViousPath = str;
                    }
                }
            });
        } else {
            XRScreenHot.with(iWebFragmentController.getContext()).recycle();
        }
        responseSuccess(pluginCallback);
    }
}
