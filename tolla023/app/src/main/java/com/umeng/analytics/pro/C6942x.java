package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;

/* renamed from: com.umeng.analytics.pro.x */
/* loaded from: classes2.dex */
class C6942x implements AbstractC6941w {

    /* renamed from: a */
    private long f27585a = AnalyticsConfig.kContinueSessionMillis;

    @Override // com.umeng.analytics.pro.AbstractC6941w
    /* renamed from: a */
    public long mo3621a() {
        return this.f27585a;
    }

    @Override // com.umeng.analytics.pro.AbstractC6941w
    /* renamed from: a */
    public String mo3618a(Context context) {
        String appkey = UMUtils.getAppkey(context);
        long currentTimeMillis = System.currentTimeMillis();
        if (appkey != null) {
            return UMUtils.MD5(currentTimeMillis + appkey + "02:00:00:00:00:00");
        }
        throw new RuntimeException("Appkey is null or empty, Please check!");
    }

    @Override // com.umeng.analytics.pro.AbstractC6941w
    /* renamed from: a */
    public void mo3620a(long j) {
        this.f27585a = j;
    }

    @Override // com.umeng.analytics.pro.AbstractC6941w
    /* renamed from: a */
    public void mo3617a(Context context, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            SharedPreferences.Editor edit = PreferenceWrapper.getDefault(context).edit();
            edit.putString("session_id", str);
            edit.putLong(C6937u.f27566b, 0L);
            edit.putLong(C6937u.f27569e, currentTimeMillis);
            edit.putLong(C6937u.f27570f, 0L);
            edit.commit();
        } catch (Exception unused) {
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6941w
    /* renamed from: a */
    public boolean mo3619a(long j, long j2) {
        long currentTimeMillis = System.currentTimeMillis();
        return (j == 0 || currentTimeMillis - j >= this.f27585a) && j2 > 0 && currentTimeMillis - j2 > this.f27585a;
    }
}
