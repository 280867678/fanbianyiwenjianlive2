package com.umeng.commonsdk.statistics.idtracking;

import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.j */
/* loaded from: classes.dex */
public class SerialTracker extends AbstractIdTracker {

    /* renamed from: a */
    private static final String f4667a = "serial";

    public SerialTracker() {
        super(f4667a);
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractIdTracker
    /* renamed from: f */
    public String mo10218f() {
        return DeviceConfig.getSerial();
    }
}
