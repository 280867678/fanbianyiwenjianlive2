package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.b */
/* loaded from: classes2.dex */
public class C7079b extends AbstractC7078a {

    /* renamed from: a */
    private static final String f28786a = "android_id";

    /* renamed from: b */
    private Context f28787b;

    public C7079b(Context context) {
        super(f28786a);
        this.f28787b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC7078a
    /* renamed from: f */
    public String mo3155f() {
        return DeviceConfig.getAndroidId(this.f28787b);
    }
}
