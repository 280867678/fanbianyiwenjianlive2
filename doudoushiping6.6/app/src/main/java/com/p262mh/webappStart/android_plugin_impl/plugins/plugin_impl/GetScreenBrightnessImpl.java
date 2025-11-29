package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.p262mh.webappStart.android_plugin_impl.beans.ScreenBrightnessParamsBean;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.p262mh.webappStart.util.C8245f;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.GetScreenBrightnessImpl */
/* loaded from: classes4.dex */
public class GetScreenBrightnessImpl extends BasePluginImpl<ScreenBrightnessParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, ScreenBrightnessParamsBean screenBrightnessParamsBean, Plugin.AbstractC5681b bVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("value", Float.valueOf(C8245f.m43355a(iWebFragmentController.getActivity())));
        hashMap.put(C16398a.f51290X, true);
        bVar.response(hashMap);
    }
}
