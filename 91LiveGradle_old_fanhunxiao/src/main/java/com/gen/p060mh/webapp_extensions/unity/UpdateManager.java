package com.gen.p060mh.webapp_extensions.unity;

import com.gen.p060mh.webapp_extensions.AppControl;
import com.gen.p060mh.webapp_extensions.listener.AppControlListener;
import com.gen.p060mh.webapp_extensions.listener.DownloadListener;
import com.gen.p060mh.webapp_extensions.modules.AppInfo;
import com.gen.p060mh.webapps.WebViewLaunchFragment;
import com.gen.p060mh.webapps.listener.AppResponse;
import com.gen.p060mh.webapps.listener.IErrorInfo;
import com.gen.p060mh.webapps.listener.OnAppInfoResponse;
import com.gen.p060mh.webapps.unity.Function;
import com.gen.p060mh.webapps.unity.Unity;
import com.gen.p060mh.webapps.utils.Logger;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.unity.UpdateManager */
public class UpdateManager extends Unity {
    AppControl appControl;
    String appKey;
    Unity.Method applyUpdate = new Unity.Method() {
        /* class com.gen.p060mh.webapp_extensions.unity.UpdateManager.C15981 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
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
        /* class com.gen.p060mh.webapp_extensions.unity.UpdateManager.C16003 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, final Object... objArr) {
            UpdateManager.this.getWebViewFragment().reloadAppInfo(UpdateManager.this.getWebViewFragment().getAppID(), new OnAppInfoResponse() {
                /* class com.gen.p060mh.webapp_extensions.unity.UpdateManager.C16003.C16011 */

                @Override // com.gen.p060mh.webapps.listener.OnAppInfoResponse
                public void onComplete(AppResponse appResponse) {
                    try {
                        Logger.m1712i("TTT", "AppResponse:" + appResponse.toString());
                        AppInfo fromAppID = AppInfo.fromAppID(UpdateManager.this.getWebViewFragment().getAppID());
                        Logger.m1712i("TTT", "appInfo:" + fromAppID.toString());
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

                @Override // com.gen.p060mh.webapps.listener.OnAppInfoResponse
                public void onFail(IErrorInfo iErrorInfo) {
                    ((Function) ((List) objArr[0]).get(0)).invoke(null, false);
                }
            });
            methodCallback.run("success");
        }
    };
    Unity.Method loadApp = new Unity.Method() {
        /* class com.gen.p060mh.webapp_extensions.unity.UpdateManager.C16024 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
            UpdateManager.this.appKey = ((List) objArr[0]).get(0).toString();
            UpdateManager updateManager = UpdateManager.this;
            updateManager.appControl = new AppControl(updateManager.appKey);
            UpdateManager updateManager2 = UpdateManager.this;
            updateManager2.appControl.setHandler(updateManager2.getWebViewFragment().getHandler());
            UpdateManager.this.appControl.setDownloadListener(new DownloadListener() {
                /* class com.gen.p060mh.webapp_extensions.unity.UpdateManager.C16024.C16031 */

                @Override // com.gen.p060mh.webapp_extensions.listener.DownloadListener
                public void onDownloadFail(IErrorInfo iErrorInfo) {
                    Logger.m1712i("onDownloadFail", iErrorInfo.toString());
                    UpdateManager updateManager = UpdateManager.this;
                    updateManager.event("failed", null, updateManager.appKey);
                }

                @Override // com.gen.p060mh.webapp_extensions.listener.DownloadListener
                public void onRequestAppInfo(String str, OnAppInfoResponse onAppInfoResponse) {
                    UpdateManager.this.getWebViewFragment().requestAppInfo(str, onAppInfoResponse);
                }
            });
            UpdateManager.this.appControl.setListener(new AppControlListener() {
                /* class com.gen.p060mh.webapp_extensions.unity.UpdateManager.C16024.C16042 */

                @Override // com.gen.p060mh.webapp_extensions.listener.AppControlListener
                public void onStart() {
                    Logger.m1711i("onStart");
                }

                @Override // com.gen.p060mh.webapp_extensions.listener.AppControlListener
                public void onReceiveInfo(AppResponse appResponse) {
                    Logger.m1711i("onReceiveInfo");
                }

                @Override // com.gen.p060mh.webapp_extensions.listener.AppControlListener
                public void onProgress(long j, long j2) {
                    UpdateManager updateManager = UpdateManager.this;
                    updateManager.event("process", null, updateManager.appKey, Float.valueOf(((float) j) / ((float) j2)));
                }

                @Override // com.gen.p060mh.webapp_extensions.listener.AppControlListener
                public void onReady() {
                    UpdateManager updateManager = UpdateManager.this;
                    updateManager.event("complete", null, updateManager.appKey);
                }

                @Override // com.gen.p060mh.webapp_extensions.listener.AppControlListener
                public void onFail(IErrorInfo iErrorInfo) {
                    UpdateManager updateManager = UpdateManager.this;
                    updateManager.event("failed", null, updateManager.appKey);
                }

                @Override // com.gen.p060mh.webapp_extensions.listener.AppControlListener
                public void onUpdate() {
                    Logger.m1711i("onUpdate");
                }
            });
            UpdateManager.this.appControl.weakUpdate();
            methodCallback.run("success");
        }
    };
    Unity.Method onCheckForUpdate = new Unity.Method(this) {
        /* class com.gen.p060mh.webapp_extensions.unity.UpdateManager.C15992 */

        @Override // com.gen.p060mh.webapps.unity.Unity.Method
        public void call(Unity.MethodCallback methodCallback, Object... objArr) {
        }
    };

    public UpdateManager() {
        registerMethod("applyUpdate", this.applyUpdate);
        registerMethod("onCheckForUpdate", this.onCheckForUpdate);
        registerMethod("checkUpdate", this.checkUpdate);
        registerMethod("loadApp", this.loadApp);
    }

    @Override // com.gen.p060mh.webapps.unity.Unity
    public void onHide() {
        super.onHide();
        if (this.appControl != null && WebViewLaunchFragment.currentDefaultKey.equals(this.appKey)) {
            this.appControl.cancel();
        }
    }

    @Override // com.gen.p060mh.webapps.unity.Unity
    public void unload() {
        super.unload();
        AppControl appControl2 = this.appControl;
        if (appControl2 != null) {
            appControl2.cancel();
        }
    }
}
