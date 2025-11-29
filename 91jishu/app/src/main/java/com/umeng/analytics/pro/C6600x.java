package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;

/* renamed from: com.umeng.analytics.pro.x */
/* loaded from: classes.dex */
class C6600x implements AbstractC6599w {

    /* renamed from: a */
    private long f26827a = AnalyticsConfig.kContinueSessionMillis;

    @Override // com.umeng.analytics.pro.AbstractC6599w
    /* renamed from: a */
    public long mo3492a() {
        return this.f26827a;
    }

    @Override // com.umeng.analytics.pro.AbstractC6599w
    /* renamed from: a */
    public String mo3489a(Context context) {
        String appkey = UMUtils.getAppkey(context);
        long currentTimeMillis = System.currentTimeMillis();
        if (appkey != null) {
            return UMUtils.MD5(currentTimeMillis + appkey + "02:00:00:00:00:00");
        }
        throw new RuntimeException("Appkey is null or empty, Please check!");
    }

    @Override // com.umeng.analytics.pro.AbstractC6599w
    /* renamed from: a */
    public void mo3491a(long j) {
        this.f26827a = j;
    }

    @Override // com.umeng.analytics.pro.AbstractC6599w
    /* renamed from: a */
    public void mo3488a(Context context, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            SharedPreferences.Editor edit = PreferenceWrapper.getDefault(context).edit();
            edit.putString("session_id", str);
            edit.putLong(C6595u.f26808b, 0L);
            edit.putLong(C6595u.f26811e, currentTimeMillis);
            edit.putLong(C6595u.f26812f, 0L);
            edit.commit();
        } catch (Exception unused) {
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6599w
    /* renamed from: a */
    public boolean mo3490a(long j, long j2) {
        long currentTimeMillis = System.currentTimeMillis();
        return (j == 0 || currentTimeMillis - j >= this.f26827a) && j2 > 0 && currentTimeMillis - j2 > this.f26827a;
    }
}
