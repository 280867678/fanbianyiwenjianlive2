package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.d */
/* loaded from: classes2.dex */
public class C7081d extends AbstractC7078a {

    /* renamed from: a */
    private static final String f28790a = "idmd5";

    /* renamed from: b */
    private Context f28791b;

    public C7081d(Context context) {
        super("idmd5");
        this.f28791b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC7078a
    /* renamed from: f */
    public String mo3155f() {
        return DeviceConfig.getDeviceIdUmengMD5(this.f28791b);
    }
}
