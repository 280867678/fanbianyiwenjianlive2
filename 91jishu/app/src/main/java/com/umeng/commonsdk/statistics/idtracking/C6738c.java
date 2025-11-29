package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.c */
/* loaded from: classes.dex */
public class C6738c extends AbstractC6736a {

    /* renamed from: a */
    private static final String f28030a = "idfa";

    /* renamed from: b */
    private Context f28031b;

    public C6738c(Context context) {
        super(f28030a);
        this.f28031b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC6736a
    /* renamed from: f */
    public String mo3026f() {
        return DeviceConfig.getIdfa(this.f28031b);
    }
}
