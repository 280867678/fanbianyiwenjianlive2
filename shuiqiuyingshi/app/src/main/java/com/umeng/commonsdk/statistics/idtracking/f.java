package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* compiled from: ImeiTracker.java */
/* loaded from: classes6.dex */
public class f extends a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f5242a = "imei";

    /* renamed from: b  reason: collision with root package name */
    private Context f5243b;

    public f(Context context) {
        super(f5242a);
        this.f5243b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.a
    public String f() {
        return DeviceConfig.getImeiNew(this.f5243b);
    }
}
