package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.d */
/* loaded from: classes2.dex */
public class IDMD5Tracker extends AbstractIdTracker {

    /* renamed from: f */
    public Context f34824f;

    public IDMD5Tracker(Context context) {
        super("idmd5");
        this.f34824f = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractIdTracker
    /* renamed from: f */
    public String mo6520f() {
        return DeviceConfig.m6659l(this.f34824f);
    }
}
