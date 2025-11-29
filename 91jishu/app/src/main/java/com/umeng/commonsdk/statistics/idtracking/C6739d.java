package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.b */
/* loaded from: classes.dex */
public class C6737b extends AbstractC6736a {

    /* renamed from: a */
    private static final String f28028a = "android_id";

    /* renamed from: b */
    private Context f28029b;

    public C6737b(Context context) {
        super(f28028a);
        this.f28029b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC6736a
    /* renamed from: f */
    public String mo3026f() {
        return DeviceConfig.getAndroidId(this.f28029b);
    }
}
