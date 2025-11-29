package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.p262mh.webappStart.android_plugin_impl.beans.ScreenBrightnessParamsBean;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.p262mh.webappStart.util.C8245f;
import com.p262mh.webappStart.util.HandlerC8254i;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.SetScreenBrightnessImpl */
/* loaded from: classes4.dex */
public class SetScreenBrightnessImpl extends BasePluginImpl<ScreenBrightnessParamsBean> {
    public void action(final IWebFragmentController iWebFragmentController, final ScreenBrightnessParamsBean screenBrightnessParamsBean, Plugin.AbstractC5681b bVar) {
        HashMap hashMap = new HashMap();
        HandlerC8254i.m43332a().post(new Runnable() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.SetScreenBrightnessImpl.1
            @Override // java.lang.Runnable
            public void run() {
                C8245f.m43354a(iWebFragmentController.getActivity(), screenBrightnessParamsBean.getValue().floatValue());
            }
        });
        hashMap.put(C16398a.f51290X, true);
        hashMap.put("complete", true);
        bVar.response(hashMap);
    }
}
