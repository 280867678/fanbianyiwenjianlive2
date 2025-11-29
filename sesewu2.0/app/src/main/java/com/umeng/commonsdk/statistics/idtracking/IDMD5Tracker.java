package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.d */
/* loaded from: classes.dex */
public class IDMD5Tracker extends AbstractIdTracker {

    /* renamed from: a */
    private static final String f4643a = "idmd5";

    /* renamed from: b */
    private Context f4644b;

    public IDMD5Tracker(Context context) {
        super("idmd5");
        this.f4644b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractIdTracker
    /* renamed from: f */
    public String mo10218f() {
        return DeviceConfig.getDeviceIdUmengMD5(this.f4644b);
    }
}
