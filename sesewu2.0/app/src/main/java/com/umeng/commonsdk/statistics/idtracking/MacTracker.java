package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.g */
/* loaded from: classes.dex */
public class MacTracker extends AbstractIdTracker {

    /* renamed from: a */
    private static final String f4659a = "mac";

    /* renamed from: b */
    private Context f4660b;

    public MacTracker(Context context) {
        super(f4659a);
        this.f4660b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractIdTracker
    /* renamed from: f */
    public String mo10218f() {
        try {
            return DeviceConfig.getMac(this.f4660b);
        } catch (Exception e) {
            if (AnalyticsConstants.UM_DEBUG) {
                e.printStackTrace();
            }
            UMCrashManager.reportCrash(this.f4660b, e);
            return null;
        }
    }
}
