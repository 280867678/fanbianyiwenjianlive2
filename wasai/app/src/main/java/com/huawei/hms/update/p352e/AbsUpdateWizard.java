package com.huawei.hms.update.p352e;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.view.KeyEvent;
import com.huawei.hms.activity.IBridgeActivityDelegate;
import com.huawei.hms.common.p315b.AGCUtils;
import com.huawei.hms.p312b.SystemUtils;
import com.huawei.hms.p331i.NetWorkUtil;
import com.huawei.hms.p331i.PackageManagerHelper;
import com.huawei.hms.support.p343c.HiAnalyticsUtils;
import com.huawei.hms.support.p344d.HMSLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: com.huawei.hms.update.e.b */
/* loaded from: classes.dex */
public abstract class AbsUpdateWizard implements IBridgeActivityDelegate {

    /* renamed from: a */
    public WeakReference<Activity> f16354a;

    /* renamed from: b */
    public IBridgeActivityDelegate f16355b;

    /* renamed from: c */
    protected UpdateBean f16356c = null;

    /* renamed from: d */
    protected AbstractC3454c f16357d = null;

    /* renamed from: e */
    protected boolean f16358e = false;

    /* renamed from: f */
    protected int f16359f = -1;

    /* renamed from: g */
    protected String f16360g = null;

    /* renamed from: h */
    protected String f16361h = null;

    /* renamed from: i */
    protected int f16362i = 0;

    /* renamed from: j */
    protected String f16363j = null;

    /* renamed from: a */
    public void mo7828a(AbstractC3454c cVar) {
    }

    /* renamed from: a */
    abstract void mo7825a(Class<? extends AbstractC3454c> cls);

    /* renamed from: b */
    public void mo7823b(AbstractC3454c cVar) {
    }

    /* renamed from: c */
    abstract void mo7822c();

    /* renamed from: a */
    public static String m7889a(int i) {
        if (i == 0) {
            return SilentUpdateWizard.class.getName();
        }
        if (i == 2) {
            return GooglePlayWizard.class.getName();
        }
        switch (i) {
            case 4:
                return HiappWebWizard.class.getName();
            case 5:
                return HiappWizard.class.getName();
            case 6:
                return UpdateWizard.class.getName();
            case 7:
                return AppTouchWizard.class.getName();
            default:
                return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public Activity m7881d() {
        WeakReference<Activity> weakReference = this.f16354a;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public void mo7833a(Activity activity) {
        this.f16354a = new WeakReference<>(activity);
        if (this.f16356c == null) {
            Intent intent = activity.getIntent();
            if (intent != null) {
                this.f16356c = (UpdateBean) intent.getSerializableExtra("intent.extra.update.info");
                if (this.f16356c == null) {
                    return;
                }
            } else {
                return;
            }
        }
        this.f16360g = this.f16356c.m7898b();
        this.f16361h = this.f16356c.m7892e();
        this.f16362i = this.f16356c.m7895c();
        this.f16363j = this.f16356c.m7893d();
        this.f16355b = null;
        this.f16358e = false;
        this.f16359f = -1;
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public void mo7838a() {
        IBridgeActivityDelegate aVar;
        this.f16354a = null;
        m7880e();
        if (this.f16358e && (aVar = this.f16355b) != null) {
            aVar.mo7838a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: b */
    public void mo7849b() {
        IBridgeActivityDelegate aVar;
        if (!this.f16358e || (aVar = this.f16355b) == null) {
            AbstractC3454c cVar = this.f16357d;
            if (cVar != null) {
                Class<?> cls = cVar.getClass();
                this.f16357d.m7876c();
                this.f16357d = null;
                mo7825a((Class<? extends AbstractC3454c>) cls);
                return;
            }
            return;
        }
        aVar.mo7849b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public void m7880e() {
        AbstractC3454c cVar = this.f16357d;
        if (cVar != null) {
            try {
                cVar.m7876c();
                this.f16357d = null;
            } catch (IllegalStateException e) {
                HMSLog.m7975d("AbsUpdateWizard", "In dismissDialog, Failed to dismiss the dialog." + e.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m7888a(int i, int i2) {
        if (!SystemUtils.m9285a()) {
            HMSLog.m7977b("AbsUpdateWizard", "not ChinaROM ");
            return;
        }
        Activity d = m7881d();
        if (d != null && !d.isFinishing()) {
            int b = new PackageManagerHelper(d).m8246b(this.f16360g);
            HashMap hashMap = new HashMap();
            hashMap.put("package", d.getPackageName());
            hashMap.put("target_package", this.f16360g);
            hashMap.put("target_ver", String.valueOf(b));
            hashMap.put("sdk_ver", String.valueOf(50000301));
            hashMap.put("app_id", AGCUtils.m9179a(d));
            hashMap.put("trigger_api", "core.connnect");
            hashMap.put("update_type", String.valueOf(i2));
            hashMap.put("net_type", String.valueOf(NetWorkUtil.m8251a(d)));
            hashMap.put("result", m7882c(i, i2));
            HiAnalyticsUtils.m7992a().m7989a(d, "HMS_SDK_UPDATE", hashMap);
        }
    }

    /* renamed from: c */
    private String m7882c(int i, int i2) {
        String valueOf = String.valueOf(i);
        if (i2 == 0) {
            return "0000" + valueOf;
        } else if (i2 != 2) {
            switch (i2) {
                case 4:
                    return "6000" + valueOf;
                case 5:
                    return "5000" + valueOf;
                case 6:
                    return "4000" + valueOf;
                default:
                    return valueOf;
            }
        } else {
            return "2000" + valueOf;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean m7884a(boolean z) {
        Activity d = m7881d();
        if (d == null) {
            return false;
        }
        ArrayList f = this.f16356c.m7891f();
        if (f.size() > 0) {
            f.remove(0);
        }
        if (this.f16355b == null) {
            m7885a(f);
        }
        if (this.f16355b == null) {
            return false;
        }
        this.f16358e = true;
        this.f16356c.m7900a(f);
        this.f16356c.m7896b(z);
        IBridgeActivityDelegate aVar = this.f16355b;
        if (aVar instanceof AbsUpdateWizard) {
            ((AbsUpdateWizard) aVar).m7887a(this.f16356c);
        }
        this.f16355b.mo7833a(d);
        return true;
    }

    /* renamed from: a */
    private void m7885a(ArrayList arrayList) {
        String a = (arrayList == null || arrayList.size() <= 0) ? null : m7889a(((Integer) arrayList.get(0)).intValue());
        if (a != null) {
            try {
                this.f16355b = (IBridgeActivityDelegate) Class.forName(a).asSubclass(IBridgeActivityDelegate.class).newInstance();
            } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException e) {
                HMSLog.m7975d("AbsUpdateWizard", "getBridgeActivityDelegate error" + e.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m7883b(int i, int i2) {
        Activity d = m7881d();
        if (d != null && !d.isFinishing()) {
            m7888a(i, i2);
            Intent intent = new Intent();
            intent.putExtra("intent.extra.DELEGATE_CLASS_OBJECT", getClass().getName());
            intent.putExtra("intent.extra.RESULT", i);
            d.setResult(-1, intent);
            d.finish();
        }
    }

    @Override // com.huawei.hms.activity.IBridgeActivityDelegate
    /* renamed from: a */
    public void mo7835a(int i, KeyEvent keyEvent) {
        IBridgeActivityDelegate aVar;
        if (this.f16358e && (aVar = this.f16355b) != null) {
            aVar.mo7835a(i, keyEvent);
        }
    }

    /* renamed from: a */
    private void m7887a(UpdateBean aVar) {
        this.f16356c = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public boolean m7886a(String str, int i) {
        Activity d;
        return !TextUtils.isEmpty(str) && (d = m7881d()) != null && !d.isFinishing() && new PackageManagerHelper(d).m8246b(str) >= i;
    }
}
