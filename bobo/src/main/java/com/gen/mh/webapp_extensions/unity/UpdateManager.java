package com.gen.mh.webapp_extensions.unity;

import com.gen.mh.webapp_extensions.AppControl;
import com.gen.mh.webapp_extensions.listener.AppControlListener;
import com.gen.mh.webapp_extensions.listener.DownloadListener;
import com.gen.mh.webapp_extensions.modules.AppInfo;
import com.gen.mh.webapps.WebViewLaunchFragment;
import com.gen.mh.webapps.listener.AppResponse;
import com.gen.mh.webapps.listener.IErrorInfo;
import com.gen.mh.webapps.listener.OnAppInfoResponse;
import com.gen.mh.webapps.unity.Function;
import com.gen.mh.webapps.unity.Unity;
import com.gen.mh.webapps.utils.Logger;
import java.util.List;

public class UpdateManager extends Unity {
    AppControl appControl;
    String appKey;
    Unity.Method applyUpdate = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.UpdateManager.AnonymousClass1 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            UpdateManager.this.getWebViewFragment().removePlugins();
            UpdateManager.this.getWebViewFragment().setServerPluginNone();
            UpdateManager.this.getWebViewFragment().addCoverView();
            UpdateManager.this.getWebViewFragment().webServerStop();
            UpdateManager.this.getWebViewFragment().setStartLoaded(false);
            UpdateManager.this.getWebViewFragment().setWorkPath(null);
            UpdateManager.this.getWebViewFragment().setDefaultsKey(null);
            UpdateManager.this.getWebViewFragment().loadApp();
            methodCallback.run("success");
        }
    };
    Unity.Method checkUpdate = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.UpdateManager.AnonymousClass3 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, final Object... objArr) {
            UpdateManager.this.getWebViewFragment().reloadAppInfo(UpdateManager.this.getWebViewFragment().getAppID(), new OnAppInfoResponse() {
                /* class com.gen.mh.webapp_extensions.unity.UpdateManager.AnonymousClass3.AnonymousClass1 */

                @Override // com.gen.mh.webapps.listener.OnAppInfoResponse
                public void onComplete(AppResponse appResponse) {
                    try {
                        Logger.i("TTT", "AppResponse:" + appResponse.toString());
                        AppInfo fromAppID = AppInfo.fromAppID(UpdateManager.this.getWebViewFragment().getAppID());
                        Logger.i("TTT", "appInfo:" + fromAppID.toString());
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

                @Override // com.gen.mh.webapps.listener.OnAppInfoResponse
                public void onFail(IErrorInfo iErrorInfo) {
                    ((Function) ((List) objArr[0]).get(0)).invoke(null, false);
                }
            });
            methodCallback.run("success");
        }
    };
    Unity.Method loadApp = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.UpdateManager.AnonymousClass4 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            UpdateManager.this.appKey = ((List) objArr[0]).get(0).toString();
            UpdateManager updateManager = UpdateManager.this;
            updateManager.appControl = new AppControl(updateManager.appKey);
            UpdateManager.this.appControl.setHandler(UpdateManager.this.getWebViewFragment().getHandler());
            UpdateManager.this.appControl.setDownloadListener(new DownloadListener() {
                /* class com.gen.mh.webapp_extensions.unity.UpdateManager.AnonymousClass4.AnonymousClass1 */

                @Override // com.gen.mh.webapp_extensions.listener.DownloadListener
                public void onDownloadFail(IErrorInfo iErrorInfo) {
                    Logger.i("onDownloadFail", iErrorInfo.toString());
                    UpdateManager.this.event("failed", null, UpdateManager.this.appKey);
                }

                @Override // com.gen.mh.webapp_extensions.listener.DownloadListener
                public void onRequestAppInfo(String str, OnAppInfoResponse onAppInfoResponse) {
                    UpdateManager.this.getWebViewFragment().requestAppInfo(str, onAppInfoResponse);
                }
            });
            UpdateManager.this.appControl.setListener(new AppControlListener() {
                /* class com.gen.mh.webapp_extensions.unity.UpdateManager.AnonymousClass4.AnonymousClass2 */

                @Override // com.gen.mh.webapp_extensions.listener.AppControlListener
                public void onStart() {
                    Logger.i("onStart");
                }

                @Override // com.gen.mh.webapp_extensions.listener.AppControlListener
                public void onReceiveInfo(AppResponse appResponse) {
                    Logger.i("onReceiveInfo");
                }

                @Override // com.gen.mh.webapp_extensions.listener.AppControlListener
                public void onProgress(long j, long j2) {
                    UpdateManager.this.event("process", null, UpdateManager.this.appKey, Float.valueOf(((float) j) / ((float) j2)));
                }

                @Override // com.gen.mh.webapp_extensions.listener.AppControlListener
                public void onReady() {
                    UpdateManager.this.event("complete", null, UpdateManager.this.appKey);
                }

                @Override // com.gen.mh.webapp_extensions.listener.AppControlListener
                public void onFail(IErrorInfo iErrorInfo) {
                    UpdateManager.this.event("failed", null, UpdateManager.this.appKey);
                }

                @Override // com.gen.mh.webapp_extensions.listener.AppControlListener
                public void onUpdate() {
                    Logger.i("onUpdate");
                }
            });
            UpdateManager.this.appControl.weakUpdate();
            methodCallback.run("success");
        }
    };
    Unity.Method onCheckForUpdate = new Unity.Method() {
        /* class com.gen.mh.webapp_extensions.unity.UpdateManager.AnonymousClass2 */

        @Override // com.gen.mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
        }
    };

    public UpdateManager() {
        registerMethod("applyUpdate", this.applyUpdate);
        registerMethod("onCheckForUpdate", this.onCheckForUpdate);
        registerMethod("checkUpdate", this.checkUpdate);
        registerMethod("loadApp", this.loadApp);
    }

    @Override // com.gen.mh.webapps.unity.Unity
    public void onHide() {
        super.onHide();
        if (this.appControl != null && WebViewLaunchFragment.currentDefaultKey.equals(this.appKey)) {
            this.appControl.cancel();
        }
    }

    @Override // com.gen.mh.webapps.unity.Unity
    public void unload() {
        super.unload();
        AppControl appControl2 = this.appControl;
        if (appControl2 != null) {
            appControl2.cancel();
        }
    }
}
