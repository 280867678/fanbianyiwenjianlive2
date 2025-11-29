package com.hex.wanshiwu.v2.vapp;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import android.util.Log;
import com.android.baidu.Helper;
import com.fanchen.imovie.AbstractMovieApplication;
import com.fanchen.imovie.util.AppUtil;
import com.fanchen.imovie.util.NetworkUtil;
import com.hex.wanshiwu.download.httpdownload.DownInfo;
import com.hex.wanshiwu.download.version_update.utils.NotificationHelper;
import com.hex.wanshiwu.download.version_update.utils.StorageUtils;
import com.hex.wanshiwu.home.LoadingActivity;
import com.hex.wanshiwu.home.models.AppData;
import com.hex.wanshiwu.home.models.AppInfoLite;
import com.hex.wanshiwu.home.models.PackageAppData;
import com.hex.wanshiwu.home.repo.PackageAppDataStorage;
import com.hex.wanshiwu.v2.util.PMUtil;
import com.hex.wanshiwu.v2.util.ToastUtil;
import com.hex.wanshiwu.sys.Installd;
import com.hex.wanshiwu.util.FileUtil;
import com.hex.wanshiwu.util.VAUtil;
import com.lody.virtual.client.core.VirtualCore;
import com.lody.virtual.client.ipc.VPackageManager;
import io.reactivex.Completable;
import io.reactivex.schedulers.Schedulers;

/* renamed from: com.hex.wanshiwu.v2.vapp.VAppLaunchPresenter */
/* loaded from: classes2.dex */
public class VAppLaunchPresenter implements NotificationHelper.VAppDownloadStatusChangeListener, Installd.UpdateListener {

    /* renamed from: a */
    public static final String f32312a = "VAppLaunchPresenter";

    /* renamed from: b */
    public VAppLaunchUI f32313b;

    /* renamed from: c */
    public VAppData f32314c;

    /* renamed from: d */
    public boolean f32315d = false;

    /* renamed from: b */
    public final void m8867b(final String str, final String str2) {
        Completable.m5756a(new Runnable() { // from class: com.hex.wanshiwu.v2.vapp.VAppLaunchPresenter.1
            @Override // java.lang.Runnable
            public void run() {
                String a = AppUtil.m31534a(VAUtil.m14678a(str, str2));
                if (FileUtil.m14705b(a).booleanValue()) {
                    boolean a2 = FileUtil.m14707a(a);
                    String str3 = VAppLaunchPresenter.f32312a;
                    Log.d(str3, "old cache" + str + " delete " + a2);
                }
            }
        }).m5754b(Schedulers.m4529b()).m5757a(Schedulers.m4529b()).m5758a();
    }

    /* renamed from: c */
    public void m8864c(String str) {
        String str2 = StorageUtils.m14881a(AbstractMovieApplication.getContext()).getAbsolutePath() + "/jj.apk";
        if (FileUtil.m14706a(VPackageManager.get().getApplicationInfo(str, 0, 0).publicSourceDir, str2)) {
            this.f32313b.mo8849a(str2);
        }
    }

    /* renamed from: d */
    public void m8861d(String str) {
        Intent a = PMUtil.m8922a(str);
        if (a != null) {
            this.f32313b.mo8851a(a);
        } else {
            ToastUtil.m8893a("打开失败,请联系客服");
        }
    }

    /* renamed from: e */
    public void m8858e(String str) {
        VirtualCore.get().killAllApps();
        LoadingActivity.launch(AbstractMovieApplication.getContext(), str, 0);
    }

    /* renamed from: f */
    public void m8856f(VAppData vAppData) {
        String str;
        if (m8875a(vAppData)) {
            ToastUtil.m8893a("黑科技引擎准备中，稍后再试！");
            return;
        }
        PackageAppData d = m8862d(vAppData);
        if (d == null) {
            m8854g(vAppData);
        } else if (TextUtils.isEmpty(vAppData.appVersion) || (str = d.f28645c) == null || str.equals(vAppData.appVersion)) {
            m8872a(d.f28644b, d.f28643a);
        } else {
            m8867b(d.f28643a, d.f28645c);
            m8854g(vAppData);
        }
    }

    /* renamed from: g */
    public final void m8854g(VAppData vAppData) {
        if (m8869b(vAppData)) {
            m8865c(vAppData);
        }
    }

    /* renamed from: h */
    public void m8853h() {
        this.f32313b = null;
    }

    /* renamed from: a */
    public void m8874a(VAppLaunchUI vAppLaunchUI) {
        this.f32313b = vAppLaunchUI;
    }

    /* renamed from: a */
    public final boolean m8875a(VAppData vAppData) {
        VAppData vAppData2 = this.f32314c;
        return vAppData2 != null && vAppData2.appPkg.equals(vAppData.appPkg) && this.f32315d;
    }

    /* renamed from: e */
    public final void m8859e(VAppData vAppData) {
        VAppLaunchUI vAppLaunchUI = this.f32313b;
        if (vAppLaunchUI != null) {
            vAppLaunchUI.mo8845c(vAppData);
        }
    }

    /* renamed from: g */
    public final void m8855g() {
        this.f32314c.resetInstallVAppFlow();
        m8857f();
        NotificationHelper.m14891c().m14889e();
        m8866c();
        this.f32315d = false;
    }

    /* renamed from: d */
    public final void m8863d() {
        VAppLaunchUI vAppLaunchUI = this.f32313b;
        if (vAppLaunchUI != null) {
            vAppLaunchUI.mo8852a();
        }
    }

    /* renamed from: a */
    public final void m8872a(String str, String str2) {
        if (!m8868b(str2)) {
            m8858e(str2);
        } else if (this.f32313b != null) {
            PackageAppData a = PackageAppDataStorage.m14852a().m14850a(str2);
            PackageInfo b = PMUtil.m8921b(str2);
            if (b == null) {
                this.f32313b.mo8848a(str, str2);
            } else if (m8876a(a, b)) {
                this.f32313b.mo8844c(str, str2);
            } else {
                this.f32313b.mo8846b(str, str2);
            }
        }
    }

    /* renamed from: b */
    public final boolean m8868b(String str) {
        return VirtualCore.get().fetchLJRVALaunchIntent(str, 0) != null;
    }

    /* renamed from: c */
    public void m8865c(VAppData vAppData) {
        ToastUtil.m8893a("黑科技下载中,请稍后");
        this.f32315d = true;
        if (vAppData.apkDownloadInfo.f28560b.endsWith("apk") || vAppData.apkDownloadInfo.f28560b.endsWith(".zip")) {
            m8860e();
            this.f32314c = vAppData;
            this.f32314c.startInstallVAppFlow();
            m8857f();
            NotificationHelper.m14891c().m14899a(this);
            NotificationHelper.m14891c().m14892b(this.f32314c);
            return;
        }
        ToastUtil.m8893a(vAppData.appTitle + "连接错误,请联系管理员");
    }

    /* renamed from: e */
    public final void m8860e() {
        VAppLaunchUI vAppLaunchUI = this.f32313b;
        if (vAppLaunchUI != null) {
            vAppLaunchUI.mo8843d(this.f32314c);
        }
    }

    /* renamed from: b */
    public final boolean m8869b(VAppData vAppData) {
        if (NotificationHelper.m14891c().f28611e) {
            m8863d();
            return false;
        } else if (NetworkUtil.m31512b(AbstractMovieApplication.getContext())) {
            return true;
        } else {
            m8859e(vAppData);
            return false;
        }
    }

    /* renamed from: d */
    public final PackageAppData m8862d(VAppData vAppData) {
        return PackageAppDataStorage.m14852a().m14850a(vAppData.appPkg);
    }

    @Override // com.hex.wanshiwu.download.version_update.utils.NotificationHelper.VAppDownloadStatusChangeListener
    /* renamed from: b */
    public void mo8870b(DownInfo downInfo) {
        this.f32314c.downloadProgress = 100;
        AppInfoLite appInfoLite = new AppInfoLite(downInfo.m14932d(), Helper.plainFile(downInfo.m14928f()), true, true);
        ToastUtil.m8893a("下载完成,安装中,请稍后");
        Installd.m14750a(appInfoLite, this);
    }

    /* renamed from: f */
    public final void m8857f() {
        VAppLaunchUI vAppLaunchUI = this.f32313b;
        if (vAppLaunchUI != null) {
            vAppLaunchUI.mo8850a(this.f32314c);
        }
    }

    /* renamed from: a */
    public final boolean m8876a(PackageAppData packageAppData, PackageInfo packageInfo) {
        if (!TextUtils.isEmpty(packageAppData.f28645c)) {
            return packageAppData.f28645c.equals(packageInfo.versionName);
        }
        return false;
    }

    /* renamed from: b */
    public final boolean m8871b() {
        VAppData vAppData = this.f32314c;
        return !vAppData.isInstalling && !vAppData.isLoading;
    }

    @Override // com.hex.wanshiwu.download.version_update.utils.NotificationHelper.VAppDownloadStatusChangeListener
    /* renamed from: a */
    public void mo8879a(int i, DownInfo downInfo) {
        this.f32314c.downloadProgress = i;
        m8857f();
    }

    /* renamed from: c */
    public final void m8866c() {
        VAppLaunchUI vAppLaunchUI = this.f32313b;
        if (vAppLaunchUI != null) {
            vAppLaunchUI.mo8847b(this.f32314c);
        }
    }

    @Override // com.hex.wanshiwu.download.version_update.utils.NotificationHelper.VAppDownloadStatusChangeListener
    /* renamed from: a */
    public void mo8878a(DownInfo downInfo) {
        ToastUtil.m8893a("黑科技下载失败，请重试！");
        m8855g();
    }

    @Override // com.hex.wanshiwu.sys.Installd.UpdateListener
    /* renamed from: a */
    public void mo8877a(AppData appData) {
        this.f32314c.isInstalling = appData.isInstalling();
        this.f32314c.isLoading = appData.isLoading();
        m8857f();
        if (m8871b()) {
            NotificationHelper.m14891c().m14894b();
            PackageAppDataStorage.m14852a().m14847c(appData.getPackageName());
            m8872a(appData.getName(), appData.getPackageName());
            m8855g();
        }
    }

    @Override // com.hex.wanshiwu.sys.Installd.UpdateListener
    /* renamed from: a */
    public void mo8873a(String str) {
        m8855g();
        NotificationHelper.m14891c().m14894b();
        ToastUtil.m8893a("安装失败请重试");
    }
}
