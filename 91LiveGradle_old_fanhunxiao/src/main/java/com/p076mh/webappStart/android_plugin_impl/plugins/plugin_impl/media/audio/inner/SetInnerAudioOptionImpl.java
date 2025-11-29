package com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.inner;

import com.gen.p060mh.webapps.Plugin;
import com.gen.p060mh.webapps.listener.IWebFragmentController;
import com.gen.p060mh.webapps.utils.Logger;
import com.p076mh.webappStart.android_plugin_impl.beans.SetInnerAudioOptionParamsBean;
import com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.WxAPIConfig;
import com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.inner.SetInnerAudioOptionImpl */
public class SetInnerAudioOptionImpl extends BasePluginImpl<SetInnerAudioOptionParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, SetInnerAudioOptionParamsBean setInnerAudioOptionParamsBean, Plugin.PluginCallback pluginCallback) throws Exception {
        Logger.m1709e("action SetInnerAudioOptionImpl");
        WxAPIConfig.InnerAudioOption.mixWithOther = setInnerAudioOptionParamsBean.isMixWithOther();
        responseSuccess(pluginCallback);
    }
}
