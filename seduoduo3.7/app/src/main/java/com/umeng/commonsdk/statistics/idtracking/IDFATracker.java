package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.statistics.common.AdvertisingId;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.c */
/* loaded from: classes2.dex */
public class IDFATracker extends AbstractIdTracker {

    /* renamed from: f */
    public Context f34823f;

    public IDFATracker(Context context) {
        super("idfa");
        this.f34823f = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractIdTracker
    /* renamed from: f */
    public String mo6520f() {
        String a = FieldManager.m7128b("header_tracking_idfa") ? AdvertisingId.m6597a(this.f34823f) : null;
        return a == null ? "" : a;
    }
}
