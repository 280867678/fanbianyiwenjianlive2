package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.os.Build.VERSION;
import android.util.Pair;
import android.view.WindowManager;
import android.view.WindowManager.LayoutParams;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.PreviewImageParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.mh.webappStart.util.MainHandler;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.HashMap;

public class PreviewImageOnWindowImpl extends BasePluginImpl<PreviewImageParamsBean> {
    private WindowManager mWindowManager;

    private Pair<WindowManager, LayoutParams> initWindowManager(IWebFragmentController iWebFragmentController) {
        WindowManager windowManager = (WindowManager) iWebFragmentController.getContext().getSystemService("window");
        LayoutParams layoutParams = new LayoutParams(-1, -1);
        if (VERSION.SDK_INT >= 23) {
            layoutParams.type = 2038;
        } else {
            layoutParams.type = 2003;
        }
        layoutParams.format = 1;
        layoutParams.flags = 40;
        layoutParams.x = 0;
        layoutParams.y = 0;
        return new Pair(windowManager, layoutParams);
    }

    public void action(IWebFragmentController iWebFragmentController, PreviewImageParamsBean previewImageParamsBean, PluginCallback pluginCallback) {
        MainHandler.getInstance().post(new PreviewImageOnWindowImpl$1(this, iWebFragmentController, previewImageParamsBean));
        iWebFragmentController = new HashMap();
        previewImageParamsBean = Boolean.valueOf(true);
        iWebFragmentController.put("success", previewImageParamsBean);
        iWebFragmentController.put(PlayRecord.FLOW_TAG_COMPLETE, previewImageParamsBean);
        pluginCallback.response(iWebFragmentController);
    }
}
