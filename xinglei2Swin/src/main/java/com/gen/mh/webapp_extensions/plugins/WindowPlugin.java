package com.gen.mh.webapp_extensions.plugins;

import android.annotation.SuppressLint;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.utils.Logger;
import com.google.gson.Gson;
import java.util.HashMap;
import java.util.Map;
import kotlinx.coroutines.DebugKt;

public class WindowPlugin extends Plugin {
    public WindowPlugin() {
        super("window.feature");
    }

    public void process(String str, PluginCallback pluginCallback) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("feature input:");
        stringBuilder.append(str);
        Logger.i(stringBuilder.toString());
        Map map = (Map) new Gson().fromJson(str, Map.class);
        String str2 = "fullscreen";
        if (map.get(str2) != null) {
            changeFullScreen(((Boolean) map.get(str2)).booleanValue());
        }
        str2 = "orientation";
        if (map.get(str2) != null) {
            changeOrientation((String) map.get(str2));
        }
        str2 = "statusBarStyle";
        if (map.get(str2) != null) {
            changeStatusBarStyle((String) map.get(str2));
        }
        HashMap hashMap = new HashMap();
        map.put("success", Boolean.valueOf(true));
        pluginCallback.response(hashMap);
    }

    private void changeFullScreen(boolean z) {
        if (getWebViewFragment().getWindowConfig() != null) {
            getWebViewFragment().getWindowConfig().put("statusBarHidden", Boolean.valueOf(z));
        }
        getWebViewFragment().getActivity().runOnUiThread(new WindowPlugin$1(this, z));
    }

    private void changeOrientation(String str) {
        if (getWebViewFragment().getWindowConfig() != null) {
            getWebViewFragment().getWindowConfig().put("pageOrientation", str);
        }
        if ("portrait".equals(str)) {
            getWebViewFragment().setRequestedOrientation(1);
        } else if (DebugKt.DEBUG_PROPERTY_VALUE_AUTO.equals(str)) {
            getWebViewFragment().setRequestedOrientation(4);
        } else if ("landscape".equals(str) != null) {
            getWebViewFragment().setRequestedOrientation(0);
        }
    }

    @SuppressLint({"ResourceType"})
    private void changeStatusBarStyle(String str) {
        if (getWebViewFragment().getWindowConfig() != null) {
            getWebViewFragment().getWindowConfig().put("navigationBarTextStyle", str);
        }
        getWebViewFragment().getActivity().runOnUiThread(new WindowPlugin$2(this, str));
    }
}
