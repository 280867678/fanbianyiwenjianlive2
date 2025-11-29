package com.huawei.hms.update.p352e;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.huawei.hms.p312b.SystemUtils;
import com.huawei.hms.p331i.PackageManagerHelper;
import com.huawei.hms.p331i.ResourceLoaderUtil;
import com.huawei.hms.support.p344d.HMSLog;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.huawei.hms.update.e.j */
/* loaded from: classes.dex */
public class HiappWizard extends AbsUpdateWizard {
    /* renamed from: f */
    public int m7858f() {
        return 2005;
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard, com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public void mo7833a(Activity activity) {
        super.mo7833a(activity);
        if (this.f16356c != null) {
            this.f16359f = 5;
            if (this.f16356c.m7890g() && !TextUtils.isEmpty(this.f16361h)) {
                mo7825a(InstallConfirm.class);
            } else if (m7857g()) {
            } else {
                if (!m7884a(false)) {
                    m7883b(8, this.f16359f);
                } else {
                    m7888a(8, this.f16359f);
                }
            }
        }
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard, com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public void mo7838a() {
        super.mo7838a();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public boolean mo7836a(int i, int i2, Intent intent) {
        if (this.f16358e && this.f16355b != null) {
            return this.f16355b.mo7836a(i, i2, intent);
        }
        if (this.f16359f != 5 || i != m7858f()) {
            return false;
        }
        if (m7886a(this.f16360g, this.f16362i)) {
            m7883b(0, this.f16359f);
            return true;
        }
        m7883b(8, this.f16359f);
        return true;
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard, com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: b */
    public void mo7849b() {
        super.mo7849b();
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard
    /* renamed from: a */
    public void mo7828a(AbstractC3454c cVar) {
        HMSLog.m7977b("HiappWizard", "Enter onCancel.");
        if (cVar instanceof InstallConfirm) {
            mo7822c();
        }
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard
    /* renamed from: b */
    public void mo7823b(AbstractC3454c cVar) {
        HMSLog.m7977b("HiappWizard", "Enter onDoWork.");
        if (cVar instanceof InstallConfirm) {
            cVar.m7876c();
            if (m7857g()) {
                return;
            }
            if (!m7884a(false)) {
                m7883b(8, this.f16359f);
            } else {
                m7888a(8, this.f16359f);
            }
        }
    }

    /* renamed from: g */
    private boolean m7857g() {
        Activity d = m7881d();
        if (d == null || d.isFinishing() || TextUtils.isEmpty(this.f16360g)) {
            return false;
        }
        try {
            Intent intent = new Intent();
            intent.setAction("com.huawei.appmarket.intent.action.AppDetail");
            intent.putExtra("APP_PACKAGENAME", this.f16360g);
            if (SystemUtils.m9279d()) {
                int b = new PackageManagerHelper(d).m8246b("com.hisilicon.android.hiRMService");
                HMSLog.m7977b("HiappWizard", "version " + b);
                if (b == 1) {
                    HMSLog.m7977b("HiappWizard", "startActivity");
                    intent.addFlags(268435456);
                    m7859a(intent);
                    d.startActivity(intent);
                    return true;
                }
            }
            HMSLog.m7977b("HiappWizard", "startActivityForResult");
            m7859a(intent);
            d.startActivityForResult(intent, m7858f());
            return true;
        } catch (ActivityNotFoundException unused) {
            HMSLog.m7975d("HiappWizard", "can not open hiapp");
            return false;
        }
    }

    /* renamed from: a */
    private void m7859a(Intent intent) {
        List<ResolveInfo> queryIntentActivities = m7881d().getPackageManager().queryIntentActivities(intent, 65536);
        if (!(queryIntentActivities == null || queryIntentActivities.isEmpty())) {
            ArrayList arrayList = new ArrayList();
            arrayList.add("com.huawei.appmarket.tv");
            arrayList.add("com.huawei.appmarket.car");
            arrayList.add("com.huawei.appmarket");
            if (queryIntentActivities.size() != 1) {
                for (ResolveInfo resolveInfo : queryIntentActivities) {
                    if (arrayList.contains(resolveInfo.activityInfo.packageName)) {
                        intent.setPackage(resolveInfo.activityInfo.packageName);
                        return;
                    }
                }
            }
        }
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard
    /* renamed from: a */
    void mo7825a(Class<? extends AbstractC3454c> cls) {
        m7880e();
        try {
            AbstractC3454c cVar = (AbstractC3454c) cls.newInstance();
            if (!TextUtils.isEmpty(this.f16361h) && (cVar instanceof InstallConfirm)) {
                this.f16361h = ResourceLoaderUtil.m8236d("hms_update_title");
                ((InstallConfirm) cVar).m7856a(this.f16361h);
            }
            cVar.m7878a(this);
            this.f16357d = cVar;
        } catch (IllegalAccessException | IllegalStateException | InstantiationException e) {
            HMSLog.m7975d("HiappWizard", "In showDialog, Failed to show the dialog." + e.getMessage());
        }
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard
    /* renamed from: c */
    void mo7822c() {
        m7883b(13, this.f16359f);
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard, com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public void mo7835a(int i, KeyEvent keyEvent) {
        if (this.f16358e && this.f16355b != null) {
            this.f16355b.mo7835a(i, keyEvent);
        } else if (4 == i) {
            HMSLog.m7977b("HiappWizard", "In onKeyUp, Call finish.");
            Activity d = m7881d();
            if (d != null && !d.isFinishing()) {
                d.setResult(0, null);
                d.finish();
            }
        }
    }
}
