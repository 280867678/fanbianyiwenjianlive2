package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.f */
/* loaded from: classes.dex */
public class ImeiTracker extends AbstractIdTracker {

    /* renamed from: a */
    private static final String f4657a = "imei";

    /* renamed from: b */
    private Context f4658b;

    public ImeiTracker(Context context) {
        super(f4657a);
        this.f4658b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractIdTracker
    /* renamed from: f */
    public String mo10218f() {
        return DeviceConfig.getImeiNew(this.f4658b);
    }
}
