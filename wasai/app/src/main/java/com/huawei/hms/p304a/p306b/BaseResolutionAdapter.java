package com.huawei.hms.p304a.p306b;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.KeyEvent;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.p304a.p305a.SystemManager;
import com.huawei.hms.support.p344d.HMSLog;
import java.lang.ref.WeakReference;

/* renamed from: com.huawei.hms.a.b.a */
/* loaded from: classes.dex */
public class BaseResolutionAdapter implements IBridgeActivityDelegate {

    /* renamed from: a */
    private WeakReference<Activity> f15324a;

    /* renamed from: b */
    private String f15325b = "";

    /* renamed from: c */
    public int m9362c() {
        return 1001;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public void mo7833a(Activity activity) {
        this.f15324a = new WeakReference<>(activity);
        Intent intent = activity.getIntent();
        if (intent == null) {
            m9359f();
            return;
        }
        Bundle extras = intent.getExtras();
        this.f15325b = intent.getStringExtra("transaction_id");
        if (extras == null) {
            m9359f();
            return;
        }
        Parcelable parcelable = extras.getParcelable("resolution");
        if (parcelable == null) {
            m9359f();
        } else if (parcelable instanceof Intent) {
            activity.startActivityForResult((Intent) parcelable, 1001);
        } else if (parcelable instanceof PendingIntent) {
            try {
                activity.startIntentSenderForResult(((PendingIntent) parcelable).getIntentSender(), 1001, null, 0, 0, 0);
            } catch (IntentSender.SendIntentException unused) {
                m9359f();
                HMSLog.m7975d("BaseResolutionAdapter", "SendIntentException:exception");
            }
        }
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public void mo7838a() {
        HMSLog.m7977b("BaseResolutionAdapter", "onBridgeActivityDestroy");
        this.f15324a = null;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public boolean mo7836a(int i, int i2, Intent intent) {
        if (i != m9362c()) {
            return false;
        }
        HMSLog.m7977b("BaseResolutionAdapter", "onBridgeActivityResult");
        if (i2 == -1) {
            SystemManager.m9404a().m9403a(intent, this.f15325b);
        } else {
            SystemManager.m9404a().m9403a(null, this.f15325b);
        }
        m9361d();
        return true;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: b */
    public void mo7849b() {
        HMSLog.m7977b("BaseResolutionAdapter", "onBridgeConfigurationChanged");
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public void mo7835a(int i, KeyEvent keyEvent) {
        HMSLog.m7977b("BaseResolutionAdapter", "On key up when resolve conn error");
    }

    /* renamed from: d */
    private void m9361d() {
        Activity e = m9360e();
        if (e != null && !e.isFinishing()) {
            e.finish();
        }
    }

    /* renamed from: e */
    private Activity m9360e() {
        WeakReference<Activity> weakReference = this.f15324a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* renamed from: f */
    private void m9359f() {
        SystemManager.m9404a().m9403a(null, this.f15325b);
        m9361d();
    }
}
