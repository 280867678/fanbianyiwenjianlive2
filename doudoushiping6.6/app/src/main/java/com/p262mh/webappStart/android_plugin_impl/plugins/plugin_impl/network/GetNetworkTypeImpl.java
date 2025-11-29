package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.network;

import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.p262mh.webappStart.util.C8255j;
import com.sensorsdata.analytics.android.sdk.AopConstants;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.network.GetNetworkTypeImpl */
/* loaded from: classes4.dex */
public class GetNetworkTypeImpl extends BasePluginImpl<String> {
    public void action(IWebFragmentController iWebFragmentController, String str, Plugin.AbstractC5681b bVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(AopConstants.NETWORK_TYPE, C8255j.m43331a().toString());
        hashMap.put(C16398a.f51290X, true);
        hashMap.put("complete", true);
        bVar.response(hashMap);
    }
}
