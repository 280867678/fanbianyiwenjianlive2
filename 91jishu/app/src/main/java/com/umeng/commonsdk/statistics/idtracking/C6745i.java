package com.umeng.commonsdk.statistics.idtracking;

import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.i */
/* loaded from: classes.dex */
public class C6745i extends AbstractC6736a {

    /* renamed from: a */
    private static final String f28055a = "serial";

    public C6745i() {
        super(f28055a);
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC6736a
    /* renamed from: f */
    public String mo3026f() {
        return DeviceConfig.getSerial();
    }
}
