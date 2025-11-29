package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.KeepScreenOnParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.mh.webappStart.util.MainHandler;
import java.util.HashMap;

public class SetKeepScreenOnImpl extends BasePluginImpl<KeepScreenOnParamsBean> {
    public void action(final IWebFragmentController iWebFragmentController, KeepScreenOnParamsBean keepScreenOnParamsBean, Plugin.PluginCallback pluginCallback) {
        HashMap hashMap = new HashMap();
        if (keepScreenOnParamsBean.isKeepScreenOn()) {
            MainHandler.getInstance().post(new Runnable() {
                /* class com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.SetKeepScreenOnImpl.AnonymousClass1 */

                public void run() {
                    iWebFragmentController.getActivity().getWindow().addFlags(128);
                }
            });
            hashMap.put("success", true);
        } else {
            MainHandler.getInstance().post(new Runnable() {
                /* class com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.SetKeepScreenOnImpl.AnonymousClass2 */

                public void run() {
                    iWebFragmentController.getActivity().getWindow().clearFlags(128);
                }
            });
            hashMap.put("success", true);
        }
        hashMap.put("complete", true);
        pluginCallback.response(hashMap);
    }
}
