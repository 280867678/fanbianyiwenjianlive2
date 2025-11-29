package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.f */
/* loaded from: classes2.dex */
public class ImeiTracker extends AbstractIdTracker {

    /* renamed from: f */
    public Context f34836f;

    public ImeiTracker(Context context) {
        super("imei");
        this.f34836f = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractIdTracker
    /* renamed from: f */
    public String mo6520f() {
        return DeviceConfig.m6656o(this.f34836f);
    }
}
