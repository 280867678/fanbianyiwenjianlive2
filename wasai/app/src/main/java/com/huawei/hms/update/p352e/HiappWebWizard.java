package com.huawei.hms.update.p352e;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.huawei.hms.p331i.ResourceLoaderUtil;
import com.huawei.hms.support.p344d.HMSLog;

/* renamed from: com.huawei.hms.update.e.i */
/* loaded from: classes.dex */
public class HiappWebWizard extends AbsUpdateWizard {
    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public boolean mo7836a(int i, int i2, Intent intent) {
        return false;
    }

    /* renamed from: f */
    public int m7861f() {
        return 2004;
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard, com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public void mo7833a(Activity activity) {
        super.mo7833a(activity);
        if (this.f16356c != null) {
            this.f16359f = 4;
            if (this.f16356c.m7890g() && !TextUtils.isEmpty(this.f16361h)) {
                mo7825a(InstallConfirm.class);
            } else if (!m7860g()) {
                m7883b(8, this.f16359f);
            }
        }
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard, com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public void mo7838a() {
        super.mo7838a();
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard, com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: b */
    public void mo7849b() {
        super.mo7849b();
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard
    /* renamed from: a */
    public void mo7828a(AbstractC3454c cVar) {
        HMSLog.m7979a("HiappWebWizard", "Enter onCancel.");
        if (cVar instanceof InstallConfirm) {
            mo7822c();
        }
    }

    @Override // com.huawei.hms.update.p352e.AbsUpdateWizard
    /* renamed from: b */
    public void mo7823b(AbstractC3454c cVar) {
        HMSLog.m7979a("HiappWebWizard", "Enter onDoWork.");
        if (cVar instanceof InstallConfirm) {
            cVar.m7876c();
            if (!m7860g()) {
                m7883b(8, this.f16359f);
            }
        }
    }

    /* renamed from: g */
    private boolean m7860g() {
        Activity d = m7881d();
        if (d == null || d.isFinishing() || this.f16356c == null || TextUtils.isEmpty(this.f16363j)) {
            return false;
        }
        try {
            ResourceLoaderUtil.m8241a(d);
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(ResourceLoaderUtil.m8236d("hms_base_vmall") + this.f16363j));
            intent.setFlags(268435456);
            d.startActivityForResult(intent, m7861f());
            m7888a(0, this.f16359f);
            return true;
        } catch (ActivityNotFoundException unused) {
            HMSLog.m7975d("HiappWebWizard", "can not find web to hold update hms apk");
            return false;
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
            HMSLog.m7975d("HiappWebWizard", "In showDialog, Failed to show the dialog." + e.getMessage());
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
        if (4 == i) {
            HMSLog.m7977b("HiappWebWizard", "In onKeyUp, Call finish.");
            Activity d = m7881d();
            if (d != null && !d.isFinishing()) {
                d.setResult(0, null);
                d.finish();
            }
        }
    }
}
