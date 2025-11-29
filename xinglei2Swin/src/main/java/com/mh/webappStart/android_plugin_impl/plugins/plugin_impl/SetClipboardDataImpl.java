package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.content.ClipboardManager;
import com.gen.mh.webapp_extensions.WebApplication;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.ClipboardDataParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.HashMap;

public class SetClipboardDataImpl extends BasePluginImpl<ClipboardDataParamsBean> {
    public void action(IWebFragmentController iWebFragmentController, ClipboardDataParamsBean clipboardDataParamsBean, PluginCallback pluginCallback) {
        iWebFragmentController = new HashMap();
        ((ClipboardManager) WebApplication.getInstance().getApplication().getSystemService("clipboard")).setText(clipboardDataParamsBean.getData());
        clipboardDataParamsBean = Boolean.valueOf(true);
        iWebFragmentController.put("success", clipboardDataParamsBean);
        iWebFragmentController.put(PlayRecord.FLOW_TAG_COMPLETE, clipboardDataParamsBean);
        pluginCallback.response(iWebFragmentController);
    }
}
