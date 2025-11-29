package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.inner;

import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.gen.mh.webapps.utils.Logger;
import com.mh.webappStart.android_plugin_impl.beans.SetInnerAudioOptionParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.WxAPIConfig.InnerAudioOption;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;

public class SetInnerAudioOptionImpl extends BasePluginImpl<SetInnerAudioOptionParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, SetInnerAudioOptionParamsBean setInnerAudioOptionParamsBean, PluginCallback pluginCallback) throws Exception {
        Logger.e("action SetInnerAudioOptionImpl");
        InnerAudioOption.mixWithOther = setInnerAudioOptionParamsBean.isMixWithOther();
        responseSuccess(pluginCallback);
    }
}
