package com.gen.mh.webapp_extensions.plugins;

import android.content.Intent;
import android.net.Uri;
import com.gen.mh.webapp_extensions.activities.OpenWebActivity;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.google.gson.Gson;

public class OpenPlugin extends Plugin {
    public OpenPlugin() {
        super("open");
    }

    public void process(String str, PluginCallback pluginCallback) {
        str = (String) new Gson().fromJson(str, String.class);
        Intent intent;
        if (str.startsWith("http")) {
            intent = new Intent(getWebViewFragment().getContext(), OpenWebActivity.class);
            intent.putExtra("open_url", str);
            getWebViewFragment().getFragment().startActivity(intent);
        } else if (str.startsWith("wapp:")) {
            str = Uri.parse(str);
            if (str != null) {
                getWebViewFragment().gotoNewWebApp(str, -1);
            }
        } else if (str != null) {
            intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            getWebViewFragment().getFragment().startActivity(intent);
        }
        pluginCallback.response(null);
    }
}
