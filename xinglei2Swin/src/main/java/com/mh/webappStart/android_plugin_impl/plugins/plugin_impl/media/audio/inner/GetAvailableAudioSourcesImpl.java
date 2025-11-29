package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.media.audio.inner;

import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import java.util.ArrayList;
import java.util.HashMap;
import kotlinx.coroutines.DebugKt;

public class GetAvailableAudioSourcesImpl extends BasePluginImpl<String> {
    public void action(IWebFragmentController iWebFragmentController, String str, PluginCallback pluginCallback) throws Exception {
        iWebFragmentController = new HashMap();
        str = new ArrayList();
        str.add(DebugKt.DEBUG_PROPERTY_VALUE_AUTO);
        str.add("mic");
        str.add("camcorder");
        str.add("voice_recognition");
        str.add("voice_communication");
        str.add("unprocessed");
        iWebFragmentController.put("audioSources", str);
        responseSuccess(pluginCallback, iWebFragmentController);
    }
}
