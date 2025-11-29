package com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.inner;

import com.gen.p031mh.webapps.Plugin;
import com.gen.p031mh.webapps.listener.IWebFragmentController;
import com.gen.p031mh.webapps.utils.Logger;
import com.p048mh.webappStart.android_plugin_impl.beans.SetInnerAudioOptionParamsBean;
import com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.WxAPIConfig;
import com.p048mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.inner.SetInnerAudioOptionImpl */
/* loaded from: classes8.dex */
public class SetInnerAudioOptionImpl extends BasePluginImpl<SetInnerAudioOptionParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, SetInnerAudioOptionParamsBean setInnerAudioOptionParamsBean, Plugin.PluginCallback pluginCallback) throws Exception {
        Logger.m1536e("action SetInnerAudioOptionImpl");
        WxAPIConfig.InnerAudioOption.mixWithOther = setInnerAudioOptionParamsBean.isMixWithOther();
        responseSuccess(pluginCallback);
    }
}
