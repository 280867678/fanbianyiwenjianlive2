package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.f */
/* loaded from: classes.dex */
public class C6742f extends AbstractC6736a {

    /* renamed from: a */
    private static final String f28046a = "imei";

    /* renamed from: b */
    private Context f28047b;

    public C6742f(Context context) {
        super(f28046a);
        this.f28047b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC6736a
    /* renamed from: f */
    public String mo3026f() {
        return DeviceConfig.getImeiNew(this.f28047b);
    }
}
