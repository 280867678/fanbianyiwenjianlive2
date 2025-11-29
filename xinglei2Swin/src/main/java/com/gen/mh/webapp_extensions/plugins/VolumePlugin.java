package com.gen.mh.webapp_extensions.plugins;

import android.media.AudioManager;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.util.GsonUtil;
import java.util.HashMap;
import java.util.Map;

public class VolumePlugin extends Plugin {
    AudioManager mAudioManager;

    public VolumePlugin() {
        super("volume");
    }

    public void process(String str, PluginCallback pluginCallback) {
        Logger.i(str);
        Map map = (Map) GsonUtil.getInstance().fromJson(str, Map.class);
        String str2 = "action";
        Object obj = map.get(str2);
        String str3 = "success";
        Boolean valueOf = Boolean.valueOf(false);
        if (obj != null) {
            str2 = String.valueOf(map.get(str2));
            int i = -1;
            int hashCode = str2.hashCode();
            if (hashCode != 102230) {
                if (hashCode == 113762) {
                    if (str2.equals("set")) {
                        i = 1;
                    }
                }
            } else if (str2.equals("get")) {
                i = 0;
            }
            if (i == 0) {
                getVolume(pluginCallback);
                return;
            } else if (i != 1) {
                str = new HashMap();
                str.put(str3, valueOf);
                pluginCallback.response(str);
                return;
            } else {
                setVolume(map, pluginCallback);
                return;
            }
        }
        str = new HashMap();
        str.put(str3, valueOf);
        pluginCallback.response(str);
    }

    private void managerInit() {
        if (this.mAudioManager == null) {
            this.mAudioManager = (AudioManager) getWebViewFragment().getContext().getSystemService("audio");
        }
    }

    private void getVolume(PluginCallback pluginCallback) {
        managerInit();
        float streamVolume = ((float) this.mAudioManager.getStreamVolume(3)) / ((float) this.mAudioManager.getStreamMaxVolume(3));
        Map hashMap = new HashMap();
        hashMap.put("success", Boolean.valueOf(true));
        hashMap.put("volume", Float.valueOf(streamVolume));
        pluginCallback.response(hashMap);
    }

    private void setVolume(Map map, PluginCallback pluginCallback) {
        managerInit();
        String str = "volume";
        String str2 = "success";
        if (map.get(str) != null) {
            map = ((Number) map.get(str)).floatValue();
            Logger.i(Float.valueOf(map));
            map = (int) (((float) this.mAudioManager.getStreamMaxVolume(3)) * map);
            Logger.i(Integer.valueOf(map));
            this.mAudioManager.setStreamVolume(3, map, 1);
            map = new HashMap();
            map.put(str2, Boolean.valueOf(true));
            pluginCallback.response(map);
            return;
        }
        map = new HashMap();
        map.put(str2, Boolean.valueOf(false));
        map.put("msg", "volume data error");
        pluginCallback.response(map);
    }
}
