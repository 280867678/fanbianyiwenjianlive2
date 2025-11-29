package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.b */
/* loaded from: classes.dex */
public class AndroidIdTracker extends AbstractIdTracker {

    /* renamed from: a */
    private static final String f4639a = "android_id";

    /* renamed from: b */
    private Context f4640b;

    public AndroidIdTracker(Context context) {
        super(f4639a);
        this.f4640b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractIdTracker
    /* renamed from: f */
    public String mo10218f() {
        return DeviceConfig.getAndroidId(this.f4640b);
    }
}
