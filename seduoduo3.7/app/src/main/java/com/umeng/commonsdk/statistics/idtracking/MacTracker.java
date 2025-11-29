package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.g */
/* loaded from: classes2.dex */
public class MacTracker extends AbstractIdTracker {

    /* renamed from: f */
    public Context f34837f;

    public MacTracker(Context context) {
        super("mac");
        this.f34837f = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractIdTracker
    /* renamed from: f */
    public String mo6520f() {
        try {
            return DeviceConfig.m6651t(this.f34837f);
        } catch (Exception e) {
            if (AnalyticsConstants.f34725d) {
                e.printStackTrace();
            }
            UMCrashManager.m7016a(this.f34837f, e);
            return null;
        }
    }
}
