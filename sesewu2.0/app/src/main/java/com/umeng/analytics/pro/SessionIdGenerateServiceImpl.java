package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;

/* renamed from: com.umeng.analytics.pro.t */
/* loaded from: classes.dex */
public class SessionIdGenerateServiceImpl implements SessionIdGenerateService {

    /* renamed from: a */
    private long f3843a = AnalyticsConfig.kContinueSessionMillis;

    @Override // com.umeng.analytics.pro.SessionIdGenerateService
    /* renamed from: a */
    public void mo11072a(long j) {
        this.f3843a = j;
    }

    @Override // com.umeng.analytics.pro.SessionIdGenerateService
    /* renamed from: a */
    public long mo11073a() {
        return this.f3843a;
    }

    @Override // com.umeng.analytics.pro.SessionIdGenerateService
    /* renamed from: a */
    public String mo11070a(Context context) {
        String deviceId = DeviceConfig.getDeviceId(context);
        String appkey = UMUtils.getAppkey(context);
        long currentTimeMillis = System.currentTimeMillis();
        if (appkey != null) {
            return UMUtils.MD5(currentTimeMillis + appkey + deviceId);
        }
        throw new RuntimeException("Appkey is null or empty, Please check!");
    }

    @Override // com.umeng.analytics.pro.SessionIdGenerateService
    /* renamed from: a */
    public boolean mo11071a(long j, long j2) {
        long currentTimeMillis = System.currentTimeMillis();
        return (j == 0 || currentTimeMillis - j >= this.f3843a) && j2 > 0 && currentTimeMillis - j2 > this.f3843a;
    }

    @Override // com.umeng.analytics.pro.SessionIdGenerateService
    /* renamed from: a */
    public void mo11069a(Context context, String str) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            SharedPreferences.Editor edit = PreferenceWrapper.getDefault(context).edit();
            edit.putString(SessionTracker.f3830c, str);
            edit.putLong(SessionTracker.f3829b, 0L);
            edit.putLong(SessionTracker.f3832e, currentTimeMillis);
            edit.putLong(SessionTracker.f3833f, 0L);
            edit.commit();
        } catch (Exception unused) {
        }
    }
}
