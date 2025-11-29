package com.huawei.hms.update.p352e;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.huawei.hms.p304a.p305a.SystemManager;
import com.huawei.hms.p312b.SystemUtils;
import com.huawei.hms.p331i.AbstractC3413b;
import com.huawei.hms.p331i.HMSPackageManager;
import com.huawei.hms.p331i.PackageManagerHelper;
import com.huawei.hms.p331i.ResourceLoaderUtil;
import com.huawei.hms.support.p344d.HMSLog;
import com.huawei.hms.update.p347a.ThreadWrapper;
import com.huawei.hms.update.p347a.UpdateDownload;
import com.huawei.hms.update.p347a.p348a.IOtaUpdate;
import com.huawei.hms.update.p347a.p348a.IUpdateCallback;
import com.huawei.hms.update.p347a.p348a.UpdateInfo;
import com.huawei.hms.update.p347a.p348a.UpdateStatus;
import com.huawei.hms.update.p352e.ConfirmDialogs;
import com.huawei.hms.update.p352e.PromptDialogs;
import com.huawei.hms.update.provider.UpdateProvider;
import com.huawei.updatesdk.C3477a;
import com.huawei.updatesdk.service.otaupdate.AbstractC3579a;
import com.huawei.updatesdk.service.p371b.p372a.C3527a;
import com.p416ut.device.AidConstants;
import java.io.File;
import java.io.Serializable;

/* renamed from: com.huawei.hms.update.e.n */
/* loaded from: classes.dex */
public class UpdateWizard extends AbsUpdateWizard implements IUpdateCallback {

    /* renamed from: k */
    private IOtaUpdate f16383k;

    /* renamed from: l */
    private UpdateInfo f16384l;

    /* renamed from: m */
    private int f16385m = 0;

    /* renamed from: f */
    public int m7821f() {
        return 2006;
    }

    /* renamed from: a */
    private static Uri m7832a(Context context, File file) {
        PackageManagerHelper iVar = new PackageManagerHelper(context);
        String packageName = context.getPackageName();
        String str = packageName + ".hms.update.provider";
        boolean z = true;
        if (Build.VERSION.SDK_INT <= 23 || (context.getApplicationInfo().targetSdkVersion <= 23 && !iVar.m8247a(packageName, str))) {
            z = false;
        }
        if (z) {
            return UpdateProvider.m7815a(context, str, file);
        }
        return Uri.fromFile(file);
    }

    /* renamed from: a */
    private static void m7829a(final IUpdateCallback bVar, final int i, final UpdateInfo cVar) {
        if (bVar != null) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.huawei.hms.update.e.n.1
                @Override // java.lang.Runnable
                public void run() {
                    IUpdateCallback.this.mo7834a(i, cVar);
                }
            });
        }
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard, com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public void mo7833a(Activity activity) {
        super.mo7833a(activity);
        if (this.f16356c != null) {
            this.f16359f = 6;
            if (m7824b(activity)) {
                if (!this.f16356c.m7890g() || TextUtils.isEmpty(this.f16361h)) {
                    mo7825a(CheckProgress.class);
                    m7830a(this);
                    return;
                }
                mo7825a(InstallConfirm.class);
            }
        }
    }

    /* renamed from: b */
    private boolean m7824b(Activity activity) {
        if (HMSPackageManager.m8279a(activity).m8276b(this.f16356c.m7895c())) {
            return true;
        }
        m7880e();
        SystemManager.m9404a().a(0);
        return false;
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard, com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public void mo7838a() {
        m7817j();
        super.mo7838a();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public boolean mo7836a(int i, int i2, Intent intent) {
        if (this.f16358e && this.f16355b != null) {
            return this.f16355b.mo7836a(i, i2, intent);
        }
        if (this.f16359f != 6 || i != m7821f()) {
            return false;
        }
        if (m7886a(this.f16360g, this.f16362i)) {
            m7883b(0, this.f16359f);
            return true;
        }
        m7819h();
        return true;
    }

    @Override // com.huawei.hms.update.p347a.p348a.IUpdateCallback
    /* renamed from: a */
    public void mo7834a(int i, UpdateInfo cVar) {
        HMSLog.m7977b("UpdateWizard", "Enter onCheckUpdate, status: " + UpdateStatus.m7949a(i));
        if (i != 1000) {
            switch (i) {
                case 1201:
                case 1202:
                case 1203:
                    mo7825a(PromptDialogs.C3470b.class);
                    return;
                default:
                    mo7825a(PromptDialogs.C3470b.class);
                    return;
            }
        } else {
            this.f16384l = cVar;
            m7820g();
        }
    }

    /* renamed from: g */
    private void m7820g() {
        Activity d = m7881d();
        String a = d != null ? SystemUtils.m9284a(d.getBaseContext()) : "";
        HMSLog.m7977b("UpdateWizard", "current network is " + a);
        if ("WIFI".equals(a)) {
            mo7825a(DownloadProgress.class);
            m7818i();
            HMSLog.m7977b("UpdateWizard", "current network is wifi");
            return;
        }
        mo7825a(ConfirmDialogs.C3460b.class);
        HMSLog.m7977b("UpdateWizard", "current network is not wifi");
    }

    @Override // com.huawei.hms.update.p347a.p348a.IUpdateCallback
    /* renamed from: a */
    public void mo7837a(int i, int i2, int i3, File file) {
        HMSLog.m7977b("UpdateWizard", "Enter onDownloadPackage, status: " + UpdateStatus.m7949a(i) + ", reveived: " + i2 + ", total: " + i3);
        if (i != 2000) {
            switch (i) {
                case 2100:
                    if (this.f16357d != null && (this.f16357d instanceof DownloadProgress)) {
                        int i4 = 0;
                        if (i2 >= 0 && i3 > 0) {
                            i4 = (int) ((i2 * 100) / i3);
                        }
                        this.f16385m = i4;
                        ((DownloadProgress) this.f16357d).m7864b(i4);
                        return;
                    }
                    return;
                case 2101:
                    return;
                default:
                    switch (i) {
                        case 2201:
                            mo7825a(PromptDialogs.C3471c.class);
                            return;
                        case 2202:
                            mo7825a(ConfirmDialogs.C3461c.class);
                            return;
                        case 2203:
                        case 2204:
                            mo7825a(PromptDialogs.C3472d.class);
                            return;
                        default:
                            return;
                    }
            }
        } else {
            m7880e();
            if (file == null) {
                m7819h();
            } else if (AbstractC3413b.m8300a(this.f16384l.f16307e, file)) {
                m7826a(file);
            } else {
                HMSLog.m7977b("UpdateWizard", "Hash value mismatch for download file");
            }
        }
    }

    /* renamed from: a */
    private void m7826a(File file) {
        Activity d = m7881d();
        if (d != null && !d.isFinishing()) {
            Uri a = m7832a(d, file);
            if (a == null) {
                HMSLog.m7975d("UpdateWizard", "In startInstaller, Failed to creates a Uri from a file.");
                m7819h();
            } else if (m7824b(d)) {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setDataAndType(a, "application/vnd.android.package-archive");
                intent.setFlags(3);
                intent.putExtra("android.intent.extra.NOT_UNKNOWN_SOURCE", true);
                try {
                    d.startActivityForResult(intent, m7821f());
                } catch (ActivityNotFoundException e) {
                    HMSLog.m7975d("UpdateWizard", "In startInstaller, Failed to start package installer." + e.getMessage());
                    m7819h();
                }
            }
        }
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard
    /* renamed from: a */
    public void mo7828a(AbstractC3454c cVar) {
        HMSLog.m7977b("UpdateWizard", "Enter onCancel.");
        if (cVar instanceof InstallConfirm) {
            mo7822c();
        } else if (cVar instanceof CheckProgress) {
            m7817j();
            mo7822c();
        } else if (cVar instanceof DownloadProgress) {
            m7817j();
            mo7825a(ConfirmDialogs.C3462d.class);
        } else if (cVar instanceof ConfirmDialogs.C3462d) {
            mo7825a(DownloadProgress.class);
            m7818i();
        } else if (cVar instanceof ConfirmDialogs.C3461c) {
            mo7822c();
        } else if (cVar instanceof ConfirmDialogs.C3460b) {
            mo7822c();
        } else {
            m7819h();
        }
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard
    /* renamed from: b */
    public void mo7823b(AbstractC3454c cVar) {
        HMSLog.m7977b("UpdateWizard", "Enter onDoWork.");
        if (cVar instanceof InstallConfirm) {
            cVar.m7876c();
            mo7825a(CheckProgress.class);
            m7830a(this);
        } else if (cVar instanceof ConfirmDialogs.C3462d) {
            cVar.m7876c();
            mo7822c();
        } else if (cVar instanceof ConfirmDialogs.C3461c) {
            mo7825a(DownloadProgress.class);
            m7818i();
        } else if (cVar instanceof ConfirmDialogs.C3460b) {
            mo7825a(DownloadProgress.class);
            m7818i();
        } else if (cVar instanceof PromptDialogs.C3470b) {
            m7819h();
        } else if (cVar instanceof PromptDialogs.C3471c) {
            m7819h();
        } else if (cVar instanceof PromptDialogs.C3472d) {
            m7819h();
        }
    }

    /* renamed from: h */
    private void m7819h() {
        if (!m7884a(false)) {
            m7883b(8, this.f16359f);
        } else {
            m7888a(8, this.f16359f);
        }
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard
    /* renamed from: a */
    void mo7825a(Class<? extends AbstractC3454c> cls) {
        if (m7824b(m7881d())) {
            m7880e();
            try {
                AbstractC3454c cVar = (AbstractC3454c) cls.newInstance();
                if (!TextUtils.isEmpty(this.f16361h) && (cVar instanceof InstallConfirm)) {
                    this.f16361h = ResourceLoaderUtil.m8236d("hms_update_title");
                    ((InstallConfirm) cVar).m7856a(this.f16361h);
                }
                if (this.f16385m > 0 && (cVar instanceof DownloadProgress)) {
                    ((DownloadProgress) cVar).m7865a(this.f16385m);
                }
                cVar.m7878a(this);
                this.f16357d = cVar;
            } catch (IllegalAccessException | IllegalStateException | InstantiationException e) {
                HMSLog.m7975d("UpdateWizard", "In showDialog, Failed to show the dialog." + e.getMessage());
            }
        }
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard
    /* renamed from: c */
    void mo7822c() {
        m7883b(13, this.f16359f);
    }

    /* renamed from: a */
    private void m7830a(final IUpdateCallback bVar) {
        if (bVar != null) {
            Activity d = m7881d();
            if (d == null || d.isFinishing()) {
                m7829a(bVar, 1201, (UpdateInfo) null);
            } else if (m7824b(d)) {
                C3477a.m7801a(d, this.f16356c.m7898b(), new AbstractC3579a() { // from class: com.huawei.hms.update.e.n.2
                    @Override // com.huawei.updatesdk.service.otaupdate.AbstractC3579a
                    /* renamed from: b */
                    public void mo7395b(Intent intent) {
                    }

                    @Override // com.huawei.updatesdk.service.otaupdate.AbstractC3579a
                    /* renamed from: a */
                    public void mo7397a(Intent intent) {
                        if (intent != null) {
                            UpdateWizard.this.m7831a(intent, bVar);
                        }
                    }

                    @Override // com.huawei.updatesdk.service.otaupdate.AbstractC3579a
                    /* renamed from: a */
                    public void mo7398a(int i) {
                        HMSLog.m7975d("UpdateWizard", "onMarketStoreError responseCode: " + i);
                    }

                    @Override // com.huawei.updatesdk.service.otaupdate.AbstractC3579a
                    /* renamed from: b */
                    public void mo7396b(int i) {
                        HMSLog.m7975d("UpdateWizard", "onUpdateStoreError responseCode: " + i);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7831a(Intent intent, IUpdateCallback bVar) {
        try {
            int intExtra = intent.getIntExtra("status", -99);
            HMSLog.m7977b("UpdateWizard", "CheckUpdateCallBack status is " + intExtra);
            String stringExtra = intent.getStringExtra("failreason");
            if (!TextUtils.isEmpty(stringExtra)) {
                HMSLog.m7975d("UpdateWizard", "checkTargetAppUpdate reason is " + stringExtra);
            }
            if (intExtra == 7) {
                Serializable serializableExtra = intent.getSerializableExtra("updatesdk_update_info");
                if (serializableExtra instanceof C3527a) {
                    C3527a aVar = (C3527a) serializableExtra;
                    String g = aVar.m7576g();
                    int s = aVar.m7564s();
                    String t = aVar.m7563t();
                    int n = aVar.m7569n();
                    String B = aVar.m7583B();
                    if (TextUtils.isEmpty(g) || !g.equals(this.f16356c.m7898b())) {
                        m7829a(bVar, 1201, (UpdateInfo) null);
                    } else if (s < this.f16356c.m7895c()) {
                        HMSLog.m7975d("UpdateWizard", "CheckUpdateCallBack versionCode is " + s + "bean.getClientVersionCode() is " + this.f16356c.m7895c());
                        m7829a(bVar, 1203, (UpdateInfo) null);
                    } else if (TextUtils.isEmpty(t) || TextUtils.isEmpty(B)) {
                        m7829a(bVar, 1201, (UpdateInfo) null);
                    } else {
                        m7829a(bVar, (int) AidConstants.EVENT_REQUEST_STARTED, new UpdateInfo(g, s, t, n, B));
                    }
                }
            } else if (intExtra == 3) {
                m7829a(bVar, 1202, (UpdateInfo) null);
            } else {
                m7829a(bVar, 1201, (UpdateInfo) null);
            }
        } catch (Exception e) {
            HMSLog.m7975d("UpdateWizard", "intent has some error" + e.getMessage());
            m7829a(bVar, 1201, (UpdateInfo) null);
        }
    }

    /* renamed from: i */
    private void m7818i() {
        Activity d = m7881d();
        if (d == null || d.isFinishing()) {
            mo7825a(PromptDialogs.C3471c.class);
        } else if (m7824b(d)) {
            m7817j();
            this.f16383k = new ThreadWrapper(new UpdateDownload(d));
            this.f16383k.mo7941a(this, this.f16384l);
        }
    }

    /* renamed from: j */
    private void m7817j() {
        IOtaUpdate aVar = this.f16383k;
        if (aVar != null) {
            aVar.mo7944a();
            this.f16383k = null;
        }
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard, com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public void mo7835a(int i, KeyEvent keyEvent) {
        if (this.f16358e && this.f16355b != null) {
            this.f16355b.mo7835a(i, keyEvent);
        } else if (4 == i) {
            HMSLog.m7977b("UpdateWizard", "In onKeyUp, Call finish.");
            Activity d = m7881d();
            if (d != null && !d.isFinishing()) {
                d.setResult(0, null);
                d.finish();
            }
        }
    }
}
