package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.config.FieldManager;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.p */
/* loaded from: classes2.dex */
public class UMTTZeroTracker extends AbstractIdTracker {

    /* renamed from: f */
    public Context f34847f;

    public UMTTZeroTracker(Context context) {
        super("umtt0");
        this.f34847f = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractIdTracker
    /* renamed from: f */
    public String mo6520f() {
        Class<?> cls;
        try {
            if (!FieldManager.m7128b("header_tracking_umtt") || (cls = Class.forName("com.umeng.commonsdk.internal.utils.SDStorageAgent")) == null) {
                return null;
            }
            return (String) cls.getMethod("getUmtt0", Context.class).invoke(cls, this.f34847f);
        } catch (Throwable unused) {
            return null;
        }
    }
}
