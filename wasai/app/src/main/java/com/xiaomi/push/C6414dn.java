package com.xiaomi.push;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6302ai;
import com.xiaomi.push.service.C6665aq;

/* renamed from: com.xiaomi.push.dn */
/* loaded from: classes2.dex */
public class C6414dn {

    /* renamed from: a */
    private static volatile C6414dn f24271a;

    /* renamed from: a */
    private Context f24272a;

    private C6414dn(Context context) {
        this.f24272a = context;
    }

    /* renamed from: a */
    private int m2264a(int i) {
        return Math.max(60, i);
    }

    /* renamed from: a */
    public static C6414dn m2263a(Context context) {
        if (f24271a == null) {
            synchronized (C6414dn.class) {
                if (f24271a == null) {
                    f24271a = new C6414dn(context);
                }
            }
        }
        return f24271a;
    }

    /* renamed from: a */
    private void m2261a(C6665aq aqVar, C6302ai aiVar, boolean z) {
        if (aqVar.m677a(EnumC6549hk.UploadSwitch.m1596a(), true)) {
            C6419ds dsVar = new C6419ds(this.f24272a);
            if (z) {
                aiVar.m2684a((C6302ai.AbstractRunnableC6303a) dsVar, m2264a(aqVar.m679a(EnumC6549hk.UploadFrequency.m1596a(), 86400)));
            } else {
                aiVar.m2685a((C6302ai.AbstractRunnableC6303a) dsVar);
            }
        }
    }

    /* renamed from: a */
    private boolean m2265a() {
        if (Build.VERSION.SDK_INT >= 14) {
            try {
                ((Application) (this.f24272a instanceof Application ? this.f24272a : this.f24272a.getApplicationContext())).registerActivityLifecycleCallbacks(new C6408dh(this.f24272a, String.valueOf(System.currentTimeMillis() / 1000)));
                return true;
            } catch (Exception e) {
                AbstractC6188c.m3170a(e);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m2260b() {
        C6302ai a = C6302ai.m2687a(this.f24272a);
        C6665aq a2 = C6665aq.m676a(this.f24272a);
        SharedPreferences sharedPreferences = this.f24272a.getSharedPreferences("mipush_extra", 0);
        long currentTimeMillis = System.currentTimeMillis();
        long j = sharedPreferences.getLong("first_try_ts", currentTimeMillis);
        if (j == currentTimeMillis) {
            sharedPreferences.edit().putLong("first_try_ts", currentTimeMillis).commit();
        }
        if (Math.abs(currentTimeMillis - j) >= 172800000) {
            m2261a(a2, a, false);
            if (a2.m677a(EnumC6549hk.StorageCollectionSwitch.m1596a(), true)) {
                int a3 = m2264a(a2.m679a(EnumC6549hk.StorageCollectionFrequency.m1596a(), 86400));
                a.m2683a(new C6418dr(this.f24272a, a3), a3, 0);
            }
            boolean a4 = a2.m677a(EnumC6549hk.AppIsInstalledCollectionSwitch.m1596a(), false);
            String a5 = a2.m678a(EnumC6549hk.AppIsInstalledList.m1596a(), (String) null);
            if (a4 && !TextUtils.isEmpty(a5)) {
                int a6 = m2264a(a2.m679a(EnumC6549hk.AppIsInstalledCollectionFrequency.m1596a(), 86400));
                a.m2683a(new C6416dp(this.f24272a, a6, a5), a6, 0);
            }
            if (a2.m677a(EnumC6549hk.ActivityTSSwitch.m1596a(), false)) {
                m2265a();
            }
            m2261a(a2, a, true);
        }
    }

    /* renamed from: a */
    public void m2266a() {
        C6302ai.m2687a(this.f24272a).m2678a(new RunnableC6415do(this));
    }
}
