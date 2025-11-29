package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;

/* renamed from: com.umeng.analytics.pro.t */
/* loaded from: classes2.dex */
public class SessionIdGenerateServiceImpl implements SessionIdGenerateService {

    /* renamed from: a */
    public long f34250a = AnalyticsConfig.f34022h;

    @Override // com.umeng.analytics.pro.SessionIdGenerateService
    /* renamed from: a */
    public long mo7208a() {
        return this.f34250a;
    }

    @Override // com.umeng.analytics.pro.SessionIdGenerateService
    /* renamed from: a */
    public String mo7206a(Context context) {
        String i = DeviceConfig.m6662i(context);
        String c = UMUtils.m6325c(context);
        long currentTimeMillis = System.currentTimeMillis();
        if (c != null) {
            return UMUtils.m6328a(currentTimeMillis + c + i);
        }
        throw new RuntimeException("Appkey is null or empty, Please check!");
    }

    @Override // com.umeng.analytics.pro.SessionIdGenerateService
    /* renamed from: a */
    public boolean mo7207a(long j, long j2) {
        long currentTimeMillis = System.currentTimeMillis();
        return (j == 0 || currentTimeMillis - j >= this.f34250a) && j2 > 0 && currentTimeMillis - j2 > this.f34250a;
    }

    @Override // com.umeng.analytics.pro.SessionIdGenerateService
    /* renamed from: a */
    public void mo7205a(Context context, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            SharedPreferences.Editor edit = PreferenceWrapper.m6519a(context).edit();
            edit.putString("session_id", str);
            edit.putLong("session_end_time", 0L);
            edit.putLong("a_start_time", currentTimeMillis);
            edit.putLong("a_end_time", 0L);
            edit.commit();
        } catch (Exception unused) {
        }
    }
}
