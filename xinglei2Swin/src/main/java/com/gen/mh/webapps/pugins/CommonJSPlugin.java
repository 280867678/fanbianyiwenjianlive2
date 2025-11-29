package com.gen.mh.webapps.pugins;

import com.alipay.sdk.util.l;
import com.amazonaws.services.s3.internal.Constants;
import com.facebook.common.util.UriUtil;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.Utils;
import com.gen.mh.webapps.utils.Utils.ENCODE_TYPE;
import com.google.gson.Gson;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class CommonJSPlugin extends Plugin {
    final String[] contentExtension = new String[]{".json", ".js", ".wxml"};
    final String[] pathExtension = new String[]{".css", ".wxss"};

    public CommonJSPlugin() {
        super("commonJS");
    }

    void traval(File file, HashMap<String, HashMap> hashMap, String str) {
        for (File file2 : file.listFiles()) {
            String str2 = "/";
            StringBuilder stringBuilder;
            if (file2.isDirectory()) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(str2);
                stringBuilder.append(file2.getName());
                traval(file2, hashMap, stringBuilder.toString());
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(str2);
                stringBuilder.append(file2.getName());
                String stringBuilder2 = stringBuilder.toString();
                HashMap hashMap2 = new HashMap();
                hashMap2.put("path", str);
                hashMap2.put("target", stringBuilder2);
                hashMap2.put(UriUtil.LOCAL_CONTENT_SCHEME, stringBuilder2);
                hashMap.put(stringBuilder2, hashMap2);
            }
        }
    }

    public void process(String str, PluginCallback pluginCallback) {
        Logger.i(str);
        String str2 = "";
        if (!(str == null || str.equals(str2))) {
            if (!str.equals(Constants.NULL_VERSION_ID)) {
                Map map = (Map) new Gson().fromJson(str, Map.class);
                str2 = String.valueOf(map.get("action"));
                Object obj = -1;
                if (str2.hashCode() == 3327206) {
                    if (str2.equals(TrackLoadSettingsAtom.TYPE)) {
                        obj = null;
                    }
                }
                str2 = "success";
                if (obj == null) {
                    str = (String) map.get("path");
                    if (str != null) {
                        try {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(getWebViewFragment().getWorkPath());
                            stringBuilder.append(str);
                            str = Utils.loadData(stringBuilder.toString(), ENCODE_TYPE.WORK, this.webViewFragment.getWACrypto());
                            Map hashMap = new HashMap();
                            hashMap.put(str2, Boolean.valueOf(true));
                            hashMap.put(l.c, new String(str));
                            pluginCallback.response(hashMap);
                            return;
                        } catch (String str3) {
                            str3.printStackTrace();
                        }
                    }
                }
                str3 = new HashMap();
                str3.put(str2, Boolean.valueOf(false));
                pluginCallback.response(str3);
                return;
            }
        }
        str3 = new HashMap();
        traval(new File(getWebViewFragment().getWorkPath()), str3, str2);
        pluginCallback.response(str3);
    }
}
