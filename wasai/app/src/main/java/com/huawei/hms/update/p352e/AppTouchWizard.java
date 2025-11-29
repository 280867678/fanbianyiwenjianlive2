package com.huawei.hms.update.p352e;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.huawei.hms.p331i.ResourceLoaderUtil;
import com.huawei.hms.support.p344d.HMSLog;
import java.util.List;

/* renamed from: com.huawei.hms.update.e.d */
/* loaded from: classes.dex */
public class AppTouchWizard extends AbsUpdateWizard {
    /* renamed from: f */
    public int m7870f() {
        return 2007;
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard, com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public void mo7833a(Activity activity) {
        super.mo7833a(activity);
        if (this.f16356c != null) {
            this.f16359f = 7;
            if (this.f16356c.m7890g() && !TextUtils.isEmpty(this.f16361h)) {
                mo7825a(InstallConfirm.class);
            } else if (!m7869g()) {
                m7888a(8, this.f16359f);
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
        if (this.f16359f != 7 || i != m7870f()) {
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
        HMSLog.m7977b("AppTouchWizard", "Enter onCancel.");
        if (cVar instanceof InstallConfirm) {
            mo7822c();
        }
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard
    /* renamed from: b */
    public void mo7823b(AbstractC3454c cVar) {
        HMSLog.m7977b("AppTouchWizard", "Enter onDoWork.");
        if (cVar instanceof InstallConfirm) {
            cVar.m7876c();
            if (!m7869g()) {
                m7888a(8, this.f16359f);
            }
        }
    }

    /* renamed from: g */
    private boolean m7869g() {
        Activity d = m7881d();
        if (d == null || d.isFinishing() || TextUtils.isEmpty(this.f16360g)) {
            return false;
        }
        try {
            Intent intent = new Intent();
            intent.setAction("com.huawei.appmarket.intent.action.AppDetail");
            intent.putExtra("APP_PACKAGENAME", this.f16360g);
            m7871a(intent);
            d.startActivityForResult(intent, m7870f());
            return true;
        } catch (ActivityNotFoundException unused) {
            HMSLog.m7975d("AppTouchWizard", "can not open AppTouch detail page");
            return false;
        }
    }

    /* renamed from: a */
    private void m7871a(Intent intent) {
        String str;
        List<ResolveInfo> queryIntentServices = m7881d().getPackageManager().queryIntentServices(new Intent("com.apptouch.intent.action.update_hms"), 0);
        if (queryIntentServices != null && !queryIntentServices.isEmpty()) {
            for (ResolveInfo resolveInfo : queryIntentServices) {
                ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                if (serviceInfo != null) {
                    str = serviceInfo.packageName;
                    if (!TextUtils.isEmpty(str)) {
                        break;
                    }
                }
            }
        }
        str = null;
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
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
            HMSLog.m7975d("AppTouchWizard", "In showDialog, Failed to show the dialog." + e.getMessage());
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
            HMSLog.m7977b("AppTouchWizard", "In onKeyUp, Call finish.");
            Activity d = m7881d();
            if (d != null && !d.isFinishing()) {
                d.setResult(0, null);
                d.finish();
            }
        }
    }
}
