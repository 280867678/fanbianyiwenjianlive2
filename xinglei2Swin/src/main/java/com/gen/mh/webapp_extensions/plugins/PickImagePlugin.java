package com.gen.mh.webapp_extensions.plugins;

import com.gen.mh.webapp_extensions.matisse.internal.utils.MediaStoreCompat;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.utils.Logger;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.yanzhenjie.permission.Permission;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PickImagePlugin extends Plugin {
    public static final String[] CAMERA = new String[]{Permission.READ_EXTERNAL_STORAGE, Permission.WRITE_EXTERNAL_STORAGE, Permission.CAMERA};
    MediaStoreCompat mMediaStoreCompat;
    PluginCallback pluginCallback;

    public PickImagePlugin() {
        super("pick.image");
    }

    public void process(String str, PluginCallback pluginCallback) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("input:");
        stringBuilder.append(str);
        Logger.i("input", stringBuilder.toString());
        Map map = (Map) new Gson().fromJson(str, new TypeToken<HashMap<String, Integer>>() {
        }.getType());
        if (map != null) {
            this.pluginCallback = pluginCallback;
            int intValue = ((Integer) map.get("sourceType")).intValue();
            String str2 = "count";
            int i = 1;
            if (intValue == 1) {
                if (map.get(str2) != null) {
                    i = ((Integer) map.get(str2)).intValue();
                }
                gotoImageSelect(i, null);
                return;
            } else if (intValue == 2) {
                gotoCamera();
                return;
            } else if (intValue != 3) {
                pluginCallback.response(null);
                return;
            } else {
                gotoImageSelect(map.get(str2) == null ? true : ((Integer) map.get(str2)).intValue(), true);
                return;
            }
        }
        pluginCallback.response(null);
    }

    private void gotoImageSelect(int i, boolean z) {
        getWebViewFragment().getActivity().runOnUiThread(new PickImagePlugin$2(this, z, i));
    }

    private void gotoCamera() {
        this.mMediaStoreCompat = new MediaStoreCompat(getWebViewFragment().getActivity(), getWebViewFragment().getFragment(), getWebViewFragment().getTempDir().getAbsolutePath());
        this.mMediaStoreCompat.dispatchCaptureIntent(getWebViewFragment().getContext(), 13158);
    }

    public void finishPick(List<String> list) {
        if (list == null) {
            list = this.mMediaStoreCompat.getCurrentPhotoPath();
            List<String> arrayList = new ArrayList();
            arrayList.add(list);
            list = arrayList;
        }
        new PickImagePlugin$3(this, list).start();
    }
}
