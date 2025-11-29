package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.g */
/* loaded from: classes2.dex */
public class C7085g extends AbstractC7078a {

    /* renamed from: a */
    private static final String f28806a = "mac";

    /* renamed from: b */
    private Context f28807b;

    public C7085g(Context context) {
        super(f28806a);
        this.f28807b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC7078a
    /* renamed from: f */
    public String mo3155f() {
        try {
            return DeviceConfig.getMac(this.f28807b);
        } catch (Exception e) {
            if (AnalyticsConstants.UM_DEBUG) {
                e.printStackTrace();
            }
            UMCrashManager.reportCrash(this.f28807b, e);
            return null;
        }
    }
}
