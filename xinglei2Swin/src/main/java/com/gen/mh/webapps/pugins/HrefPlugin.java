package com.gen.mh.webapps.pugins;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.utils.ResourcesLoader;
import com.google.gson.Gson;
import java.io.File;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;

public class HrefPlugin extends Plugin {
    public HrefPlugin() {
        super("href");
    }

    public void process(String str, PluginCallback pluginCallback) {
        Map hashMap;
        String str2 = "href";
        String str3 = "code";
        str = (String) new Gson().fromJson(str, String.class);
        try {
            URI create = URI.create(str);
            String str4 = "http://";
            String str5 = "/";
            StringBuilder stringBuilder;
            StringBuilder stringBuilder2;
            if ("tmp".equals(create.getScheme())) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(getWebViewFragment().getTempDir().toString());
                stringBuilder.append(str5);
                stringBuilder.append(create.getPath());
                if (new File(stringBuilder.toString()).exists()) {
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(str4);
                    stringBuilder2.append(ResourcesLoader.WORK_HOST);
                    stringBuilder2.append("/_tmp_");
                    stringBuilder2.append(str5);
                    stringBuilder2.append(create.getPath());
                    str = stringBuilder2.toString();
                }
            } else if ("app".equals(create.getScheme())) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(getWebViewFragment().getAppFilesDir().toString());
                stringBuilder.append(str5);
                stringBuilder.append(create.getPath());
                if (new File(stringBuilder.toString()).exists()) {
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(str4);
                    stringBuilder2.append(ResourcesLoader.WORK_HOST);
                    stringBuilder2.append("/_res_");
                    stringBuilder2.append(str5);
                    stringBuilder2.append(create.getPath());
                    str = stringBuilder2.toString();
                }
            }
            hashMap = new HashMap();
        } catch (Exception e) {
            e.printStackTrace();
            hashMap = new HashMap();
        } catch (Throwable th) {
            Map hashMap2 = new HashMap();
            hashMap2.put(str3, Integer.valueOf(0));
            hashMap2.put(str2, str);
            pluginCallback.response(hashMap2);
        }
        hashMap.put(str3, Integer.valueOf(0));
        hashMap.put(str2, str);
        pluginCallback.response(hashMap);
    }
}
