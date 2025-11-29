package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.c */
/* loaded from: classes2.dex */
public class C7080c extends AbstractC7078a {

    /* renamed from: a */
    private static final String f28788a = "idfa";

    /* renamed from: b */
    private Context f28789b;

    public C7080c(Context context) {
        super(f28788a);
        this.f28789b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC7078a
    /* renamed from: f */
    public String mo3155f() {
        return DeviceConfig.getIdfa(this.f28789b);
    }
}
