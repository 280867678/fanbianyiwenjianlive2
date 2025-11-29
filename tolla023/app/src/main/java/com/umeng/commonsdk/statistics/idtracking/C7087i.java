package com.umeng.commonsdk.statistics.idtracking;

import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.i */
/* loaded from: classes2.dex */
public class C7087i extends AbstractC7078a {

    /* renamed from: a */
    private static final String f28813a = "serial";

    public C7087i() {
        super(f28813a);
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC7078a
    /* renamed from: f */
    public String mo3155f() {
        return DeviceConfig.getSerial();
    }
}
