package com.huawei.hms.update.p352e;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.huawei.hms.p331i.ResourceLoaderUtil;
import com.huawei.hms.support.p344d.HMSLog;
import com.huawei.hms.update.p350c.SilentInstallReceive;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.huawei.hms.update.e.m */
/* loaded from: classes.dex */
public class SilentUpdateWizard extends AbsUpdateWizard {

    /* renamed from: k */
    private BroadcastReceiver f16377k;

    /* renamed from: l */
    private Handler f16378l = new Handler();

    /* renamed from: m */
    private int f16379m = 0;

    /* renamed from: n */
    private Handler f16380n = new Handler() { // from class: com.huawei.hms.update.e.m.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Bundle bundle = (Bundle) message.obj;
            switch (message.what) {
                case 101:
                    SilentUpdateWizard.this.m7852a(bundle);
                    return;
                case 102:
                    SilentUpdateWizard.this.m7846b(bundle);
                    return;
                case 103:
                    SilentUpdateWizard.this.m7843c(bundle);
                    return;
                default:
                    return;
            }
        }
    };

    /* renamed from: f */
    public int m7841f() {
        return 2000;
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard, com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public void mo7833a(Activity activity) {
        super.mo7833a(activity);
        if (this.f16356c != null) {
            this.f16359f = 0;
            if (m7847b(activity)) {
                return;
            }
            if (!m7884a(true)) {
                m7883b(8, this.f16359f);
            } else {
                m7888a(8, this.f16359f);
            }
        }
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard, com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public void mo7838a() {
        this.f16378l.removeCallbacksAndMessages(null);
        m7839h();
        super.mo7838a();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public boolean mo7836a(int i, int i2, Intent intent) {
        if (this.f16358e && this.f16355b != null) {
            return this.f16355b.mo7836a(i, i2, intent);
        }
        HMSLog.m7977b("SilentUpdateWizard", "onBridgeActivityResult requestCode is " + i + "resultCode is " + i2);
        if (i != m7841f()) {
            return false;
        }
        if (i2 == 0) {
            m7840g();
            m7848b(20000);
            return true;
        } else if (i2 == 4) {
            mo7822c();
            return true;
        } else {
            if (!m7884a(true)) {
                m7883b(i2, this.f16359f);
            } else {
                m7888a(i2, this.f16359f);
            }
            return true;
        }
    }

    /* renamed from: b */
    private boolean m7847b(Activity activity) {
        if (TextUtils.isEmpty(this.f16360g)) {
            return false;
        }
        Intent intent = new Intent("com.huawei.appmarket.intent.action.ThirdUpdateAction");
        intent.setPackage("com.huawei.appmarket");
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("pkgName", this.f16360g);
            jSONObject.put("versioncode", this.f16362i);
            jSONArray.put(jSONObject);
            intent.putExtra("params", jSONArray.toString());
            intent.putExtra("isHmsOrApkUpgrade", this.f16356c.m7904a());
            intent.putExtra("buttonDlgY", ResourceLoaderUtil.m8236d("hms_install"));
            intent.putExtra("buttonDlgN", ResourceLoaderUtil.m8236d("hms_cancel"));
            intent.putExtra("upgradeDlgContent", ResourceLoaderUtil.m8239a("hms_update_message_new", "%P"));
            try {
                HMSLog.m7977b("SilentUpdateWizard", "start silent activity of AppMarket");
                activity.startActivityForResult(intent, m7841f());
                HMSLog.m7977b("SilentUpdateWizard", "start silent activity finished");
                return true;
            } catch (ActivityNotFoundException unused) {
                HMSLog.m7975d("SilentUpdateWizard", "ActivityNotFoundException");
                return false;
            }
        } catch (JSONException e) {
            HMSLog.m7975d("SilentUpdateWizard", "create hmsJsonObject fail" + e.getMessage());
            return false;
        }
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard, com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: b */
    public void mo7849b() {
        super.mo7849b();
    }

    /* renamed from: g */
    private void m7840g() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.huawei.appmarket.service.downloadservice.Receiver");
        intentFilter.addAction("com.huawei.appmarket.service.downloadservice.progress.Receiver");
        intentFilter.addAction("com.huawei.appmarket.service.installerservice.Receiver");
        this.f16377k = new SilentInstallReceive(this.f16380n);
        Activity d = m7881d();
        if (d != null) {
            d.registerReceiver(this.f16377k, intentFilter);
        }
    }

    /* renamed from: h */
    private void m7839h() {
        BroadcastReceiver broadcastReceiver;
        Activity d = m7881d();
        if (d != null && (broadcastReceiver = this.f16377k) != null) {
            d.unregisterReceiver(broadcastReceiver);
            this.f16377k = null;
        }
    }

    /* renamed from: b */
    private void m7848b(int i) {
        this.f16378l.removeCallbacksAndMessages(null);
        this.f16378l.postDelayed(new RunnableC3474a(), i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m7844c(int i) {
        this.f16378l.removeCallbacksAndMessages(null);
        m7839h();
        m7880e();
        if (!m7884a(false)) {
            m7883b(i, this.f16359f);
        } else {
            m7888a(i, this.f16359f);
        }
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard, com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public void mo7835a(int i, KeyEvent keyEvent) {
        super.mo7835a(i, keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m7852a(Bundle bundle) {
        String string = bundle.containsKey("UpgradePkgName") ? bundle.getString("UpgradePkgName") : null;
        if (string != null && string.equals(this.f16360g) && bundle.containsKey("downloadtask.status")) {
            int i = bundle.getInt("downloadtask.status");
            HMSLog.m7977b("SilentUpdateWizard", "handleDownloadStatus-status is " + i);
            if (i == 3 || i == 5 || i == 6 || i == 8) {
                m7844c(i);
            } else if (i == 4) {
                m7848b(60000);
            } else {
                m7848b(20000);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m7846b(Bundle bundle) {
        String string = bundle.containsKey("UpgradePkgName") ? bundle.getString("UpgradePkgName") : null;
        if (string != null && string.equals(this.f16360g) && bundle.containsKey("UpgradeDownloadProgress") && bundle.containsKey("UpgradeAppName")) {
            int i = bundle.getInt("UpgradeDownloadProgress");
            HMSLog.m7977b("SilentUpdateWizard", "handlerDownloadProgress-progress is " + i);
            m7848b(20000);
            if (i >= 99) {
                i = 99;
            }
            this.f16379m = i;
            if (this.f16357d == null) {
                mo7825a(DownloadProgress.class);
            }
            if (this.f16357d != null) {
                ((DownloadProgress) this.f16357d).m7864b(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m7843c(Bundle bundle) {
        if (bundle.containsKey("packagename") && bundle.containsKey("status")) {
            String string = bundle.getString("packagename");
            int i = bundle.getInt("status");
            HMSLog.m7977b("SilentUpdateWizard", "handlerInstallStatus-status is " + i);
            if (string != null && string.equals(this.f16360g)) {
                if (i == 2) {
                    this.f16378l.removeCallbacksAndMessages(null);
                    if (this.f16357d != null) {
                        ((DownloadProgress) this.f16357d).m7864b(100);
                    }
                    m7883b(0, this.f16359f);
                } else if (i == -1 || i == -2) {
                    m7844c(i);
                } else {
                    m7848b(60000);
                }
            }
        }
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard
    /* renamed from: a */
    void mo7825a(Class<? extends AbstractC3454c> cls) {
        try {
            AbstractC3454c cVar = (AbstractC3454c) cls.newInstance();
            if (this.f16379m > 0 && (cVar instanceof DownloadProgress)) {
                ((DownloadProgress) cVar).m7865a(this.f16379m);
            }
            cVar.m7878a(this);
            this.f16357d = cVar;
        } catch (IllegalAccessException | IllegalStateException | InstantiationException e) {
            HMSLog.m7975d("SilentUpdateWizard", "In showDialog, Failed to show the dialog." + e.getMessage());
        }
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard
    /* renamed from: c */
    void mo7822c() {
        m7883b(13, this.f16359f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SilentUpdateWizard.java */
    /* renamed from: com.huawei.hms.update.e.m$a */
    /* loaded from: classes.dex */
    public class RunnableC3474a implements Runnable {
        private RunnableC3474a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SilentUpdateWizard.this.m7844c(14);
        }
    }
}
