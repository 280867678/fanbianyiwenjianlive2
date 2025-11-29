package com.gen.mh.webapps.pugins;

import com.RNFetchBlob.RNFetchBlobConst;
import com.amazonaws.services.s3.internal.Constants;
import com.facebook.common.util.UriUtil;
import com.facebook.react.uimanager.events.TouchesHelper;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.utils.Utils;
import com.google.gson.Gson;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.microsoft.appcenter.crashes.utils.ErrorLogHelper;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class CommonJSPlugin extends Plugin {
    final String[] contentExtension = {ErrorLogHelper.ERROR_LOG_FILE_EXTENSION, ".js", ".wxml"};
    final String[] pathExtension = {".css", ".wxss"};

    public CommonJSPlugin() {
        super("commonJS");
    }

    /* access modifiers changed from: package-private */
    public void traval(File file, HashMap<String, HashMap> hashMap, String str) {
        File[] listFiles = file.listFiles();
        for (File file2 : listFiles) {
            if (file2.isDirectory()) {
                traval(file2, hashMap, str + "/" + file2.getName());
            } else {
                String str2 = str + "/" + file2.getName();
                HashMap hashMap2 = new HashMap();
                hashMap2.put(RNFetchBlobConst.RNFB_RESPONSE_PATH, str);
                hashMap2.put(TouchesHelper.TARGET_KEY, str2);
                hashMap2.put(UriUtil.LOCAL_CONTENT_SCHEME, str2);
                hashMap.put(str2, hashMap2);
            }
        }
    }

    @Override // com.gen.mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        String str2;
        Logger.i(str);
        if (str == null || str.equals("") || str.equals(Constants.NULL_VERSION_ID)) {
            HashMap<String, HashMap> hashMap = new HashMap<>();
            traval(new File(getWebViewFragment().getWorkPath()), hashMap, "");
            pluginCallback.response(hashMap);
            return;
        }
        Map map = (Map) new Gson().fromJson(str, Map.class);
        String valueOf = String.valueOf(map.get("action"));
        char c = 65535;
        if (valueOf.hashCode() == 3327206 && valueOf.equals(TrackLoadSettingsAtom.TYPE)) {
            c = 0;
        }
        if (c == 0 && (str2 = (String) map.get(RNFetchBlobConst.RNFB_RESPONSE_PATH)) != null) {
            try {
                byte[] loadData = Utils.loadData(getWebViewFragment().getWorkPath() + str2, Utils.ENCODE_TYPE.WORK, this.webViewFragment.getWACrypto());
                HashMap hashMap2 = new HashMap();
                hashMap2.put("success", true);
                hashMap2.put("result", new String(loadData));
                pluginCallback.response(hashMap2);
                return;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        HashMap hashMap3 = new HashMap();
        hashMap3.put("success", false);
        pluginCallback.response(hashMap3);
    }
}
