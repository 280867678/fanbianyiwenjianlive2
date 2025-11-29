package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;

/* renamed from: com.umeng.analytics.pro.x */
/* loaded from: classes.dex */
class C6573x implements AbstractC6572w {

    /* renamed from: a */
    private long f24666a = AnalyticsConfig.kContinueSessionMillis;

    @Override // com.umeng.analytics.pro.AbstractC6572w
    /* renamed from: a */
    public long mo23856a() {
        return this.f24666a;
    }

    @Override // com.umeng.analytics.pro.AbstractC6572w
    /* renamed from: a */
    public String mo23857a(Context context) {
        String appkey = UMUtils.getAppkey(context);
        long currentTimeMillis = System.currentTimeMillis();
        if (appkey != null) {
            return UMUtils.MD5(currentTimeMillis + appkey + "02:00:00:00:00:00");
        }
        throw new RuntimeException("Appkey is null or empty, Please check!");
    }

    @Override // com.umeng.analytics.pro.AbstractC6572w
    /* renamed from: a */
    public void mo23858a(long j) {
        this.f24666a = j;
    }

    @Override // com.umeng.analytics.pro.AbstractC6572w
    /* renamed from: a */
    public void mo23859a(Context context, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            SharedPreferences.Editor edit = PreferenceWrapper.getDefault(context).edit();
            edit.putString("session_id", str);
            edit.putLong(C6568u.f24647b, 0L);
            edit.putLong(C6568u.f24650e, currentTimeMillis);
            edit.putLong(C6568u.f24651f, 0L);
            edit.commit();
        } catch (Exception unused) {
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6572w
    /* renamed from: a */
    public boolean mo23860a(long j, long j2) {
        long currentTimeMillis = System.currentTimeMillis();
        return (j == 0 || currentTimeMillis - j >= this.f24666a) && j2 > 0 && currentTimeMillis - j2 > this.f24666a;
    }
}
