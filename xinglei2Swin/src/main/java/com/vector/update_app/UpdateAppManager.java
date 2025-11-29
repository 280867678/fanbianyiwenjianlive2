package com.vector.update_app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Environment;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.vector.update_app.HttpManager.Callback;
import com.vector.update_app.listener.ExceptionHandler;
import com.vector.update_app.listener.ExceptionHandlerHelper;
import com.vector.update_app.listener.IUpdateDialogFragmentListener;
import com.vector.update_app.service.DownloadService;
import com.vector.update_app.service.DownloadService.DownloadBinder;
import com.vector.update_app.service.DownloadService.DownloadCallback;
import com.vector.update_app.utils.AppUpdateUtils;
import java.util.HashMap;
import java.util.Map;

public class UpdateAppManager {
    static final String INTENT_KEY = "update_dialog_values";
    private static final String TAG = "UpdateAppManager";
    static final String THEME_KEY = "theme_color";
    static final String TOP_IMAGE_KEY = "top_resId";
    private static final String UPDATE_APP_KEY = "UPDATE_APP_KEY";
    private boolean isPost;
    private Activity mActivity;
    private String mAppKey;
    private boolean mDismissNotificationProgress;
    private boolean mHideDialog;
    private HttpManager mHttpManager;
    private boolean mIgnoreDefParams;
    private boolean mOnlyWifi;
    private Map<String, String> mParams;
    private boolean mShowIgnoreVersion;
    private String mTargetPath;
    private int mThemeColor;
    @DrawableRes
    private int mTopPic;
    private UpdateAppBean mUpdateApp;
    private IUpdateDialogFragmentListener mUpdateDialogFragmentListener;
    private String mUpdateUrl;

    public static class Builder {
        private boolean dismissNotificationProgress;
        private boolean isPost;
        private Activity mActivity;
        private String mAppKey;
        private boolean mHideDialog = false;
        private HttpManager mHttpManager;
        private boolean mIgnoreDefParams = false;
        private boolean mOnlyWifi;
        private boolean mShowIgnoreVersion;
        private String mTargetPath;
        private int mThemeColor = 0;
        @DrawableRes
        private int mTopPic = 0;
        private IUpdateDialogFragmentListener mUpdateDialogFragmentListener;
        private String mUpdateUrl;
        private Map<String, String> params;

        public Map<String, String> getParams() {
            return this.params;
        }

        public Builder setParams(Map<String, String> map) {
            this.params = map;
            return this;
        }

        public boolean isIgnoreDefParams() {
            return this.mIgnoreDefParams;
        }

        public Builder setIgnoreDefParams(boolean z) {
            this.mIgnoreDefParams = z;
            return this;
        }

        public boolean isPost() {
            return this.isPost;
        }

        public Builder setPost(boolean z) {
            this.isPost = z;
            return this;
        }

        public String getTargetPath() {
            return this.mTargetPath;
        }

        public Builder setTargetPath(String str) {
            this.mTargetPath = str;
            return this;
        }

        public String getAppKey() {
            return this.mAppKey;
        }

        public Builder setAppKey(String str) {
            this.mAppKey = str;
            return this;
        }

        public Activity getActivity() {
            return this.mActivity;
        }

        public Builder setActivity(Activity activity) {
            this.mActivity = activity;
            return this;
        }

        public HttpManager getHttpManager() {
            return this.mHttpManager;
        }

        public Builder setHttpManager(HttpManager httpManager) {
            this.mHttpManager = httpManager;
            return this;
        }

        public String getUpdateUrl() {
            return this.mUpdateUrl;
        }

        public Builder setUpdateUrl(String str) {
            this.mUpdateUrl = str;
            return this;
        }

        public int getThemeColor() {
            return this.mThemeColor;
        }

        public Builder setThemeColor(int i) {
            this.mThemeColor = i;
            return this;
        }

        public int getTopPic() {
            return this.mTopPic;
        }

        public Builder setTopPic(int i) {
            this.mTopPic = i;
            return this;
        }

        public IUpdateDialogFragmentListener getUpdateDialogFragmentListener() {
            return this.mUpdateDialogFragmentListener;
        }

        public Builder setUpdateDialogFragmentListener(IUpdateDialogFragmentListener iUpdateDialogFragmentListener) {
            this.mUpdateDialogFragmentListener = iUpdateDialogFragmentListener;
            return this;
        }

        public UpdateAppManager build() {
            if (getActivity() == null || getHttpManager() == null || TextUtils.isEmpty(getUpdateUrl())) {
                throw new NullPointerException("必要参数不能为空");
            }
            if (TextUtils.isEmpty(getTargetPath())) {
                String absolutePath;
                if (!Environment.getExternalStorageState().equals("mounted")) {
                    if (Environment.isExternalStorageRemovable()) {
                        absolutePath = getActivity().getCacheDir().getAbsolutePath();
                        setTargetPath(absolutePath);
                    }
                }
                try {
                    absolutePath = getActivity().getExternalCacheDir().getAbsolutePath();
                } catch (Exception e) {
                    e.printStackTrace();
                    absolutePath = "";
                }
                if (TextUtils.isEmpty(absolutePath)) {
                    absolutePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath();
                }
                setTargetPath(absolutePath);
            }
            if (TextUtils.isEmpty(getAppKey())) {
                Object manifestString = AppUpdateUtils.getManifestString(getActivity(), UpdateAppManager.UPDATE_APP_KEY);
                if (!TextUtils.isEmpty(manifestString)) {
                    setAppKey(manifestString);
                }
            }
            return new UpdateAppManager();
        }

        public Builder hideDialogOnDownloading() {
            this.mHideDialog = true;
            return this;
        }

        public boolean isHideDialog() {
            return this.mHideDialog;
        }

        public Builder showIgnoreVersion() {
            this.mShowIgnoreVersion = true;
            return this;
        }

        public boolean isShowIgnoreVersion() {
            return this.mShowIgnoreVersion;
        }

        public Builder dismissNotificationProgress() {
            this.dismissNotificationProgress = true;
            return this;
        }

        public boolean isDismissNotificationProgress() {
            return this.dismissNotificationProgress;
        }

        public Builder setOnlyWifi() {
            this.mOnlyWifi = true;
            return this;
        }

        public boolean isOnlyWifi() {
            return this.mOnlyWifi;
        }

        public Builder handleException(ExceptionHandler exceptionHandler) {
            ExceptionHandlerHelper.init(exceptionHandler);
            return this;
        }
    }

    private UpdateAppManager(Builder builder) {
        this.mIgnoreDefParams = false;
        this.mActivity = builder.getActivity();
        this.mHttpManager = builder.getHttpManager();
        this.mUpdateUrl = builder.getUpdateUrl();
        this.mThemeColor = builder.getThemeColor();
        this.mTopPic = builder.getTopPic();
        this.mIgnoreDefParams = builder.isIgnoreDefParams();
        if (!this.mIgnoreDefParams) {
            this.mAppKey = builder.getAppKey();
        }
        this.mTargetPath = builder.getTargetPath();
        this.isPost = builder.isPost();
        this.mParams = builder.getParams();
        this.mHideDialog = builder.isHideDialog();
        this.mShowIgnoreVersion = builder.isShowIgnoreVersion();
        this.mDismissNotificationProgress = builder.isDismissNotificationProgress();
        this.mOnlyWifi = builder.isOnlyWifi();
        this.mUpdateDialogFragmentListener = builder.getUpdateDialogFragmentListener();
    }

    public static void download(Context context, @NonNull final UpdateAppBean updateAppBean, @Nullable final DownloadCallback downloadCallback) {
        if (updateAppBean != null) {
            DownloadService.bindService(context.getApplicationContext(), new ServiceConnection() {
                public void onServiceDisconnected(ComponentName componentName) {
                }

                public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                    ((DownloadBinder) iBinder).start(updateAppBean, downloadCallback);
                }
            });
            return;
        }
        throw new NullPointerException("updateApp 不能为空");
    }

    public Context getContext() {
        return this.mActivity;
    }

    public UpdateAppBean fillUpdateAppData() {
        UpdateAppBean updateAppBean = this.mUpdateApp;
        if (updateAppBean == null) {
            return null;
        }
        updateAppBean.setTargetPath(this.mTargetPath);
        this.mUpdateApp.setHttpManager(this.mHttpManager);
        this.mUpdateApp.setHideDialog(this.mHideDialog);
        this.mUpdateApp.showIgnoreVersion(this.mShowIgnoreVersion);
        this.mUpdateApp.dismissNotificationProgress(this.mDismissNotificationProgress);
        this.mUpdateApp.setOnlyWifi(this.mOnlyWifi);
        return this.mUpdateApp;
    }

    private boolean verify() {
        boolean z = true;
        if (this.mShowIgnoreVersion && AppUpdateUtils.isNeedIgnore(this.mActivity, this.mUpdateApp.getNewVersion())) {
            return true;
        }
        if (TextUtils.isEmpty(this.mTargetPath)) {
            String str = TAG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("下载路径错误:");
            stringBuilder.append(this.mTargetPath);
            Log.e(str, stringBuilder.toString());
            return true;
        }
        if (this.mUpdateApp != null) {
            z = false;
        }
        return z;
    }

    public void showDialogFragment() {
        if (!verify()) {
            Activity activity = this.mActivity;
            if (!(activity == null || activity.isFinishing())) {
                Bundle bundle = new Bundle();
                fillUpdateAppData();
                bundle.putSerializable(INTENT_KEY, this.mUpdateApp);
                int i = this.mThemeColor;
                if (i != 0) {
                    bundle.putInt(THEME_KEY, i);
                }
                i = this.mTopPic;
                if (i != 0) {
                    bundle.putInt(TOP_IMAGE_KEY, i);
                }
                UpdateDialogFragment.newInstance(bundle).setUpdateDialogFragmentListener(this.mUpdateDialogFragmentListener).show(((FragmentActivity) this.mActivity).getSupportFragmentManager(), "dialog");
            }
        }
    }

    public void silenceUpdate() {
        checkNewApp(new SilenceUpdateCallback());
    }

    public void update() {
        checkNewApp(new UpdateCallback());
    }

    public void checkNewApp(final UpdateCallback updateCallback) {
        if (updateCallback != null) {
            updateCallback.onBefore();
            if (!DownloadService.isRunning) {
                if (!UpdateDialogFragment.isShow) {
                    Map hashMap = new HashMap();
                    if (!this.mIgnoreDefParams) {
                        if (!TextUtils.isEmpty(this.mAppKey)) {
                            hashMap.put("appKey", this.mAppKey);
                        }
                        CharSequence versionName = AppUpdateUtils.getVersionName(this.mActivity);
                        if (versionName.endsWith("-debug")) {
                            versionName = versionName.substring(0, versionName.lastIndexOf(45));
                        }
                        if (!TextUtils.isEmpty(versionName)) {
                            hashMap.put("version", versionName);
                        }
                    }
                    Map map = this.mParams;
                    if (!(map == null || map.isEmpty())) {
                        hashMap.clear();
                        hashMap.putAll(this.mParams);
                    }
                    if (this.isPost) {
                        this.mHttpManager.asyncPost(this.mUpdateUrl, hashMap, new Callback() {
                            public void onResponse(String str) {
                                updateCallback.onAfter();
                                if (str != null) {
                                    UpdateAppManager.this.processData(str, updateCallback);
                                }
                            }

                            public void onError(String str) {
                                updateCallback.onAfter();
                                updateCallback.noNewApp(str);
                            }
                        });
                    } else {
                        this.mHttpManager.asyncGet(this.mUpdateUrl, hashMap, new Callback() {
                            public void onResponse(String str) {
                                updateCallback.onAfter();
                                if (str != null) {
                                    UpdateAppManager.this.processData(str, updateCallback);
                                }
                            }

                            public void onError(String str) {
                                updateCallback.onAfter();
                                updateCallback.noNewApp(str);
                            }
                        });
                    }
                    return;
                }
            }
            updateCallback.onAfter();
            Toast.makeText(this.mActivity, "app正在更新", 0).show();
        }
    }

    public void download(@Nullable final DownloadCallback downloadCallback) {
        UpdateAppBean updateAppBean = this.mUpdateApp;
        if (updateAppBean != null) {
            updateAppBean.setTargetPath(this.mTargetPath);
            this.mUpdateApp.setHttpManager(this.mHttpManager);
            DownloadService.bindService(this.mActivity.getApplicationContext(), new ServiceConnection() {
                public void onServiceDisconnected(ComponentName componentName) {
                }

                public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                    ((DownloadBinder) iBinder).start(UpdateAppManager.this.mUpdateApp, downloadCallback);
                }
            });
            return;
        }
        throw new NullPointerException("updateApp 不能为空");
    }

    public void download() {
        download(null);
    }

    private void processData(String str, @NonNull UpdateCallback updateCallback) {
        try {
            this.mUpdateApp = updateCallback.parseJson(str);
            if (this.mUpdateApp.isUpdate() != null) {
                updateCallback.hasNewApp(this.mUpdateApp, this);
            } else {
                updateCallback.noNewApp("没有新版本");
            }
        } catch (String str2) {
            str2.printStackTrace();
            updateCallback.noNewApp(String.format("解析自定义更新配置消息出错[%s]", new Object[]{str2.getMessage()}));
        }
    }
}
