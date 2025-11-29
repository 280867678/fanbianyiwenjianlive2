package com.gen.mh.webapp_extensions.plugins;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.utils.Logger;
import com.google.gson.Gson;
import com.slzhibo.library.analytics.AopConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;

public class TimerPlugin extends Plugin {
    public static int timerID = 100001;
    public static Map<Integer, Map> timerMap = new HashMap();

    public TimerPlugin() {
        super("timeout");
    }

    public void process(String str, PluginCallback pluginCallback) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("input");
        stringBuilder.append(str);
        Logger.i(stringBuilder.toString());
        Map map = (Map) new Gson().fromJson(str, Map.class);
        if (map != null) {
            String str2 = "action";
            if (map.get(str2) != null) {
                str2 = (String) map.get(str2);
                int i = -1;
                int hashCode = str2.hashCode();
                if (hashCode != -1367724422) {
                    if (hashCode == 3641717) {
                        if (str2.equals("wait")) {
                            i = 0;
                        }
                    }
                } else if (str2.equals("cancel")) {
                    i = 1;
                }
                if (i == 0) {
                    createTimer(map, pluginCallback);
                } else if (i != 1) {
                    str = new HashMap();
                    str.put("success", Boolean.valueOf(false));
                    pluginCallback.response(str);
                } else {
                    cancelTimer(map, pluginCallback);
                }
            }
        }
    }

    private void createTimer(Map map, PluginCallback pluginCallback) {
        Timer timer = new Timer();
        String str = AopConstants.TIME_KEY;
        long longValue = (map.get(str) == null ? Integer.valueOf(0) : map.get(str)).longValue();
        String str2 = "handler_key";
        String valueOf = String.valueOf(map.get(str2));
        if (((Boolean) map.get("repeat")).booleanValue() != null) {
            timer.schedule(new TimerPlugin$TimerTask(this, valueOf, true), longValue, longValue);
        } else {
            timer.schedule(new TimerPlugin$TimerTask(this, valueOf, false), longValue);
        }
        map = timerID;
        timerID = map + 1;
        Map hashMap = new HashMap();
        hashMap.put(str2, valueOf);
        hashMap.put("timer", timer);
        timerMap.put(Integer.valueOf(map), hashMap);
        hashMap = new HashMap();
        hashMap.put("id", Integer.valueOf(map));
        hashMap.put("success", Boolean.valueOf(true));
        pluginCallback.response(hashMap);
    }

    public void unload() {
        super.unload();
        for (Object obj : timerMap.keySet()) {
            ((Timer) ((Map) timerMap.get(obj)).get("timer")).cancel();
        }
        timerMap.clear();
    }

    private void cancelTimer(Map map, PluginCallback pluginCallback) {
        int intValue = ((Number) map.get("id")).intValue();
        if (timerMap.containsKey(Integer.valueOf(intValue))) {
            String str = (String) ((Map) timerMap.get(Integer.valueOf(intValue))).get("handler_key");
            ((Timer) ((Map) timerMap.get(Integer.valueOf(intValue))).get("timer")).cancel();
            HashMap hashMap = new HashMap();
            map.put("type", "invalidate");
            this.executor.executeEvent(str, hashMap, null);
        }
        map = new HashMap();
        map.put("success", Boolean.valueOf(true));
        pluginCallback.response(map);
    }
}
