package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.BackListener;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.PreviewImageParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.mh.webappStart.util.MainHandler;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.HashMap;

public class PreviewImageOnWebViewFragmentImpl extends BasePluginImpl<PreviewImageParamsBean> {
    private PreviewImageOnWebViewFragmentImpl$WebViewFragmentController webViewFragmentController;

    public void action(IWebFragmentController iWebFragmentController, PreviewImageParamsBean previewImageParamsBean, PluginCallback pluginCallback) {
        iWebFragmentController.addListener(new BackListener() {
            public boolean onBackPressed() {
                if (PreviewImageOnWebViewFragmentImpl.this.webViewFragmentController == null) {
                    return false;
                }
                PreviewImageOnWebViewFragmentImpl.this.webViewFragmentController.remove();
                PreviewImageOnWebViewFragmentImpl.this.webViewFragmentController = null;
                return true;
            }
        });
        MainHandler.getInstance().post(new PreviewImageOnWebViewFragmentImpl$2(this, iWebFragmentController, previewImageParamsBean));
        iWebFragmentController = new HashMap();
        previewImageParamsBean = Boolean.valueOf(true);
        iWebFragmentController.put("success", previewImageParamsBean);
        iWebFragmentController.put(PlayRecord.FLOW_TAG_COMPLETE, previewImageParamsBean);
        pluginCallback.response(iWebFragmentController);
    }
}
