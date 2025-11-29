package com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import com.gen.p060mh.webapps.Plugin;
import com.gen.p060mh.webapps.listener.IWebFragmentController;
import com.p076mh.webappStart.android_plugin_impl.beans.KeepScreenOnParamsBean;
import com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.p076mh.webappStart.util.MainHandler;
import java.util.HashMap;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.SetKeepScreenOnImpl */
public class SetKeepScreenOnImpl extends BasePluginImpl<KeepScreenOnParamsBean> {
    public void action(final IWebFragmentController iWebFragmentController, final KeepScreenOnParamsBean keepScreenOnParamsBean, Plugin.PluginCallback pluginCallback) {
        MainHandler.getInstance().post(new Runnable() {
            /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.SetKeepScreenOnImpl.RunnableC22751 */

            public void run() {
                IWebFragmentController iWebFragmentController = iWebFragmentController;
                if (iWebFragmentController != null && iWebFragmentController.getActivity() != null && iWebFragmentController.getActivity().getWindow() != null) {
                    if (keepScreenOnParamsBean.isKeepScreenOn()) {
                        iWebFragmentController.getActivity().getWindow().addFlags(128);
                    } else {
                        iWebFragmentController.getActivity().getWindow().clearFlags(128);
                    }
                }
            }
        });
        HashMap hashMap = new HashMap();
        hashMap.put("success", true);
        hashMap.put("complete", true);
        pluginCallback.response(hashMap);
    }
}
