package com.umeng.commonsdk.statistics.idtracking;

import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.i */
/* loaded from: classes.dex */
public class C6718i extends AbstractC6709a {

    /* renamed from: a */
    private static final String f25206a = "serial";

    public C6718i() {
        super(f25206a);
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC6709a
    /* renamed from: f */
    public String mo24058f() {
        return DeviceConfig.getSerial();
    }
}
