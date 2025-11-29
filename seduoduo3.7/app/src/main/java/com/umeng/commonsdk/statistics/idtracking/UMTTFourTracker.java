package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.config.FieldManager;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.l */
/* loaded from: classes2.dex */
public class UMTTFourTracker extends AbstractIdTracker {

    /* renamed from: f */
    public Context f34843f;

    public UMTTFourTracker(Context context) {
        super("umtt4");
        this.f34843f = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractIdTracker
    /* renamed from: f */
    public String mo6520f() {
        Class<?> cls;
        try {
            if (!FieldManager.m7128b("header_tracking_umtt") || (cls = Class.forName("com.umeng.commonsdk.internal.utils.SDStorageAgent")) == null) {
                return null;
            }
            return (String) cls.getMethod("getUmtt4", Context.class).invoke(cls, this.f34843f);
        } catch (Throwable unused) {
            return null;
        }
    }
}
