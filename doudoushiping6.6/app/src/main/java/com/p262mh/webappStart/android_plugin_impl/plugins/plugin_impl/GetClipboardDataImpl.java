package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.content.ClipboardManager;
import com.gen.p172mh.webapp_extensions.WebApplication;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.p262mh.webappStart.android_plugin_impl.beans.ClipboardDataParamsBean;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.GetClipboardDataImpl */
/* loaded from: classes4.dex */
public class GetClipboardDataImpl extends BasePluginImpl<ClipboardDataParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, ClipboardDataParamsBean clipboardDataParamsBean, Plugin.AbstractC5681b bVar) {
        HashMap hashMap = new HashMap();
        ClipboardManager clipboardManager = (ClipboardManager) WebApplication.getInstance().getApplication().getSystemService("clipboard");
        hashMap.put("data", clipboardManager.getText() == null ? "" : clipboardManager.getText().toString());
        hashMap.put(C16398a.f51290X, true);
        hashMap.put("complete", true);
        bVar.response(hashMap);
    }
}
