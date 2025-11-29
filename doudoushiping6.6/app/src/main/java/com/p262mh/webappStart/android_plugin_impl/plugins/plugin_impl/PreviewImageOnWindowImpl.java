package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.os.Build;
import android.util.Pair;
import android.view.View;
import android.view.WindowManager;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.p262mh.webappStart.android_plugin_impl.beans.PreviewImageParamsBean;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.p262mh.webappStart.util.HandlerC8254i;
import com.p262mh.webappStart.view.CZImagePreviewOnWindow;
import com.tencent.rtmp.TXLiveConstants;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.PreviewImageOnWindowImpl */
/* loaded from: classes4.dex */
public class PreviewImageOnWindowImpl extends BasePluginImpl<PreviewImageParamsBean> {
    private WindowManager mWindowManager;

    /* JADX INFO: Access modifiers changed from: private */
    public Pair<WindowManager, WindowManager.LayoutParams> initWindowManager(IWebFragmentController iWebFragmentController) {
        WindowManager windowManager = (WindowManager) iWebFragmentController.getContext().getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1);
        if (Build.VERSION.SDK_INT >= 23) {
            layoutParams.type = 2038;
        } else {
            layoutParams.type = TXLiveConstants.PLAY_EVT_RCV_FIRST_I_FRAME;
        }
        layoutParams.format = 1;
        layoutParams.flags = 40;
        layoutParams.x = 0;
        layoutParams.y = 0;
        return new Pair<>(windowManager, layoutParams);
    }

    public void action(final IWebFragmentController iWebFragmentController, final PreviewImageParamsBean previewImageParamsBean, Plugin.AbstractC5681b bVar) {
        HandlerC8254i.m43332a().post(new Runnable() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.PreviewImageOnWindowImpl.1
            @Override // java.lang.Runnable
            public void run() {
                Pair initWindowManager = PreviewImageOnWindowImpl.this.initWindowManager(iWebFragmentController);
                PreviewImageOnWindowImpl.this.mWindowManager = (WindowManager) initWindowManager.first;
                WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) initWindowManager.second;
                CZImagePreviewOnWindow cZImagePreviewOnWindow = new CZImagePreviewOnWindow(iWebFragmentController.getContext());
                PreviewImageOnWindowImpl.this.mWindowManager.addView(cZImagePreviewOnWindow, layoutParams);
                PreviewImageOnWindowImpl.this.mWindowManager.updateViewLayout(cZImagePreviewOnWindow, layoutParams);
                cZImagePreviewOnWindow.m43286a(new WindowViewController(PreviewImageOnWindowImpl.this.mWindowManager, cZImagePreviewOnWindow), iWebFragmentController, previewImageParamsBean);
            }
        });
        HashMap hashMap = new HashMap();
        hashMap.put(C16398a.f51290X, true);
        hashMap.put("complete", true);
        bVar.response(hashMap);
    }

    /* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.PreviewImageOnWindowImpl$WindowViewController */
    /* loaded from: classes4.dex */
    public static class WindowViewController {
        private WindowManager mWindowManager;
        private View view;

        public WindowViewController(WindowManager windowManager, View view) {
            this.mWindowManager = windowManager;
            this.view = view;
        }

        public void remove() {
            this.mWindowManager.removeView(this.view);
        }
    }
}
