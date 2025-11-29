package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.f */
/* loaded from: classes.dex */
public class C6715f extends AbstractC6709a {

    /* renamed from: a */
    private static final String f25197a = "imei";

    /* renamed from: b */
    private Context f25198b;

    public C6715f(Context context) {
        super(f25197a);
        this.f25198b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC6709a
    /* renamed from: f */
    public String mo24058f() {
        return DeviceConfig.getImeiNew(this.f25198b);
    }
}
