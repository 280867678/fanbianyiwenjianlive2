package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.inner;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.beans.SetInnerAudioOptionParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.WxAPIConfig;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;

/* loaded from: classes8.dex */
public class SetInnerAudioOptionImpl extends BasePluginImpl<SetInnerAudioOptionParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, SetInnerAudioOptionParamsBean setInnerAudioOptionParamsBean, Plugin.PluginCallback pluginCallback) throws Exception {
        Logger.e("action SetInnerAudioOptionImpl");
        WxAPIConfig.InnerAudioOption.mixWithOther = setInnerAudioOptionParamsBean.isMixWithOther();
        responseSuccess(pluginCallback);
    }
}
