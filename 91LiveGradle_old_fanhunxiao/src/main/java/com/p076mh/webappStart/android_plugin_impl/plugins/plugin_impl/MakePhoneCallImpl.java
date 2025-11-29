package com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.content.Intent;
import android.net.Uri;
import com.gen.p060mh.webapps.Plugin;
import com.gen.p060mh.webapps.listener.IWebFragmentController;
import com.p076mh.webappStart.android_plugin_impl.beans.MakePhoneCallParamsBean;
import com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.p076mh.webappStart.util.MainHandler;
import com.tencent.smtt.sdk.WebView;
import java.util.HashMap;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.MakePhoneCallImpl */
public class MakePhoneCallImpl extends BasePluginImpl<MakePhoneCallParamsBean> {
    public void action(final IWebFragmentController iWebFragmentController, final MakePhoneCallParamsBean makePhoneCallParamsBean, Plugin.PluginCallback pluginCallback) {
        MainHandler.getInstance().post(new Runnable() {
            /* class com.p076mh.webappStart.android_plugin_impl.plugins.plugin_impl.MakePhoneCallImpl.RunnableC22671 */

            public void run() {
                try {
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.CALL");
                    intent.setData(Uri.parse(WebView.SCHEME_TEL + makePhoneCallParamsBean.getPhoneNumber()));
                    iWebFragmentController.getActivity().startActivity(intent);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        HashMap hashMap = new HashMap();
        hashMap.put("success", true);
        hashMap.put("complete", true);
        pluginCallback.response(hashMap);
    }
}
