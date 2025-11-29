package com.mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.os.Build;
import android.util.Pair;
import android.view.View;
import android.view.WindowManager;
import com.gen.mh.webapps.Plugin;
import com.gen.mh.webapps.listener.IWebFragmentController;
import com.mh.webappStart.android_plugin_impl.beans.PreviewImageParamsBean;
import com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.mh.webappStart.util.MainHandler;
import com.mh.webappStart.view.CZImagePreviewOnWindow;
import java.util.HashMap;

public class PreviewImageOnWindowImpl extends BasePluginImpl<PreviewImageParamsBean> {
    private WindowManager mWindowManager;

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private Pair<WindowManager, WindowManager.LayoutParams> initWindowManager(IWebFragmentController iWebFragmentController) {
        WindowManager windowManager = (WindowManager) iWebFragmentController.getContext().getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1);
        if (Build.VERSION.SDK_INT >= 23) {
            layoutParams.type = 2038;
        } else {
            layoutParams.type = 2003;
        }
        layoutParams.format = 1;
        layoutParams.flags = 40;
        layoutParams.x = 0;
        layoutParams.y = 0;
        return new Pair<>(windowManager, layoutParams);
    }

    public void action(final IWebFragmentController iWebFragmentController, final PreviewImageParamsBean previewImageParamsBean, Plugin.PluginCallback pluginCallback) {
        MainHandler.getInstance().post(new Runnable() {
            /* class com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.PreviewImageOnWindowImpl.AnonymousClass1 */

            public void run() {
                Pair initWindowManager = PreviewImageOnWindowImpl.this.initWindowManager(iWebFragmentController);
                PreviewImageOnWindowImpl.this.mWindowManager = (WindowManager) initWindowManager.first;
                WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) initWindowManager.second;
                CZImagePreviewOnWindow cZImagePreviewOnWindow = new CZImagePreviewOnWindow(iWebFragmentController.getContext());
                PreviewImageOnWindowImpl.this.mWindowManager.addView(cZImagePreviewOnWindow, layoutParams);
                PreviewImageOnWindowImpl.this.mWindowManager.updateViewLayout(cZImagePreviewOnWindow, layoutParams);
                cZImagePreviewOnWindow.init(new WindowViewController(PreviewImageOnWindowImpl.this.mWindowManager, cZImagePreviewOnWindow), iWebFragmentController, previewImageParamsBean);
            }
        });
        HashMap hashMap = new HashMap();
        hashMap.put("success", true);
        hashMap.put("complete", true);
        pluginCallback.response(hashMap);
    }

    public static class WindowViewController {
        private WindowManager mWindowManager;
        private View view;

        public WindowViewController(WindowManager windowManager, View view2) {
            this.mWindowManager = windowManager;
            this.view = view2;
        }

        public void remove() {
            this.mWindowManager.removeView(this.view);
        }
    }
}
