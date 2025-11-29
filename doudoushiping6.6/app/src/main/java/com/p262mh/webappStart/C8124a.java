package com.p262mh.webappStart;

import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.utils.Logger;
import com.p262mh.webappStart.android_plugin_impl.beans.ShowLoadingParamsBean;
import com.p262mh.webappStart.android_plugin_impl.beans.base.BasePluginParamsBean;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.p264ui.LoadingImpl;
import com.p262mh.webappStart.util.C8248g;

/* renamed from: com.mh.webappStart.a */
/* loaded from: classes4.dex */
public class C8124a extends Plugin {

    /* renamed from: a */
    private LoadingImpl f26418a;

    public C8124a() {
        super("demo");
    }

    @Override // com.gen.p172mh.webapps.Plugin
    public void process(String str, Plugin.AbstractC5681b bVar) {
        Logger.m51440i("MyPlugin", "process: " + str);
        String call = ((BasePluginParamsBean) C8248g.m43343a().fromJson(str, (Class<Object>) BasePluginParamsBean.class)).getCall();
        if ("test1".equals(call)) {
            m43422b(bVar);
        } else if ("test2".equals(call)) {
            m43423a(bVar);
        }
    }

    /* renamed from: a */
    private void m43423a(Plugin.AbstractC5681b bVar) {
        m43420d(bVar);
    }

    /* renamed from: b */
    private void m43422b(Plugin.AbstractC5681b bVar) {
        m43421c(bVar);
    }

    /* renamed from: c */
    private void m43421c(Plugin.AbstractC5681b bVar) {
        ShowLoadingParamsBean showLoadingParamsBean = new ShowLoadingParamsBean();
        showLoadingParamsBean.setTitle("万达附近啊");
        this.f26418a = new LoadingImpl(true);
        this.f26418a.action(getWebViewFragment(), showLoadingParamsBean, bVar);
    }

    /* renamed from: d */
    private void m43420d(Plugin.AbstractC5681b bVar) {
        LoadingImpl loadingImpl = this.f26418a;
        if (loadingImpl != null) {
            loadingImpl.setOn(false);
            this.f26418a.action(getWebViewFragment(), null, bVar);
        }
    }
}
