package com.one.tomato.thirdpart.webapp;

import com.gen.p060mh.webapps.Plugin;
import com.google.gson.Gson;
import com.one.tomato.p083ui.recharge.RechargeExGameActivity;
import com.one.tomato.utils.LogUtil;
import java.util.HashMap;
import java.util.Map;

public class AppToolsPlugin extends Plugin {
    protected AppToolsPlugin() {
        super("appTools");
    }

    @Override // com.gen.p060mh.webapps.Plugin
    public void process(String str, Plugin.PluginCallback pluginCallback) {
        LogUtil.m2060i("小程序js传递过来的数据 ： " + str);
        Map map = (Map) new Gson().fromJson(str, Map.class);
        HashMap hashMap = new HashMap();
        if (map == null || map.get("page") == null) {
            hashMap.put("success", false);
            pluginCallback.response(hashMap);
            return;
        }
        if (map.get("page").equals("exchange")) {
            RechargeExGameActivity.Companion.startActivity(getWebViewFragment().getActivity());
        } else if (map.get("page").equals("paylive")) {
            RechargeExGameActivity.Companion.startActivity(getWebViewFragment().getActivity());
        }
        hashMap.put("success", true);
        pluginCallback.response(hashMap);
    }
}
