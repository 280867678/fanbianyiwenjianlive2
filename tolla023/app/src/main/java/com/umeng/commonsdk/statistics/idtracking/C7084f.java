package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.f */
/* loaded from: classes2.dex */
public class C7084f extends AbstractC7078a {

    /* renamed from: a */
    private static final String f28804a = "imei";

    /* renamed from: b */
    private Context f28805b;

    public C7084f(Context context) {
        super(f28804a);
        this.f28805b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC7078a
    /* renamed from: f */
    public String mo3155f() {
        return DeviceConfig.getImeiNew(this.f28805b);
    }
}
