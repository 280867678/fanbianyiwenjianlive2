package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.p264ui;

import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.BackListener;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.p262mh.webappStart.android_plugin_impl.beans.ShowLoadingParamsBean;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.view.LoadingView;
import com.p262mh.webappStart.util.HandlerC8254i;
import com.p262mh.webappStart.view.C8276b;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui.LoadingImpl */
/* loaded from: classes4.dex */
public class LoadingImpl extends BasePairSharePluginImpl {
    private C8276b webViewFragmentController;

    public LoadingImpl(Boolean bool) {
        super(bool.booleanValue());
    }

    public void baseAction(final IWebFragmentController iWebFragmentController, final Object obj, Plugin.AbstractC5681b bVar) {
        if (this.isOn) {
            iWebFragmentController.addListener(new BackListener() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui.LoadingImpl.1
                @Override // com.gen.p172mh.webapps.listener.BackListener
                public boolean onBackPressed() {
                    if (LoadingImpl.this.webViewFragmentController == null) {
                        return false;
                    }
                    LoadingImpl.this.hideLoadingWork();
                    return true;
                }
            });
            HandlerC8254i.m43332a().post(new Runnable() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui.LoadingImpl.2
                @Override // java.lang.Runnable
                public void run() {
                    LoadingView loadingView = new LoadingView(iWebFragmentController.getContext());
                    iWebFragmentController.getContentView().addView(loadingView);
                    LoadingImpl.this.webViewFragmentController = new C8276b(iWebFragmentController, loadingView);
                    loadingView.init((ShowLoadingParamsBean) obj);
                }
            });
            responseSuccess(bVar);
            return;
        }
        hideLoadingWork();
        responseSuccess(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideLoadingWork() {
        C8276b bVar = this.webViewFragmentController;
        if (bVar != null) {
            bVar.m43262a();
            this.webViewFragmentController = null;
        }
    }

    public void action3(IWebFragmentController iWebFragmentController, ShowLoadingParamsBean showLoadingParamsBean, Plugin.AbstractC5681b bVar) {
        hideLoadingWork();
        baseAction(iWebFragmentController, showLoadingParamsBean, bVar);
    }

    @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl
    public void action(IWebFragmentController iWebFragmentController, Object obj, Plugin.AbstractC5681b bVar) {
        action3(iWebFragmentController, obj == null ? null : (ShowLoadingParamsBean) obj, bVar);
    }
}
