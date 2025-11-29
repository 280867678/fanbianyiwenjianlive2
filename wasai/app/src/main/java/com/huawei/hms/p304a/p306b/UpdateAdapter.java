package com.huawei.hms.p304a.p306b;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.p304a.p305a.SystemManager;
import com.huawei.hms.p331i.HMSPackageManager;
import com.huawei.hms.p331i.PackageManagerHelper;
import com.huawei.hms.p331i.ResourceLoaderUtil;
import com.huawei.hms.support.p344d.HMSLog;
import com.huawei.hms.update.p351d.HMSPublishStateHolder;
import com.huawei.hms.update.p351d.UpdateManager;
import com.huawei.hms.update.p352e.UpdateBean;
import com.huawei.updatesdk.C3477a;
import com.huawei.updatesdk.service.otaupdate.AbstractC3579a;
import com.huawei.updatesdk.service.p371b.p372a.C3527a;
import java.io.Serializable;
import java.lang.ref.WeakReference;

/* renamed from: com.huawei.hms.a.b.b */
/* loaded from: classes.dex */
public class UpdateAdapter implements IBridgeActivityDelegate {

    /* renamed from: a */
    private WeakReference<Activity> f15326a;

    /* renamed from: b */
    private int f15327b;

    /* renamed from: c */
    private UpdateBean f15328c;

    /* renamed from: d */
    private String f15329d;

    /* renamed from: c */
    public int m9352c() {
        return 1001;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public void mo7833a(Activity activity) {
        this.f15326a = new WeakReference<>(activity);
        Intent intent = activity.getIntent();
        if (intent == null) {
            m9347h();
            return;
        }
        this.f15327b = intent.getIntExtra("update_version", 0);
        if (this.f15327b == 0) {
            m9347h();
        } else if (intent.getBooleanExtra("new_update", false)) {
            HMSLog.m7977b("UpdateAdapter", "4.0 framework HMSCore upgrade process");
            String b = HMSPackageManager.m8279a(activity.getApplicationContext()).m8277b();
            ComponentName componentName = new ComponentName(b, "com.huawei.hms.fwksdk.stub.UpdateStubActivity");
            Intent intent2 = new Intent();
            intent2.putExtra("kpms_key_caller_packagename", activity.getApplicationContext().getPackageName());
            intent2.putExtra("kitUpdatePackageName", b);
            intent2.setComponent(componentName);
            activity.startActivityForResult(intent2, 1001);
        } else {
            HMSPackageManager a = HMSPackageManager.m8279a(activity);
            if (!PackageManagerHelper.EnumC3418a.NOT_INSTALLED.equals(a.m8281a())) {
                this.f15329d = a.m8277b();
                m9350e();
            } else if (HMSPublishStateHolder.m7923a() == 0) {
                m9351d();
            } else if (HMSPublishStateHolder.m7923a() == 1) {
                this.f15329d = "com.huawei.hms";
                m9350e();
            } else {
                this.f15329d = "com.huawei.hwid";
                m9350e();
            }
        }
    }

    /* renamed from: d */
    private void m9351d() {
        C3477a.m7801a(m9348g(), "com.huawei.hms", new AbstractC3579a() { // from class: com.huawei.hms.a.b.b.1
            @Override // com.huawei.updatesdk.service.otaupdate.AbstractC3579a
            /* renamed from: a */
            public void mo7397a(Intent intent) {
                if (intent != null) {
                    try {
                        int intExtra = intent.getIntExtra("status", -99);
                        HMSLog.m7977b("UpdateAdapter", "CheckUpdateCallBack status is " + intExtra);
                        String stringExtra = intent.getStringExtra("failreason");
                        if (!TextUtils.isEmpty(stringExtra)) {
                            HMSLog.m7975d("UpdateAdapter", "checkTargetAppUpdate reason is " + stringExtra);
                        }
                        if (intExtra == 7) {
                            Serializable serializableExtra = intent.getSerializableExtra("updatesdk_update_info");
                            if (serializableExtra instanceof C3527a) {
                                String g = ((C3527a) serializableExtra).m7576g();
                                if (g.equalsIgnoreCase("com.huawei.hms")) {
                                    HMSLog.m7977b("UpdateAdapter", "com.huawei.hms has already be published");
                                    UpdateAdapter.this.f15329d = g;
                                    HMSPublishStateHolder.m7922a(1);
                                }
                            }
                        }
                    } catch (Exception e) {
                        HMSLog.m7975d("UpdateAdapter", "intent has some error" + e.getMessage());
                    }
                }
                if (UpdateAdapter.this.f15329d == null) {
                    if (HMSPublishStateHolder.m7923a() != 1) {
                        HMSPublishStateHolder.m7922a(2);
                    }
                    UpdateAdapter.this.f15329d = "com.huawei.hwid";
                }
                UpdateAdapter.this.m9350e();
            }

            @Override // com.huawei.updatesdk.service.otaupdate.AbstractC3579a
            /* renamed from: b */
            public void mo7395b(Intent intent) {
                if (HMSPublishStateHolder.m7923a() != 1) {
                    HMSPublishStateHolder.m7922a(2);
                }
                UpdateAdapter.this.f15329d = "com.huawei.hwid";
                UpdateAdapter.this.m9350e();
            }

            @Override // com.huawei.updatesdk.service.otaupdate.AbstractC3579a
            /* renamed from: a */
            public void mo7398a(int i) {
                HMSLog.m7975d("UpdateAdapter", "onMarketStoreError responseCode: " + i);
                if (HMSPublishStateHolder.m7923a() != 1) {
                    HMSPublishStateHolder.m7922a(2);
                }
                UpdateAdapter.this.f15329d = "com.huawei.hwid";
                UpdateAdapter.this.m9350e();
            }

            @Override // com.huawei.updatesdk.service.otaupdate.AbstractC3579a
            /* renamed from: b */
            public void mo7396b(int i) {
                HMSLog.m7975d("UpdateAdapter", "onUpdateStoreError responseCode: " + i);
                if (HMSPublishStateHolder.m7923a() != 1) {
                    HMSPublishStateHolder.m7922a(2);
                }
                UpdateAdapter.this.f15329d = "com.huawei.hwid";
                UpdateAdapter.this.m9350e();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m9350e() {
        Activity g = m9348g();
        UpdateBean aVar = new UpdateBean();
        aVar.m7899a(true);
        HMSLog.m7977b("UpdateAdapter", "target HMS Core packageName is " + this.f15329d);
        aVar.m7901a(this.f15329d);
        aVar.m7903a(this.f15327b);
        aVar.m7897b("C10132067");
        if (ResourceLoaderUtil.m8242a() == null) {
            ResourceLoaderUtil.m8241a(g.getApplicationContext());
        }
        aVar.m7894c(ResourceLoaderUtil.m8236d("hms_update_title"));
        this.f15328c = aVar;
        HMSLog.m7977b("UpdateAdapter", "old framework HMSCore upgrade process");
        UpdateManager.m7921a(g, 1001, aVar);
        this.f15328c = null;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public void mo7838a() {
        HMSLog.m7977b("UpdateAdapter", "onBridgeActivityDestroy");
        this.f15326a = null;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public boolean mo7836a(int i, int i2, Intent intent) {
        if (i != m9352c()) {
            this.f15328c = null;
            return false;
        }
        HMSLog.m7977b("UpdateAdapter", "onBridgeActivityResult");
        if (i2 == 1214) {
            HMSLog.m7977b("UpdateAdapter", "Enter update escape route");
            Activity g = m9348g();
            if (g == null) {
                HMSLog.m7975d("UpdateAdapter", "bridgeActivity is null, update escape failed ");
                this.f15328c = null;
                return true;
            }
            UpdateManager.m7921a(g, 1001, this.f15328c);
            this.f15328c = null;
        }
        if (i2 == -1) {
            if (intent != null) {
                if (intent.getIntExtra("kit_update_result", 0) == 1) {
                    HMSLog.m7977b("UpdateAdapter", "new framework update process,Error resolved successfully!");
                    SystemManager.m9404a().a(0);
                    this.f15328c = null;
                    m9349f();
                    return true;
                }
                int intExtra = intent.getIntExtra("intent.extra.RESULT", -1);
                if (intExtra == 0) {
                    HMSLog.m7977b("UpdateAdapter", "Error resolved successfully!");
                    SystemManager.m9404a().a(0);
                } else if (intExtra == 13) {
                    HMSLog.m7977b("UpdateAdapter", "Resolve error process canceled by user!");
                    SystemManager.m9404a().a(13);
                } else if (intExtra == 8) {
                    HMSLog.m7977b("UpdateAdapter", "Internal error occurred, recommended retry.");
                    SystemManager.m9404a().a(8);
                } else {
                    HMSLog.m7977b("UpdateAdapter", "Other error codes.");
                    SystemManager.m9404a().a(intExtra);
                }
            }
        } else if (i2 == 0) {
            HMSLog.m7977b("UpdateAdapter", "Activity.RESULT_CANCELED");
            this.f15328c = null;
            Activity g2 = m9348g();
            if (g2 == null) {
                return true;
            }
            if (m9358a(g2, HMSPackageManager.m8279a(g2.getApplicationContext()).m8277b(), this.f15327b)) {
                HMSLog.m7977b("UpdateAdapter", "Resolve error, process canceled by user clicking back button!");
                SystemManager.m9404a().a(13);
            } else {
                SystemManager.m9404a().a(0);
            }
        }
        m9349f();
        return true;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: b */
    public void mo7849b() {
        HMSLog.m7977b("UpdateAdapter", "onBridgeConfigurationChanged");
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public void mo7835a(int i, KeyEvent keyEvent) {
        HMSLog.m7977b("UpdateAdapter", "On key up when resolve conn error");
    }

    /* renamed from: f */
    private void m9349f() {
        Activity g = m9348g();
        if (g != null && !g.isFinishing()) {
            g.finish();
        }
    }

    /* renamed from: g */
    private Activity m9348g() {
        WeakReference<Activity> weakReference = this.f15326a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* renamed from: a */
    private boolean m9358a(Context context, String str, int i) {
        if (context == null || TextUtils.isEmpty(str) || i == 0) {
            return false;
        }
        PackageManagerHelper iVar = new PackageManagerHelper(context);
        return PackageManagerHelper.EnumC3418a.NOT_INSTALLED.equals(iVar.m8248a(str)) || iVar.m8246b(str) < i;
    }

    /* renamed from: h */
    private void m9347h() {
        SystemManager.m9404a().a(8);
        m9349f();
    }
}
