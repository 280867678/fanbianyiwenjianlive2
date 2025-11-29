package com.gen.p172mh.webapp_extensions.unity;

import com.alipay.sdk.util.C2789f;
import com.gen.p172mh.webapp_extensions.C5208a;
import com.gen.p172mh.webapp_extensions.listener.AppControlListener;
import com.gen.p172mh.webapp_extensions.listener.DownloadListener;
import com.gen.p172mh.webapp_extensions.modules.AppInfo;
import com.gen.p172mh.webapps.WebViewLaunchFragment;
import com.gen.p172mh.webapps.listener.AppResponse;
import com.gen.p172mh.webapps.listener.IErrorInfo;
import com.gen.p172mh.webapps.listener.OnAppInfoResponse;
import com.gen.p172mh.webapps.unity.Function;
import com.gen.p172mh.webapps.unity.Unity;
import com.gen.p172mh.webapps.utils.Logger;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.unity.UpdateManager */
/* loaded from: classes4.dex */
public class UpdateManager extends Unity {
    C5208a appControl;
    String appKey;
    Unity.Method applyUpdate = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.UpdateManager.1
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            UpdateManager.this.getWebViewFragment().removePlugins();
            UpdateManager.this.getWebViewFragment().setServerPluginNone();
            UpdateManager.this.getWebViewFragment().addCoverView();
            UpdateManager.this.getWebViewFragment().webServerStop();
            UpdateManager.this.getWebViewFragment().setStartLoaded(false);
            UpdateManager.this.getWebViewFragment().setWorkPath(null);
            UpdateManager.this.getWebViewFragment().setDefaultsKey(null);
            UpdateManager.this.getWebViewFragment().loadApp();
            methodCallback.run(C16398a.f51290X);
        }
    };
    Unity.Method onCheckForUpdate = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.UpdateManager.2
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
        }
    };
    Unity.Method checkUpdate = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.UpdateManager.3
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, final Object... objArr) {
            UpdateManager.this.getWebViewFragment().reloadAppInfo(UpdateManager.this.getWebViewFragment().getAppID(), new OnAppInfoResponse() { // from class: com.gen.mh.webapp_extensions.unity.UpdateManager.3.1
                @Override // com.gen.p172mh.webapps.listener.OnAppInfoResponse
                public void onComplete(AppResponse appResponse) {
                    try {
                        Logger.m51440i("TTT", "AppResponse:" + appResponse.toString());
                        AppInfo fromAppID = AppInfo.fromAppID(UpdateManager.this.getWebViewFragment().getAppID());
                        Logger.m51440i("TTT", "appInfo:" + fromAppID.toString());
                        Function function = (Function) ((List) objArr[0]).get(0);
                        if (appResponse == null) {
                            function.invoke(null, false);
                        } else if (fromAppID.isNewVersion(appResponse.version)) {
                            function.invoke(null, true);
                        } else {
                            function.invoke(null, false);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        ((Function) ((List) objArr[0]).get(0)).invoke(null, false);
                    }
                }

                @Override // com.gen.p172mh.webapps.listener.OnAppInfoResponse
                public void onFail(IErrorInfo iErrorInfo) {
                    ((Function) ((List) objArr[0]).get(0)).invoke(null, false);
                }
            });
            methodCallback.run(C16398a.f51290X);
        }
    };
    Unity.Method loadApp = new Unity.Method() { // from class: com.gen.mh.webapp_extensions.unity.UpdateManager.4
        @Override // com.gen.p172mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            UpdateManager.this.appKey = ((List) objArr[0]).get(0).toString();
            UpdateManager updateManager = UpdateManager.this;
            updateManager.appControl = new C5208a(updateManager.appKey);
            UpdateManager.this.appControl.m52351a(UpdateManager.this.getWebViewFragment().getHandler());
            UpdateManager.this.appControl.m52347a(new DownloadListener() { // from class: com.gen.mh.webapp_extensions.unity.UpdateManager.4.1
                @Override // com.gen.p172mh.webapp_extensions.listener.DownloadListener
                public void onDownloadFail(IErrorInfo iErrorInfo) {
                    Logger.m51440i("onDownloadFail", iErrorInfo.toString());
                    UpdateManager.this.event(C2789f.f5748a, null, UpdateManager.this.appKey);
                }

                @Override // com.gen.p172mh.webapp_extensions.listener.DownloadListener
                public void onRequestAppInfo(String str, OnAppInfoResponse onAppInfoResponse) {
                    UpdateManager.this.getWebViewFragment().requestAppInfo(str, onAppInfoResponse);
                }
            });
            UpdateManager.this.appControl.m52348a(new AppControlListener() { // from class: com.gen.mh.webapp_extensions.unity.UpdateManager.4.2
                @Override // com.gen.p172mh.webapp_extensions.listener.AppControlListener
                public void onStart() {
                    Logger.m51441i("onStart");
                }

                @Override // com.gen.p172mh.webapp_extensions.listener.AppControlListener
                public void onReceiveInfo(AppResponse appResponse) {
                    Logger.m51441i("onReceiveInfo");
                }

                @Override // com.gen.p172mh.webapp_extensions.listener.AppControlListener
                public void onProgress(long j, long j2) {
                    UpdateManager.this.event("process", null, UpdateManager.this.appKey, Float.valueOf(((float) j) / ((float) j2)));
                }

                @Override // com.gen.p172mh.webapp_extensions.listener.AppControlListener
                public void onReady() {
                    UpdateManager.this.event("complete", null, UpdateManager.this.appKey);
                }

                @Override // com.gen.p172mh.webapp_extensions.listener.AppControlListener
                public void onFail(IErrorInfo iErrorInfo) {
                    UpdateManager.this.event(C2789f.f5748a, null, UpdateManager.this.appKey);
                }

                @Override // com.gen.p172mh.webapp_extensions.listener.AppControlListener
                public void onUpdate() {
                    Logger.m51441i("onUpdate");
                }
            });
            UpdateManager.this.appControl.m52331e();
            methodCallback.run(C16398a.f51290X);
        }
    };

    public UpdateManager() {
        registerMethod("applyUpdate", this.applyUpdate);
        registerMethod("onCheckForUpdate", this.onCheckForUpdate);
        registerMethod("checkUpdate", this.checkUpdate);
        registerMethod("loadApp", this.loadApp);
    }

    @Override // com.gen.p172mh.webapps.unity.Unity
    public void onHide() {
        super.onHide();
        if (this.appControl != null && WebViewLaunchFragment.currentDefaultKey.equals(this.appKey)) {
            this.appControl.m52325i();
        }
    }

    @Override // com.gen.p172mh.webapps.unity.Unity
    public void unload() {
        super.unload();
        C5208a aVar = this.appControl;
        if (aVar != null) {
            aVar.m52325i();
        }
    }
}
