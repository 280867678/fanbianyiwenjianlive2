package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.b */
/* loaded from: classes2.dex */
public class AndroidIdTracker extends AbstractIdTracker {

    /* renamed from: f */
    public Context f34822f;

    public AndroidIdTracker(Context context) {
        super("android_id");
        this.f34822f = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractIdTracker
    /* renamed from: f */
    public String mo6520f() {
        return DeviceConfig.m6684a(this.f34822f);
    }
}
