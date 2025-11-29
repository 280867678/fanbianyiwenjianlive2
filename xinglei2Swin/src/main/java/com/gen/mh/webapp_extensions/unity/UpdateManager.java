package com.gen.mh.webapp_extensions.unity;

import com.alipay.sdk.util.e;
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
import com.gen.mh.webapps.unity.Unity.Method;
import com.gen.mh.webapps.unity.Unity.MethodCallback;
import com.gen.mh.webapps.utils.Logger;
import com.seven.movie.hotfix.pack.axmleditor.utils.NodeValue.Application;
import com.shuyu.gsyvideoplayer.model.PlayRecord;
import java.util.List;

public class UpdateManager extends Unity {
    AppControl appControl;
    String appKey;
    Method applyUpdate = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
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
    Method checkUpdate = new Method() {
        public void call(MethodCallback methodCallback, final Object... objArr) {
            UpdateManager.this.getWebViewFragment().reloadAppInfo(UpdateManager.this.getWebViewFragment().getAppID(), new OnAppInfoResponse() {
                public void onComplete(AppResponse appResponse) {
                    String str = "TTT";
                    try {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("AppResponse:");
                        stringBuilder.append(appResponse.toString());
                        Logger.i(str, stringBuilder.toString());
                        AppInfo fromAppID = AppInfo.fromAppID(UpdateManager.this.getWebViewFragment().getAppID());
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("appInfo:");
                        stringBuilder2.append(fromAppID.toString());
                        Logger.i(str, stringBuilder2.toString());
                        Function function = (Function) ((List) objArr[0]).get(0);
                        if (appResponse == null) {
                            function.invoke(null, new Object[]{Boolean.valueOf(false)});
                        } else if (fromAppID.isNewVersion(appResponse.version) != null) {
                            function.invoke(null, new Object[]{Boolean.valueOf(true)});
                        } else {
                            function.invoke(null, new Object[]{Boolean.valueOf(false)});
                        }
                    } catch (AppResponse appResponse2) {
                        appResponse2.printStackTrace();
                        ((Function) ((List) objArr[0]).get(0)).invoke(null, Boolean.valueOf(false));
                    }
                }

                public void onFail(IErrorInfo iErrorInfo) {
                    ((Function) ((List) objArr[0]).get(0)).invoke(null, Boolean.valueOf(false));
                }
            });
            methodCallback.run("success");
        }
    };
    Method loadApp = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
            UpdateManager.this.appKey = ((List) objArr[0]).get(0).toString();
            objArr = UpdateManager.this;
            objArr.appControl = new AppControl(objArr.appKey);
            objArr = UpdateManager.this;
            objArr.appControl.setHandler(objArr.getWebViewFragment().getHandler());
            UpdateManager.this.appControl.setDownloadListener(new DownloadListener() {
                public void onDownloadFail(IErrorInfo iErrorInfo) {
                    Logger.i("onDownloadFail", iErrorInfo.toString());
                    UpdateManager.this.event(e.a, null, new Object[]{UpdateManager.this.appKey});
                }

                public void onRequestAppInfo(String str, OnAppInfoResponse onAppInfoResponse) {
                    UpdateManager.this.getWebViewFragment().requestAppInfo(str, onAppInfoResponse);
                }
            });
            UpdateManager.this.appControl.setListener(new AppControlListener() {
                public void onStart() {
                    Logger.i("onStart");
                }

                public void onReceiveInfo(AppResponse appResponse) {
                    Logger.i("onReceiveInfo");
                }

                public void onProgress(long j, long j2) {
                    UpdateManager.this.event(Application.process, null, new Object[]{UpdateManager.this.appKey, Float.valueOf(((float) j) / ((float) j2))});
                }

                public void onReady() {
                    UpdateManager.this.event(PlayRecord.FLOW_TAG_COMPLETE, null, new Object[]{UpdateManager.this.appKey});
                }

                public void onFail(IErrorInfo iErrorInfo) {
                    UpdateManager.this.event(e.a, null, new Object[]{UpdateManager.this.appKey});
                }

                public void onUpdate() {
                    Logger.i("onUpdate");
                }
            });
            UpdateManager.this.appControl.weakUpdate();
            methodCallback.run("success");
        }
    };
    Method onCheckForUpdate = new Method() {
        public void call(MethodCallback methodCallback, Object... objArr) {
        }
    };

    public UpdateManager() {
        registerMethod("applyUpdate", this.applyUpdate);
        registerMethod("onCheckForUpdate", this.onCheckForUpdate);
        registerMethod("checkUpdate", this.checkUpdate);
        registerMethod("loadApp", this.loadApp);
    }

    public void onHide() {
        super.onHide();
        if (this.appControl != null && WebViewLaunchFragment.currentDefaultKey.equals(this.appKey)) {
            this.appControl.cancel();
        }
    }

    public void unload() {
        super.unload();
        AppControl appControl = this.appControl;
        if (appControl != null) {
            appControl.cancel();
        }
    }
}
