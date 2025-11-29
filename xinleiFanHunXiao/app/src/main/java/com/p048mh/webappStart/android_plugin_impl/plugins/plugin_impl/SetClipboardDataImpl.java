package com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.content.ClipboardManager;
import com.gen.p031mh.webapp_extensions.WebApplication;
import com.gen.p031mh.webapps.Plugin;
import com.gen.p031mh.webapps.listener.IWebFragmentController;
import com.p048mh.webappStart.android_plugin_impl.beans.ClipboardDataParamsBean;
import com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.HashMap;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.SetClipboardDataImpl */
/* loaded from: classes8.dex */
public class SetClipboardDataImpl extends BasePluginImpl<ClipboardDataParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, ClipboardDataParamsBean clipboardDataParamsBean, Plugin.PluginCallback pluginCallback) {
        HashMap hashMap = new HashMap();
        ((ClipboardManager) WebApplication.getInstance().getApplication().getSystemService("clipboard")).setText(clipboardDataParamsBean.getData());
        hashMap.put("success", true);
        hashMap.put(PlayRecord.FLOW_TAG_COMPLETE, true);
        pluginCallback.response(hashMap);
    }
}
