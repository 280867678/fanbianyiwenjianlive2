package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.c */
/* loaded from: classes.dex */
public class C6711c extends AbstractC6709a {

    /* renamed from: a */
    private static final String f25181a = "idfa";

    /* renamed from: b */
    private Context f25182b;

    public C6711c(Context context) {
        super(f25181a);
        this.f25182b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC6709a
    /* renamed from: f */
    public String mo24058f() {
        return DeviceConfig.getIdfa(this.f25182b);
    }
}
