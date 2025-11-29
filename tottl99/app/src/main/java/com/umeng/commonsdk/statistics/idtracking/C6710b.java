package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.b */
/* loaded from: classes.dex */
public class C6710b extends AbstractC6709a {

    /* renamed from: a */
    private static final String f25179a = "android_id";

    /* renamed from: b */
    private Context f25180b;

    public C6710b(Context context) {
        super(f25179a);
        this.f25180b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC6709a
    /* renamed from: f */
    public String mo24058f() {
        return DeviceConfig.getAndroidId(this.f25180b);
    }
}
