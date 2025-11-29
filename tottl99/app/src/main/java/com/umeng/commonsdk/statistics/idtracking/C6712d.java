package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.d */
/* loaded from: classes.dex */
public class C6712d extends AbstractC6709a {

    /* renamed from: a */
    private static final String f25183a = "idmd5";

    /* renamed from: b */
    private Context f25184b;

    public C6712d(Context context) {
        super("idmd5");
        this.f25184b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC6709a
    /* renamed from: f */
    public String mo24058f() {
        return DeviceConfig.getDeviceIdUmengMD5(this.f25184b);
    }
}
