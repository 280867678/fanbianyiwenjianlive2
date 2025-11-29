package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.q */
/* loaded from: classes2.dex */
public class UOPTracker extends AbstractIdTracker {

    /* renamed from: f */
    public Context f34848f;

    public UOPTracker(Context context) {
        super("uop");
        this.f34848f = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractIdTracker
    /* renamed from: f */
    public String mo6520f() {
        SharedPreferences a;
        return (!FieldManager.m7128b("header_tracking_uop") || (a = PreferenceWrapper.m6519a(this.f34848f)) == null) ? "" : a.getString("uopdta", "");
    }
}
