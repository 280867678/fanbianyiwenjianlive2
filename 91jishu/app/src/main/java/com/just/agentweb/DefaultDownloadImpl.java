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
import com.download.library.AbstractC4038q;
import com.download.library.C4007e;
import com.download.library.C4009g;
import com.download.library.C4042t;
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
    protected ConcurrentHashMap<String, C4042t> mDownloadTasks = new ConcurrentHashMap<>();
    protected PermissionInterceptor mPermissionListener;

    public DefaultDownloadImpl(Activity activity, WebView webView, PermissionInterceptor permissionInterceptor) {
        this.mActivityWeakReference = null;
        this.mPermissionListener = null;
        this.mContext = activity.getApplicationContext();
        this.mActivityWeakReference = new WeakReference<>(activity);
        this.mPermissionListener = permissionInterceptor;
        this.mAgentWebUIController = new WeakReference<>(AgentWebUtils.m7911xf38995ed(webView));
        try {
            C4007e.m12897d().m12894g(this.mContext);
            this.isInstallDownloader = true;
        } catch (Throwable th) {
            LogUtils.m7907e(TAG, "implementation 'com.download.library:Downloader:x.x.x'");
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

    protected C4042t createResourceRequest(String str) {
        return C4007e.m12897d().m12893h(str).m12733h(true).m12739b();
    }

    protected void forceDownload(String str) {
        this.mDownloadTasks.get(str).m12732i(true);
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
                LogUtils.m7907e(DefaultDownloadImpl.TAG, "储存权限获取失败~");
            }
        };
    }

    protected boolean isForceRequest(String str) {
        C4042t c4042t = this.mDownloadTasks.get(str);
        if (c4042t != null) {
            return c4042t.m12737d().m12745r();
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
        LogUtils.m7907e(str5, "unable start download " + str + "; implementation 'com.download.library:Downloader:x.x.x'");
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
            LogUtils.m7907e(str2, "performDownload:" + str + " exist:" + C4007e.m12897d().m12898c(str));
            if (C4007e.m12897d().m12898c(str)) {
                if (this.mAgentWebUIController.get() == null) {
                    return;
                }
                this.mAgentWebUIController.get().onShowMessage(this.mActivityWeakReference.get().getString(C5250R.string.f20244xe68bcfbc), "preDownload");
                return;
            }
            C4042t c4042t = this.mDownloadTasks.get(str);
            c4042t.m12740a("Cookie", AgentWebConfig.getCookiesByUrl(str));
            taskEnqueue(c4042t);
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

    protected void taskEnqueue(C4042t c4042t) {
        c4042t.m12738c(new C4009g() { // from class: com.just.agentweb.DefaultDownloadImpl.4
            {
                DefaultDownloadImpl.this = this;
            }

            @Override // com.download.library.C4009g, com.download.library.AbstractC4008f
            public boolean onResult(Throwable th, Uri uri, String str, AbstractC4038q abstractC4038q) {
                DefaultDownloadImpl.this.mDownloadTasks.remove(str);
                return super.onResult(th, uri, str, abstractC4038q);
            }
        });
    }
}
