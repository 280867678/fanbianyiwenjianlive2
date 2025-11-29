package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* compiled from: MacTracker.java */
/* loaded from: classes6.dex */
public class g extends a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f5244a = "mac";

    /* renamed from: b  reason: collision with root package name */
    private Context f5245b;

    public g(Context context) {
        super(f5244a);
        this.f5245b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.a
    public String f() {
        try {
            return DeviceConfig.getMac(this.f5245b);
        } catch (Exception e) {
            if (AnalyticsConstants.UM_DEBUG) {
                e.printStackTrace();
            }
            UMCrashManager.reportCrash(this.f5245b, e);
            return null;
        }
    }
}
