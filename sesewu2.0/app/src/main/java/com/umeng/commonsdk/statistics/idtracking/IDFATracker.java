package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.statistics.common.AdvertisingId;
import com.umeng.commonsdk.utils.UMConstant;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.c */
/* loaded from: classes.dex */
public class IDFATracker extends AbstractIdTracker {

    /* renamed from: a */
    private static final String f4641a = "idfa";

    /* renamed from: b */
    private Context f4642b;

    public IDFATracker(Context context) {
        super(f4641a);
        this.f4642b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractIdTracker
    /* renamed from: f */
    public String mo10218f() {
        String a = FieldManager.allow(UMConstant.f4866w) ? AdvertisingId.m10310a(this.f4642b) : null;
        return a == null ? "" : a;
    }
}
