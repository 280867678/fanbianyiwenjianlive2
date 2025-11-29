package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base;

import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl */
/* loaded from: classes4.dex */
public abstract class BasePluginImpl<T> {
    protected final String TAG = getClass().getSimpleName();
    protected Plugin.AbstractC5680a executor;

    public abstract void action(IWebFragmentController iWebFragmentController, T t, Plugin.AbstractC5681b bVar) throws Exception;

    public void setExecutor(Plugin.AbstractC5680a aVar) {
        this.executor = aVar;
    }

    public void responseSuccess(Plugin.AbstractC5681b bVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(C16398a.f51290X, true);
        hashMap.put("complete", true);
        bVar.response(hashMap);
    }

    public void responseSuccess(Plugin.AbstractC5681b bVar, Map map) {
        map.put(C16398a.f51290X, true);
        map.put("complete", true);
        bVar.response(map);
    }

    public void responseFailure(Plugin.AbstractC5681b bVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(C16398a.f51290X, false);
        hashMap.put("complete", true);
        bVar.response(hashMap);
    }

    public void responseFailure(Plugin.AbstractC5681b bVar, Map map) {
        map.clear();
        map.put(C16398a.f51290X, false);
        map.put("complete", true);
        bVar.response(map);
    }
}
