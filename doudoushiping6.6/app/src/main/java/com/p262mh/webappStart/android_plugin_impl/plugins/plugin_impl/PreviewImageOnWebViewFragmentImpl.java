package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl;

import android.view.View;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.BackListener;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.p262mh.webappStart.android_plugin_impl.beans.PreviewImageParamsBean;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl;
import com.p262mh.webappStart.util.HandlerC8254i;
import com.p262mh.webappStart.view.CZImagePreviewOnWebViewFragment;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.HashMap;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.PreviewImageOnWebViewFragmentImpl */
/* loaded from: classes4.dex */
public class PreviewImageOnWebViewFragmentImpl extends BasePluginImpl<PreviewImageParamsBean> {
    private WebViewFragmentController webViewFragmentController;

    public void action(final IWebFragmentController iWebFragmentController, final PreviewImageParamsBean previewImageParamsBean, Plugin.AbstractC5681b bVar) {
        iWebFragmentController.addListener(new BackListener() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.PreviewImageOnWebViewFragmentImpl.1
            @Override // com.gen.p172mh.webapps.listener.BackListener
            public boolean onBackPressed() {
                if (PreviewImageOnWebViewFragmentImpl.this.webViewFragmentController == null) {
                    return false;
                }
                PreviewImageOnWebViewFragmentImpl.this.webViewFragmentController.remove();
                PreviewImageOnWebViewFragmentImpl.this.webViewFragmentController = null;
                return true;
            }
        });
        HandlerC8254i.m43332a().post(new Runnable() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.PreviewImageOnWebViewFragmentImpl.2
            @Override // java.lang.Runnable
            public void run() {
                CZImagePreviewOnWebViewFragment cZImagePreviewOnWebViewFragment = new CZImagePreviewOnWebViewFragment(iWebFragmentController.getContext());
                iWebFragmentController.getContentView().addView(cZImagePreviewOnWebViewFragment);
                PreviewImageOnWebViewFragmentImpl.this.webViewFragmentController = new WebViewFragmentController(iWebFragmentController, cZImagePreviewOnWebViewFragment);
                cZImagePreviewOnWebViewFragment.m43300a(PreviewImageOnWebViewFragmentImpl.this.webViewFragmentController, iWebFragmentController, previewImageParamsBean);
            }
        });
        HashMap hashMap = new HashMap();
        hashMap.put(C16398a.f51290X, true);
        hashMap.put("complete", true);
        bVar.response(hashMap);
    }

    /* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.PreviewImageOnWebViewFragmentImpl$WebViewFragmentController */
    /* loaded from: classes4.dex */
    public static class WebViewFragmentController {
        private View view;
        private IWebFragmentController webViewFragment;

        public WebViewFragmentController(IWebFragmentController iWebFragmentController, View view) {
            this.webViewFragment = iWebFragmentController;
            this.view = view;
        }

        public void remove() {
            this.webViewFragment.getContentView().removeView(this.view);
        }
    }
}
