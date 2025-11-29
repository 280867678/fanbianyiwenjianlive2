package com.huawei.hms.p331i;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.GrsClient;
import com.huawei.hms.framework.network.grs.IQueryUrlCallBack;
import com.huawei.hms.p329g.AbstractC3349au;
import com.huawei.hms.p329g.C3350av;
import com.huawei.hms.p331i.p333b.CountryCodeBean;
import com.huawei.hms.support.p344d.HMSLog;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.slf4j.Logger;

/* renamed from: com.huawei.hms.i.d */
/* loaded from: classes.dex */
public class HMSBIInitializer {

    /* renamed from: a */
    private static final Object f16019a = new Object();

    /* renamed from: b */
    private static HMSBIInitializer f16020b;

    /* renamed from: c */
    private final Context f16021c;

    /* renamed from: d */
    private C3350av.C3351a f16022d;

    /* renamed from: e */
    private AtomicBoolean f16023e = new AtomicBoolean(false);

    private HMSBIInitializer(Context context) {
        this.f16021c = context;
        this.f16022d = new C3350av.C3351a(this.f16021c);
    }

    /* renamed from: a */
    public static HMSBIInitializer m8288a(Context context) {
        synchronized (f16019a) {
            if (f16020b == null) {
                f16020b = new HMSBIInitializer(context);
            }
        }
        return f16020b;
    }

    /* renamed from: a */
    public void m8289a() {
        boolean b = AbstractC3349au.m8638b();
        HMSLog.m7977b("HMSBIInitializer", "Builder->biInitFlag :" + b);
        if (!b) {
            boolean b2 = m8284b(this.f16021c);
            HMSLog.m7977b("HMSBIInitializer", "Builder->biSetting :" + b2);
            if (!b2 && this.f16023e.compareAndSet(false, true)) {
                String a = new CountryCodeBean(this.f16021c, false).m8299a();
                String upperCase = TextUtils.isEmpty(a) ? "CN" : a.toUpperCase(Locale.ENGLISH);
                if (GrsBaseInfo.CountryCodeSource.UNKNOWN.equalsIgnoreCase(upperCase)) {
                    HMSLog.m7975d("HMSBIInitializer", "Failed to get device issue country");
                    this.f16023e.set(false);
                    return;
                }
                new AsyncTaskC3415a().execute(upperCase);
            }
        }
    }

    /* renamed from: b */
    public static boolean m8284b(Context context) {
        if (context == null) {
            HMSLog.m7975d("HMSBIInitializer", "In getBiSetting, context is null.");
            return false;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            HMSLog.m7975d("HMSBIInitializer", "In getBiSetting, Failed to get 'PackageManager' instance.");
            return false;
        }
        try {
            ApplicationInfo applicationInfo = packageManager.getPackageInfo(context.getPackageName(), 128).applicationInfo;
            if (applicationInfo != null && applicationInfo.metaData != null) {
                return applicationInfo.metaData.getBoolean("com.huawei.hms.client.bi.setting");
            }
            HMSLog.m7977b("HMSBIInitializer", "In getBiSetting, Failed to read meta data bisetting.");
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            HMSLog.m7975d("HMSBIInitializer", "In getBiSetting, Failed to read meta data bisetting.");
            return false;
        }
    }

    /* compiled from: HMSBIInitializer.java */
    /* renamed from: com.huawei.hms.i.d$a */
    /* loaded from: classes.dex */
    private class AsyncTaskC3415a extends AsyncTask<String, Integer, Void> {
        private AsyncTaskC3415a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Void doInBackground(String... strArr) {
            HMSBIInitializer.this.m8285a(strArr[0]);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8285a(String str) {
        HMSLog.m7977b("HMSBIInitializer", "Start to query GRS");
        GrsBaseInfo grsBaseInfo = new GrsBaseInfo();
        grsBaseInfo.setIssueCountry(str);
        new GrsClient(this.f16021c, grsBaseInfo).ayncGetGrsUrl("com.huawei.cloud.opensdkhianalytics", Logger.ROOT_LOGGER_NAME, new IQueryUrlCallBack() { // from class: com.huawei.hms.i.d.1
            @Override // com.huawei.hms.framework.network.grs.IQueryUrlCallBack
            public void onCallBackSuccess(String str2) {
                if (!TextUtils.isEmpty(str2)) {
                    HMSBIInitializer.this.f16022d.m8631c(false).m8633a(false).m8632b(false).m8635a(0, str2).m8635a(1, str2).m8634a("com.huawei.hwid").m8636a();
                    HMSLog.m7977b("HMSBIInitializer", "BI URL acquired successfully");
                }
                HMSBIInitializer.this.f16023e.set(false);
            }

            @Override // com.huawei.hms.framework.network.grs.IQueryUrlCallBack
            public void onCallBackFail(int i) {
                HMSLog.m7975d("HMSBIInitializer", "get grs failed, the errorcode is " + i);
                HMSBIInitializer.this.f16023e.set(false);
            }
        });
    }
}
