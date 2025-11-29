package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.inner;

import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.gen.p172mh.webapps.utils.Logger;
import com.p262mh.webappStart.android_plugin_impl.beans.SetInnerAudioOptionParamsBean;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.WxAPIConfig;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.inner.SetInnerAudioOptionImpl */
/* loaded from: classes4.dex */
public class SetInnerAudioOptionImpl extends BasePluginImpl<SetInnerAudioOptionParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, SetInnerAudioOptionParamsBean setInnerAudioOptionParamsBean, Plugin.AbstractC5681b bVar) throws Exception {
        Logger.m51443e("action SetInnerAudioOptionImpl");
        WxAPIConfig.InnerAudioOption.mixWithOther = setInnerAudioOptionParamsBean.isMixWithOther();
        responseSuccess(bVar);
    }
}
