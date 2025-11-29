package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.g */
/* loaded from: classes.dex */
public class C6716g extends AbstractC6709a {

    /* renamed from: a */
    private static final String f25199a = "mac";

    /* renamed from: b */
    private Context f25200b;

    public C6716g(Context context) {
        super(f25199a);
        this.f25200b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC6709a
    /* renamed from: f */
    public String mo24058f() {
        try {
            return DeviceConfig.getMac(this.f25200b);
        } catch (Exception e) {
            if (AnalyticsConstants.UM_DEBUG) {
                e.printStackTrace();
            }
            UMCrashManager.reportCrash(this.f25200b, e);
            return null;
        }
    }
}
