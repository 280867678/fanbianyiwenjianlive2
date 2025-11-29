package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.p262mh.webappStart.android_plugin_impl.beans.KeepScreenOnParamsBean;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.p262mh.webappStart.util.HandlerC8254i;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.SetKeepScreenOnImpl */
/* loaded from: classes4.dex */
public class SetKeepScreenOnImpl extends BasePluginImpl<KeepScreenOnParamsBean> {
    public void action(final IWebFragmentController iWebFragmentController, KeepScreenOnParamsBean keepScreenOnParamsBean, Plugin.AbstractC5681b bVar) {
        HashMap hashMap = new HashMap();
        if (keepScreenOnParamsBean.isKeepScreenOn()) {
            HandlerC8254i.m43332a().post(new Runnable() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.SetKeepScreenOnImpl.1
                @Override // java.lang.Runnable
                public void run() {
                    iWebFragmentController.getActivity().getWindow().addFlags(128);
                }
            });
            hashMap.put(C16398a.f51290X, true);
        } else {
            HandlerC8254i.m43332a().post(new Runnable() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.SetKeepScreenOnImpl.2
                @Override // java.lang.Runnable
                public void run() {
                    iWebFragmentController.getActivity().getWindow().clearFlags(128);
                }
            });
            hashMap.put(C16398a.f51290X, true);
        }
        hashMap.put("complete", true);
        bVar.response(hashMap);
    }
}
