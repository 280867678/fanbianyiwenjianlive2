package com.p262mh.webappStart.android_plugin_impl.plugins.plugin;

import com.gen.p172mh.webapps.Plugin;
import com.p262mh.webappStart.android_plugin_impl.beans.SetInnerAudioOptionParamsBean;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.inner.GetAvailableAudioSourcesImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.inner.SetInnerAudioOptionImpl;
import com.p262mh.webappStart.util.C8248g;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin.DMMediaPlugin */
/* loaded from: classes4.dex */
public class DMMediaPlugin extends BasePlugin {
    public DMMediaPlugin() {
        super("media.tools");
    }

    private void setAudioOption(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePluginImpl(SetInnerAudioOptionImpl.class).action(getWebViewFragment(), C8248g.m43343a().fromJson(str, (Class<Object>) SetInnerAudioOptionParamsBean.class), bVar);
    }

    private void getAudioSources(String str, Plugin.AbstractC5681b bVar) throws Exception {
        getBasePluginImpl(GetAvailableAudioSourcesImpl.class).action(getWebViewFragment(), str, bVar);
    }
}
