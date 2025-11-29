package com.just.agentweb;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.webkit.DownloadListener;
import android.webkit.WebView;
import com.download.library.AbstractC4017q;
import com.download.library.C3986e;
import com.download.library.C3988g;
import com.download.library.C4021t;
import com.just.agentweb.ActionActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class DefaultDownloadImpl implements DownloadListener {
    private static final String TAG = DefaultDownloadImpl.class.getSimpleName();
    private static Handler mHandler = new Handler(Looper.getMainLooper());
    private boolean isInstallDownloader;
    protected WeakReference<Activity> mActivityWeakReference;
    protected WeakReference<AbsAgentWebUIController> mAgentWebUIController;
    protected Context mContext;
    protected ConcurrentHashMap<String, C4021t> mDownloadTasks = new ConcurrentHashMap<>();
    protected PermissionInterceptor mPermissionListener;

    public DefaultDownloadImpl(Activity activity, WebView webView, PermissionInterceptor permissionInterceptor) {
        this.mActivityWeakReference = null;
        this.mPermissionListener = null;
        this.mContext = activity.getApplicationContext();
        this.mActivityWeakReference = new WeakReference<>(activity);
        this.mPermissionListener = permissionInterceptor;
        this.mAgentWebUIController = new WeakReference<>(AgentWebUtils.m32929xf38995ed(webView));
        try {
            C3986e.m17513d().mo14217g(this.mContext);
            this.isInstallDownloader = true;
        } catch (Throwable th) {
            LogUtils.m23325e(TAG, "implementation 'com.download.library:Downloader:x.x.x'");
            if (LogUtils.isDebug()) {
                th.printStackTrace();
            }
            this.isInstallDownloader = false;
        }
    }

    public static DefaultDownloadImpl create(Activity activity, WebView webView, PermissionInterceptor permissionInterceptor) {
        return new DefaultDownloadImpl(activity, webView, permissionInterceptor);
    }

    protected List<String> checkNeedPermission() {
        ArrayList arrayList = new ArrayList();
        String[] strArr = AgentWebPermissions.STORAGE;
        if (!AgentWebUtils.hasPermission(this.mActivityWeakReference.get(), strArr)) {
            arrayList.addAll(Arrays.asList(strArr));
        }
        return arrayList;
    }

    protected Handler.Callback createCallback(final String str) {
        return new Handler.Callback() { // from class: com.just.agentweb.DefaultDownloadImpl.3
            {
                DefaultDownloadImpl.this = this;
            }

            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                DefaultDownloadImpl.this.forceDownload(str);
                return true;
            }
        };
    }

    protected C4021t createResourceRequest(String str) {
        return C3986e.m17513d().mo14218h(str).mo14346h(true).mo14340b();
    }

    protected void forceDownload(String str) {
        this.mDownloadTasks.get(str).mo14347i(true);
        performDownload(str);
    }

    protected ActionActivity.PermissionListener getPermissionListener(final String str) {
        return new ActionActivity.PermissionListener() { // from class: com.just.agentweb.DefaultDownloadImpl.2
            {
                DefaultDownloadImpl.this = this;
            }

            @Override // com.just.agentweb.ActionActivity.PermissionListener
            public void onRequestPermissionsResult(String[] strArr, int[] iArr, Bundle bundle) {
                if (DefaultDownloadImpl.this.checkNeedPermission().isEmpty()) {
                    DefaultDownloadImpl.this.preDownload(str);
                    return;
                }
                if (DefaultDownloadImpl.this.mAgentWebUIController.get() != null) {
                    DefaultDownloadImpl.this.mAgentWebUIController.get().onPermissionsDeny((String[]) DefaultDownloadImpl.this.checkNeedPermission().toArray(new String[0]), AgentWebPermissions.ACTION_STORAGE, "Download");
                }
                LogUtils.m23325e(DefaultDownloadImpl.TAG, "储存权限获取失败~");
            }
        };
    }

    protected boolean isForceRequest(String str) {
        C4021t c4021t = this.mDownloadTasks.get(str);
        if (c4021t != null) {
            return c4021t.mo14342d().mo14336r();
        }
        return false;
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(final String str, final String str2, final String str3, final String str4, final long j) {
        if (this.isInstallDownloader) {
            mHandler.post(new Runnable() { // from class: com.just.agentweb.DefaultDownloadImpl.1
                {
                    DefaultDownloadImpl.this = this;
                }

                @Override // java.lang.Runnable
                public void run() {
                    DefaultDownloadImpl.this.onDownloadStartInternal(str, str2, str3, str4, j);
                }
            });
            return;
        }
        String str5 = TAG;
        LogUtils.m23325e(str5, "unable start download " + str + "; implementation 'com.download.library:Downloader:x.x.x'");
    }

    protected void onDownloadStartInternal(String str, String str2, String str3, String str4, long j) {
        if (this.mActivityWeakReference.get() == null || this.mActivityWeakReference.get().isFinishing()) {
            return;
        }
        PermissionInterceptor permissionInterceptor = this.mPermissionListener;
        if (permissionInterceptor != null && permissionInterceptor.intercept(str, AgentWebPermissions.STORAGE, "download")) {
            return;
        }
        this.mDownloadTasks.put(str, createResourceRequest(str));
        if (Build.VERSION.SDK_INT >= 23) {
            List<String> checkNeedPermission = checkNeedPermission();
            if (!checkNeedPermission.isEmpty()) {
                Action createPermissionsAction = Action.createPermissionsAction((String[]) checkNeedPermission.toArray(new String[0]));
                ActionActivity.setPermissionListener(getPermissionListener(str));
                ActionActivity.start(this.mActivityWeakReference.get(), createPermissionsAction);
                return;
            }
        }
        preDownload(str);
    }

    protected void performDownload(String str) {
        try {
            String str2 = TAG;
            LogUtils.m23325e(str2, "performDownload:" + str + " exist:" + C3986e.m17513d().mo14216c(str));
            if (C3986e.m17513d().mo14216c(str)) {
                if (this.mAgentWebUIController.get() == null) {
                    return;
                }
                this.mAgentWebUIController.get().onShowMessage(this.mActivityWeakReference.get().getString(C5225R.string.f28111xe68bcfbc), "preDownload");
                return;
            }
            C4021t c4021t = this.mDownloadTasks.get(str);
            c4021t.mo14339a("Cookie", AgentWebConfig.getCookiesByUrl(str));
            taskEnqueue(c4021t);
        } catch (Throwable th) {
            if (!LogUtils.isDebug()) {
                return;
            }
            th.printStackTrace();
        }
    }

    protected void preDownload(String str) {
        if (isForceRequest(str) || AgentWebUtils.checkNetworkType(this.mContext) <= 1) {
            performDownload(str);
        } else {
            showDialog(str);
        }
    }

    protected void showDialog(String str) {
        AbsAgentWebUIController absAgentWebUIController;
        Activity activity = this.mActivityWeakReference.get();
        if (activity == null || activity.isFinishing() || (absAgentWebUIController = this.mAgentWebUIController.get()) == null) {
            return;
        }
        absAgentWebUIController.onForceDownloadAlert(str, createCallback(str));
    }

    protected void taskEnqueue(C4021t c4021t) {
        c4021t.mo14341c(new C3988g() { // from class: com.just.agentweb.DefaultDownloadImpl.4
            {
                DefaultDownloadImpl.this = this;
            }

            @Override // com.download.library.C3988g, com.download.library.AbstractC3987f
            public boolean onResult(Throwable th, Uri uri, String str, AbstractC4017q abstractC4017q) {
                DefaultDownloadImpl.this.mDownloadTasks.remove(str);
                return super.onResult(th, uri, str, abstractC4017q);
            }
        });
    }
}
