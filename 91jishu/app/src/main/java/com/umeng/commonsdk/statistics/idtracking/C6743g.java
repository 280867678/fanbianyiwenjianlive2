package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.g */
/* loaded from: classes.dex */
public class C6743g extends AbstractC6736a {

    /* renamed from: a */
    private static final String f28048a = "mac";

    /* renamed from: b */
    private Context f28049b;

    public C6743g(Context context) {
        super(f28048a);
        this.f28049b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC6736a
    /* renamed from: f */
    public String mo3026f() {
        try {
            return DeviceConfig.getMac(this.f28049b);
        } catch (Exception e) {
            if (AnalyticsConstants.UM_DEBUG) {
                e.printStackTrace();
            }
            UMCrashManager.reportCrash(this.f28049b, e);
            return null;
        }
    }
}
