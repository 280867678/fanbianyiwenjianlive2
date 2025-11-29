package com.huawei.hms.p304a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Looper;
import com.huawei.hms.activity.BridgeActivity;
import com.huawei.hms.p304a.p305a.SystemManager;
import com.huawei.hms.p304a.p305a.SystemObserver;
import com.huawei.hms.p304a.p306b.UpdateAdapter;
import com.huawei.hms.p331i.Checker;
import com.huawei.hms.p331i.HMSPackageManager;
import com.huawei.hms.p331i.PackageManagerHelper;
import com.huawei.hms.support.p344d.HMSLog;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.huawei.hms.a.a */
/* loaded from: classes.dex */
public class AvailableAdapter {

    /* renamed from: c */
    private static AtomicBoolean f15300c = new AtomicBoolean(false);

    /* renamed from: d */
    private static int f15301d = 0;

    /* renamed from: a */
    private final int f15302a;

    /* renamed from: b */
    private AbstractC3217a f15303b;

    /* renamed from: e */
    private SystemObserver f15304e = new SystemObserver() { // from class: com.huawei.hms.a.a.1
        @Override // com.huawei.hms.p304a.p305a.SystemObserver
        /* renamed from: a */
        public boolean mo9363a(Intent intent, String str) {
            return false;
        }

        @Override // com.huawei.hms.p304a.p305a.SystemObserver
        /* renamed from: a */
        public boolean mo9364a(int i) {
            AbstractC3217a c = AvailableAdapter.this.m9405c();
            if (c == null) {
                HMSLog.m7975d("AvailableAdapter", "onUpdateResult baseCallBack null");
                return true;
            }
            c.mo9140a(i);
            int unused = AvailableAdapter.f15301d = i;
            HMSLog.m7977b("AvailableAdapter", "user response " + AvailableAdapter.f15301d);
            AvailableAdapter.f15300c.set(false);
            return true;
        }
    };

    /* compiled from: AvailableAdapter.java */
    /* renamed from: com.huawei.hms.a.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC3217a {
        /* renamed from: a */
        void mo9140a(int i);
    }

    /* renamed from: a */
    public boolean m9411a(int i) {
        switch (i) {
            case 1:
            case 2:
                return true;
            default:
                return false;
        }
    }

    public AvailableAdapter(int i) {
        this.f15302a = i;
    }

    /* renamed from: a */
    public int m9409a(Context context) {
        Checker.m8318a(context, "context must not be null.");
        if (Build.VERSION.SDK_INT < 16) {
            HMSLog.m7977b("AvailableAdapter", "HMS can not be supported under android 4.1");
            return 21;
        }
        HMSPackageManager a = HMSPackageManager.m8279a(context);
        PackageManagerHelper.EnumC3418a a2 = a.m8281a();
        if (PackageManagerHelper.EnumC3418a.NOT_INSTALLED.equals(a2)) {
            HMSLog.m7977b("AvailableAdapter", "HMS is not installed");
            return 1;
        } else if (PackageManagerHelper.EnumC3418a.DISABLED.equals(a2)) {
            HMSLog.m7977b("AvailableAdapter", "HMS is disabled");
            return 3;
        } else if (!a.m8276b(this.f15302a)) {
            return 0;
        } else {
            HMSLog.m7977b("AvailableAdapter", "The current version does not meet the minimum version requirements");
            return 2;
        }
    }

    /* renamed from: a */
    public void m9410a(Activity activity, AbstractC3217a aVar) {
        boolean z;
        int i = 0;
        if (HMSPackageManager.m8279a(activity).m8275c() >= 40000000) {
            HMSLog.m7977b("AvailableAdapter", "enter 4.0 HmsCore upgrade process");
            z = true;
        } else {
            z = false;
        }
        if (f15300c.compareAndSet(false, true)) {
            HMSLog.m7977b("AvailableAdapter", "Start to resolution for the 1st time.");
        } else if (Looper.getMainLooper() == Looper.myLooper()) {
            HMSLog.m7977b("AvailableAdapter", "main thread invokes resolution.");
        } else {
            HMSLog.m7977b("AvailableAdapter", "Another thread start to resolution.");
            while (f15300c.get()) {
                if (i >= 300) {
                    HMSLog.m7977b("AvailableAdapter", "Previous popup is not handled by user or download has not finished within 1min.");
                    if (aVar != null) {
                        aVar.mo9140a(27);
                        return;
                    }
                    return;
                }
                try {
                    HMSLog.m7979a("AvailableAdapter", "Concurrent startResolution thread is waiting.");
                    Thread.sleep(200L);
                    i++;
                } catch (InterruptedException unused) {
                    HMSLog.m7979a("AvailableAdapter", "Concurrent startResolution thread waiting is interrupted.");
                }
            }
            HMSLog.m7977b("AvailableAdapter", "Concurrent startResolution thread waiting finished.");
            if (aVar != null) {
                aVar.mo9140a(f15301d);
                return;
            }
            return;
        }
        HMSLog.m7977b("AvailableAdapter", "startResolution");
        if (activity != null && aVar != null) {
            this.f15303b = aVar;
            SystemManager.m9402b().mo9398a(this.f15304e);
            Intent a = BridgeActivity.m9290a(activity, UpdateAdapter.class.getName());
            a.putExtra("update_version", this.f15302a);
            a.putExtra("new_update", z);
            activity.startActivity(a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public AbstractC3217a m9405c() {
        return this.f15303b;
    }
}
