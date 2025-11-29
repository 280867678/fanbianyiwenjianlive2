package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.content.Intent;
import android.net.Uri;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.p262mh.webappStart.android_plugin_impl.beans.MakePhoneCallParamsBean;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.p262mh.webappStart.util.HandlerC8254i;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.MakePhoneCallImpl */
/* loaded from: classes4.dex */
public class MakePhoneCallImpl extends BasePluginImpl<MakePhoneCallParamsBean> {
    public void action(final IWebFragmentController iWebFragmentController, final MakePhoneCallParamsBean makePhoneCallParamsBean, Plugin.AbstractC5681b bVar) {
        HandlerC8254i.m43332a().post(new Runnable() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.MakePhoneCallImpl.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.CALL");
                    intent.setData(Uri.parse("tel:" + makePhoneCallParamsBean.getPhoneNumber()));
                    iWebFragmentController.getActivity().startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        HashMap hashMap = new HashMap();
        hashMap.put(C16398a.f51290X, true);
        hashMap.put("complete", true);
        bVar.response(hashMap);
    }
}
