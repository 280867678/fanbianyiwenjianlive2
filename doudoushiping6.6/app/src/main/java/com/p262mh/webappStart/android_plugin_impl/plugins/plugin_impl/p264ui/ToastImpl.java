package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.p264ui;

import android.text.TextUtils;
import com.gen.p172mh.webapps.Plugin;
import com.gen.p172mh.webapps.listener.BackListener;
import com.gen.p172mh.webapps.listener.IWebFragmentController;
import com.p262mh.webappStart.android_plugin_impl.beans.ToastParamsBean;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePairSharePluginImpl;
import com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.view.ToastView;
import com.p262mh.webappStart.util.HandlerC8254i;
import com.p262mh.webappStart.view.C8276b;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui.ToastImpl */
/* loaded from: classes4.dex */
public class ToastImpl extends BasePairSharePluginImpl {
    private C8276b webViewFragmentController;

    public void action2(IWebFragmentController iWebFragmentController, ToastParamsBean toastParamsBean, Plugin.AbstractC5681b bVar) {
    }

    public ToastImpl(Boolean bool) {
        super(bool.booleanValue());
    }

    public void baseAction(final IWebFragmentController iWebFragmentController, final ToastParamsBean toastParamsBean, Plugin.AbstractC5681b bVar) {
        if (!this.isOn) {
            hideLoadingWork();
            responseSuccess(bVar);
        } else if (TextUtils.isEmpty(toastParamsBean.getTitle())) {
            responseFailure(bVar);
        } else {
            iWebFragmentController.addListener(new BackListener() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui.ToastImpl.1
                @Override // com.gen.p172mh.webapps.listener.BackListener
                public boolean onBackPressed() {
                    if (ToastImpl.this.webViewFragmentController == null) {
                        return false;
                    }
                    ToastImpl.this.hideLoadingWork();
                    return true;
                }
            });
            HandlerC8254i.m43332a().post(new Runnable() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui.ToastImpl.2
                @Override // java.lang.Runnable
                public void run() {
                    ToastView toastView = new ToastView(iWebFragmentController.getContext());
                    iWebFragmentController.getContentView().addView(toastView);
                    ToastImpl.this.webViewFragmentController = new C8276b(iWebFragmentController, toastView);
                    toastView.init(iWebFragmentController, toastParamsBean);
                }
            });
            responseSuccess(bVar);
            HandlerC8254i.m43332a().postDelayed(new Runnable() { // from class: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.ui.ToastImpl.3
                @Override // java.lang.Runnable
                public void run() {
                    ToastImpl.this.hideLoadingWork();
                }
            }, toastParamsBean.getDuration());
        }
    }

    public void action3(IWebFragmentController iWebFragmentController, ToastParamsBean toastParamsBean, Plugin.AbstractC5681b bVar) {
        hideLoadingWork();
        baseAction(iWebFragmentController, toastParamsBean, bVar);
    }

    @Override // com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.base.BasePluginImpl
    public void action(IWebFragmentController iWebFragmentController, Object obj, Plugin.AbstractC5681b bVar) {
        action3(iWebFragmentController, obj == null ? null : (ToastParamsBean) obj, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideLoadingWork() {
        C8276b bVar = this.webViewFragmentController;
        if (bVar != null) {
            bVar.m43262a();
            this.webViewFragmentController = null;
        }
    }
}
